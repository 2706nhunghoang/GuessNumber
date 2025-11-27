// --- UTILS ---
function showToast(message, type = 'info') {
    const container = document.getElementById('toast-container');
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.innerText = message;
    container.appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
}

function switchAuthTab(tab) {
    document.getElementById('tab-login').classList.toggle('active', tab === 'login');
    document.getElementById('tab-register').classList.toggle('active', tab === 'register');
    document.getElementById('form-login').classList.toggle('hidden', tab !== 'login');
    document.getElementById('form-register').classList.toggle('hidden', tab !== 'register');
}

// --- AUTH LOGIC ---
async function handleLogin(e) {
    e.preventDefault();
    const u = document.getElementById('login-username').value;
    const p = document.getElementById('login-password').value;

    const res = await GameAPI.login(u, p);
    if (res.result && res.result.token) {
        localStorage.setItem("token", res.result.token);
        showToast("Login Successful! 🚀", "success");
        initGame();
    } else {
        showToast(res.message || "Login failed", "error");
    }
}

function clearErrors() {
    document.querySelectorAll('.error-text').forEach(el => el.innerText = '');
    document.querySelectorAll('.input-group input').forEach(el => el.classList.remove('input-error'));
}

async function handleRegister(e) {
    e.preventDefault();
    clearErrors();

    const u = document.getElementById('reg-username').value;
    const p = document.getElementById('reg-password').value;
    const email = document.getElementById('reg-email').value;
    const name = document.getElementById('reg-fullname').value;

    const res = await GameAPI.register(u, p, email, name);
    console.log("Server response:", res);
    if (res.code === 1000 ) {
        showToast("Account created! Please login.", "success");
        switchAuthTab('login');
    } else if (res.code === 1008 && res.result) {
        
        Object.keys(res.result).forEach(field => {
            const message = res.result[field];
            
            const errorElement = document.getElementById(`err-${field}`);
            const inputElement = document.getElementById(`reg-${field}`);
            
            if (errorElement) {
                errorElement.innerText = message;
            }
            if (inputElement) {
                inputElement.classList.add('input-error');
            }
        });
        
        showToast("Please fix the errors form", "error");
    } 
    else {
        showToast(res.message || "Register failed", "error");
    }
}

function handleLogout() {
    GameAPI.logout(localStorage.getItem("token"));
    localStorage.removeItem("token");
    location.reload();
}

// --- GAME LOGIC ---
async function initGame() {
    document.getElementById('auth-screen').classList.add('hidden');
    document.getElementById('game-screen').classList.remove('hidden');

    // Load User Info
    const meRes = await GameAPI.getMe();
    if (meRes.result) {
        document.getElementById('display-fullname').innerText = meRes.result.userFullname;
        document.getElementById('display-email').innerText = meRes.result.userEmail;
        document.getElementById('display-score').innerText = meRes.result.userScore; 
        document.getElementById('display-turns').innerText = meRes.result.userTurn;
    }

    refreshLeaderboard();
}

// Handle Number Selection UI
let currentSelection = null;
function selectNumber(num) {
    currentSelection = num;
    document.getElementById('selected-number').value = num;
    
    // Visual feedback
    document.querySelectorAll('.num-btn').forEach(b => b.classList.remove('selected'));
    document.querySelectorAll('.num-btn')[num-1].classList.add('selected');
    
    document.getElementById('btn-guess').disabled = false;
}

async function submitGuess() {
    if (!currentSelection) return;

    const btnGuess = document.getElementById('btn-guess');
    const originalText = btnGuess.innerHTML; 

    btnGuess.disabled = true;
    btnGuess.innerHTML = '<div class="loader"></div> Processing...';

    try {
        const res = await GameAPI.guess(currentSelection);
        const resultBox = document.getElementById('result-display');
        
        if (res.result) {
            document.getElementById('display-score').innerText = res.result.currentScore;
            document.getElementById('display-turns').innerText = res.result.remainingTurns;

            resultBox.classList.remove('hidden', 'win', 'lose');
            if (res.result.win) {
                resultBox.classList.add('win');
                resultBox.innerHTML = `<strong>WINNER!</strong> 🎉<br>Server picked ${res.result.serverNumber}`;
                showToast("You won 1 point!", "success");
                refreshLeaderboard();
            } else {
                resultBox.classList.add('lose');
                resultBox.innerHTML = `<strong>OOPS!</strong> 💀<br>Server picked ${res.result.serverNumber}`;
            }
        } else {
            showToast(res.message || "Error guessing", "error");
        }

    } catch (error) {
        console.error(error);
        showToast("Something went wrong!", "error");
    } finally {
        btnGuess.disabled = false;
        btnGuess.innerHTML = originalText;
    }
}

async function submitBuyTurns() {
    const res = await GameAPI.buyTurns();
    if (res.result) {
        document.getElementById('display-turns').innerText = res.result.currentTurns;
        showToast("Purchased 5 turns successfully! 🛒", "success");
    }
}

async function refreshLeaderboard() {
    const res = await GameAPI.getLeaderboard();
    const tbody = document.querySelector('#lb-table tbody');
    tbody.innerHTML = '';

    if (res.result) {
        res.result.forEach(row => {
            const tr = `
                <tr>
                    <td>#${row.rank}</td>
                    <td>${row.fullName}</td>
                    <td>${row.score}</td>
                </tr>`;
            tbody.innerHTML += tr;
        });
    }
}

if (localStorage.getItem("token")) {
    initGame();
}