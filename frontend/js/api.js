/**
 * InstaAid Frontend API Client and State Manager
 */

const configuredApiBaseUrl = window.INSTAAID_API_BASE_URL;
const isLocalDevelopment = ['localhost', '127.0.0.1'].includes(window.location.hostname);
const API_BASE_URL = (configuredApiBaseUrl || (isLocalDevelopment
    ? 'http://localhost:8080/api'
    : 'https://instaaid-backend.onrender.com/api')).replace(/\/+$/, '');

const Storage = {
    TOKEN_KEY: 'instaaid_token',
    USER_KEY: 'instaaid_user',

    getToken() {
        return localStorage.getItem(this.TOKEN_KEY);
    },

    setToken(token) {
        localStorage.setItem(this.TOKEN_KEY, token);
    },

    getUser() {
        const userStr = localStorage.getItem(this.USER_KEY);
        try {
            return userStr ? JSON.parse(userStr) : null;
        } catch (e) {
            return null;
        }
    },

    setUser(user) {
        localStorage.setItem(this.USER_KEY, JSON.stringify(user));
    },

    clearAuth() {
        localStorage.removeItem(this.TOKEN_KEY);
        localStorage.removeItem(this.USER_KEY);
    },

    isAuthenticated() {
        return !!this.getToken();
    }
};

const Api = {
    async request(endpoint, options = {}) {
        const url = `${API_BASE_URL}${endpoint}`;
        const headers = {
            'Content-Type': 'application/json',
            ...(options.headers || {})
        };

        const token = Storage.getToken();
        if (token) {
            headers['Authorization'] = `Bearer ${token}`;
        }

        try {
            const response = await fetch(url, {
                ...options,
                headers
            });

            const data = await response.json().catch(() => null);

            if (response.status === 401) {
                // Token expired or unauthorized
                Storage.clearAuth();
                if (!window.location.pathname.includes('login.html')) {
                    window.location.href = 'login.html?expired=true';
                }
                throw new Error(data?.message || 'Session expired. Please log in again.');
            }

            if (!response.ok) {
                const errorMessage = data?.message || `Request failed with status ${response.status}`;
                throw new Error(errorMessage);
            }

            return data;
        } catch (error) {
            console.error(`API Error [${endpoint}]:`, error);
            throw error;
        }
    },

    get(endpoint) {
        return this.request(endpoint, { method: 'GET' });
    },

    post(endpoint, body) {
        return this.request(endpoint, {
            method: 'POST',
            body: JSON.stringify(body)
        });
    },

    put(endpoint, body) {
        return this.request(endpoint, {
            method: 'PUT',
            body: JSON.stringify(body)
        });
    },

    delete(endpoint) {
        return this.request(endpoint, { method: 'DELETE' });
    }
};

function getDashboardUrlForRole(role) {
    switch ((role || '').toUpperCase()) {
        case 'PATIENT': return 'patient-dashboard.html';
        case 'DOCTOR': return 'doctor-dashboard.html';
        case 'NURSE': return 'nurse-dashboard.html';
        case 'PHARMACY': return 'pharmacy-dashboard.html';
        case 'AMBULANCE': return 'ambulance-dashboard.html';
        case 'CAREGIVER': return 'caregiver-dashboard.html';
        case 'ADMIN': return 'admin-dashboard.html';
        default: return 'patient-dashboard.html';
    }
}

function showToast(message, type = 'info') {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = document.createElement('div');
        container.id = 'toast-container';
        document.body.appendChild(container);
    }

    const toast = document.createElement('div');
    const bgClass = type === 'success' ? 'bg-success text-white' :
                    type === 'error' ? 'bg-danger text-white' :
                    type === 'warning' ? 'bg-warning text-dark' : 'bg-primary text-white';

    toast.className = `toast align-items-center ${bgClass} border-0 show shadow mb-2`;
    toast.role = 'alert';
    toast.innerHTML = `
        <div class="d-flex">
            <div class="toast-body fw-medium">${message}</div>
            <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
        </div>
    `;

    container.appendChild(toast);
    setTimeout(() => {
        toast.classList.remove('show');
        setTimeout(() => toast.remove(), 400);
    }, 4000);
}

function checkAuth(requiredRole = null) {
    if (!Storage.isAuthenticated()) {
        window.location.href = 'login.html';
        return null;
    }
    const user = Storage.getUser();
    if (requiredRole && user?.role !== requiredRole && user?.role !== 'ADMIN') {
        showToast('Unauthorized access to this section', 'error');
        setTimeout(() => {
            window.location.href = getDashboardUrlForRole(user?.role);
        }, 1500);
        return null;
    }
    return user;
}

function logout() {
    Storage.clearAuth();
    window.location.href = 'login.html';
}
