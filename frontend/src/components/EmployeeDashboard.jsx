function EmployeeDashboard ({startDate, setStartDate, endDate, setEndDate, reason, setReason, handlePtoSubmit, ptoRequests}) {

    return (
        <div className="dashboard-section">
            <h3 className="section-title">Employee Dashboard</h3>

            <form className="form-stack" onSubmit={handlePtoSubmit}>
                <input
                    className="text-input"
                    type="date"
                    value={startDate}
                    onChange={(e) => setStartDate(e.target.value)}
                />

                <input
                    className="text-input"
                    type="date"
                    value={endDate}
                    onChange={(e) => setEndDate(e.target.value)}
                />

                <input
                    className="text-input"
                    type="text"
                    placeholder="Reason"
                    value={reason}
                    onChange={(e) => setReason(e.target.value)}
                />

                <button className="primary-button" type="submit" disabled={!startDate || !endDate || !reason.trim()}>Submit PTO Request</button>
            </form>

            <h4 className="subsection-title">My PTO Requests</h4>

            <div className="record-list">
                {ptoRequests.length === 0 ? (
                    <p className="empty-state">No PTO requests submitted yet.</p>
                ) : (
                    ptoRequests.map((pto) => (
                        <div key={pto.id} className="record-card">
                            <div className="record-grid">
                                <p><strong>Start Date:</strong> {pto.startDate}</p>
                                <p><strong>End Date:</strong> {pto.endDate}</p>
                                <p><strong>Reason:</strong> {pto.reason}</p>
                                <p><strong>Status:</strong> <span className={`status-badge ${
                                    pto.status === 'APPROVED' 
                                        ? 'status-approved'
                                        : pto.status === 'DENIED'
                                        ? 'status-denied'
                                        : 'status-pending'
                                }`}
                                >
                                    {pto.status}</span></p>
                            </div>
                        </div>
                    ))
                )}
            </div>
        </div>
    );
}

export default EmployeeDashboard;