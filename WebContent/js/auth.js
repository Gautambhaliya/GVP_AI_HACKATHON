// Authentication helper functions

function showMessage(message, type) {
    const elem = document.getElementById('message');
    if (elem) {
        elem.textContent = message;
        elem.className = type;
    }
}

document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', function(e) {
            e.preventDefault();
            
            const email = document.getElementById('email').value;
            const password = document.getElementById('password').value;
            const role = document.getElementById('role').value;
            
            const data = new FormData();
            data.append('email', email);
            data.append('password', password);
            data.append('role', role);
            
            fetch('LoginApiServlet', {
                method: 'POST',
                body: data
            })
            .then(response => response.json())
            .then(data => {
                if (data.status === 'success') {
                    sessionStorage.setItem('userId', data.data.userId);
                    sessionStorage.setItem('userRole', data.data.role);
                    
                    if (data.data.role === 'admin') {
                        window.location.href = 'admin-dashboard.html';
                    } else if (data.data.role === 'teacher') {
                        window.location.href = 'teacher-dashboard.html';
                    } else if (data.data.role === 'student') {
                        window.location.href = 'student-dashboard.html';
                    }
                } else {
                    showMessage(data.message, 'error');
                }
            })
            .catch(error => {
                showMessage('Login failed: ' + error.message, 'error');
            });
        });
    }
});

function logout() {
    sessionStorage.clear();
    window.location.href = 'login.html';
}

function checkAuthentication() {
    const userId = sessionStorage.getItem('userId');
    if (!userId) {
        window.location.href = 'login.html';
    }
}

window.addEventListener('load', function() {
    if (window.location.pathname.includes('dashboard') || window.location.pathname.includes('admin')) {
        checkAuthentication();
    }
});
