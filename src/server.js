const path=require('path'); const os=require('os');
const express=require('express'); const http=require('http');
const { Server }=require('socket.io'); const QRCode=require('qrcode');
const gameEngine=require('./game');
const app=express(); const server=http.createServer(app); const io=new Server(server);
const PORT=process.env.PORT||3000;
app.use(express.static(path.join(__dirname,'..','public')));
app.get('/',(req,res)=>res.redirect('/tv'));
app.get('/tv',(req,res)=>res.sendFile(path.join(__dirname,'..','public','tv.html')));
app.get('/play',(req,res)=>res.sendFile(path.join(__dirname,'..','public','play.html')));
app.get('/health',(req,res)=>res.json({ok:true}));
function lanAddresses(){ const out=[]; for(const list of Object.values(os.networkInterfaces())) for(const n of list||[]) if(n.family==='IPv4'&&!n.internal) out.push(n.address); return out; }
app.get('/api/network',(req,res)=>res.json({addresses:lanAddresses(),port:PORT}));
const games=new Map();
function newCode(){ let c; do{ c=String(Math.floor(1000+Math.random()*9000)); }while(games.has(c)); return c; }
function broadcast(game){
  io.to('tv:'+game.code).emit('state',gameEngine.publicState(game));
  for(const p of game.players) io.to('player:'+p.id).emit('state',gameEngine.privateState(game,p.id));
}
io.on('connection',socket=>{
  socket.on('tv:create',async(_data,ack)=>{
    const code=newCode(); const game=gameEngine.createGame(code); games.set(code,game);
    socket.join('tv:'+code); socket.data.code=code;
    // URL téléphone construite depuis l’hôte utilisé pour ouvrir la page TV :
    // si la TV est ouverte via l’IP locale du PC, le QR code pointera sur la même IP.
    const host=socket.handshake.headers.host||('localhost:'+PORT);
    const playUrl='http://'+host+'/play?code='+code;
    let qr=null; try{ qr=await QRCode.toDataURL(playUrl,{width:420,margin:1}); }catch(e){}
    ack&&ack({code,playUrl,qr,addresses:lanAddresses(),port:PORT});
    broadcast(game);
  });
  socket.on('tv:join',({code}={},ack)=>{ const game=games.get(String(code||'')); if(!game) return ack&&ack({error:'Partie introuvable.'});
    socket.join('tv:'+game.code); socket.data.code=game.code; ack&&ack({ok:true}); broadcast(game); });
  socket.on('player:join',({code,name}={},ack)=>{
    const game=games.get(String(code||'')); if(!game) return ack&&ack({error:'Code de partie introuvable. Vérifie le code affiché sur la TV.'});
    const res=gameEngine.addPlayer(game,name); if(res.error) return ack&&ack(res);
    socket.join('player:'+res.player.id); socket.data={code:game.code,playerId:res.player.id};
    ack&&ack({playerId:res.player.id,code:game.code}); broadcast(game);
  });
  socket.on('player:rejoin',({code,playerId}={},ack)=>{
    const game=games.get(String(code||'')); const p=game&&game.players.find(x=>x.id===playerId);
    if(!p) return ack&&ack({error:'Session introuvable, rejoins la partie.'});
    p.connected=true; socket.join('player:'+p.id); socket.data={code:game.code,playerId:p.id};
    ack&&ack({ok:true}); broadcast(game);
  });
  const act=(fn)=>(data={},ack)=>{ const game=games.get(socket.data.code||''); if(!game) return ack&&ack({error:'Partie introuvable.'});
    const res=fn(game,data); ack&&ack(res); broadcast(game); };
  socket.on('game:start',act(game=>gameEngine.startGame(game)));
  socket.on('game:draw',act(game=>gameEngine.draw(game,socket.data.playerId)));
  socket.on('game:play',act((game,d)=>gameEngine.playCard(game,socket.data.playerId,d.uid,d.targetId)));
  socket.on('game:discard',act((game,d)=>gameEngine.discard(game,socket.data.playerId,d.uid)));
  socket.on('game:endTurn',act(game=>gameEngine.endTurn(game,socket.data.playerId)));
  socket.on('disconnect',()=>{ const game=games.get(socket.data.code||''); const p=game&&game.players.find(x=>x.id===socket.data.playerId);
    if(p){ p.connected=false; broadcast(game); } });
});
server.listen(PORT,'0.0.0.0',()=>{
  console.log('\nVie en Sourires — serveur local démarré');
  console.log('  Sur ce PC        : http://localhost:'+PORT+'/tv');
  for(const ip of lanAddresses()) console.log('  Sur le réseau    : http://'+ip+':'+PORT+'/tv   <- ouvre cette adresse sur la TV');
  console.log('  Téléphones       : scannent le QR code affiché sur la TV (même Wi-Fi).\n');
});
