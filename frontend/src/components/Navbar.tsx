import React from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuthStore } from '../store/authStore'
import { FaSignOutAlt, FaHome } from 'react-icons/fa'

function Navbar() {
  const { user, logout, isAuthenticated } = useAuthStore()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  return (
    <nav className="bg-gradient-to-r from-blue-600 to-purple-600 text-white p-4 shadow-lg">
      <div className="max-w-6xl mx-auto flex justify-between items-center">
        <Link to="/" className="text-2xl font-bold flex items-center gap-2">
          <FaHome /> Disease Risk Estimator
        </Link>
        <div className="flex items-center gap-4">
          {isAuthenticated() && (
            <>
              <span className="text-sm">Welcome, {user?.firstName}!</span>
              <button
                onClick={handleLogout}
                className="bg-red-500 hover:bg-red-600 font-bold py-2 px-4 rounded flex items-center gap-2"
              >
                <FaSignOutAlt /> Logout
              </button>
            </>
          )}
        </div>
      </div>
    </nav>
  )
}

export default Navbar
