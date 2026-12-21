// Pictogrammes vectoriels originaux, carte partagée TV/téléphone et sons synthétisés.
// Aucun fichier externe. Chaque pictogramme est un tracé dans un carré de 100 × 100.
const O=(x,y,r)=>'M'+(x-r)+' '+y+'a'+r+' '+r+' 0 1 0 '+2*r+' 0a'+r+' '+r+' 0 1 0 '+-2*r+' 0z';
const Q=(x,y,w,h)=>'M'+x+' '+y+'h'+w+'v'+h+'h'+-w+'z';
const HEART=(x,y,s)=>'M'+x+' '+(y+s)+'C'+(x-2*s)+' '+(y-s*.3)+' '+(x-s*.7)+' '+(y-s*1.4)+' '+x+' '+(y-s*.3)+'C'+(x+s*.7)+' '+(y-s*1.4)+' '+(x+2*s)+' '+(y-s*.3)+' '+x+' '+(y+s)+'z';
const STAR=(x,y,r)=>{let d='M';for(let i=0;i<10;i++){const a=Math.PI*(i/5-.5),q=i%2?r*.45:r;d+=(x+q*Math.cos(a)).toFixed(1)+' '+(y+q*Math.sin(a)).toFixed(1)+(i<9?'L':'z');}return d;};
const P=(x,y,s)=>O(x,y+s*.5,s*.6)+O(x-s*.8,y-s*.3,s*.25)+O(x-s*.3,y-s*.8,s*.25)+O(x+s*.3,y-s*.8,s*.25)+O(x+s*.8,y-s*.3,s*.25);
const MAN=(x,y,s)=>O(x,y,s*.4)+'M'+(x-s*.8)+' '+(y+s*1.6)+'q0-'+s+' '+s*.8+'-'+s+'t'+s*.8+' '+s;
const HOUSE='M14 48L50 18l36 30M22 42v40h56V42';
const G={
 diplome:'M16 26h68v44H16zM28 40h44M28 52h30'+O(70,66,9)+'M64 72l-4 16 10-6 10 6-4-16',
 chapeau:'M10 40L50 22l40 18-40 18zM28 50v18q22 18 44 0V50M86 42v26'+O(86,72,3),
 pont:'M8 62h84M8 74h84M14 62q36-44 72 0M32 62V48M50 62V40M68 62V48',
 medaille:O(50,62,22)+STAR(50,62,11)+'M34 14l12 28M66 14L54 42M34 14h32',
 livre:'M50 28q-18-12-38-6v52q20-6 38 6 18-12 38-6V22q-20-6-38 6v52',
 relie:'M26 14h48v72H26zM34 14v72M44 30h22M44 40h22',
 livres:'M14 82V26h16v56zM36 82V18h16v64zM60 80l-4-54 16-2 6 56zM8 84h84',
 palette:'M50 16c-22 0-38 14-38 34s16 34 36 34c10 0 8-8 4-12-4-6 2-12 10-12h12c8 0 14-6 14-14 0-18-18-30-38-30z'+O(30,44,5)+O(46,32,5)+O(66,36,5),
 outils:'M24 84l34-34M58 50a16 16 0 1 0 20-20l-10 10-8-8 10-10a16 16 0 0 0-20 20M76 84L40 46 24 40 16 24l8-8 16 8 6 16 38 36z',
 dialogue:'M10 20h50v32H32L18 64V52h-8zM66 38h24v34h-8v12L68 72H42V60',
 marteau:'M30 26l20-14 22 18-8 10-10-8-34 52-12-8 34-52z',
 croix:'M38 14h24v24h24v24H62v24H38V62H14V38h24z',
 tableau:'M12 18h76v52H12zM24 84l10-14M76 84L66 70M22 32h24M22 44h36M62 56h16',
 code:'M32 30L12 50l20 20M68 30l20 20-20 20M58 22L42 78',
 toque:'M28 58c-20 0-18-30 4-28 4-22 32-22 36 0 22-2 24 28 4 28v24H28zM28 70h44',
 plan:'M12 18h76v64H12zM12 50h32V18M44 50v14M60 82V44h28M60 30h12',
 balance:'M50 16v66M30 84h40M20 28h60M20 28L8 56h24zM80 28L68 56h24zM8 56a12 10 0 0 0 24 0M68 56a12 10 0 0 0 24 0',
 fusee:'M50 10c16 14 18 36 10 54H40c-8-18-6-40 10-54zM40 50L24 70v12l18-12M60 50l16 20v12L58 70M46 74l4 16 4-16'+O(50,36,7),
 depart:'M10 82h80M20 82V16l44 12-44 14M70 82V54M80 82V62',
 pinceau:'M84 14L44 52l8 8 38-40zM44 54c-14 0-12 16-30 24 14 10 40 8 40-14',
 enveloppe:'M10 24h80v52H10zM10 26l40 32 40-32'+O(50,58,7),
 calendrier:'M14 22h72v62H14zM14 40h72M32 12v18M68 12v18M36 62l10 10 20-20',
 escalier:'M10 84h20V66h20V48h20V30h20M70 14h20v20M88 16L66 38',
 ordinateur:'M22 22h56v42H22zM10 74h80l-6-10H16z',
 coffre:'M14 20h72v64H14z'+O(50,52,17)+'M50 35v8M50 61v8M33 52h8M59 52h8M24 84v6M76 84v6',
 cle:O(30,50,18)+'M48 50h42M76 50v16M88 50v12',
 cleancienne:O(26,36,14)+O(26,64,14)+'M38 50h52M72 50v18h8v-8h8V50',
 etiquette:'M12 16h34l42 42-32 32-42-42z'+O(28,32,6),
 tasses:'M10 44h30v20a15 15 0 0 1-30 0zM40 48c10 0 10 14 0 14M58 44h30v20a15 15 0 0 1-30 0zM25 34c-6-8 6-10 0-20M73 34c-6-8 6-10 0-20',
 gare:'M22 14h56v54H22zM22 42h56M32 68L20 88M68 68l12 20M28 80h44'+O(36,56,4)+O(64,56,4),
 cercleamis:O(50,50,14)+O(50,16,8)+O(82,36,8)+O(74,76,8)+O(26,76,8)+O(18,36,8),
 badge:'M26 24h48v62H26zM40 12h20v18H40z'+O(50,50,9)+'M36 74q14-18 28 0',
 chaussures:'M8 58l8-24 12 8 16 14c10 6 14 8 14 16H8zM50 84l6-20 10 4 12 8c10 4 14 4 14 14H50z',
 anneaux:O(36,56,22)+O(64,56,22)+'M30 30l6-12 6 12z',
 signature:'M10 66c14-40 26-34 20-10s10 14 18-8c8 40 16 10 22 6l8 8M10 82h80M66 34l20-22 8 8-22 20z',
 arche:'M18 88V46a32 32 0 0 1 64 0v42M30 88V48a20 20 0 0 1 40 0v40'+O(24,34,6)+O(50,16,6)+O(76,34,6),
 bougies:'M28 46h12v42H28zM60 34h12v54H60zM34 20c10 12 6 18 0 18s-10-6 0-18zM66 8c10 12 6 18 0 18s-10-6 0-18zM18 88h64',
 berceau:'M16 46h68l-8 30H24zM16 46q0-28 34-28v28M22 82q28 14 56 0',
 jumeaux:'M6 52h38l-5 22H11zM6 52q0-18 19-18v18M56 52h38l-5 22H61zM56 52q0-18 19-18v18M10 82q15 9 30 0M60 82q15 9 30 0',
 mains:'M10 70l18-22 16 8 10-12q10-6 12 2L52 66M90 30L72 52l-16-8M10 70l14 16 18-14M90 30L76 14 58 28',
 pas:'M30 40c12 0 14 22 4 30s-18-2-16-14 4-16 12-16zM68 16c10 0 14 16 6 30s-18 6-18-6 2-24 12-24z'+O(32,82,6)+O(72,58,6),
 cartable:'M20 36h60v50H20zM32 36q0-22 18-22t18 22M20 58h60M40 58v12h20V58',
 chien:'M28 34L12 24v30l16 4M72 34l16-10v30l-16 4M28 34q22-18 44 0v28q-4 24-22 24T28 62z'+O(40,48,3)+O(60,48,3)+'M44 66h12l-6 8z',
 chat:'M22 40V12l20 14h16l20-14v28q8 44-28 46-36-2-28-46z'+O(38,48,3)+O(62,48,3)+'M44 64l6 5 6-5M8 60l20 2M92 60l-20 2',
 oiseau:'M20 60c0-30 30-40 46-24l20-6-12 16c4 24-20 36-42 26L12 86zM40 56q14 14 28-4'+O(62,40,2),
 poisson:'M12 50q30-38 58 0-28 38-58 0zM70 50l20-20v40z'+O(30,44,3)+O(78,14,4)+O(90,22,3),
 cheval:'M26 88V60l-14-6 26-34 6-12 8 12q34 6 34 44v24M38 20q22 16 16 36'+O(34,34,2),
 porte:'M24 12h52v76H24zM24 12l32 10v70L24 88'+O(48,52,3),
 fenetres:'M18 14h64v74H18z'+Q(28,24,16,16)+Q(56,24,16,16)+Q(28,50,16,16)+Q(56,50,16,16)+'M44 88V74h12v14',
 maisonjardin:'M8 52l26-22 26 22M14 48v36h40V48M28 84V66h12v18'+O(76,48,16)+'M76 64v20M6 86h88',
 chaumiere:'M10 50q40-44 80 0zM22 50v34h56V50M42 84V64h16v20M68 30V16h10v24',
 verriere:'M12 88V36l38-24 38 24v52zM12 36h76M31 36v52M50 12v76M69 36v52M12 62h76',
 valise:'M14 34h72v50H14zM36 34V20h28v14M32 34v50M68 34v50',
 valisevide:'M14 52h72v34H14zM14 52l8-34h60l4 34M34 68h32',
 avion:'M10 52l80-34-24 68-18-24zM48 62l42-44M48 62v22l12-14',
 route:'M34 14L10 88M66 14l24 74M50 18v10M50 40v14M50 68v18',
 ile:'M12 76q38-20 76 0M46 68q6-24 0-42M46 26q-18-12-30 4 18-6 30-4 4-18 26-14-16 4-26 14 20-4 28 12-16-10-28-12M10 88q10-8 20 0t20 0 20 0 20 0',
 velo:O(24,66,18)+O(76,66,18)+'M24 66l20-28h24l8 28M44 38l12 28H24M38 30h14M68 38l-4-14h10',
 voiture:'M10 66V50l12-4 10-18h36l10 18 12 4v16zM22 46h56'+O(28,70,8)+O(72,70,8),
 ancienne:'M8 68V52h20l8-24h28v24l26 6v10M44 28v24h20'+O(24,70,11)+O(74,70,11),
 piano:'M10 24h80v52H10zM26 24v52M42 24v52M58 24v52M74 24v52'+Q(21,24,10,30)+Q(37,24,10,30)+Q(69,24,10,30),
 plante:'M32 62h36l-6 26H38zM50 62V30M50 44q-24 0-24-24 24 0 24 24M50 36q0-22 24-22 0 22-24 22',
 table:'M8 46h84M16 46v40M84 46v40M28 46q0-16 16-16t16 16M66 46V30h10v16'+O(20,22,7)+O(80,18,7),
 gateau:'M18 52h64v34H18zM18 66q8 10 16 0t16 0 16 0 16 0M50 52V34M34 52V40M66 52V40M50 20c6 8 4 12 0 12s-6-4 0-12z',
 miroir:'M50 12c20 0 28 16 28 32s-8 32-28 32-28-16-28-32 8-32 28-32zM50 76v12M32 88h36M38 30q-6 8-4 20',
 molette:'M62 14a22 22 0 0 0-20 30L14 72a10 10 0 0 0 14 14l28-28a22 22 0 0 0 30-20L72 52 52 48 48 28z',
 lune:'M62 12a40 40 0 1 0 26 58 34 34 0 0 1-26-58z',
 horloge:O(50,52,36)+'M50 28v24l16 10M36 8h28',
 nuage:'M26 68a18 18 0 0 1 2-36 24 24 0 0 1 46 2 17 17 0 0 1 0 34z',
 pansement:'M18 62l44-44a14 14 0 0 1 20 20L38 82a14 14 0 0 1-20-20zM34 46l20 20M46 34l20 20'+O(50,50,2),
 maintendue:'M8 56h16v30H8zM24 60l18-8h18a7 7 0 0 1 0 14H44M60 66l20-12q10-2 8 8L60 84 24 80'+STAR(58,28,14),
 aube:'M14 68a36 36 0 0 1 72 0M6 68h88M50 18v-8M20 34l-8-8M80 34l8-8M26 82h48',
 filante:STAR(66,34,20)+'M48 52L14 86M44 38L18 62M62 60L42 82',
 arc:'M10 76a40 40 0 0 1 80 0M22 76a28 28 0 0 1 56 0M34 76a16 16 0 0 1 32 0',
 bouclier:'M50 10l34 12v26c0 22-14 34-34 42-20-8-34-20-34-42V22z',
 fleches:'M16 42q14-26 46-18l8 4M60 12l12 16-18 8M84 58q-14 26-46 18l-8-4M40 88L28 72l18-8',
 boussole:O(50,50,38)+'M64 36L56 56 36 64l8-20z'+O(50,50,2),
 chemins:'M50 90V62Q50 44 24 34V12M50 62q0-18 26-28V12M16 20l8-10 8 10M68 20l8-10 8 10',
 anneaupose:O(50,54,22)+'M10 82h80M34 76l-6 6M66 76l6 6',
 hamac:'M14 88V14M86 88V14M14 34q36 48 72 0M22 46q28 34 56 0M14 14l-8 10M86 14l8 10',
 fauteuil:'M22 52V24h56v28M12 46h12v24h52V46h12v34H12zM20 80v8M80 80v8',
 arbre:'M50 90V46M50 60L28 44M50 52l24-16'+O(28,34,11)+O(50,24,13)+O(74,28,11),
 guirlande:'M6 24q44 40 88 0M20 36v12M40 44v12M60 44v12M80 36v12'+O(20,56,7)+O(40,64,7)+O(60,64,7)+O(80,56,7),
 portefleurie:'M28 88V30q22-24 44 0v58M16 88h68'+O(20,30,8)+O(30,16,7)+O(80,30,8)+O(70,16,7)+O(60,56,3),
 protege:STAR(50,28,18)+'M22 62h56l-8 24H30z',
 plat:'M12 58h76q-6 26-38 26T12 58zM8 58h84M34 46c-8-10 8-14 0-26M50 46c-8-10 8-14 0-26M66 46c-8-10 8-14 0-26',
 album:'M14 16h72v68H14zM26 16v68M38 28h34v26H38zM40 52l12-14 8 10 6-6 6 10',
 ruetables:'M8 56h38M14 56v28M40 56v28M54 56h38M60 56v28M86 56v28M6 20q44 24 88 0'+O(28,32,4)+O(50,36,4)+O(72,32,4),
 chaussons:'M14 54q4-22 20-12l10 16q2 14-14 14H18zM54 54q4-22 20-12l10 16q2 14-14 14H58z'+HEART(30,58,5)+HEART(70,58,5),
 sac:'M26 34q0-14 24-14t24 14v52H26zM40 20q0-12 10-12t10 12M36 60h28v18H36zM26 46h48',
 graphique:'M14 12v74h74M24 70l18-18 14 10 30-36M68 24h18v18',
 poignee:'M6 38l18-10 18 6 16-6 18 2 18 10M24 28v34l20 18q8 4 10-4M42 34L30 50q8 10 20-2l8-6 22 22-10 10-12-10',
 silhouettes:MAN(50,30,22)+MAN(20,42,16)+MAN(80,42,16),
 bureau:'M10 54h80M18 54v34M82 54v34M34 20h32v24H34zM50 44v10M24 54V40l-8-8',
 sceau:O(50,40,28)+O(50,40,18)+'M36 64l-8 26 14-8 8 10 4-24M64 64l8 26-14-8-8 10',
 ampoule:'M36 66c-24-18-16-54 14-54s38 36 14 54v10H36zM38 86h24M42 46l8 10 8-10M50 56v20',
 eteinte:'M36 66c-24-18-16-54 14-54s38 36 14 54v10H36zM38 86h24M14 14l72 72',
 batterievide:'M14 32h64v36H14zM78 42h10v16H78zM24 42v16',
 batterie:'M14 32h64v36H14zM78 42h10v16H78zM24 42v16M36 42v16',
 echecs:'M28 84h44M34 84l6-36h-8V34h8v8h6v-8h8v8h6v-8h8v14h-8l6 36M50 34V14M40 22h20',
 trophee:'M30 14h40v24a20 20 0 0 1-40 0zM30 22H14q0 22 18 24M70 22h16q0 22-18 24M50 58v18M32 86h36l-6-10H38z',
 cercle:O(50,50,30)+O(50,14,6)+O(86,50,6)+O(50,86,6)+O(14,50,6),
 fenetre:'M18 14h64v60H18zM50 14v60M18 44h64M10 82h80',
 train:'M14 28h56q20 6 18 34H14zM24 38h14v12H24zM46 38h14v12H46zM70 38q10 2 12 12H70z'+O(30,72,7)+O(70,72,7)+'M8 82h84',
 montagne:'M6 82l30-54 18 30 10-16 30 40zM26 46l10 8 10-8M66 14a10 10 0 1 0 8 14 12 12 0 0 1-8-14z',
 dune:'M6 70q24-30 50-6t38-4M6 86q30-20 56-4t32-2'+O(72,28,10)+STAR(30,26,7)+STAR(46,44,4),
 masqueplongee:'M14 32h72v28q0 12-18 12-10 0-12-10h-12q-2 10-12 10-18 0-18-12zM86 44q10-2 6-30',
 globe:O(50,50,38)+'M12 50h76M50 12c-22 20-22 56 0 76 22-20 22-56 0-76M20 28h60M20 72h60',
 the:'M14 30h30l-4 54H18zM56 30h30l-4 54H60zM16 50h26M58 50h26M30 20c-5-6 5-8 0-14M70 20c-5-6 5-8 0-14',
 appareil:'M10 32h22l8-12h20l8 12h22v52H10z'+O(50,58,18)+O(50,58,8)+O(78,42,3),
 vague:'M6 62q14-34 36-30 18 6 10 20-8 8-16 0 4 22 30 14t28-4M6 82q11-10 22 0t22 0 22 0 22 0',
 aurore:'M14 60q10-50 22-10t22-20 28 8M20 74q10-30 20-8t22-16 24 6M6 88h88M22 88l8-10 8 10M62 88l10-14 10 14',
 sentier:'M38 90q40-18 8-34t12-32M62 90q40-24 6-40t0-26'+O(58,12,7),
 patte:P(50,54,30),
 pousses:'M10 80h80M26 80V54M26 66q-16 0-16-16 16 0 16 16M26 58q0-16 16-16 0 16-16 16M68 80V44M68 58q-18 0-18-18 18 0 18 18M68 50q0-18 18-18 0 18-18 18',
 ruche:'M30 26q20-22 40 0l10 18q10 22-2 42H22q-12-20-2-42zM22 42h56M16 58h68M18 72h64'+O(50,78,7),
 arbres:'M28 82V68M28 12L10 40h10L8 68h40L36 40h10zM72 88V74M72 26L56 52h8L52 74h40L80 52h8z',
 croixpatte:P(36,58,22)+'M68 14h12v12h12v12H80v12H68V38H56V26h12z',
 licorne:'M30 88V62L14 56l24-28 6-18 6 16q34 8 32 40v22M48 24L68 6 56 30'+O(36,40,2),
 panier:'M14 46h72l-10 40H24zM28 46q2-32 22-32t22 32M38 56v20M50 56v20M62 56v20',
 eclair:'M56 8L24 54h20L38 92l38-52H54z',
 laisse:'M18 16q-10 14 2 20t14-8-4-16zM30 34q10 30 36 30t18 18M76 74l16 6-8 14-14-8z',
 nid:'M14 60q36 34 72 0M10 58q40 20 80-2M18 72q32 18 64 0M36 44c-8 0-8 16 0 16s8-16 0-16zM56 38c-9 0-9 18 0 18s9-18 0-18z',
 lac:'M28 44l22-18 22 18M34 40v18h32V40M8 66h84M16 76h68M30 86h40M50 66v6',
 boucliercoeur:'M50 10l34 12v26c0 22-14 34-34 42-20-8-34-20-34-42V22z'+HEART(50,46,14),
 bouclierpatte:'M50 10l34 12v26c0 22-14 34-34 42-20-8-34-20-34-42V22z'+P(50,46,17),
 rouleau:'M18 14h56v22H18zM74 24h12v24H50v12M44 60h12v28H44z',
 terrasse:O(70,28,13)+'M8 58h84M16 58v28M36 58v28M56 58v28M76 58v28M8 72h84M22 58V34M10 34q12-16 24 0z',
 piscine:'M8 58q10-9 21 0t21 0 21 0 21 0M8 74q10-9 21 0t21 0 21 0 21 0M30 58V22q0-12 12-10M62 58V22q0-12 12-10M30 34h32M30 46h32',
 cuisine:'M10 54h80v32H10zM50 54v32M24 10v18M76 10v18M14 40l10-12 10 12zM66 40l10-12 10 12zM24 66h12M64 66h12',
 montre:O(50,50,24)+'M50 36v14l10 8M36 30l4-22h20l4 22M36 70l4 22h20l4-22',
 cadre:'M12 16h76v68H12zM22 26h56v48H22zM26 68l18-26 12 16 8-8 12 18'+O(66,38,5),
 spa:'M50 72c-16-8-20-30 0-50 20 20 16 42 0 50zM50 72c-8-18-28-22-38-18 4 16 20 26 38 18zM50 72c8-18 28-22 38-18-4 16-20 26-38 18zM14 86h72',
 chaine:HOUSE+'M24 62q8-12 16 0t-16 0M40 62q8-12 16 0t-16 0M56 62q8-12 16 0t-16 0',
 hautparleur:'M10 38h18l24-22v68L28 62H10zM64 34q14 16 0 32M76 24q24 26 0 52',
 villa:'M8 86h84M14 86V46h34V22h38v64M22 56h16v14H22zM58 32h18v14H58zM58 58h18v28H58zM14 46l-6-6h46',
 lampe:'M32 14h36l12 32H20zM50 46v36M30 86h40M40 46v12',
 ticket:'M10 28h80v14a8 8 0 0 0 0 16v14H10V58a8 8 0 0 0 0-16zM34 28v44'+STAR(62,50,11),
 parapluie:'M10 48a40 34 0 0 1 80 0q-10-10-20 0-10-10-20 0-10-10-20 0-10-10-20 0M50 46v34q0 10-12 8M50 8v6',
 masques:'M10 18h38v26q0 26-19 30Q10 70 10 44zM20 34h6M34 34h6M20 52q9 10 18 0M52 36h38v26q0 26-19 30-19-4-19-30M62 52h6M76 52h6M62 74q9-10 18 0',
 tourbillon:'M50 50q10 0 8 10-4 12-18 8-16-8-10-26 10-22 34-16 28 12 18 42-14 32-48 24Q8 82 10 46',
 roue:O(50,50,38)+O(50,50,8)+'M50 12v30M50 58v30M12 50h30M58 50h30M23 23l21 21M56 56l21 21M77 23L56 44M44 56L23 77',
 bulles:'M14 16h46v30H38L24 58V46H14zM52 56h34v24H74l-4 10-6-10H52zM24 30h2M36 30h2M48 30h2',
 coffret:'M14 46h72v38H14zM14 46q0-30 36-30t36 30M44 46h12v14H44zM22 32l-6-14M78 32l6-14M50 10V4',
 double:'M14 24l32 26-32 26M50 24l32 26-32 26',
 main:'M28 56V26a6 6 0 0 1 12 0v20V16a6 6 0 0 1 12 0v30V20a6 6 0 0 1 12 0v30-20a6 6 0 0 1 12 0v36q-4 24-26 24-18 0-30-22l-8-14q6-8 16 2z',
 etoile:STAR(50,52,40),
 dossard:'M22 22h56v62H22zM22 22l10-12M78 22L68 10M40 44l8-6v30M54 40h14L58 68'+O(30,30,2)+O(70,30,2),
 sifflet:O(36,60,24)+O(36,60,7)+'M36 36h50v18H58M66 36V24',
 assiette:O(50,50,28)+O(50,50,17)+'M10 14v26q6 8 12 0V14M16 14v72M88 14q-12 12-8 36h8v36',
 genou:'M38 8v34l14 16-8 34M62 8v30l12 22-8 32'+O(56,54,14)+'M50 48l12 12M62 48L50 60',
 podium:'M8 88V60h28v28M36 88V40h28v48M64 88V68h28v20M4 88h92'+STAR(50,22,13),
 ballon:O(50,50,38)+'M50 32l17 13-6 20H39l-6-20zM50 32V12M67 45l19-6M61 65l12 17M39 65L27 82M33 45l-19-6',
 lotus:'M50 76c-14-10-16-36 0-56 16 20 14 46 0 56zM50 76Q24 78 18 40q26 2 32 36zM50 76q26 2 32-36-26 2-32 36zM50 76Q22 92 6 66q28-10 44 10zM50 76q28 16 44-10-28-10-44 10z',
 chrono:O(50,56,32)+'M50 56L66 42M42 10h16M50 10v14M76 26l8-8',
 micro:'M38 14a12 12 0 0 1 24 0v30a12 12 0 0 1-24 0zM26 42q0 30 24 30t24-30M50 72v16M32 88h36',
 play:'M12 22h76v56H12zM40 36l24 14-24 14z',
 galerie:'M8 24h24v32H8zM38 16h24v44H38zM68 28h24v26H68zM10 84h80M20 56v10M50 60v10M80 54v10',
 coeurs:HEART(34,46,18)+HEART(68,32,13)+HEART(66,70,10),
 flash:STAR(50,40,30)+'M22 88l10-18M50 90V76M78 88L68 70',
 duo:MAN(30,34,22)+MAN(70,34,22)+'M44 16l16-6v18'+O(40,18,4)+O(56,30,4),
 studio:'M10 70h80M18 70v18M82 70v18M26 70V48h20v22M60 70V30M60 30l20-14 6 12-18 8z'+O(36,32,8),
 page:'M24 10h40l14 14v66H24zM64 10v14h14M36 74l30-30 8 8-30 30H36z',
 affiche:'M22 8h56v84H22z'+STAR(50,36,16)+'M34 62h32M40 74h20',
 regard:'M6 50q20-28 44 0-24 28-44 0zM50 50q24-28 44 0-20 28-44 0z'+O(28,50,8)+O(72,50,8),
 cafelit:'M10 46h80M10 30v54M90 46v38M10 70h80M58 24h20v12a10 10 0 0 1-20 0zM78 28c8 0 8 10 0 10'+Q(20,34,22,12),
 telephone:'M28 8h44v84H28zM28 20h44M28 76h44'+HEART(50,46,12),
 cadeau:'M14 40h72v16H14zM20 56v32h60V56M50 40v48M50 40q-30 0-24-18 10-12 24 18M50 40q30 0 24-18-10-12-24 18',
 bain:'M8 52h84v8q0 22-22 22H30Q8 82 8 60zM22 82l-4 10M78 82l4 10M20 52V20q0-12 14-8'+O(46,40,8)+O(62,34,10)+O(76,44,7),
 flamme:'M50 8c28 30 30 46 22 66-10 24-36 22-44 0-8-20 2-32 10-40 0 14 6 18 10 18-6-14-4-28 2-44z',
 vinyle:O(50,50,40)+O(50,50,26)+O(50,50,12)+O(50,50,2),
 cabane:'M10 88L50 12l40 76zM50 12v24M36 88q0-34 14-34t14 34',
 doudou:O(30,24,11)+O(70,24,11)+O(50,42,24)+O(50,74,18)+O(42,38,2)+O(58,38,2)+'M45 50h10',
 dessin:'M16 12h68v76H16z'+O(34,32,9)+'M28 72V58l16-14 16 14v14zM68 72V52M60 58q8-18 16 0'+O(50,10,4),
 tente:'M8 82l42-58 42 58zM34 82l16-34 16 34'+STAR(78,20,8)+STAR(20,28,5),
 enfantchien:MAN(30,28,24)+'M60 56l-8-8v18M60 56h20l8-8v18l-4 4v18M62 66v22M62 70h22',
 petitvelo:O(28,68,15)+O(72,68,15)+'M28 68l18-24h22l4 24M46 44l8 24H28M42 34h10M68 44V26h10'
};
// Nom d’icône du document → pictogramme.
const ICON={'diplôme':'diplome','pont':'pont','chapeau universitaire':'chapeau','médaille académique':'medaille','livre relié':'relie','palette':'palette','outils':'outils','bulles de dialogue':'dialogue','marteau':'marteau','croix douce':'croix','tableau':'tableau','code':'code','toque':'toque','plan':'plan','balance':'balance','fusée discrète':'fusee','ligne de départ':'depart','pinceau':'pinceau','enveloppe':'enveloppe','calendrier':'calendrier','étoile':'etoile','escalier':'escalier','ordinateur portable':'ordinateur','coffre':'coffre','clé ancienne':'cleancienne','étiquette':'etiquette','tasses':'tasses','gare':'gare','cercle d’amis':'cercleamis','badge':'badge','chaussures':'chaussures','anneaux':'anneaux','signature':'signature','arche':'arche','bougies':'bougies','berceau':'berceau','deux berceaux':'jumeaux','mains':'mains','petits pas':'pas','diplôme enfant':'cartable','chien':'chien','chat':'chat','oiseau':'oiseau','poisson':'poisson','cheval':'cheval','clé':'cle','fenêtres':'fenetres','maison jardin':'maisonjardin','chaumière moderne':'chaumiere','verrière':'verriere','valise':'valise','avion':'avion','route':'route','île':'ile','vélo':'velo','voiture':'voiture','piano':'piano','livres':'livres','plante':'plante','table':'table','mains serrées':'poignee','gâteau':'gateau','miroir':'miroir','clé à molette':'molette','lune':'lune','enveloppe rouge douce':'enveloppe','horloge':'horloge','nuage':'nuage','pansement':'pansement','main tendue':'maintendue','aube':'aube','étoile filante':'filante','arc-en-ciel':'arc','bouclier':'bouclier','flèches':'fleches','porte':'porte','boussole':'boussole','chemins':'chemins','anneau posé':'anneaupose','hamac':'hamac','fauteuil':'fauteuil','arbre généalogique':'arbre','guirlande':'guirlande','porte fleurie':'portefleurie','étoile protectrice':'protege','plat familial':'plat','album':'album','tables de rue':'ruetables','chaussons':'chaussons','sac à dos':'sac','maison arbre':'arbre','graphique':'graphique','poignée de main':'poignee','silhouettes':'silhouettes','bureau':'bureau','sceau':'sceau','ampoule':'ampoule','batterie vide':'batterievide','échecs':'echecs','trophée':'trophee','cercle':'cercle','fenêtre':'fenetre','train':'train','montagne':'montagne','dune':'dune','masque':'masqueplongee','globe':'globe','thé':'the','appareil photo':'appareil','vague':'vague','valise vide':'valisevide','aurore':'aurore','sentier':'sentier','patte':'patte','pousses':'pousses','ruche':'ruche','arbres':'arbres','croix patte':'croixpatte','licorne sobre':'licorne','légumes':'panier','éclair':'eclair','laisse':'laisse','nid':'nid','lac':'lac','bouclier patte':'bouclierpatte','rouleau':'rouleau','terrasse':'terrasse','piscine':'piscine','cuisine':'cuisine','voiture ancienne':'ancienne','montre':'montre','cadre':'cadre','spa':'spa','chaîne dorée':'chaine','haut-parleur':'hautparleur','villa':'villa','lampe':'lampe','ticket':'ticket','parapluie':'parapluie','masques':'masques','tourbillon':'tourbillon','roue':'roue','ampoule éteinte':'eteinte','bulles':'bulles','coffret':'coffret','double flèche':'double','main':'main','dossard':'dossard','médaille':'medaille','sifflet':'sifflet','assiette':'assiette','genou':'genou','podium':'podium','ballon':'ballon','lotus':'lotus','chronomètre':'chrono','batterie':'batterie','bouclier cœur':'boucliercoeur','micro':'micro','livre':'livre','play':'play','galerie':'galerie','cœurs':'coeurs','flash':'flash','trophée étoile':'podium','duo':'duo','studio':'studio','page blanche':'page','affiche':'affiche','regard':'regard','clé hôtel':'cleancienne','vinyle':'vinyle','téléphone':'telephone','cadeau':'cadeau','bain':'bain','flamme douce':'flamme','café lit':'cafelit','cabane':'cabane','livre enfant':'livre','petit vélo':'petitvelo','peluche':'doudou','dessin':'dessin','panier':'panier','enfant chien':'enfantchien','cartable':'cartable','tente':'tente','cœur':'coeurs'};

