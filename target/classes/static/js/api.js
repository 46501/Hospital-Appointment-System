const API_BASE = '/api';

async function fetchJSON(url, options = {}) {
    const response = await fetch(`${API_BASE}${url}`, {
        ...options,
        headers: {
            'Content-Type': 'application/json',
            ...(options.headers || {})
        }
    });
    if (!response.ok) {
        let msg = 'API Error';
        try {
            const errData = await response.json();
            msg = errData.message || msg;
        } catch(e) {}
        throw new Error(msg);
    }
    // Return null if no content
    if(response.status === 204) return null;
    return response.json();
}

const API = {
    patients: {
        getAll: () => fetchJSON('/patients'),
        create: (data) => fetchJSON('/patients', { method: 'POST', body: JSON.stringify(data) })
    },
    doctors: {
        getAll: () => fetchJSON('/doctors')
    },
    appointments: {
        getAll: () => fetchJSON('/appointments'),
        book: (data) => fetchJSON('/appointments', { method: 'POST', body: JSON.stringify(data) }),
        updateStatus: (id, status) => fetchJSON(`/appointments/${id}/status`, { method: 'PUT', body: JSON.stringify({status}) })
    },
    dsa: {
        getEmergencyQueue: () => fetchJSON('/dsa/emergency-queue'),
        getNormalQueue: () => fetchJSON('/dsa/normal-queue'),
        getHistoryStack: () => fetchJSON('/dsa/cancelled-history'),
        getSortedDoctors: (by, desc) => fetchJSON(`/dsa/doctors/sorted?by=${by}&desc=${desc}`),
        getSortedAppointments: (by, desc) => fetchJSON(`/dsa/appointments/sorted?by=${by}&desc=${desc}`),
        getShortestPath: (start, end) => fetchJSON(`/dsa/graph/shortest-path?start=${start}&end=${end}`)
    }
};

function formatDate(dateString) {
    return new Date(dateString).toLocaleDateString();
}

function getPriorityBadge(priority) {
    let cls = priority.toLowerCase().replace('_', '-');
    if (cls === 'critical-emergency') cls = 'critical';
    if (cls === 'high-priority') cls = 'high';
    return `<span class="badge ${cls}">${priority.replace('_', ' ')}</span>`;
}

function getStatusBadge(status) {
    return `<span class="badge ${status.toLowerCase()}">${status}</span>`;
}
