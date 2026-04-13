// ===== API CONFIGURATION =====
const API_BASE = 'http://localhost:8080/api';

// ===== GENERIC FETCH HELPER =====
async function api(path, method = 'GET', body = null) {
  const opts = {
    method,
    headers: { 'Content-Type': 'application/json' }
  };
  if (body) opts.body = JSON.stringify(body);
  const res = await fetch(API_BASE + path, opts);
  if (!res.ok) {
    const err = await res.json().catch(() => ({ message: 'Unknown error' }));
    throw new Error(err.message || `HTTP ${res.status}`);
  }
  if (res.status === 204) return null;
  return res.json();
}

// ===== PLAYERS API =====
const Players = {
  getAll:      ()        => api('/players'),
  getById:     (id)      => api(`/players/${id}`),
  getAvailable:()        => api('/players?status=AVAILABLE'),
  getByRole:   (role)    => api(`/players?role=${role}`),
  create:      (data)    => api('/players', 'POST', data),
  update:      (id,data) => api(`/players/${id}`, 'PUT', data),
  delete:      (id)      => api(`/players/${id}`, 'DELETE'),
};

// ===== TEAMS API =====
const Teams = {
  getAll:  ()        => api('/teams'),
  getById: (id)      => api(`/teams/${id}`),
  create:  (data)    => api('/teams', 'POST', data),
  update:  (id,data) => api(`/teams/${id}`, 'PUT', data),
  delete:  (id)      => api(`/teams/${id}`, 'DELETE'),
};

// ===== AUCTION API =====
const Auction = {
  placeBid:     (data)  => api('/auction/bid', 'POST', data),
  getSquad:     (teamId)=> api(`/auction/squad/${teamId}`),
  topBatsmen:   (n=5)   => api(`/auction/analytics/top-batsmen?limit=${n}`),
  topBowlers:   (n=5)   => api(`/auction/analytics/top-bowlers?limit=${n}`),
  teamAnalytics:()      => api('/auction/analytics/teams'),
};

// ===== UI HELPERS =====
function roleBadge(role) {
  const map = {
    BATSMAN:        ['batsman',    'Batsman'],
    BOWLER:         ['bowler',     'Bowler'],
    ALL_ROUNDER:    ['allrounder', 'All-Rounder'],
    WICKET_KEEPER:  ['keeper',     'Keeper'],
  };
  const [cls, label] = map[role] || ['batsman', role];
  return `<span class="badge badge-${cls}">${label}</span>`;
}

function statusBadge(status) {
  return status === 'AVAILABLE'
    ? `<span class="badge badge-available">Available</span>`
    : `<span class="badge badge-sold">Sold</span>`;
}

function showAlert(el, message, type = 'success') {
  el.className = `alert alert-${type}`;
  el.textContent = message;
  el.style.display = 'block';
  setTimeout(() => el.style.display = 'none', 4000);
}

function showLoading(show) {
  const el = document.getElementById('loading');
  if (el) el.classList.toggle('visible', show);
}

function setActive(page) {
  document.querySelectorAll('.nav-links a').forEach(a => {
    a.classList.toggle('active', a.dataset.page === page);
  });
}

function formatCr(val) {
  return `₹${Number(val).toFixed(1)} Cr`;
}