const I='#14102b';
// Catégorie : [nom, fond de la carte, couleur du texte et du pictogramme].
const CATS={etudes:['Études','#6fd0ff',I],metier:['Métier','#a78bfa',I],revenu:['Revenu','#3be8b0',I],rencontre:['Rencontre','#ff9f5a',I],union:['Union','#ff5d73',I],enfant:['Enfant','#ffc93c',I],animal:['Animal','#c6f25c',I],maison:['Maison','#ff9f5a',I],voyage:['Voyage','#6fd0ff',I],achat:['Achat','#e7e3ff',I],moment:['Moment','#ff8fc7',I],malus:['Coup dur','#2b2350','#ff5d73'],speciale:['Spéciale','#ffc93c',I],transition:['Transition','#3be8b0',I],famille:['Famille','#ff8fc7',I],business:['Business','#a78bfa',I],aventure:['Aventure','#ff9f5a',I],nature:['Nature','#c6f25c',I],luxe:['Luxe','#ffc93c',I],chaos:['Chance','#ff5d73',I],sport:['Sport','#3be8b0',I],creatif:['Création','#d58bff',I],adulte:['Adulte','#ff5d73',I],doux:['Douceur','#ffc6d9',I]};
const EXT_NAMES={base:'Base',famille:'Famille élargie',business:'Carrière & Business',aventure:'Voyage & Aventure',nature:'Animaux & Nature',luxe:'Maison & Luxe',chaos:'Chance & Chaos',sport:'Sport & Santé',creatif:'Créatif & Célébrité',adulte:'Adulte 18+',douce:'Enfants & Douceur'};

