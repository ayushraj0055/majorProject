/**
 * InstaAid Authentication and Registration Controller
 */

document.addEventListener('DOMContentLoaded', () => {
    initLoginForm();
    initRegisterForm();
    initQuickLoginButtons();
    initRoleFieldToggle();
});

function initLoginForm() {
    const loginForm = document.getElementById('login-form');
    if (!loginForm) return;

    // Check if redirect due to expired session
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('expired')) {
        showToast('Your session has expired. Please sign in again.', 'warning');
    }

    loginForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const submitBtn = loginForm.querySelector('button[type="submit"]');
        const originalBtnText = submitBtn.innerHTML;

        const email = document.getElementById('email').value.trim();
        const password = document.getElementById('password').value;

        if (!email || !password) {
            showToast('Please enter both email and password', 'warning');
            return;
        }

        try {
            submitBtn.disabled = true;
            submitBtn.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span>Signing in...';

            const response = await Api.post('/auth/login', { email, password });

            if (response.success && response.data?.token) {
                Storage.setToken(response.data.token);
                Storage.setUser(response.data);
                showToast(`Welcome back, ${response.data.fullName}!`, 'success');

                setTimeout(() => {
                    const targetDashboard = getDashboardUrlForRole(response.data.role);
                    window.location.href = targetDashboard;
                }, 1000);
            } else {
                showToast(response.message || 'Login failed. Please verify credentials.', 'error');
            }
        } catch (error) {
            showToast(error.message || 'Unable to connect to server. Check if backend is running.', 'error');
        } finally {
            submitBtn.disabled = false;
            submitBtn.innerHTML = originalBtnText;
        }
    });
}

function initRegisterForm() {
    const registerForm = document.getElementById('register-form');
    if (!registerForm) return;

    registerForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const submitBtn = registerForm.querySelector('button[type="submit"]');
        const originalBtnText = submitBtn.innerHTML;

        const fullName = document.getElementById('fullName').value.trim();
        const email = document.getElementById('email').value.trim();
        const password = document.getElementById('password').value;
        const confirmPassword = document.getElementById('confirmPassword')?.value;
        const role = document.getElementById('role').value;
        const phone = document.getElementById('phone')?.value.trim();
        const address = document.getElementById('address')?.value.trim();
        const city = document.getElementById('city')?.value.trim();

        if (confirmPassword && password !== confirmPassword) {
            showToast('Passwords do not match', 'warning');
            return;
        }

        const payload = {
            fullName,
            email,
            password,
            role,
            phone,
            address,
            city,
            latitude: 28.6139, // Default coordinates (Delhi NCR / demo default)
            longitude: 77.2090
        };

        // If provider fields present
        const specialization = document.getElementById('specialization')?.value;
        const qualifications = document.getElementById('qualifications')?.value;
        if (specialization) payload.specialization = specialization;
        if (qualifications) payload.qualifications = qualifications;

        try {
            submitBtn.disabled = true;
            submitBtn.innerHTML = '<span class="spinner-border spinner-border-sm me-2"></span>Registering...';

            const response = await Api.post('/auth/register', payload);

            if (response.success) {
                showToast('Registration successful! Redirecting to login...', 'success');
                setTimeout(() => {
                    window.location.href = 'login.html?registered=true';
                }, 1500);
            } else {
                showToast(response.message || 'Registration failed', 'error');
            }
        } catch (error) {
            showToast(error.message || 'Registration failed. Check server status.', 'error');
        } finally {
            submitBtn.disabled = false;
            submitBtn.innerHTML = originalBtnText;
        }
    });
}

function initRoleFieldToggle() {
    const roleSelect = document.getElementById('role');
    const providerFields = document.getElementById('provider-specific-fields');
    if (!roleSelect || !providerFields) return;

    roleSelect.addEventListener('change', (e) => {
        const selected = e.target.value;
        if (selected === 'DOCTOR' || selected === 'NURSE') {
            providerFields.classList.remove('d-none');
        } else {
            providerFields.classList.add('d-none');
        }
    });
}

function initQuickLoginButtons() {
    const demoButtons = document.querySelectorAll('[data-demo-role]');
    demoButtons.forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            const role = btn.getAttribute('data-demo-role');
            fillDemoCredentials(role);
        });
    });
}

function fillDemoCredentials(role) {
    const emailInput = document.getElementById('email');
    const passInput = document.getElementById('password');
    if (!emailInput || !passInput) return;

    const credentials = {
        'PATIENT': { email: 'alice.patient@instaaid.com', pass: 'Password123!' },
        'DOCTOR': { email: 'dr.rajesh.doctor@instaaid.com', pass: 'Password123!' },
        'NURSE': { email: 'nurse.priya@instaaid.com', pass: 'Password123!' },
        'PHARMACY': { email: 'medplus.pharmacy@instaaid.com', pass: 'Password123!' },
        'AMBULANCE': { email: 'apollo.ambulance@instaaid.com', pass: 'Password123!' },
        'CAREGIVER': { email: 'rohit.caregiver@instaaid.com', pass: 'Password123!' },
        'ADMIN': { email: 'admin@instaaid.com', pass: 'Admin123!' }
    };

    const cred = credentials[role];
    if (cred) {
        emailInput.value = cred.email;
        passInput.value = cred.pass;
        showToast(`Filled demo credentials for ${role}`, 'info');
    }
}
