document.addEventListener('DOMContentLoaded', () => {
    const loginForm = document.getElementById('loginForm');
    const registerForm = document.getElementById('registerForm');

    if (loginForm) {
        loginForm.addEventListener('submit', (event) => {
            event.preventDefault();
            const email = document.getElementById('email')?.value || '';
            const password = document.getElementById('password')?.value || '';

            if (!email || !password) {
                alert('Please fill in both email and password.');
                return;
            }

            alert('Demo login successful. Redirecting to patient dashboard.');
            window.location.href = 'patient-dashboard.html';
        });
    }

    if (registerForm) {
        registerForm.addEventListener('submit', (event) => {
            event.preventDefault();
            const fullName = document.getElementById('fullName')?.value || '';
            const email = document.getElementById('email')?.value || '';
            const password = document.getElementById('password')?.value || '';
            const role = document.getElementById('role')?.value || 'PATIENT';

            if (!fullName || !email || !password) {
                alert('Please complete all fields to register.');
                return;
            }

            alert(`Demo registration successful for ${fullName} as ${role}. Please login.`);
            window.location.href = 'login.html';
        });
    }
});