const hash=s=>[...s].reduce((h,c)=>(h*31+c.charCodeAt(0))>>>0,7);
const stroke=(d,c,w,extra)=>'<path d="'+d+'" fill="none" stroke="'+c+'" stroke-width="'+w+'" stroke-linecap="round" stroke-linejoin="round" '+(extra||'')+'/>';
function glyph(name,color,width){return '<svg viewBox="0 0 100 100">'+stroke(G[name]||G.etoile,color,width||4.5)+'</svg>';}
/** Une grande forme propre à chaque carte, derrière le pictogramme. */
function cardArt(c){
 const art=ART[c.id]||['étoile',c.type],cat=CATS[art[1]]||CATS.moment,h=hash(c.id),x=40+h%120,y=66+(h>>>8)%18;
 const shapes=['<circle cx="'+x+'" cy="'+y+'" r="62"/>','<rect x="'+(x-46)+'" y="'+(y-46)+'" width="92" height="92" rx="26" transform="rotate('+(h%45)+' '+x+' '+y+')"/>','<path d="M'+x+' '+(y-62)+'l68 116h-136z"/>'];
 return '<svg viewBox="0 0 200 150" class="vc-svg"><rect width="200" height="150" fill="'+cat[1]+'"/><g fill="#fff" opacity="'+(art[1]==='malus'?.08:.38)+'">'+shapes[h%3]+'</g>'
  +'<g transform="translate(46 18) scale(1.08)">'+stroke(G[ICON[art[0]]]||G.etoile,cat[2],6.5)+'</g></svg>';
}
const signed=n=>(n>0?'+':'')+n;
/** La carte complète, identique sur la TV et le téléphone. */
function cardFace(c){
 const art=ART[c.id]||['étoile',c.type],cat=CATS[art[1]]||CATS.moment;
 return '<div class="vc" style="--bg:'+cat[1]+';--ink:'+(art[1]==='malus'?'#fff':I)+'">'+cardArt(c)+'<div class="vc-smiles">'+signed(c.smiles)+'</div>'
  +'<div class="vc-body"><div class="vc-name">'+c.title+'</div><div class="vc-cat">'+cat[0]+'</div>'
  +'<p class="vc-text">'+c.text+'</p><p class="vc-eff">'+c.effect+'</p></div></div>';
}
const AVATARS=['chat','etoile','montagne','lotus','lune','vague'];
const COLORS=['#ff5d73','#3be8b0','#ffc93c','#a78bfa','#6fd0ff','#ff9f5a'];
const avatar=p=>'<span class="av" style="background:'+COLORS[p.color%6]+'">'+glyph(AVATARS[p.avatar%6],I,8)+'</span>';

