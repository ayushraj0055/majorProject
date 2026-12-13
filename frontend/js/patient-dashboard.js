document.addEventListener('DOMContentLoaded', () => {
    const user = Storage.getUser();
    const greeting = document.querySelector('.main-panel h2');
    if (user?.fullName && greeting) {
        greeting.textContent = `Hello, ${user.fullName}`;
    }

    const matchForm = document.getElementById('matching-form');
    const bookingForm = document.getElementById('booking-form');
    const bookingSection = document.getElementById('booking-section');
    const cancelBooking = document.getElementById('cancel-booking');
    const results = document.getElementById('matching-results');
    const status = document.getElementById('matching-status');
    const serviceTypeInput = document.getElementById('match-service-type');
    const specializationInput = document.getElementById('match-specialization');

    if (!matchForm || !bookingForm) return;

    const specializations = {
        DOCTOR: ['Cardiology', 'Internal Medicine'],
        HOME_NURSE: ['Post-operative Care', 'Elderly Care'],
        AMBULANCE: ['Emergency Assistance', 'Standard Transfer', 'ICU Support']
    };

    function updateSpecializations() {
        if (!specializationInput) return;
        const options = specializations[serviceTypeInput.value] || [];
        specializationInput.innerHTML = '<option value="">Choose specialization</option>'
            + options.map((option) => `<option value="${option}">${option}</option>`).join('');
    }

    serviceTypeInput?.addEventListener('change', updateSpecializations);
    updateSpecializations();

    const toolTitle = document.getElementById('patient-tool-title');
    const toolMessage = document.getElementById('patient-tool-message');
    const toolMessages = {
        profile: ['Profile', 'Your account profile and care preferences will appear here.'],
        medicines: ['Medicines', 'Prescription upload and medicine ordering will appear here.'],
        care: ['Care plan', 'Your active care plans, reminders, and tasks will appear here.'],
        caregivers: ['Family caregivers', 'Authorized family members and permissions will appear here.'],
        settings: ['Settings', 'Notification, privacy, and account settings will appear here.']
    };

    document.querySelectorAll('[data-dashboard-action]').forEach((link) => {
        link.addEventListener('click', (event) => {
            event.preventDefault();
            document.querySelectorAll('[data-dashboard-action]').forEach((item) => item.classList.remove('active'));
            link.classList.add('active');
            const action = link.dataset.dashboardAction;
            if (action === 'logout') {
                logout();
                return;
            }
            if (action === 'overview') {
                document.getElementById('overview-section').scrollIntoView({ behavior: 'smooth', block: 'start' });
                return;
            }
            if (action === 'matching') {
                document.getElementById('matching-section').scrollIntoView({ behavior: 'smooth', block: 'start' });
                return;
            }
            if (action === 'appointments') {
                document.getElementById('appointments-section').scrollIntoView({ behavior: 'smooth', block: 'start' });
                return;
            }
            const message = toolMessages[action];
            if (message && toolTitle && toolMessage) {
                toolTitle.textContent = message[0];
                toolMessage.textContent = message[1];
                document.getElementById('patient-tools-section').scrollIntoView({ behavior: 'smooth', block: 'start' });
            }
        });
    });

    const cityInput = document.getElementById('match-city');
    if (cityInput) {
        cityInput.value = user?.city || cityInput.value || 'Karachi';
    }

    document.querySelectorAll('[data-service-shortcut]').forEach((button) => {
        button.addEventListener('click', () => {
            document.getElementById('match-service-type').value = button.dataset.serviceShortcut;
            document.getElementById('matching-section').scrollIntoView({ behavior: 'smooth', block: 'start' });
            if (button.dataset.serviceShortcut === 'PHARMACY' || button.dataset.serviceShortcut === 'AMBULANCE') {
                status.textContent = `${button.textContent.trim()} is part of the next module. Choose a provider service above to search now.`;
            }
            cityInput?.focus();
        });
    });

    loadAppointments();

    matchForm.addEventListener('submit', async (event) => {
        event.preventDefault();
        status.textContent = 'Finding verified providers near you...';
        results.innerHTML = '';

        const request = {
            serviceType: document.getElementById('match-service-type').value,
            city: document.getElementById('match-city').value.trim() || 'Karachi',
            specialization: document.getElementById('match-specialization').value.trim(),
            patientLatitude: null,
            patientLongitude: null,
            maxDistanceKm: 50
        };

        try {
            const response = await Api.post('/matching/search', request);
            const matches = response.data || [];
            status.textContent = matches.length
                ? `${matches.length} provider${matches.length === 1 ? '' : 's'} matched. Results are ranked by fit, availability, and distance.`
                : 'No verified providers matched these filters.';
            renderMatches(matches);
        } catch (error) {
            status.textContent = error.message || 'Unable to search providers. Check that the backend is running.';
        }
    });

    bookingForm.addEventListener('submit', async (event) => {
        event.preventDefault();
        if (!Storage.isAuthenticated()) {
            showToast('Please sign in before confirming a booking.', 'warning');
            window.location.href = 'login.html';
            return;
        }

        const submitButton = bookingForm.querySelector('button[type="submit"]');
        const originalText = submitButton.textContent;
        submitButton.disabled = true;
        submitButton.textContent = 'Booking...';

        const selectedProvider = results.querySelector('[data-selected-provider="true"]');
        const request = {
            providerId: Number(document.getElementById('booking-provider-id').value),
            serviceType: document.getElementById('booking-service-type').value,
            scheduledDate: document.getElementById('booking-date').value,
            scheduledTime: document.getElementById('booking-time').value,
            durationHours: Number(document.getElementById('booking-duration').value),
            notes: document.getElementById('booking-notes').value.trim(),
            patientAddress: user?.address || null,
            patientLatitude: user?.latitude || null,
            patientLongitude: user?.longitude || null,
            serviceName: selectedProvider?.dataset.specialization || null,
            totalFee: selectedProvider?.dataset.hourlyRate ? Number(selectedProvider.dataset.hourlyRate) : null
        };

        try {
            const response = await Api.post('/patient/bookings', request);
            showToast(`Booking ${response.data.bookingReference} confirmed.`, 'success');
            bookingForm.reset();
            bookingSection.classList.add('d-none');
            await loadAppointments();
        } catch (error) {
            showToast(error.message || 'Unable to create booking.', 'error');
        } finally {
            submitButton.disabled = false;
            submitButton.textContent = originalText;
        }
    });

    cancelBooking.addEventListener('click', () => bookingSection.classList.add('d-none'));

    function renderMatches(matches) {
        results.innerHTML = matches.map((provider) => `
            <div class="col-lg-6">
                <article class="match-card">
                    <div class="d-flex justify-content-between gap-2">
                        <div>
                            <h5 class="mb-1">${escapeHtml(provider.providerName)}</h5>
                            <div class="text-muted small">${escapeHtml(provider.specialization || provider.serviceType)}</div>
                        </div>
                        <span class="match-score">${Number(provider.matchScore || 0).toFixed(0)} fit</span>
                    </div>
                    <div class="d-flex flex-wrap gap-2 my-3 small">
                        <span class="status-pill success">${provider.available ? 'Available' : 'Busy'}</span>
                        <span class="text-muted">${Number(provider.distanceKm || 0).toFixed(1)} km away</span>
                        <span class="text-muted">${Number(provider.rating || 0).toFixed(1)}/5</span>
                    </div>
                    <p class="small text-muted mb-3">${escapeHtml(provider.explanation || 'Verified provider matched to your request.')}</p>
                    <button type="button" class="btn btn-outline-primary w-100 select-provider"
                        data-provider-id="${provider.providerId}"
                        data-provider-name="${escapeHtml(provider.providerName)}"
                        data-service-type="${escapeHtml(provider.serviceType)}"
                        data-specialization="${escapeHtml(provider.specialization || '')}"
                        data-hourly-rate="${provider.hourlyRate || ''}">
                        Select provider
                    </button>
                </article>
            </div>
        `).join('');

        results.querySelectorAll('.select-provider').forEach((button) => {
            button.addEventListener('click', () => {
                results.querySelectorAll('[data-selected-provider="true"]').forEach((item) => {
                    item.removeAttribute('data-selected-provider');
                });
                button.setAttribute('data-selected-provider', 'true');
                document.getElementById('booking-provider-id').value = button.dataset.providerId;
                document.getElementById('booking-service-type').value = button.dataset.serviceType;
                document.getElementById('selected-provider').textContent = `${button.dataset.providerName} · ${button.dataset.specialization || button.dataset.serviceType}`;
                bookingSection.classList.remove('d-none');
                bookingSection.scrollIntoView({ behavior: 'smooth', block: 'start' });
            });
        });
    }

    async function loadAppointments() {
        const appointmentList = document.getElementById('appointments-list');
        if (!appointmentList || !Storage.isAuthenticated()) return;

        try {
            const response = await Api.get('/patient/bookings');
            const bookings = response.data || [];
            appointmentList.innerHTML = bookings.length ? bookings.map((booking) => `
                <div class="list-group-item px-0 d-flex justify-content-between align-items-center gap-3">
                    <div>
                        <strong>${escapeHtml(booking.provider?.user?.fullName || 'Healthcare provider')}</strong>
                        <div class="text-muted small">${escapeHtml(booking.serviceName || booking.serviceType)} · ${booking.scheduledDate} at ${booking.scheduledTime}</div>
                        <div class="text-muted small">Reference: ${escapeHtml(booking.bookingReference)}</div>
                    </div>
                    <span class="badge bg-success-subtle text-success">${escapeHtml(booking.status)}</span>
                </div>
            `).join('') : '<div class="text-muted small">No bookings yet. Find a provider above to schedule care.</div>';
        } catch (error) {
            appointmentList.innerHTML = '<div class="text-muted small">Appointments are unavailable right now.</div>';
        }
    }

    function escapeHtml(value) {
        return String(value ?? '').replace(/[&<>'"]/g, (character) => ({
            '&': '&amp;', '<': '&lt;', '>': '&gt;', "'": '&#39;', '"': '&quot;'
        }[character]));
    }
});
