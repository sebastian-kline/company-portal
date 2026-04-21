function ManagerDashboard({allPtoRequests, handleApprovePto, handleDenyPto}) {

    return (
      <div className="dashboard-section">
          <h3 className="section-title">Manager Dashboard</h3>
          <h4 className="subsection-title">All PTO Requests</h4>

          <div className="record-list">
              {allPtoRequests.length === 0 ? (
                  <p className="empty-state">No PTO requests found.</p>
              ) : (
                  allPtoRequests.map((pto) => (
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

                          {pto.status === 'PENDING' && (
                              <div className="action-row">
                                  <button className="primary-button" onClick={() => handleApprovePto(pto.id)}>Approve</button>
                                  <button className="danger-button" onClick={() => handleDenyPto(pto.id)}>Deny</button>
                              </div>
                          )}
                      </div>
                  ))
              )}
          </div>
      </div>
    );

}

export default ManagerDashboard;