// ---- Sons : synthétisés, courts, jamais agressifs ----
let audio,master,volume=1;
try{const v=parseFloat(localStorage.getItem('ves-vol'));if(!isNaN(v))volume=v;}catch(e){}
function setVolume(v){volume=v;try{localStorage.setItem('ves-vol',v);}catch(e){}if(master)master.gain.value=v;}
function unlockSound(){try{if(!audio){audio=new (window.AudioContext||window.webkitAudioContext)();master=audio.createGain();master.gain.value=volume;master.connect(audio.destination);}if(audio.state==='suspended')audio.resume();}catch(e){}}
function tone(freq,at,len,type,end,level){const t=audio.currentTime+at,o=audio.createOscillator(),g=audio.createGain();
 o.type=type||'sine';o.frequency.setValueAtTime(freq,t);if(end)o.frequency.exponentialRampToValueAtTime(end,t+len);
 g.gain.setValueAtTime(.0001,t);g.gain.exponentialRampToValueAtTime(level||.22,t+.02);g.gain.exponentialRampToValueAtTime(.0001,t+len);
 o.connect(g);g.connect(master);o.start(t);o.stop(t+len+.02);}
function noise(at,len,freq,level){const n=Math.floor(audio.sampleRate*len),b=audio.createBuffer(1,n,audio.sampleRate),d=b.getChannelData(0);
 for(let i=0;i<n;i++)d[i]=(Math.random()*2-1)*Math.sin(Math.PI*i/n);
 const s=audio.createBufferSource(),f=audio.createBiquadFilter(),g=audio.createGain();s.buffer=b;f.type='bandpass';f.frequency.value=freq;g.gain.value=level||.18;
 s.connect(f);f.connect(g);g.connect(master);s.start(audio.currentTime+at);}
