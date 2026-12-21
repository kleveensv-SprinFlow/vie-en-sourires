// Remplace le client Socket.IO dans l'app TV : même API (io, emit, on) sur WebSocket natif.
function io() {
  const handlers = {}, pending = {}, queue = [];
  let ws, nextId = 1, tvCode = null;
  const tokens = () => JSON.parse(localStorage.getItem('ves-tokens') || '{}');

  function send(event, data, ack) {
    const msg = { e: event, d: data };
    if (ack) { msg.id = nextId++; pending[msg.id] = { event, data, ack }; }
    const text = JSON.stringify(msg);
    if (ws.readyState === 1) ws.send(text); else queue.push(text);
  }
  function emit(event, data, ack) {
    data = data || {};
    if (event === 'player:rejoin') data = { ...data, token: tokens()[data.playerId] };
    send(event, data, ack);
  }
  function connect(again) {
    ws = new WebSocket('ws://' + location.host + '/ws');
    ws.onopen = () => {
      if (again) { // reprise après coupure : on retrouve sa place
        const session = JSON.parse(localStorage.getItem('ves-session') || 'null');
        if (tvCode) send('tv:join', { code: tvCode });
        else if (session && location.pathname === '/play') emit('player:rejoin', session, () => {});
      }
      while (queue.length) ws.send(queue.shift());
    };
    ws.onmessage = ({ data }) => {
      const msg = JSON.parse(data);
      if (msg.e) { if (handlers[msg.e]) handlers[msg.e](msg.d); return; }
      const p = pending[msg.a];
      if (!p) return;
      delete pending[msg.a];
      if (p.event === 'tv:create' && msg.d.code) tvCode = msg.d.code;
      if (msg.d.token) localStorage.setItem('ves-tokens', JSON.stringify({ ...tokens(), [msg.d.playerId]: msg.d.token }));
      p.ack(msg.d);
    };
    ws.onclose = () => setTimeout(() => connect(true), 1000);
  }
  connect(false);
  setInterval(() => { if (ws.readyState === 1) ws.send('{"e":"ping"}'); }, 4000);
  return { emit, on: (event, fn) => { handlers[event] = fn; } };
}
