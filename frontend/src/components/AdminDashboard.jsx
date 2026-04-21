function AdminDashboard({user, allUsers, setAllUsers, handleUpdateRole, handleDeleteUser, handleCreateUser, newFirstName, setNewFirstName, newLastName, setNewLastName, newEmail, setNewEmail, newPassword, setNewPassword, newRole,  setNewRole}) {

    return (
      <div className="dashboard-section">
          <h3 className="section-title">Admin Dashboard</h3>

          <div className="admin-form-block">
              <h4 className="subsection-title">Create User</h4>

              <form className="form-stack" onSubmit={handleCreateUser}>
                  <input
                      className="text-input"
                      type="text"
                      placeholder="First Name"
                      value={newFirstName}
                      onChange={(e) => setNewFirstName(e.target.value)}
                  />

                  <input
                      className="text-input"
                      type="text"
                      placeholder="Last Name"
                      value={newLastName}
                      onChange={(e) => setNewLastName(e.target.value)}
                  />

                  <input
                      className="text-input"
                      type="email"
                      placeholder="Email"
                      value={newEmail}
                      onChange={(e) => setNewEmail(e.target.value)}
                  />

                  <input
                      className="text-input"
                      type="password"
                      placeholder="Password"
                      value={newPassword}
                      onChange={(e) => setNewPassword(e.target.value)}
                  />

                  <select className="text-input" value={newRole} onChange={(e) => setNewRole(e.target.value)}>
                      <option value="EMPLOYEE">EMPLOYEE</option>
                      <option value="MANAGER">MANAGER</option>
                      <option value="ADMIN">ADMIN</option>
                  </select>

                  <button className="primary-button" type="submit" disabled={!newFirstName.trim() || !newLastName.trim() || !newEmail.trim() || !newPassword.trim()}>Create User</button>
              </form>
          </div>

          <h4 className="subsection-title">All Users</h4>

          <div className="record-list">
              {allUsers.length === 0 ? (
                  <p className="empty-state">No users found.</p>
              ) : (
                  allUsers.map((u) => (
                      <div key={u.id} className="record-card">
                        <div className="record-grid">
                            <p><strong>Name:</strong> {u.firstName} {u.lastName}</p>
                            <p><strong>Email:</strong>{u.email}</p>
                        </div>

                          <div className="action-row">

                              {u.id !== user.id && (
                                  <select
                                      className="role-select"
                                      value={u.role}
                                      onChange={(e) => {
                                          const updatedUsers = allUsers.map((userItem) =>
                                              userItem.id === u.id
                                                  ? { ...userItem, role: e.target.value }
                                                  : userItem
                                          );
                                          setAllUsers(updatedUsers);
                                      }}
                                  >
                                      <option value="EMPLOYEE">EMPLOYEE</option>
                                      <option value="MANAGER">MANAGER</option>
                                      <option value="ADMIN">ADMIN</option>
                                  </select>
                              )}
                              {u.id !== user.id && (
                                  <button className="primary-button" onClick={() => handleUpdateRole(u.id, u.role)}>Update Role</button>
                              )}
                              {u.id !== user.id && (
                                  <button className="danger-button" onClick={() => handleDeleteUser(u.id)}>Delete User</button>
                              )}
                          </div>
                      </div>
                  ))
              )}
          </div>
      </div>
    );

}

export default AdminDashboard;