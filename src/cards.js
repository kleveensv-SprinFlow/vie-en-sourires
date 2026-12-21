// Cartes 100 % originales pour « Vie en Sourires ».
// Ne pas copier les cartes, textes ou visuels de Smile Life ou d'un autre jeu.
const DECK_TEMPLATE = [
  // Études -> métier -> revenus
  { id:'etude-courte', type:'etudes', title:'Formation express', smiles:1, text:'Une première étape, simple et solide.', copies:6 },
  { id:'etude-longue', type:'etudes', title:'Long parcours', smiles:2, text:'Tu prends le temps de bien te former.', copies:4 },
  { id:'metier-artisan', type:'metier', title:'Artisan du quartier', smiles:2, text:'Un métier concret, apprécié près de chez toi.', requires:'etudes', copies:3 },
  { id:'metier-soignant', type:'metier', title:'Soignant', smiles:3, text:'Tu aides les autres chaque jour.', requires:'etudes', copies:3 },
  { id:'metier-createur', type:'metier', title:'Créateur indépendant', smiles:2, text:'Tu construis ton activité à ton rythme.', requires:'etudes', copies:3 },
  { id:'revenu-regulier', type:'revenu', title:'Revenu régulier', smiles:2, text:'Le travail commence à porter ses fruits.', requires:'metier', copies:6 },
  { id:'prime', type:'revenu', title:'Belle prime', smiles:3, text:'Un effort reconnu au bon moment.', requires:'metier', copies:3 },
  // Rencontre -> union -> famille
  { id:'rencontre', type:'rencontre', title:'Belle rencontre', smiles:1, text:'Un café, un sourire, et tout commence.', copies:6 },
  { id:'union', type:'union', title:'Union', smiles:3, text:'Vous choisissez d’avancer ensemble.', requires:'rencontre', copies:4 },
  { id:'enfant', type:'enfant', title:'Un enfant arrive', smiles:3, text:'La famille grandit, la maison aussi.', requires:'union', copies:5 },
  // Maison, animal, voyage, moments
  { id:'appartement', type:'maison', title:'Premier appartement', smiles:2, text:'Un chez-toi à décorer à ton goût.', requires:'revenu', copies:4 },
  { id:'maison-jardin', type:'maison', title:'Maison avec jardin', smiles:4, text:'De la place pour respirer et recevoir.', requires:'revenu', copies:2 },
  { id:'animal', type:'animal', title:'Compagnon à quatre pattes', smiles:2, text:'Il t’attend toujours avec joie.', copies:5 },
  { id:'voyage', type:'voyage', title:'Grand voyage', smiles:3, text:'Des souvenirs pour longtemps.', requires:'revenu', copies:4 },
  { id:'moment-famille', type:'moment', title:'Moment en famille', smiles:2, text:'Un repas simple, beaucoup de rires.', copies:5 },
  { id:'amitie', type:'moment', title:'Amitié fidèle', smiles:2, text:'Les bons amis traversent les années.', copies:4 },
  // Coups durs (malus jouables sur un adversaire)
  { id:'panne', type:'malus', title:'Panne imprévue', smiles:-1, text:'Un souci qui coûte du temps et un sourire.', target:true, copies:3 },
  { id:'fatigue', type:'malus', title:'Grosse fatigue', smiles:-1, text:'Il va falloir lever le pied.', target:true, copies:3 },
  // Spéciales
  { id:'coup-de-pouce', type:'speciale', title:'Coup de pouce', smiles:2, text:'Un proche te donne un vrai coup de main.', copies:3 },
  { id:'nouveau-depart', type:'speciale', title:'Nouveau départ', smiles:1, text:'Tu repars sur de bonnes bases. Pioche une carte bonus.', bonusDraw:true, copies:2 },
];
function buildDeck(random=Math.random){
  const deck=[];
  for(const c of DECK_TEMPLATE){ for(let i=0;i<(c.copies||1);i++) deck.push({...c, uid:c.id+'-'+i+'-'+Math.random().toString(36).slice(2,7)}); }
  for(let i=deck.length-1;i>0;i--){ const j=Math.floor(random()*(i+1)); [deck[i],deck[j]]=[deck[j],deck[i]]; }
  return deck;
}
module.exports={DECK_TEMPLATE,buildDeck};
