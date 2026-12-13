document.addEventListener('DOMContentLoaded', async () => {
    const user = Storage.getUser();
    const name = document.getElementById('provider-name');
    const list = document.getElementById('provider-bookings');
    const count = document.getElementById('visit-count');

    if (!Storage.isAuthenticated()) {
        window.location.href = 'login.html';
        return;
    }

    if (user?.fullName && name) {
        name.textContent = `Welcome, ${user.fullName}. Manage your patient visits and care queue.`;
    }

    document.getElementById('logout-button')?.addEventListener('click', logout);

    try {
        const response = await Api.get(user?.role === 'NURSE' ? '/nurse/bookings' : '/doctor/bookings');
        const bookings = response.data || [];
        if (count) count.textContent = bookings.length;
        list.innerHTML = bookings.length ? bookings.map((booking) => `
            <div class="list-group-item px-0 py-3 d-flex justify-content-between align-items-center gap-3">
                <div>
                    <strong>${escapeHtml(booking.patient?.fullName || 'Patient')}</strong>
                    <div class="text-muted small">${escapeHtml(booking.serviceName || booking.serviceType)} · ${booking.scheduledDate} at ${booking.scheduledTime}</div>
                    <div class="text-muted small">Reference: ${escapeHtml(booking.bookingReference)}</div>
                </div>
                <span class="badge bg-primary-subtle text-primary">${escapeHtml(booking.status)}</span>
            </div>
        `).join('') : '<div class="text-muted py-3">No appointments assigned yet.</div>';
    } catch (error) {
        list.innerHTML = `<div class="text-danger py-3">${escapeHtml(error.message || 'Unable to load provider bookings.')}</div>`;
    }

    function escapeHtml(value) {
        return String(value ?? '').replace(/[&<>'"]/g, (character) => ({
            '&': '&amp;', '<': '&lt;', '>': '&gt;', "'": '&#39;', '"': '&quot;'
        }[character]));
    }
});
