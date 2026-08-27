import React, { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { patientAPI, PatientDTO } from '../api/patientAPI'
import { FaPlus, FaEdit, FaTrash, FaVial } from 'react-icons/fa'

function Dashboard() {
  const [patients, setPatients] = useState<PatientDTO[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    fetchPatients()
  }, [])

  const fetchPatients = async () => {
    try {
      const response = await patientAPI.getPatients()
      setPatients(response.data)
    } catch (err: any) {
      setError('Failed to load patients')
    } finally {
      setLoading(false)
    }
  }

  const deletePatient = async (id: number | undefined) => {
    if (id && window.confirm('Are you sure?')) {
      try {
        await patientAPI.deletePatient(id)
        setPatients(patients.filter((p) => p.id !== id))
      } catch (err) {
        setError('Failed to delete patient')
      }
    }
  }

  if (loading) return <div className="text-center py-10">Loading...</div>

  return (
    <div className="min-h-screen bg-gray-100 p-6">
      <div className="max-w-6xl mx-auto">
        <div className="flex justify-between items-center mb-6">
          <h1 className="text-4xl font-bold text-gray-800">Patient Dashboard</h1>
          <Link
            to="/patients/new"
            className="bg-blue-500 hover:bg-blue-600 text-white font-bold py-2 px-4 rounded-lg flex items-center gap-2"
          >
            <FaPlus /> Add Patient
          </Link>
        </div>
        {error && <div className="bg-red-100 text-red-700 p-4 rounded mb-4">{error}</div>}
        <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
          {patients.map((patient) => (
            <div key={patient.id} className="bg-white rounded-lg shadow-lg p-6 hover:shadow-xl transition">
              <h3 className="text-xl font-bold text-gray-800 mb-2">{patient.patientName}</h3>
              <p className="text-gray-600 mb-1">Age: {patient.age}</p>
              <p className="text-gray-600 mb-1">Gender: {patient.gender}</p>
              <p className="text-gray-600 mb-4">Weight: {patient.weight} kg</p>
              <div className="flex gap-2">
                <Link
                  to={`/patients/${patient.id}/assessment`}
                  className="flex-1 bg-green-500 hover:bg-green-600 text-white font-bold py-2 px-3 rounded flex items-center justify-center gap-2"
                >
                  <FaVial /> Risk Assessment
                </Link>
                <button
                  onClick={() => deletePatient(patient.id)}
                  className="bg-red-500 hover:bg-red-600 text-white font-bold py-2 px-3 rounded"
                >
                  <FaTrash />
                </button>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}

export default Dashboard
