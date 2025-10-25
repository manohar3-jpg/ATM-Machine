let accountNumber = '';

async function login() {
  const acc = document.getElementById('accountNumber').value;
  const pin = document.getElementById('pin').value;

  if (!acc || !pin) {
    alert("Please enter both account number and PIN");
    return;
  }

  const response = await fetch('http://localhost:8080/api/atm/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ accountNumber: acc, pin: pin })
  });

  if (response.ok) {
    const data = await response.json();
    accountNumber = data.accountNumber;
    document.getElementById('loginSection').style.display = 'none';
    document.getElementById('atmSection').style.display = 'block';
  } else {
    alert("Invalid account number or PIN");
  }
}

async function checkBalance() {
  const res = await fetch(`http://localhost:8080/api/atm/balance/${accountNumber}`);
  const balance = await res.text();
  document.getElementById('result').innerHTML = `<strong>Current Balance:</strong> ₹${balance}`;
}

async function deposit() {
  const amount = prompt("Enter amount to deposit:");
  if (!amount || isNaN(amount)) return alert("Invalid amount");

  const res = await fetch('http://localhost:8080/api/atm/deposit', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ accountNumber: accountNumber, amount: parseFloat(amount) })
  });

  const msg = await res.text();
  document.getElementById('result').innerHTML = msg;
}

async function withdraw() {
  const amount = prompt("Enter amount to withdraw:");
  if (!amount || isNaN(amount)) return alert("Invalid amount");

  const res = await fetch('http://localhost:8080/api/atm/withdraw', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ accountNumber: accountNumber, amount: parseFloat(amount) })
  });

  const msg = await res.text();
  document.getElementById('result').innerHTML = msg;
}

async function getTransactions() {
  const res = await fetch(`http://localhost:8080/api/atm/transactions/${accountNumber}`);
  const transactions = await res.json();

  let html = "<h4>Transaction History:</h4><ul>";
  transactions.forEach(txn => {
    html += `<li>${txn.dateTime} - ${txn.type}: ₹${txn.amount}</li>`;
  });
  html += "</ul>";
  document.getElementById('result').innerHTML = html;
}

function logout() {
  accountNumber = '';
  document.getElementById('atmSection').style.display = 'none';
  document.getElementById('loginSection').style.display = 'block';
  document.getElementById('result').innerHTML = '';
}
