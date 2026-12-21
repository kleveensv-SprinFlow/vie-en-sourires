const { buildDeck } = require('./cards');
// Moteur de jeu pur (testable sans serveur). Le serveur ne fait que transporter les actions.
function createGame(code){
  return { code, phase:'lobby', players:[], deck:[], discard:[], turnIndex:0, log:[], winner:null };
}
function addPlayer(game,name){
  if(game.phase!=='lobby') return {error:'La partie a déjà commencé.'};
  if(game.players.length>=6) return {error:'Partie complète (6 joueurs maximum).'};
  const clean=String(name||'').trim().slice(0,20) || ('Joueur '+(game.players.length+1));
  const player={ id:'p'+Math.random().toString(36).slice(2,9), name:clean, hand:[], board:[], smiles:0, connected:true };
  game.players.push(player); return {player};
}
function startGame(game){
  if(game.players.length<2) return {error:'Il faut au moins 2 joueurs.'};
  game.deck=buildDeck(); game.discard=[]; game.phase='playing'; game.turnIndex=0; game.winner=null;
  for(const p of game.players){ p.hand=game.deck.splice(0,5); p.board=[]; p.smiles=0; }
  game.log.push('La partie commence. Bon parcours de vie à tous !');
  return {ok:true};
}
function current(game){ return game.players[game.turnIndex]; }
function hasType(player,type){ return player.board.some(c=>c.type===type); }
function canPlay(game,player,card){
  if(card.requires && !hasType(player,card.requires)) return false;
  if(card.type==='union' && hasType(player,'union')) return false;
  if(card.type==='metier' && hasType(player,'metier')) return false;
  return true;
}
function draw(game,playerId){
  const p=current(game); if(!p||p.id!==playerId) return {error:'Ce n’est pas ton tour.'};
  if(p.hand.length>=6) return {error:'Tu as déjà pioché ce tour-ci.'};
  if(game.deck.length===0) return endGame(game);
  p.hand.push(game.deck.pop()); return {ok:true};
}
function playCard(game,playerId,uid,targetId){
  const p=current(game); if(!p||p.id!==playerId) return {error:'Ce n’est pas ton tour.'};
  const idx=p.hand.findIndex(c=>c.uid===uid); if(idx<0) return {error:'Carte introuvable.'};
  const card=p.hand[idx];
  if(!canPlay(game,p,card)) return {error:'Condition non remplie pour cette carte.'};
  p.hand.splice(idx,1);
  if(card.type==='malus'){
    const target=game.players.find(x=>x.id===targetId && x.id!==p.id) || game.players.find(x=>x.id!==p.id);
    if(target){ target.smiles+=card.smiles; game.discard.push(card); game.log.push(p.name+' joue « '+card.title+' » sur '+target.name+' ('+card.smiles+' sourire).'); }
  } else {
    p.board.push(card); p.smiles+=card.smiles;
    game.log.push(p.name+' pose « '+card.title+' » (+'+card.smiles+' sourires).');
    if(card.bonusDraw && game.deck.length) p.hand.push(game.deck.pop());
  }
  return {ok:true};
}
function discard(game,playerId,uid){
  const p=current(game); if(!p||p.id!==playerId) return {error:'Ce n’est pas ton tour.'};
  const idx=p.hand.findIndex(c=>c.uid===uid); if(idx<0) return {error:'Carte introuvable.'};
  const [card]=p.hand.splice(idx,1); game.discard.push(card);
  game.log.push(p.name+' défausse une carte.'); return {ok:true};
}
function endTurn(game,playerId){
  const p=current(game); if(!p||p.id!==playerId) return {error:'Ce n’est pas ton tour.'};
  while(p.hand.length>5){ game.discard.push(p.hand.pop()); }
  if(game.deck.length===0) return endGame(game);
  game.turnIndex=(game.turnIndex+1)%game.players.length; return {ok:true};
}
function endGame(game){
  game.phase='finished';
  const sorted=[...game.players].sort((a,b)=>b.smiles-a.smiles);
  game.winner=sorted[0]||null;
  game.log.push('Fin de partie. '+(game.winner?game.winner.name+' termine avec '+game.winner.smiles+' sourires.':''));
  return {ok:true,finished:true};
}
// Vue publique (TV) : jamais les mains. Vue privée : la main du joueur concerné.
function publicState(game){
  return { code:game.code, phase:game.phase, deckCount:game.deck.length,
    discardTop:game.discard[game.discard.length-1]||null,
    turnPlayerId: game.phase==='playing'&&current(game)?current(game).id:null,
    winner: game.winner?{id:game.winner.id,name:game.winner.name,smiles:game.winner.smiles}:null,
    log:game.log.slice(-6),
    players:game.players.map(p=>({id:p.id,name:p.name,smiles:p.smiles,connected:p.connected,handCount:p.hand.length,board:p.board})) };
}
function privateState(game,playerId){
  const p=game.players.find(x=>x.id===playerId);
  return { ...publicState(game), you:p?{id:p.id,name:p.name,smiles:p.smiles,hand:p.hand.map(c=>({...c,playable:canPlay(game,p,c)}))}:null };
}
module.exports={createGame,addPlayer,startGame,draw,playCard,discard,endTurn,publicState,privateState,canPlay};
