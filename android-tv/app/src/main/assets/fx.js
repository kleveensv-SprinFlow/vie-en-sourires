// Illustrations originales des cartes et sons synthétisés (aucun fichier externe).
const I='#14102b',W='#fff',Y='#ffc93c',R='#ff5d73',G='#3be8b0',B='#6fd0ff';
const rect=(x,y,w,h,f,r)=>'<rect x="'+x+'" y="'+y+'" width="'+w+'" height="'+h+'" rx="'+(r||4)+'" fill="'+f+'"/>';
const circ=(x,y,r,f)=>'<circle cx="'+x+'" cy="'+y+'" r="'+r+'" fill="'+f+'"/>';
const path=(d,f)=>'<path d="'+d+'" fill="'+f+'"/>';
const line=(d,c,w)=>'<path d="'+d+'" stroke="'+c+'" stroke-width="'+(w||5)+'" fill="none" stroke-linecap="round" stroke-linejoin="round"/>';
const heart=(x,y,s,f)=>path('M'+x+' '+(y+s)+'C'+(x-s*2)+' '+(y-s*.4)+' '+(x-s*.6)+' '+(y-s*1.4)+' '+x+' '+(y-s*.3)+'C'+(x+s*.6)+' '+(y-s*1.4)+' '+(x+s*2)+' '+(y-s*.4)+' '+x+' '+(y+s)+'z',f);
const face=(x,y,r,f)=>circ(x,y,r,f)+circ(x-r*.35,y-r*.15,r*.1,I)+circ(x+r*.35,y-r*.15,r*.1,I)+line('M'+(x-r*.45)+' '+(y+r*.25)+'Q'+x+' '+(y+r*.7)+' '+(x+r*.45)+' '+(y+r*.25),I,3);
const house=(x,f)=>path('M'+x+' 45l35-28 35 28v35h-70z',f)+rect(x+27,56,16,24,I);
const star=(x,y,f)=>path('M'+x+' '+(y-30)+'l9 19 21 3-15 15 4 21-19-10-19 10 4-21-15-15 21-3z',f);
const cloud=f=>circ(45,42,17,f)+circ(65,34,21,f)+circ(84,44,15,f)+rect(36,42,58,18,f,9);
const SHAPES={
 'etude-courte':()=>rect(30,28,60,44,W)+line('M60 30v40',I,3)+line('M38 42h14M38 52h14M68 42h14M68 52h14',I,3),
 'etude-longue':()=>path('M60 18l48 20-48 20-48-20z',I)+path('M36 52v18q24 16 48 0V52l-24 10z',I)+line('M100 42v28',Y),
 'metier-artisan':()=>line('M42 74L76 34',I,11)+rect(62,18,34,20,W,5),
 'metier-soignant':()=>rect(34,20,52,52,W,12)+rect(54,29,12,34,R,2)+rect(43,40,34,12,R,2),
 'metier-createur':()=>circ(60,40,24,Y)+rect(50,60,20,16,I)+line('M60 6v6M24 40h6M90 40h6M34 14l5 5M86 14l-5 5',W),
 'revenu-regulier':()=>[62,50,38].map(y=>rect(36,y,48,11,Y,6)).join('')+circ(60,24,11,Y),
 'prime':()=>rect(34,40,52,36,W)+rect(30,30,60,13,R)+rect(55,30,10,46,I)+line('M60 30q-22-24-14-2M60 30q22-24 14-2',I,4),
 'rencontre':()=>face(42,44,22,Y)+face(80,48,22,W),
 'union':()=>line('M48 30a20 20 0 1 0 1 0',Y,8)+line('M72 30a20 20 0 1 0 1 0',W,8),
 'enfant':()=>face(60,46,28,W)+line('M60 18q10-12 14 0',I,4),
 'appartement':()=>rect(38,14,44,66,W)+[22,38,54].map(y=>rect(45,y,10,9,I)+rect(65,y,10,9,I)).join(''),
 'maison-jardin':()=>house(20,W)+circ(100,50,14,G)+rect(97,60,6,20,I),
 'animal':()=>circ(60,58,18,I)+[[36,40],[49,25],[71,25],[84,40]].map(p=>circ(p[0],p[1],9,I)).join(''),
 'voyage':()=>path('M14 52l92-30-30 56-16-20z',W)+line('M106 22L60 58',I,3),
 'moment-famille':()=>path('M22 54h76q-6 24-38 24T22 54z',W)+line('M44 42q-8-10 0-18M60 42q-8-10 0-18M76 42q-8-10 0-18',I,4),
 'amitie':()=>heart(46,44,19,W)+heart(82,50,14,I),
 'panne':()=>cloud(I)+line('M62 54L48 72h14l-8 16',Y,6),
 'fatigue':()=>circ(58,46,28,I)+circ(72,36,24,'#8e86bb')+line('M82 14h14L82 30h14',W,4),
 'coup-de-pouce':()=>rect(30,46,16,32,I)+path('M50 46l14-28q14 0 9 24h20q8 6 0 12 6 8-3 12 3 10-10 12H50z',W),
 'nouveau-depart':()=>path('M24 66h72A36 36 0 0 0 24 66z',Y)+line('M14 68h92M60 18v-8M30 32l-6-6M90 32l6-6',W),
 'sac-a-dos':()=>rect(38,26,44,52,I,16)+rect(46,50,28,20,Y,6)+line('M50 28q10-22 20 0',W),
 'tour-du-monde':()=>circ(60,46,32,B)+path('M42 28q22 0 14 16t-22 6zM66 46q22 2 14 20t-18-2z',G),
 'camping':()=>path('M24 78l36-52 36 52z',W)+path('M48 78l12-24 12 24z',I)+star(96,30,Y),
 'cabane':()=>house(25,Y)+line('M10 86q12-8 24 0t24 0 24 0 24 0',B),
 'mal-de-mer':()=>line('M12 40q12-14 24 0t24 0 24 0 24 0M12 60q12-14 24 0t24 0 24 0 24 0',I,7),
 'concert':()=>rect(48,16,24,40,I,12)+line('M36 44q0 24 24 24t24-24M60 68v14M46 82h28',W),
 'video-virale':()=>rect(26,24,68,46,I,12)+path('M51 34l26 13-26 13z',W),
 'tournee':()=>star(60,46,Y)+star(24,30,W)+star(98,62,W),
 'trou-de-memoire':()=>circ(60,46,32,I)+'<text x="60" y="62" font-size="44" font-weight="900" text-anchor="middle" fill="#fff">?</text>',
 'parapluie':()=>path('M20 46a40 32 0 0 1 80 0z',R)+line('M60 46v28q0 10-12 6',I,6),
 'paperasse':()=>[0,1,2].map(k=>'<g transform="rotate('+(k*14-14)+' 60 50)">'+rect(40,22,40,54,W)+'</g>').join('')+line('M50 40h22M50 52h22',I,3),
 'trefle':()=>[[46,34],[74,34],[46,60],[74,60]].map(p=>heart(p[0],p[1],12,I)).join('')+line('M60 48q4 24 18 32',I)};
