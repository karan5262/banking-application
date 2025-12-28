// 1. Create Account
function createAccount() {
    fetch("/api/accounts/create", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            holderName: name.value,
            email: email.value,
            phone: phone.value,
            balance: balance.value
        })
    }).then(res => res.json())
      .then(d => alert("Account Created. ID: " + d.accountId));
}

// 2. Transfer Money
function transferMoney() {
    fetch(`/api/transactions/transfer?fromAccountId=${fromId.value}&toAccountId=${toId.value}&amount=${amount.value}`, {
        method: "POST"
    }).then(res => res.json())
      .then(d => alert("Transaction: " + d.status));
}

// 3. Transaction History
function getHistory() {
    fetch(`/api/transactions/history/${historyId.value}`)
        .then(res => res.json())
        .then(d => historyResult.textContent = JSON.stringify(d, null, 2));
}

// 4. Card Management
function createCard() {
    fetch(`/api/cards/create/${cardAccountId.value}`, { method: "POST" })
        .then(res => res.json())
        .then(d => cardResult.textContent = JSON.stringify(d, null, 2));
}

function enableInternational() {
    fetch(`/api/cards/enable-international/${cardAccountId.value}`, { method: "PUT" })
        .then(res => res.json())
        .then(d => cardResult.textContent = JSON.stringify(d, null, 2));
}

function disableInternational() {
    fetch(`/api/cards/disable-international/${cardAccountId.value}`, { method: "PUT" })
        .then(res => res.json())
        .then(d => cardResult.textContent = JSON.stringify(d, null, 2));
}

// 5. Recurring Deposit
function createRD() {
    fetch(`/api/rd/create?accountId=${rdAccountId.value}&monthlyAmount=${monthlyAmount.value}&durationMonths=${duration.value}`, {
        method: "POST"
    }).then(res => res.json())
      .then(d => rdResult.textContent = JSON.stringify(d, null, 2));
}
