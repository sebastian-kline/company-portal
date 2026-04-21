import {useEffect, useState} from "react";
import './App.css';
import Login from './components/Login.jsx';
import EmployeeDashboard from "./components/EmployeeDashboard.jsx";
import ManagerDashboard from "./components/ManagerDashboard.jsx";
import AdminDashboard from "./components/AdminDashboard.jsx";

function App() {

    // Store email and password - useState means it can be changed from default (when user types in email it changes from '' to whatever the user typed in)
    const [email, setEmail] = useState(''); // Blank string by default
    const [password, setPassword] = useState('');

    // Stores user object
    const [user, setUser] = useState(null); // null by default

    // Stores messages for errors/success
    const [error, setError] = useState(null);
    const [success, setSuccess] = useState(null);

    // PTO form state
    const [startDate, setStartDate] = useState('');
    const [endDate, setEndDate] = useState('');
    const [reason, setReason] = useState('');

    // PTO requests state
    const [ptoRequests, setPtoRequests] = useState([]);
    const [allPtoRequests, setAllPtoRequests] = useState([]);

    // Admin Panel User holder
    const [allUsers, setAllUsers] = useState([]);

    // Admin Panel new user holders
    const [newFirstName, setNewFirstName] = useState('');
    const [newLastName, setNewLastName] = useState('');
    const [newEmail, setNewEmail] = useState('');
    const [newPassword, setNewPassword] = useState('');
    const [newRole, setNewRole] = useState('EMPLOYEE');

    // Login logic
    const handleLogin = async (e) => {
        e.preventDefault();
        setError(''); // Resets error field
        setSuccess(''); // Resets success field

        const response = await fetch('http://localhost:8080/auth/login', { // Make an HTTP request
            method: 'POST',
            headers: {
                'Content-Type': 'application/json', // Tells backend its sending in JSON
            },
            body: JSON.stringify({ // Turns JS object into real JSON text
                email: email,
                password: password
            }),
        });

        if (!response.ok) { // If login failed...
            setError('Invalid email or password');
            return;
        }

        const data = await response.json(); // Holds whatever /auth/login returns

        // Saves data in browser storage to survive page refreshes (allows for use in API calls)
        localStorage.setItem('token', data.token);
        localStorage.setItem('role', data.role);

        await fetchCurrentUser(); // Gets current user and saves into state (fetchCurrentUser method handles saving into state)

        console.log(data); // Check response in console code

        setSuccess("Login successful!");

    }

    // Find the user logging in logic
    const fetchCurrentUser = async () => {
        const token = localStorage.getItem('token'); // Gets the saved JWT token

        if (!token) {
            return;
        }

        const response = await fetch('http://localhost:8080/users/me', {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`, // Sends the JWT token in the header
            },
        });

        if (!response.ok) {
            localStorage.removeItem('token');
            localStorage.removeItem('role');
            setUser(null);
            return;
        }

        const data = await response.json();
        setUser(data); // Stores the returned user in React state

        if (data.role === 'EMPLOYEE') {
            await fetchPtoRequests(data.id); // Uses data.id since state update is not immediate
        }

        if (data.role === 'MANAGER' || data.role === 'ADMIN') {
            await fetchAllPtoRequests(); // Get ALL pto requests if user is manager or admin only
        }

        if (data.role === 'ADMIN') {
            await fetchAllUsers();
        }

    }

    // Logout logic
    const handleLogout = () => {
        setError('');
        setSuccess('');

        // Remove saved auth info
        localStorage.removeItem('token');
        localStorage.removeItem('role');

        // Resets React state
        setUser(null);
    };

    // Submit PTO logic
    const handlePtoSubmit = async (e) => {
        e.preventDefault();

        if (!startDate || !endDate || !reason.trim()) {
            setError('Please fill out all fields before submitting.');
            setSuccess('');
            return;
        }

        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/pto/${user.id}`, {
           method: 'POST',
           headers: {
               'Content-Type': 'application/json',
               Authorization: `Bearer ${token}`,
           },
            body: JSON.stringify({
                startDate,
                endDate,
                reason,
            }),
        });

        if (!response.ok) {
            setError('Failed to create PTO request');
            setSuccess('');
            return;
        }

        setSuccess('PTO request submitted!');
        setStartDate('');
        setEndDate('');
        setReason('');
        setError('');

        await fetchPtoRequests(user.id); // Uses user.id since user id is in state from logging in previously

    };

    // View submitted PTO requests logic
    const fetchPtoRequests = async (userId) => {
        setError('');
        setSuccess('');
        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/pto/${userId}`, {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`,
            },
        });

        const data = await response.json();
        setPtoRequests(data);

    };

    // View all PTO requests logic
    const fetchAllPtoRequests = async () => {
        setError('');
        setSuccess('');
        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/pto/all`, {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`,
            },
        });

        const data = await response.json();
        setAllPtoRequests(data);

    };

    // Approve PTO request logic
    const handleApprovePto = async (ptoId) => {
        setError('');
        setSuccess('');
        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/pto/${ptoId}/approve`, {
            method: 'PUT',
            headers: {
                Authorization: `Bearer ${token}`,
            },
        });

        if (!response.ok) {
            setError('Failed to approve PTO request');
            return;
        }

        await fetchAllPtoRequests();

    };

    // Deny PTO request logic
    const handleDenyPto = async (ptoId) => {
        setError('');
        setSuccess('');
        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/pto/${ptoId}/deny`, {
            method: 'PUT',
            headers: {
                Authorization: `Bearer ${token}`,
            },
        });

        if (!response.ok) {
            setError('Failed to deny PTO request');
            return;
        }

        await fetchAllPtoRequests();

    };

    // Get all users logic - Admin Panel
    const fetchAllUsers = async () => {
        setError('');
        setSuccess('');
        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/users`, {
            method: 'GET',
            headers: {
                Authorization: `Bearer ${token}`,
            },
        });

        const data = await response.json();
        setAllUsers(data);
    }

    // Update role logic - Admin Panel
    const handleUpdateRole = async (userId, newRole) => {
        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/users/${userId}/role`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token},`
            },
        body: JSON.stringify(newRole),
        });

        if (!response.ok) {
            setError('Failed to update role');
            return;
        }

        await fetchAllUsers();

        setSuccess('Role updated successfully!');

    }

    // Delete User logic
    const handleDeleteUser = async (userId) => {
        setError('');
        setSuccess('');
        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/users/${userId}`, {
           method: 'DELETE',
           headers: {
               Authorization : `Bearer ${token}`,
           },
        });

        if (!response.ok) {
            setError('Failed to delete user');
            return;
        }

        setSuccess('User deleted successfully!')
        await fetchAllUsers();

    }

    // Create User logic
    const handleCreateUser = async (e) => {
        e.preventDefault();
        setError('');
        setSuccess('');

        if(!newFirstName.trim() || !newLastName.trim() || !newEmail.trim() || !newPassword.trim() || !newEmail.includes('@')) {
            setError('Please fill out all fields correctly.');
            setSuccess('');
            return;
        }

        const token = localStorage.getItem('token');

        const response = await fetch(`http://localhost:8080/users`,{
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Bearer ${token}`,
            },
            body: JSON.stringify({
                firstName: newFirstName,
                lastName: newLastName,
                email: newEmail,
                password: newPassword,
                role: newRole,
            }),
        });

        if (response.status === 409) {
            setError('That email is already in use.');
            setSuccess('');
            return;
        }

        if (!response.ok) {
            const message = await response.text();
            setError(message || 'Failed to create new user');
            setSuccess('');
            return;
        }

        setSuccess('User created successfully!');
        setError('');
        setNewFirstName('');
        setNewLastName('');
        setNewEmail('');
        setNewPassword('');
        setNewRole('EMPLOYEE');

        await fetchAllUsers();
    }

    // Keeps user logged in after refresh
    useEffect(() => {
        const token = localStorage.getItem('token');

        if (token) {
            fetchCurrentUser();
        }
    }, []);


  return (

      <div className="app-shell">
          <div className="app-container">
              <header className="app-header">
                  <div>
                      <h1 className="app-title">Company Portal</h1>
                      <p className="app-subtitle">Internal employee management system</p>
                  </div>

                  {user && (
                      <button className="secondary-button" onClick={handleLogout}>Logout</button>
                  )}
              </header>

              {!user && (
                  <div className="panel">
                      <Login
                          email={email}
                          setEmail={setEmail}
                          password={password}
                          setPassword={setPassword}
                          handleLogin={handleLogin}
                      />
                  </div>
              )}

              {error && <p className="message error-message">{error}</p>}
              {success && <p className="message success-message">{success}</p>}

              {user && (
                  <div className="panel user-summary">
                      <h2 className="welcome-text">Welcome, {user.firstName}</h2>
                      <div className="user-meta">
                          <span><strong>Email:</strong> {user.email}</span>
                          <br />
                          <span><strong>Role:</strong> {user.role}</span>
                      </div>
                  </div>
              )}

              {user?.role === 'EMPLOYEE' && (
                  <div className="panel">
                      <EmployeeDashboard
                          startDate={startDate}
                          setStartDate={setStartDate}
                          endDate={endDate}
                          setEndDate={setEndDate}
                          reason={reason}
                          setReason={setReason}
                          handlePtoSubmit={handlePtoSubmit}
                          ptoRequests={ptoRequests}
                      />
                  </div>
              )}

              {user?.role === 'MANAGER' && (
                  <div className="panel">
                      <ManagerDashboard
                          allPtoRequests={allPtoRequests}
                          handleApprovePto={handleApprovePto}
                          handleDenyPto={handleDenyPto}
                      />
                  </div>
              )}

              {user?.role === 'ADMIN' && (
                  <AdminDashboard
                      user={user}
                      allUsers={allUsers}
                      setAllUsers={setAllUsers}
                      handleUpdateRole={handleUpdateRole}
                      handleDeleteUser={handleDeleteUser}
                      handleCreateUser={handleCreateUser}
                      newFirstName={newFirstName}
                      setNewFirstName={setNewFirstName}
                      newLastName={newLastName}
                      setNewLastName={setNewLastName}
                      newEmail={newEmail}
                      setNewEmail={setNewEmail}
                      newPassword={newPassword}
                      setNewPassword={setNewPassword}
                      newRole={newRole}
                      setNewRole={setNewRole}
                  />
              )}
          </div>
      </div>
  );
}

export default App;