const TINT={etudes:B,metier:'#a78bfa',revenu:G,rencontre:'#ff9f5a',union:R,enfant:Y,maison:'#ff9f5a',animal:Y,voyage:B,moment:'#ff8fc7',malus:'#8e86bb',speciale:G,bouclier:'#a78bfa'};
function cardArt(c){return '<svg viewBox="0 0 120 92" style="display:block;width:100%;border-radius:12px;background:'+TINT[c.type]+'">'+(SHAPES[c.id]?SHAPES[c.id]():'')+'</svg>';}
function cardFace(c){return cardArt(c)+'<div class="t">'+c.title+'</div><div class="s">'+(c.smiles>0?'+':'')+c.smiles+' sourire'+(Math.abs(c.smiles)>1?'s':'')+'</div><p>'+c.text+'</p>';}

let audio;
function unlockSound(){try{audio=audio||new (window.AudioContext||window.webkitAudioContext)();if(audio.state==='suspended')audio.resume();}catch(e){}}
function tone(freq,at,len,type,end){if(!audio)return;const t=audio.currentTime+at,o=audio.createOscillator(),g=audio.createGain();
 o.type=type||'triangle';o.frequency.setValueAtTime(freq,t);if(end)o.frequency.exponentialRampToValueAtTime(end,t+len);
 g.gain.setValueAtTime(.0001,t);g.gain.exponentialRampToValueAtTime(.25,t+.015);g.gain.exponentialRampToValueAtTime(.0001,t+len);
 o.connect(g);g.connect(audio.destination);o.start(t);o.stop(t+len+.02);}
const SOUNDS={join:[[520,0,.12],[780,.1,.2]],draw:[[330,0,.12,'sine',660]],play:[[523,0,.16],[659,.09,.16],[784,.18,.35]],
 discard:[[300,0,.18,'sine',140]],malus:[[220,0,.3,'sawtooth',90],[160,.22,.4,'sawtooth',60]],shield:[[900,0,.1,'square'],[1200,.08,.3,'sine']],
 turn:[[660,0,.14],[990,.14,.3]],win:[[523,0,.2],[659,.18,.2],[784,.36,.2],[1047,.54,.7]],right:[[660,0,.15],[880,.12,.3]],wrong:[[200,0,.35,'sawtooth',120]]};
function sfx(name){unlockSound();(SOUNDS[name]||[]).forEach(n=>tone(n[0],n[1],n[2],n[3],n[4]));}
document.addEventListener('pointerdown',unlockSound);document.addEventListener('keydown',unlockSound);