const seq=(notes,gap,len,type,level)=>notes.forEach((f,i)=>tone(f,i*gap,len,type,0,level));
const SOUNDS={
 join:()=>seq([523,784],.1,.25),draw:()=>noise(0,.18,2400),discard:()=>noise(0,.25,700),
 turn:()=>seq([659,988],.14,.35,'sine'),right:()=>seq([660,880],.12,.3),wrong:()=>tone(196,0,.35,'triangle',130),
 win:()=>{seq([523,659,784,1047],.16,.5,'triangle');seq([262,330],.32,.9,'sine');noise(.6,.9,3000,.08);},
 shield:()=>{tone(880,0,.12,'triangle');tone(1318,.09,.5);},
 malus:()=>{tone(165,0,.3,'triangle',82);noise(0,.2,300,.3);},
 grand:()=>{seq([392,494,587,784],.11,.9,'triangle',.14);seq([1568,2093],.45,.7,'sine',.07);},
 etudes:()=>{noise(0,.2,2600);tone(1047,.12,.4);},metier:()=>seq([392,523],.09,.22,'triangle'),
 revenu:()=>seq([1568,2093,1760],.07,.18,'triangle',.12),rencontre:()=>seq([440,554,659],.12,.55,'sine'),
 union:()=>{seq([330,415,494],.02,1.2,'triangle',.09);seq([1319,1661],.35,.6);},
 enfant:()=>seq([1047,1319,1568,1319],.13,.3,'sine',.14),animal:()=>seq([587,880,784],.08,.16,'triangle'),
 maison:()=>{noise(0,.08,4000);seq([262,330,392],.09,.8,'triangle',.12);},
 voyage:()=>{noise(0,.6,900,.14);tone(1175,.3,.6);},achat:()=>{noise(0,.05,5000,.3);tone(740,.06,.2,'triangle');},
 moment:()=>{noise(0,.45,500,.12);seq([349,440],.15,.5);},speciale:()=>seq([523,659,784,1047,1319],.07,.3,'sine',.14),
 transition:()=>{noise(0,.4,800);tone(698,.28,.5);},
 famille:()=>seq([392,494,587],.14,.45,'sine'),business:()=>{noise(0,.04,4500,.3);seq([440,660],.1,.4,'triangle');},
 aventure:()=>{noise(0,.5,700);tone(110,.1,.12,'sine',80,.3);tone(110,.3,.12,'sine',80,.3);},
 nature:()=>{tone(2400,0,.1,'sine',3200,.09);tone(2800,.16,.12,'sine',2100,.09);},luxe:()=>tone(131,0,1.1,'triangle'),
 chaos:()=>{tone(300,0,.35,'triangle',1200);tone(1200,.3,.2,'sine',600);},
 sport:()=>{noise(0,.15,1200);noise(.22,.06,2500,.45);noise(.32,.06,2500,.45);},
 creatif:()=>{for(let i=0;i<9;i++)noise(i*.06+Math.random()*.03,.05,2000,.2);},
 adulte:()=>seq([233,294,349,440],.16,.6,'sine',.12),doux:()=>seq([784,659,523,659],.2,.45,'sine',.12)
};
function sfx(name){unlockSound();if(!audio||!volume)return;(SOUNDS[name]||SOUNDS.moment)();}
const soundOf=c=>SOUNDS[(ART[c.id]||[0,c.type])[1]]?(ART[c.id]||[0,c.type])[1]:'moment';
document.addEventListener('pointerdown',unlockSound);document.addEventListener('keydown',unlockSound);
