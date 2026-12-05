
import { useState } from 'react'
import './App.css'
const API_BASE_URL =
  import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080'

interface Claim {
  id: number
  claimNumber: string
  status: string
  createdAt: string
}

function App() {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [message, setMessage] = useState('')
  const [loggedIn, setLoggedIn] = useState(false)
  const [claims, setClaims] = useState<Claim[]>([])
  const [loading, setLoading] = useState(false)

  const handleLogin = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault()
    setMessage('Logging in...')

    try {
      const response = await fetch(`${API_BASE_URL}/api/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        credentials: 'include',
        body: JSON.stringify({ username, password }),
      })

      const data = await response.json()

      if (!response.ok) {
        setMessage(data.message || 'Invalid username or password')
        return
      }

      setLoading(true)

      const claimsResponse = await fetch(`${API_BASE_URL}/api/claims`, {
        method: 'GET',
        credentials: 'include',
      })

      if (!claimsResponse.ok) {
        setMessage('Login successful, but unable to load claims.')
        return
      }

      const claimsData: Claim[] = await claimsResponse.json()
      setClaims(claimsData)
      setLoggedIn(true)
      setMessage('')
    } catch {
      setMessage('Unable to connect to server. Please try again.')
    } finally {
      setLoading(false)
    }
  }

  if (loggedIn) {
    return (
      <div className="dashboard">
        <header className="dashboard-header">
          <h1>ClaimFlow</h1>
          <span>Claims Management System</span>
        </header>

        <main className="dashboard-content">
          <h2>Welcome, {username}!</h2>
          <p className="dashboard-subtitle">
            Here is an overview of your company's claims.
          </p>

          <div className="stats-card">
            <h3>Total Claims</h3>
            <p>{claims.length}</p>
          </div>

          <section className="claims-section">
            <h2>Claims</h2>

            {claims.length === 0 ? (
              <div className="empty-state">
                <h3>No claims found</h3>
                <p>There are currently no claims available.</p>
              </div>
            ) : (
              <div className="table-wrapper">
                <table>
                  <thead>
                    <tr>
                      <th>Claim Number</th>
                      <th>Status</th>
                      <th>Created At</th>
                    </tr>
                  </thead>
                  <tbody>
                    {claims.map((claim) => (
                      <tr key={claim.id}>
                        <td>{claim.claimNumber}</td>
                        <td>{claim.status}</td>
                        <td>{claim.createdAt}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </section>
        </main>
      </div>
    )
  }

  return (
    <div className="login-container">
      <div className="login-card">
        <div className="brand">
          <h1>ClaimFlow</h1>
          <p>Claims Management System</p>
        </div>

        <h2>Welcome Back</h2>
        <p className="subtitle">Sign in to access your account</p>

        <form onSubmit={handleLogin}>
          <label>Username</label>
          <input
            type="text"
            placeholder="Enter your username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />

          <label>Password</label>
          <input
            type="password"
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />

          <button type="submit" disabled={loading}>
            {loading ? 'Loading...' : 'Sign In'}
          </button>
        </form>

        {message && <p className="message">{message}</p>}

        <p className="footer-text">Secure Claims Management</p>
      </div>
    </div>
  )
}

export default App
