const form = document.getElementById('resultForm');
const result = document.getElementById('result');

form.addEventListener('submit', async (event) => {
  event.preventDefault();
  const marks = [1,2,3,4,5].map(n => Number(document.getElementById('m' + n).value));
  if (marks.some(mark => !Number.isInteger(mark) || mark < 0 || mark > 100)) {
    showError('Please enter whole-number marks from 0 to 100 for every subject.');
    return;
  }
  try {
    const response = await fetch('/api/analyze', {
      method: 'POST',
      headers: {'Content-Type':'application/json'},
      body: JSON.stringify({studentName:document.getElementById('studentName').value.trim(), marks})
    });
    const data = await response.json();
    if (!response.ok) throw new Error(data.error || 'Could not analyze the result.');
    result.hidden = false;
    result.innerHTML = `
      <h3>Result summary for ${escapeHtml(data.studentName)}</h3>
      <div class="stats">
        <div class="stat"><small>Total marks</small><strong>${data.total} / 500</strong></div>
        <div class="stat"><small>Percentage</small><strong>${data.percentage}%</strong></div>
        <div class="stat"><small>Grade</small><strong>${data.grade}</strong></div>
        <div class="stat"><small>Performance</small><strong>${escapeHtml(data.performance)}</strong></div>
      </div>
      <div>Result: <span class="status ${data.result === 'PASS' ? 'pass' : 'fail'}">${data.result}</span></div>
      <div>Highest subject mark: <strong>${data.highestMark}</strong> &nbsp; Lowest: <strong>${data.lowestMark}</strong></div>
      <p class="feedback">${escapeHtml(data.feedback)}</p>`;
    result.scrollIntoView({behavior:'smooth', block:'nearest'});
  } catch (error) { showError(error.message); }
});

form.addEventListener('reset', () => { result.hidden = true; result.textContent = ''; });

function showError(message) {
  result.hidden = false;
  result.textContent = message;
}
function escapeHtml(value) {
  return String(value).replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
}
