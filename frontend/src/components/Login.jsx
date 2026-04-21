function Login ({ email, setEmail, password, setPassword, handleLogin}) {
    return (

        <div className="login-section">
            <h2 className="section-title">Sign In</h2>
            <p className="section-description">Access the internal company portal.</p>

            <form className="form-stack" onSubmit={handleLogin}>
                <input
                    className="text-input"
                    type="email"
                    placeholder="Email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                />

                <input
                    className="text-input"
                    type="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                />

                <button className="primary-button" type="submit">Login</button>
            </form>

        </div>

    );
}

export default Login;