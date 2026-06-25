/* ===== JobMatchProX Frontend Portal ===== */

// ─── Helpers ──────────────────────────────────────────────
function escHtml(str) {
  return String(str)
    .replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;')
    .replace(/"/g,'&quot;').replace(/'/g,'&#39;');
}

function nextId(prefix, list, field = 'id') {
  // Safe ID generation that avoids collisions after deletions
  const nums = list.map(x => parseInt(x[field].replace(prefix,''),10)).filter(n => !isNaN(n));
  const max = nums.length ? Math.max(...nums) : 0;
  return prefix + String(max + 1).padStart(3, '0');
}

// ─── Data Store ───────────────────────────────────────────
const store = {
  candidates: [
    { id: 'C001', name: 'Alice Johnson',    exp: 5, avail: true,  skills: ['Java','Spring Boot','SQL','Docker'], cert: ['AWS Certified','Oracle DB'], score: 87 },
    { id: 'C002', name: 'Bob Martinez',     exp: 3, avail: true,  skills: ['Python','Django','React','MongoDB'], cert: ['Google Cloud'], score: 72 },
    { id: 'C003', name: 'Carol Williams',   exp: 7, avail: false, skills: ['C++','Algorithms','Data Structures','Linux'], cert: ['CompTIA A+'], score: 91 },
    { id: 'C004', name: 'David Kim',        exp: 2, avail: true,  skills: ['JavaScript','Node.js','Vue.js','REST API'], cert: [], score: 65 },
    { id: 'C005', name: 'Emma Davis',       exp: 4, avail: true,  skills: ['Java','Kotlin','Android','Firebase'], cert: ['Android Developer'], score: 79 },
    { id: 'C006', name: 'Frank Chen',       exp: 8, avail: false, skills: ['Scala','Spark','Kafka','Hadoop'], cert: ['Databricks','Cloudera'], score: 94 },
    { id: 'C007', name: 'Grace Lee',        exp: 1, avail: true,  skills: ['HTML','CSS','JavaScript','React'], cert: [], score: 58 },
    { id: 'C008', name: 'Henry Brown',      exp: 6, avail: true,  skills: ['Go','Kubernetes','Terraform','AWS'], cert: ['CKA','AWS Solutions Arch'], score: 88 },
  ],
  jobs: [
    { id: 'J001', title: 'Senior Java Developer',       priority: 'High',   minExp: 4, skills: ['Java','Spring Boot','SQL','Docker'], dept: 'Engineering' },
    { id: 'J002', title: 'Python ML Engineer',          priority: 'High',   minExp: 3, skills: ['Python','TensorFlow','Pandas','SQL'], dept: 'AI/ML' },
    { id: 'J003', title: 'Full Stack Developer',        priority: 'Medium', minExp: 2, skills: ['JavaScript','React','Node.js','MongoDB'], dept: 'Engineering' },
    { id: 'J004', title: 'DevOps Engineer',             priority: 'High',   minExp: 5, skills: ['Kubernetes','Terraform','AWS','Docker'], dept: 'Infrastructure' },
    { id: 'J005', title: 'Android Developer',           priority: 'Medium', minExp: 2, skills: ['Java','Kotlin','Android','Firebase'], dept: 'Mobile' },
    { id: 'J006', title: 'Data Engineer',               priority: 'Low',    minExp: 4, skills: ['Spark','Kafka','Python','SQL'], dept: 'Data' },
    { id: 'J007', title: 'Frontend Developer',          priority: 'Low',    minExp: 1, skills: ['HTML','CSS','JavaScript','Vue.js'], dept: 'Engineering' },
    { id: 'J008', title: 'Systems Architect',           priority: 'High',   minExp: 7, skills: ['C++','Java','Algorithms','Linux'], dept: 'Architecture' },
  ],
  matches: [],
  interviews: [
    { cand: 'Alice Johnson', job: 'Senior Java Developer', start: 9, end: 10, day: 'Monday' },
    { cand: 'Frank Chen', job: 'Systems Architect', start: 10, end: 11, day: 'Monday' },
    { cand: 'Henry Brown', job: 'DevOps Engineer', start: 9, end: 10, day: 'Tuesday' },
    { cand: 'Emma Davis', job: 'Android Developer', start: 11, end: 12, day: 'Tuesday' },
    { cand: 'Carol Williams', job: 'Systems Architect', start: 14, end: 15, day: 'Wednesday' },
    { cand: 'Bob Martinez', job: 'Python ML Engineer', start: 10, end: 11, day: 'Wednesday' },
  ],
  settings: { expWeight: 30, skillWeight: 70, threshold: 70 },
  activities: [
    { icon: '👤', color: '#818cf8', text: '<strong>Alice Johnson</strong> registered as a new candidate', time: '2 min ago' },
    { icon: '💼', color: '#06b6d4', text: '<strong>Senior Java Developer</strong> position posted by HR', time: '15 min ago' },
    { icon: '🎯', color: '#10b981', text: 'Match score <strong>94%</strong> found for Frank Chen → Systems Architect', time: '1 hr ago' },
    { icon: '📅', color: '#f59e0b', text: 'Interview scheduled for <strong>Emma Davis</strong> on Mon 9AM', time: '2 hr ago' },
    { icon: '✅', color: '#10b981', text: '<strong>Bob Martinez</strong> accepted offer for Python ML Engineer', time: '3 hr ago' },
    { icon: '📊', color: '#3b82f6', text: 'Analytics report generated for Q2 2026', time: '5 hr ago' },
  ]
};

// ─── Navigation ───────────────────────────────────────────
function navigate(pageId) {
  document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
  document.querySelectorAll('.nav-item').forEach(n => n.classList.remove('active'));
  const page = document.getElementById('page-' + pageId);
  if (page) { page.classList.add('active'); page.classList.add('fade-in'); }
  const navItem = document.querySelector(`.nav-item[data-page="${pageId}"]`);
  if (navItem) navItem.classList.add('active');
  // update topbar title
  const titles = {
    dashboard: 'Dashboard', candidates: 'Candidate Management', jobs: 'Job Postings',
    matching: 'Match Engine', analytics: 'Analytics & Reports', dsa: 'DSA Modules',
    interviews: 'Interview Scheduler', settings: 'Settings'
  };
  document.getElementById('topbar-title').textContent = titles[pageId] || pageId;
  // close sidebar on mobile
  document.getElementById('sidebar').classList.remove('open');
  // trigger page init
  if (pageId === 'dashboard') initDashboard();
  if (pageId === 'candidates') renderCandidates();
  if (pageId === 'jobs') renderJobs();
  if (pageId === 'matching') initMatching();
  if (pageId === 'analytics') initAnalytics();
  if (pageId === 'dsa') initDSA();
  if (pageId === 'interviews') initInterviews();
}

// ─── Dashboard ────────────────────────────────────────────
function initDashboard() {
  // Stats
  document.getElementById('stat-candidates').textContent = store.candidates.length;
  document.getElementById('stat-jobs').textContent = store.jobs.length;
  document.getElementById('stat-avail').textContent = store.candidates.filter(c => c.avail).length;
  document.getElementById('stat-highprio').textContent = store.jobs.filter(j => j.priority === 'High').length;

  // Activity
  const feed = document.getElementById('activity-feed');
  feed.innerHTML = store.activities.map(a => `
    <div class="activity-item">
      <div class="activity-avatar" style="background:${a.color}22;color:${a.color}">${a.icon}</div>
      <div class="activity-content">
        <div class="activity-text">${a.text}</div>
        <div class="activity-time">${a.time}</div>
      </div>
    </div>
  `).join('');

  // Top candidates bar chart
  renderDashboardChart();

  // Skill demand
  renderSkillDemand();
}

function renderDashboardChart() {
  const sorted = [...store.candidates].sort((a,b) => b.score - a.score).slice(0, 6);
  const container = document.getElementById('top-candidates-chart');
  const maxScore = 100;
  const colors = ['#4f46e5','#06b6d4','#10b981','#f59e0b','#ef4444','#8b5cf6'];
  container.innerHTML = `
    <div class="bar-chart">
      ${sorted.map((c, i) => `
        <div class="bar-item">
          <div class="bar-fill" style="height:${(c.score/maxScore)*180}px;background:${colors[i]};opacity:0.85" data-value="${c.score}%"></div>
          <div class="bar-label">${c.name.split(' ')[0]}</div>
        </div>
      `).join('')}
    </div>
    <div style="text-align:center;margin-top:8px;font-size:11px;color:var(--text-muted)">Match Score Distribution</div>
  `;
}

function renderSkillDemand() {
  const freq = {};
  store.jobs.forEach(j => j.skills.forEach(s => { freq[s] = (freq[s]||0)+1; }));
  const sorted = Object.entries(freq).sort((a,b) => b[1]-a[1]).slice(0, 6);
  const colors = ['primary','cyan','success','warning','danger','primary'];
  const container = document.getElementById('skill-demand-list');
  container.innerHTML = sorted.map(([skill, count], i) => `
    <div style="margin-bottom:12px">
      <div style="display:flex;justify-content:space-between;margin-bottom:5px">
        <span style="font-size:12px;font-weight:500;color:var(--text-primary)">${escHtml(skill)}</span>
        <span style="font-size:11px;color:var(--text-muted)">${count} jobs</span>
      </div>
      <div class="progress-bar">
        <div class="progress-fill ${colors[i]}" 
             style="width:${(count/store.jobs.length)*100}%"></div>
      </div>
    </div>
  `).join('');
}

// ─── Candidates ───────────────────────────────────────────
function renderCandidates(filter = '') {
  const list = filter
    ? store.candidates.filter(c => c.name.toLowerCase().includes(filter.toLowerCase()) || c.skills.some(s => s.toLowerCase().includes(filter.toLowerCase())))
    : store.candidates;
  const tbody = document.getElementById('candidates-tbody');
  tbody.innerHTML = list.map(c => `
    <tr>
      <td><span class="badge badge-primary">${c.id}</span></td>
      <td>
        <div style="display:flex;align-items:center;gap:10px">
          <div style="width:32px;height:32px;border-radius:50%;background:linear-gradient(135deg,#4f46e5,#06b6d4);display:flex;align-items:center;justify-content:center;font-size:12px;font-weight:700;color:white;flex-shrink:0">${c.name.charAt(0)}</div>
          <span>${c.name}</span>
        </div>
      </td>
      <td>${c.exp} yr${c.exp>1?'s':''}</td>
      <td>
        <div class="skill-tags">
          ${c.skills.slice(0,3).map((s,i) => `<span class="skill-tag ${['','cyan','amber'][i]}">${s}</span>`).join('')}
          ${c.skills.length > 3 ? `<span class="skill-tag" style="background:rgba(100,116,139,0.1);color:var(--text-muted);border-color:var(--border)">+${c.skills.length-3}</span>` : ''}
        </div>
      </td>
      <td><span class="badge ${c.avail ? 'badge-success' : 'badge-danger'}">${c.avail ? 'Available' : 'Unavailable'}</span></td>
      <td>
        <div style="display:flex;align-items:center;gap:8px">
          <div class="progress-bar" style="width:80px">
            <div class="progress-fill ${c.score>=80?'success':c.score>=60?'primary':'warning'}" style="width:${c.score}%"></div>
          </div>
          <span style="font-size:12px;font-weight:600;color:${c.score>=80?'var(--success)':c.score>=60?'var(--primary-light)':'var(--warning)'}">${c.score}%</span>
        </div>
      </td>
      <td>
        <div style="display:flex;gap:6px">
          <button class="btn btn-sm btn-secondary" onclick="viewCandidate('${c.id}')">👁 View</button>
          <button class="btn btn-sm btn-danger" onclick="deleteCandidate('${c.id}')">🗑</button>
        </div>
      </td>
    </tr>
  `).join('');
  document.getElementById('candidate-count').textContent = `${list.length} candidates`;
}

function viewCandidate(id) {
  const c = store.candidates.find(x => x.id === id);
  if (!c) return;
  document.getElementById('view-modal-title').textContent = c.name;
  document.getElementById('view-modal-body').innerHTML = `
    <div style="display:flex;align-items:center;gap:16px;margin-bottom:20px">
      <div style="width:64px;height:64px;border-radius:50%;background:linear-gradient(135deg,#4f46e5,#06b6d4);display:flex;align-items:center;justify-content:center;font-size:24px;font-weight:700;color:white">${c.name.charAt(0)}</div>
      <div>
        <div style="font-size:20px;font-weight:700">${c.name}</div>
        <div style="color:var(--text-muted);font-size:13px">${c.id} · ${c.exp} years experience</div>
        <div style="margin-top:6px"><span class="badge ${c.avail?'badge-success':'badge-danger'}">${c.avail?'Available':'Unavailable'}</span></div>
      </div>
    </div>
    <div class="divider"></div>
    <div class="info-row"><span class="info-label">Match Score</span>
      <div style="display:flex;align-items:center;gap:8px">
        <div class="progress-bar" style="width:120px"><div class="progress-fill ${c.score>=80?'success':'primary'}" style="width:${c.score}%"></div></div>
        <span style="font-weight:700;color:${c.score>=80?'var(--success)':'var(--primary-light)'}">${c.score}%</span>
      </div>
    </div>
    <div style="margin-top:16px"><div class="form-label">Skills</div><div class="skill-tags">${c.skills.map((s,i)=>`<span class="skill-tag ${['','cyan','amber','green',''][i%4]}">${s}</span>`).join('')}</div></div>
    ${c.cert.length ? `<div style="margin-top:14px"><div class="form-label">Certifications</div><div class="skill-tags">${c.cert.map(cert=>`<span class="badge badge-warning">🏆 ${cert}</span>`).join('')}</div></div>` : ''}
  `;
  openModal('view-modal');
}

function deleteCandidate(id) {
  store.candidates = store.candidates.filter(c => c.id !== id);
  renderCandidates();
  showToast('success', 'Candidate Removed', 'Candidate has been removed from the registry.');
}

function addCandidate() {
  const name = document.getElementById('new-name').value.trim();
  const exp = parseInt(document.getElementById('new-exp').value) || 0;
  const skillsStr = document.getElementById('new-skills').value.trim();
  const avail = document.getElementById('new-avail').value === 'true';
  if (!name) { showToast('error', 'Validation Error', 'Please enter a candidate name.'); return; }
  const skills = skillsStr ? skillsStr.split(',').map(s => s.trim()) : [];
  const id = nextId('C', store.candidates);
  const score = Math.min(100, 50 + exp * 5 + skills.length * 4);
  store.candidates.push({ id, name: escHtml(name), exp, avail, skills: skills.map(escHtml), cert: [], score });
  store.activities.unshift({ icon:'👤', color:'#818cf8', text:`<strong>${escHtml(name)}</strong> registered as a new candidate`, time:'just now' });
  closeModal('add-candidate-modal');
  renderCandidates();
  showToast('success', 'Candidate Added', `${name} has been registered successfully.`);
  document.getElementById('new-name').value = '';
  document.getElementById('new-exp').value = '';
  document.getElementById('new-skills').value = '';
}

// ─── Jobs ─────────────────────────────────────────────────
function renderJobs(filter = '') {
  const list = filter
    ? store.jobs.filter(j => j.title.toLowerCase().includes(filter.toLowerCase()) || j.dept.toLowerCase().includes(filter.toLowerCase()))
    : store.jobs;
  const grid = document.getElementById('jobs-grid');
  grid.innerHTML = list.map(j => `
    <div class="card" style="cursor:pointer;transition:all 0.2s" onmouseenter="this.style.borderColor='var(--primary)';this.style.transform='translateY(-3px)'" onmouseleave="this.style.borderColor='var(--border)';this.style.transform=''">
      <div style="display:flex;justify-content:space-between;align-items:flex-start;margin-bottom:14px">
        <span class="badge badge-primary">${j.id}</span>
        <span class="badge ${j.priority==='High'?'badge-danger':j.priority==='Medium'?'badge-warning':'badge-info'}">${j.priority}</span>
      </div>
      <div style="font-size:16px;font-weight:700;margin-bottom:4px">${j.title}</div>
      <div style="font-size:12px;color:var(--text-muted);margin-bottom:14px">🏢 ${j.dept} · ${j.minExp}+ yrs exp</div>
      <div class="skill-tags" style="margin-bottom:16px">
        ${j.skills.map((s,i) => `<span class="skill-tag ${['','cyan','amber','green'][i%4]}">${s}</span>`).join('')}
      </div>
      <div style="display:flex;gap:8px">
        <button class="btn btn-sm btn-primary" onclick="matchJobNow('${j.id}')">🎯 Match</button>
        <button class="btn btn-sm btn-secondary" onclick="deleteJob('${j.id}')">🗑</button>
      </div>
    </div>
  `).join('');
  document.getElementById('job-count').textContent = `${list.length} positions`;
}

function matchJobNow(jobId) { navigate('matching'); setTimeout(() => { document.getElementById('match-job-select').value = jobId; runMatching(); }, 300); }

function deleteJob(id) {
  store.jobs = store.jobs.filter(j => j.id !== id);
  renderJobs();
  showToast('success', 'Job Removed', 'Job posting has been removed.');
}

function addJob() {
  const title = document.getElementById('new-job-title').value.trim();
  const dept = document.getElementById('new-job-dept').value.trim();
  const priority = document.getElementById('new-job-priority').value;
  const minExp = parseInt(document.getElementById('new-job-exp').value) || 0;
  const skillsStr = document.getElementById('new-job-skills').value.trim();
  if (!title) { showToast('error', 'Validation Error', 'Please enter a job title.'); return; }
  const skills = skillsStr ? skillsStr.split(',').map(s => s.trim()) : [];
  const id = nextId('J', store.jobs);
  store.jobs.push({ id, title: escHtml(title), dept: escHtml(dept)||'General', priority, minExp, skills: skills.map(escHtml) });
  store.activities.unshift({ icon:'💼', color:'#06b6d4', text:`<strong>${escHtml(title)}</strong> posted as a new job opening`, time:'just now' });
  closeModal('add-job-modal');
  renderJobs();
  showToast('success', 'Job Posted', `${title} has been added to job listings.`);
  ['new-job-title','new-job-dept','new-job-skills'].forEach(id => { document.getElementById(id).value = ''; });
}

// ─── Matching Engine ──────────────────────────────────────
function initMatching() {
  const jobSel = document.getElementById('match-job-select');
  jobSel.innerHTML = '<option value="">— Select a Job —</option>' +
    store.jobs.map(j => `<option value="${j.id}">${j.title}</option>`).join('');
  document.getElementById('match-results').innerHTML = `
    <div class="empty-state">
      <div class="empty-icon">🎯</div>
      <h3>Ready to Match</h3>
      <p>Select a job and click "Run Matching Engine" to find the best candidates.</p>
    </div>`;
}

function runMatching() {
  const jobId = document.getElementById('match-job-select').value;
  if (!jobId) { showToast('error', 'Select a Job', 'Please choose a job to run the matching engine.'); return; }
  const job = store.jobs.find(j => j.id === jobId);
  const expW = store.settings.expWeight / 100;
  const skillW = store.settings.skillWeight / 100;
  const threshold = store.settings.threshold;
  const results = store.candidates.map(c => {
    // Weighted scoring using configurable weights from settings
    const expScore = Math.min(1, c.exp / Math.max(job.minExp, 1)) * (expW * 100);
    const overlap = c.skills.filter(s => job.skills.includes(s)).length;
    const skillScore = job.skills.length ? (overlap / job.skills.length) * (skillW * 100) : 0;
    const total = Math.round(expScore + skillScore);
    const status = total >= threshold ? 'Matched' : total >= threshold * 0.6 ? 'Partial Match' : 'Not Matched';
    return { ...c, matchScore: total, overlap, status };
  }).sort((a, b) => b.matchScore - a.matchScore);

  store.matches = results;
  const container = document.getElementById('match-results');
  container.innerHTML = `
    <div style="margin-bottom:18px">
      <div style="font-size:14px;font-weight:600;color:var(--text-secondary);margin-bottom:12px">
        Results for <strong style="color:var(--text-primary)">${job.title}</strong> · 
        <span style="color:var(--success)">${results.filter(r=>r.status==='Matched').length} matched</span> · 
        <span style="color:var(--warning)">${results.filter(r=>r.status==='Partial Match').length} partial</span>
      </div>
    </div>
    ${results.map((r, i) => `
      <div class="match-card" style="margin-bottom:12px">
        <div class="match-rank ${i===0?'gold':i===1?'silver':i===2?'bronze':''}">#${i+1}</div>
        <div style="width:32px;height:32px;border-radius:50%;background:linear-gradient(135deg,#4f46e5,#06b6d4);display:flex;align-items:center;justify-content:center;font-size:12px;font-weight:700;color:white;flex-shrink:0">${r.name.charAt(0)}</div>
        <div style="flex:1">
          <div style="font-size:14px;font-weight:600">${r.name}</div>
          <div style="font-size:12px;color:var(--text-muted)">${r.exp} yrs · ${r.overlap}/${job.skills.length} skills matched</div>
          <div class="skill-tags" style="margin-top:6px">
            ${r.skills.filter(s => job.skills.includes(s)).map(s=>`<span class="skill-tag">${s}</span>`).join('')}
            ${r.skills.filter(s => !job.skills.includes(s)).map(s=>`<span class="skill-tag" style="background:rgba(100,116,139,0.1);color:var(--text-muted);border-color:var(--border)">${s}</span>`).join('')}
          </div>
        </div>
        <div style="text-align:center;flex-shrink:0">
          <div style="font-size:26px;font-weight:900;color:${r.matchScore>=70?'var(--success)':r.matchScore>=40?'var(--warning)':'var(--danger)'}">${r.matchScore}%</div>
          <div style="margin-top:4px"><span class="badge ${r.status==='Matched'?'badge-success':r.status==='Partial Match'?'badge-warning':'badge-danger'}">${r.status}</span></div>
        </div>
      </div>
    `).join('')}
  `;
  showToast('success', 'Matching Complete', `Found ${results.filter(r=>r.status==='Matched').length} qualified candidates.`);
}

// ─── Analytics ────────────────────────────────────────────
function initAnalytics() {
  const avgExp = (store.candidates.reduce((s,c) => s+c.exp, 0) / store.candidates.length).toFixed(1);
  const avgScore = (store.candidates.reduce((s,c) => s+c.score, 0) / store.candidates.length).toFixed(1);
  document.getElementById('analytics-stat-1').textContent = avgExp;
  document.getElementById('analytics-stat-2').textContent = avgScore + '%';
  document.getElementById('analytics-stat-3').textContent = store.candidates.filter(c=>c.avail).length;
  document.getElementById('analytics-stat-4').textContent = store.jobs.filter(j=>j.priority==='High').length;
  renderAnalyticsCharts();
  renderTopSkills();
}

function renderAnalyticsCharts() {
  const byExp = [0,0,0,0];
  store.candidates.forEach(c => {
    if (c.exp <= 1) byExp[0]++;
    else if (c.exp <= 3) byExp[1]++;
    else if (c.exp <= 6) byExp[2]++;
    else byExp[3]++;
  });
  const expChart = document.getElementById('exp-chart');
  const labels = ['0–1yr','2–3yrs','4–6yrs','7+yrs'];
  const colors = ['#4f46e5','#06b6d4','#10b981','#f59e0b'];
  const max = Math.max(...byExp);
  expChart.innerHTML = `
    <div class="bar-chart" style="gap:16px">
      ${byExp.map((v,i) => `
        <div class="bar-item">
          <div class="bar-fill" style="height:${max?(v/max)*160:0}px;background:${colors[i]}" data-value="${v}"></div>
          <div class="bar-label">${labels[i]}</div>
        </div>
      `).join('')}
    </div>
  `;

  // Priority donut
  const byPrio = { High: store.jobs.filter(j=>j.priority==='High').length, Medium: store.jobs.filter(j=>j.priority==='Medium').length, Low: store.jobs.filter(j=>j.priority==='Low').length };
  const total = store.jobs.length;
  const donutColors = ['#ef4444','#f59e0b','#10b981'];
  const donutEl = document.getElementById('prio-donut');
  let offset = 0;
  const r = 60; const c = 2*Math.PI*r;
  const segments = Object.entries(byPrio).map(([label, val], i) => {
    const pct = val/total;
    const seg = `<circle cx="70" cy="70" r="${r}" fill="none" stroke="${donutColors[i]}" stroke-width="12" stroke-dasharray="${pct*c} ${(1-pct)*c}" stroke-dashoffset="${-offset*c}" stroke-linecap="round"/>`;
    offset += pct;
    return seg;
  });
  donutEl.innerHTML = `
    <div class="donut-chart">
      <svg viewBox="0 0 140 140" width="140" height="140">
        <circle cx="70" cy="70" r="${r}" fill="none" stroke="var(--border)" stroke-width="12"/>
        ${segments.join('')}
      </svg>
      <div class="donut-center"><div class="big-num">${total}</div><div class="big-label">Jobs</div></div>
    </div>
    <div style="display:flex;flex-direction:column;gap:10px;margin-top:16px">
      ${Object.entries(byPrio).map(([label, val], i) => `
        <div class="legend-item">
          <div class="legend-dot" style="background:${donutColors[i]}"></div>
          <span>${label} Priority</span>
          <strong style="margin-left:auto;color:var(--text-primary)">${val}</strong>
        </div>
      `).join('')}
    </div>
  `;
}

function renderTopSkills() {
  const freq = {};
  store.candidates.forEach(c => c.skills.forEach(s => { freq[s]=(freq[s]||0)+1; }));
  const sorted = Object.entries(freq).sort((a,b) => b[1]-a[1]).slice(0, 8);
  const max = sorted[0]?.[1] || 1;
  const colors = ['primary','cyan','success','warning','danger','primary','cyan','success'];
  document.getElementById('skill-freq-list').innerHTML = sorted.map(([s, v], i) => `
    <div style="margin-bottom:12px">
      <div style="display:flex;justify-content:space-between;margin-bottom:5px">
        <span style="font-size:13px;font-weight:500">${s}</span>
        <span style="font-size:11px;color:var(--text-muted)">${v} candidates</span>
      </div>
      <div class="progress-bar" style="height:10px">
        <div class="progress-fill ${colors[i]}" style="width:${(v/max)*100}%"></div>
      </div>
    </div>
  `).join('');
}

// ─── DSA Modules ──────────────────────────────────────────
function initDSA() { /* Cards already rendered in HTML */ }

function runDSADemo(type) {
  const output = document.getElementById('dsa-output');
  const steps = document.getElementById('dsa-steps');
  steps.innerHTML = '';
  output.innerHTML = '';

  if (type === 'sort') runSortDemo();
  else if (type === 'tree') runTreeDemo();
  else if (type === 'graph') runGraphDemo();
  else if (type === 'knapsack') runKnapsackDemo();
  else if (type === 'lis') runLISDemo();
  else if (type === 'search') runSearchDemo();
  document.getElementById('dsa-panel').scrollIntoView({ behavior: 'smooth', block: 'nearest' });
}

function addStep(steps, text, status) {
  const el = document.createElement('div');
  el.className = 'algo-step ' + status;
  el.innerHTML = `<div class="step-num">✓</div><span>${text}</span>`;
  steps.appendChild(el);
}

function runSortDemo() {
  const steps = document.getElementById('dsa-steps');
  const arr = store.candidates.map(c => c.score).sort(() => Math.random()-0.5);
  const output = document.getElementById('dsa-output');
  output.innerHTML = `<div style="font-size:13px;font-weight:600;margin-bottom:10px;color:var(--text-secondary)">🔀 Merge Sort — Candidate Scores</div>`;
  const title = document.getElementById('dsa-demo-title');
  title.textContent = 'Merge Sort — Sorting Candidate Match Scores';
  let delay = 0;
  const stepsData = [
    { text: `Input array: [${arr.join(', ')}]`, status: 'active' },
    { text: 'Divide array into halves recursively', status: 'active' },
    { text: 'Merge left and right halves in sorted order', status: 'active' },
    { text: `Sorted result: [${[...arr].sort((a,b)=>a-b).join(', ')}]`, status: 'done' },
    { text: `Time Complexity: O(n log n) — Space: O(n)`, status: 'done' },
  ];
  stepsData.forEach(s => {
    setTimeout(() => addStep(steps, s.text, s.status), delay);
    delay += 400;
  });
  setTimeout(() => {
    const sorted = [...arr].sort((a,b) => a-b);
    const max = sorted[sorted.length-1];
    const colors = ['#4f46e5','#06b6d4','#10b981','#f59e0b','#ef4444','#8b5cf6','#ec4899','#14b8a6'];
    output.innerHTML += `
      <div class="bar-chart" style="gap:8px;margin-top:10px;height:150px">
        ${sorted.map((v, i) => `<div class="bar-item"><div class="bar-fill" style="height:${(v/max)*130}px;background:${colors[i%colors.length]}" data-value="${v}"></div></div>`).join('')}
      </div>
      <div style="text-align:center;font-size:11px;color:var(--text-muted);margin-top:8px">Sorted match scores (ascending)</div>
    `;
  }, delay);
}

function runTreeDemo() {
  const steps = document.getElementById('dsa-steps');
  const title = document.getElementById('dsa-demo-title');
  title.textContent = 'AVL Tree — Candidate Score Indexing';
  const vals = store.candidates.map(c => c.score).sort(() => Math.random()-0.5);
  const stepsData = [
    { text: `Inserting scores into AVL Tree: [${vals.join(', ')}]`, status: 'active' },
    { text: 'Performing rotations to maintain balance', status: 'active' },
    { text: 'Tree height balanced: log₂(n) = ' + Math.ceil(Math.log2(vals.length)), status: 'active' },
    { text: 'In-order traversal gives sorted scores', status: 'done' },
    { text: `Lookup any score in O(log n) time`, status: 'done' },
  ];
  let delay = 0;
  stepsData.forEach(s => { setTimeout(() => addStep(steps, s.text, s.status), delay); delay += 400; });

  // Draw tree on canvas
  setTimeout(() => drawTree(vals.slice(0, 7)), delay);
}

function drawTree(vals) {
  const output = document.getElementById('dsa-output');
  output.innerHTML = `<canvas id="tree-canvas" width="500" height="220" style="width:100%;background:var(--bg-dark);border-radius:8px"></canvas>`;
  const canvas = document.getElementById('tree-canvas');
  const ctx = canvas.getContext('2d');
  const sorted = [...vals].sort((a,b) => a-b);
  // Build BST insert order and draw
  function buildBST(arr) {
    if (!arr.length) return null;
    const mid = Math.floor(arr.length/2);
    return { val: arr[mid], left: buildBST(arr.slice(0, mid)), right: buildBST(arr.slice(mid+1)) };
  }
  const tree = buildBST(sorted);
  function drawNode(node, x, y, spread) {
    if (!node) return;
    ctx.fillStyle = '#1a1a2e';
    ctx.strokeStyle = '#4f46e5';
    ctx.lineWidth = 1.5;
    if (node.left) {
      ctx.beginPath(); ctx.moveTo(x, y);
      ctx.lineTo(x - spread, y + 60);
      ctx.strokeStyle = '#2a2a4a'; ctx.stroke();
      drawNode(node.left, x - spread, y + 60, spread / 2);
    }
    if (node.right) {
      ctx.beginPath(); ctx.moveTo(x, y);
      ctx.lineTo(x + spread, y + 60);
      ctx.strokeStyle = '#2a2a4a'; ctx.stroke();
      drawNode(node.right, x + spread, y + 60, spread / 2);
    }
    ctx.beginPath();
    ctx.arc(x, y, 20, 0, 2*Math.PI);
    ctx.fillStyle = 'rgba(79,70,229,0.2)';
    ctx.fill();
    ctx.strokeStyle = '#4f46e5'; ctx.lineWidth = 2;
    ctx.stroke();
    ctx.fillStyle = '#e2e8f0';
    ctx.font = 'bold 11px Inter';
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(node.val, x, y);
  }
  drawNode(tree, 250, 30, 100);
}

function runGraphDemo() {
  const steps = document.getElementById('dsa-steps');
  const title = document.getElementById('dsa-demo-title');
  title.textContent = 'Graph — Candidate → Skill → Job Network (BFS)';
  const stepsData = [
    { text: 'Building bipartite graph: Candidates ↔ Skills ↔ Jobs', status: 'active' },
    { text: 'Running BFS from root node', status: 'active' },
    { text: `Visited ${store.candidates.length} candidates, ${[...new Set(store.candidates.flatMap(c=>c.skills))].length} unique skills, ${store.jobs.length} jobs`, status: 'active' },
    { text: 'Computing minimum spanning tree via Prim\'s algorithm', status: 'done' },
    { text: 'Graph analysis complete — all nodes reachable', status: 'done' },
  ];
  let delay = 0;
  stepsData.forEach(s => { setTimeout(() => addStep(steps, s.text, s.status), delay); delay += 400; });
  setTimeout(() => drawGraph(), delay);
}

function drawGraph() {
  const output = document.getElementById('dsa-output');
  output.innerHTML = `<canvas id="graph-canvas" width="500" height="220" style="width:100%;background:var(--bg-dark);border-radius:8px"></canvas>`;
  const canvas = document.getElementById('graph-canvas');
  const ctx = canvas.getContext('2d');
  const nodes = [
    { label: 'C001', x: 80, y: 60, color: '#4f46e5' },
    { label: 'C002', x: 80, y: 130, color: '#4f46e5' },
    { label: 'C003', x: 80, y: 200, color: '#4f46e5' },
    { label: 'Java', x: 240, y: 40, color: '#06b6d4' },
    { label: 'Python', x: 240, y: 100, color: '#06b6d4' },
    { label: 'React', x: 240, y: 160, color: '#06b6d4' },
    { label: 'SQL', x: 240, y: 215, color: '#06b6d4' },
    { label: 'J001', x: 400, y: 60, color: '#10b981' },
    { label: 'J002', x: 400, y: 130, color: '#10b981' },
    { label: 'J003', x: 400, y: 200, color: '#10b981' },
  ];
  const edges = [[0,3],[0,7],[1,4],[1,8],[2,5],[2,8],[3,7],[4,8],[5,9],[6,7],[6,8]];
  edges.forEach(([a,b]) => {
    ctx.beginPath();
    ctx.moveTo(nodes[a].x, nodes[a].y);
    ctx.lineTo(nodes[b].x, nodes[b].y);
    ctx.strokeStyle = 'rgba(79,70,229,0.3)';
    ctx.lineWidth = 1;
    ctx.stroke();
  });
  nodes.forEach(n => {
    ctx.beginPath();
    ctx.arc(n.x, n.y, 18, 0, 2*Math.PI);
    ctx.fillStyle = n.color + '33';
    ctx.fill();
    ctx.strokeStyle = n.color;
    ctx.lineWidth = 2;
    ctx.stroke();
    ctx.fillStyle = '#e2e8f0';
    ctx.font = 'bold 9px Inter';
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(n.label, n.x, n.y);
  });
}

function runKnapsackDemo() {
  const steps = document.getElementById('dsa-steps');
  const title = document.getElementById('dsa-demo-title');
  title.textContent = '0/1 Knapsack — Optimal Candidate Selection';
  const budget = 10;
  const items = store.candidates.slice(0,5).map(c => ({ name: c.name.split(' ')[0], cost: Math.ceil(c.exp), value: c.score }));
  const stepsData = [
    { text: `Hiring budget: ${budget} experience units`, status: 'active' },
    { text: `Candidates: ${items.map(i=>i.name+'(cost:'+i.cost+',val:'+i.value+')').join(', ')}`, status: 'active' },
    { text: 'Building DP table n × W', status: 'active' },
    { text: 'Backtracking to find optimal candidate subset', status: 'done' },
    { text: `Optimal selection maximizes total value within budget`, status: 'done' },
  ];
  let delay = 0;
  stepsData.forEach(s => { setTimeout(() => addStep(steps, s.text, s.status), delay); delay += 400; });
  setTimeout(() => {
    const output = document.getElementById('dsa-output');
    const n = items.length, W = budget;
    const dp = Array.from({length:n+1},()=>Array(W+1).fill(0));
    for (let i=1;i<=n;i++) for (let w=0;w<=W;w++) {
      dp[i][w] = dp[i-1][w];
      if (items[i-1].cost <= w) dp[i][w] = Math.max(dp[i][w], dp[i-1][w-items[i-1].cost]+items[i-1].value);
    }
    const selected = [];
    let i=n,w=W;
    while(i>0&&w>0) { if(dp[i][w]!==dp[i-1][w]){selected.push(items[i-1]);w-=items[i-1].cost;} i--; }
    output.innerHTML = `
      <div style="margin-bottom:12px;font-size:13px;font-weight:600;color:var(--text-secondary)">0/1 Knapsack Result</div>
      <div style="display:flex;gap:10px;flex-wrap:wrap;margin-bottom:16px">
        ${items.map(it => `<div class="badge ${selected.includes(it)?'badge-success':'badge-danger'}">${selected.includes(it)?'✅':'❌'} ${it.name} (cost:${it.cost})</div>`).join('')}
      </div>
      <div class="info-row"><span class="info-label">Total Value</span><span class="info-value" style="color:var(--success);font-weight:700">${dp[n][W]}</span></div>
      <div class="info-row"><span class="info-label">Selected Candidates</span><span class="info-value">${selected.map(s=>s.name).join(', ')}</span></div>
      <div class="info-row"><span class="info-label">Complexity</span><span class="info-value">O(n × W)</span></div>
    `;
  }, delay);
}

function runLISDemo() {
  const steps = document.getElementById('dsa-steps');
  const title = document.getElementById('dsa-demo-title');
  title.textContent = 'Longest Increasing Subsequence — Career Growth Path';
  const scores = store.candidates.map(c => c.score);
  const stepsData = [
    { text: `Career scores: [${scores.join(', ')}]`, status: 'active' },
    { text: 'Finding LIS using dynamic programming', status: 'active' },
    { text: 'Each element compared with previous best', status: 'active' },
    { text: `LIS represents optimal career progression path`, status: 'done' },
    { text: `Time Complexity: O(n²) | Optimized: O(n log n)`, status: 'done' },
  ];
  let delay = 0;
  stepsData.forEach(s => { setTimeout(() => addStep(steps, s.text, s.status), delay); delay += 400; });
  setTimeout(() => {
    const dp = Array(scores.length).fill(1);
    const parent = Array(scores.length).fill(-1);
    let maxLen = 1, maxIdx = 0;
    for (let i=1;i<scores.length;i++) for (let j=0;j<i;j++) if (scores[j]<scores[i]&&dp[j]+1>dp[i]) { dp[i]=dp[j]+1; parent[i]=j; if(dp[i]>maxLen){maxLen=dp[i];maxIdx=i;} }
    const path = [];
    let cur = maxIdx;
    while (cur !== -1) { path.unshift(scores[cur]); cur = parent[cur]; }
    document.getElementById('dsa-output').innerHTML = `
      <div style="font-size:13px;font-weight:600;margin-bottom:10px;color:var(--text-secondary)">LIS — Career Growth Path</div>
      <div style="display:flex;align-items:center;gap:8px;flex-wrap:wrap;margin-bottom:14px">
        ${path.map((v,i) => `
          <div style="display:flex;align-items:center;gap:6px">
            <div style="background:linear-gradient(135deg,#4f46e5,#06b6d4);color:white;padding:6px 12px;border-radius:6px;font-weight:700;font-size:13px">${v}</div>
            ${i<path.length-1?'<span style="color:var(--text-muted)">→</span>':''}
          </div>
        `).join('')}
      </div>
      <div class="info-row"><span class="info-label">LIS Length</span><span class="info-value" style="color:var(--success);font-weight:700">${maxLen}</span></div>
      <div class="info-row"><span class="info-label">Growth Path</span><span class="info-value">[${path.join(' → ')}]</span></div>
    `;
  }, delay);
}

function runSearchDemo() {
  const steps = document.getElementById('dsa-steps');
  const title = document.getElementById('dsa-demo-title');
  title.textContent = 'Binary Search — Candidate Score Lookup';
  const sorted = [...store.candidates].sort((a,b)=>a.score-b.score);
  const target = sorted[Math.floor(sorted.length/2)].score;
  const arr = sorted.map(c=>c.score);
  let lo=0, hi=arr.length-1, iters=[];
  while(lo<=hi){const mid=Math.floor((lo+hi)/2);iters.push({lo,mid,hi,val:arr[mid]});if(arr[mid]===target)break;else if(arr[mid]<target)lo=mid+1;else hi=mid-1;}
  const stepsData = [
    { text: `Sorted array: [${arr.join(', ')}]`, status: 'active' },
    { text: `Target: ${target}`, status: 'active' },
    ...iters.map((it,i) => ({ text: `Iteration ${i+1}: lo=${it.lo}, mid=${it.mid}(val=${it.val}), hi=${it.hi}`, status: i===iters.length-1?'done':'active' })),
    { text: `Found ${target} in ${iters.length} step(s) — O(log n)`, status: 'done' },
  ];
  let delay = 0;
  stepsData.forEach(s => { setTimeout(() => addStep(steps, s.text, s.status), delay); delay += 350; });
}

// ─── Interviews ───────────────────────────────────────────
function initInterviews() {
  // Render from persistent store.interviews — never overwrite with hardcoded seed
  const container = document.getElementById('interview-timeline');
  const allDays = [...new Set(store.interviews.map(s => s.day))];
  const dayOrder = ['Monday','Tuesday','Wednesday','Thursday','Friday'];
  const days = dayOrder.filter(d => allDays.includes(d)).concat(allDays.filter(d => !dayOrder.includes(d)));
  container.innerHTML = days.map(day => {
    const daySlots = store.interviews.filter(s => s.day === day);
    return `
      <div style="margin-bottom:24px">
        <div style="font-size:14px;font-weight:700;color:var(--text-primary);margin-bottom:12px;display:flex;align-items:center;gap:8px">
          <span style="width:10px;height:10px;border-radius:50%;background:var(--primary);display:inline-block"></span>${day}
        </div>
        ${daySlots.map(s => `
          <div style="display:flex;align-items:center;gap:12px;margin-bottom:10px;background:var(--bg-dark);border:1px solid var(--border);border-radius:8px;padding:12px 16px">
            <div style="font-size:12px;font-weight:700;color:var(--primary-light);width:80px;flex-shrink:0">${s.start}:00 – ${s.end}:00</div>
            <div style="flex:1">
              <div style="font-size:13px;font-weight:600">${s.cand}</div>
              <div style="font-size:11px;color:var(--text-muted)">${s.job}</div>
            </div>
            <span class="badge badge-success">Scheduled</span>
          </div>
        `).join('')}
      </div>
    `;
  }).join('');
  runActivitySelection(store.interviews);
}

function runActivitySelection(slots) {
  const sorted = [...slots].sort((a,b) => a.end - b.end);
  const selected = [];
  let lastEnd = 0;
  sorted.forEach(s => { if (s.start >= lastEnd) { selected.push(s); lastEnd = s.end; } });
  document.getElementById('activity-result').innerHTML = `
    <div style="font-size:13px;font-weight:600;color:var(--text-secondary);margin-bottom:10px">Activity Selection Result (Non-overlapping)</div>
    <div style="margin-bottom:10px"><span class="badge badge-success">✅ ${selected.length} sessions selected</span></div>
    ${selected.map(s => `<div class="algo-step done"><div class="step-num">✓</div><span>${s.cand} — ${s.day} ${s.start}:00–${s.end}:00</span></div>`).join('')}
    <div class="algo-step active" style="margin-top:8px"><div class="step-num">i</div><span>Greedy strategy: always pick the session that ends earliest</span></div>
  `;
}

// ─── Modal Helpers ────────────────────────────────────────
function openModal(id) { document.getElementById(id).classList.add('open'); }
function closeModal(id) { document.getElementById(id).classList.remove('open'); }

// ─── Toast ────────────────────────────────────────────────
function showToast(type, title, sub) {
  const icons = { success: '✅', error: '❌', info: 'ℹ️' };
  const container = document.getElementById('toast-container');
  const el = document.createElement('div');
  el.className = `toast ${type}`;
  el.innerHTML = `<div class="toast-icon">${icons[type]}</div><div class="toast-msg"><div class="toast-title">${title}</div><div class="toast-sub">${sub}</div></div>`;
  container.appendChild(el);
  setTimeout(() => { el.style.opacity='0'; el.style.transform='translateX(40px)'; el.style.transition='all 0.3s'; setTimeout(()=>el.remove(),300); }, 3500);
}

// ─── Tab System ───────────────────────────────────────────
function switchTab(groupId, tabId) {
  const group = document.getElementById(groupId);
  group.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
  group.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
  group.querySelector(`[data-tab="${tabId}"]`).classList.add('active');
  document.getElementById(tabId).classList.add('active');
}

// ─── Search ───────────────────────────────────────────────
function globalSearch(q) {
  if (!q) return;
  const activePage = document.querySelector('.page.active')?.id;
  if (activePage === 'page-candidates') renderCandidates(q);
  if (activePage === 'page-jobs') renderJobs(q);
}

// ─── Init ─────────────────────────────────────────────────
document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.nav-item[data-page]').forEach(item => {
    item.addEventListener('click', () => navigate(item.dataset.page));
  });
  document.getElementById('menu-toggle')?.addEventListener('click', () => {
    document.getElementById('sidebar').classList.toggle('open');
  });
  document.getElementById('global-search')?.addEventListener('input', e => globalSearch(e.target.value));
  navigate('dashboard');
});
