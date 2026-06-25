const http = require('http');
const fs = require('fs');
const path = require('path');
const { Pool } = require('pg');
const pool = new Pool({
  user: 'postgres',
  host: 'localhost',
  database: 'jobmatchprox',
  password: 'Azert@12345',
  port: 5000
});
pool.connect()
  .then(() => console.log('PostgreSQL Connected Successfully'))
  .catch(err => console.error('Database Connection Error:', err));
  async function getCandidates(req, res) {
  const result = await pool.query('SELECT * FROM candidates');

  res.writeHead(200, {
    'Content-Type': 'application/json'
  });

  res.end(JSON.stringify(result.rows));
}
const PORT = 5001;
const BASE = path.resolve(__dirname);

const MIME = {
  '.html': 'text/html',
  '.css': 'text/css',
  '.js': 'application/javascript',
  '.png': 'image/png',
  '.jpg': 'image/jpeg',
  '.svg': 'image/svg+xml',
  '.ico': 'image/x-icon',
};

http.createServer((req, res) => {
    if (req.url === '/candidates') {
    return getCandidates(req, res);
  }
  let urlPath = req.url.split('?')[0];
  if (urlPath === '/') urlPath = '/index.html';

  // Prevent path traversal: resolve and verify path stays within BASE
  const filePath = path.resolve(BASE, '.' + urlPath);
  if (!filePath.startsWith(BASE + path.sep) && filePath !== BASE) {
    res.writeHead(403, { 'Content-Type': 'text/plain' });
    res.end('Forbidden');
    return;
  }

  fs.readFile(filePath, (err, data) => {
    if (err) {
      res.writeHead(404, { 'Content-Type': 'text/plain' });
      res.end('Not found');
      return;
    }
    const ext = path.extname(filePath);
    res.writeHead(200, {
      'Content-Type': MIME[ext] || 'text/plain',
      'Cache-Control': 'no-cache',
    });
    res.end(data);
  });
}).listen(PORT, '0.0.0.0', () => {
  console.log(`JobMatchProX Portal running on port ${PORT}`);
});
