const test=require('node:test'); const assert=require('node:assert');
const g=require('../src/game');
test('partie complète : lobby, démarrage, pioche, pose, fin de tour',()=>{
  const game=g.createGame('1234');
  const a=g.addPlayer(game,'Kleveens').player; const b=g.addPlayer(game,'Sabrina').player;
  assert.equal(g.startGame(game).ok,true);
  assert.equal(a.hand.length,5);
  assert.equal(g.draw(game,a.id).ok,true); assert.equal(a.hand.length,6);
  const playable=a.hand.find(c=>g.canPlay(game,a,c));
  if(playable){ assert.equal(g.playCard(game,a.id,playable.uid,b.id).ok,true); }
  assert.equal(g.endTurn(game,a.id).ok,true);
  assert.equal(g.publicState(game).turnPlayerId,b.id);
  assert.equal(g.publicState(game).players[0].hand,undefined); // la TV ne voit jamais les mains
});
test('refuse de démarrer à un joueur',()=>{ const game=g.createGame('9999'); g.addPlayer(game,'Solo');
  assert.match(g.startGame(game).error,/2 joueurs/); });
