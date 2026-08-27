import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { patientAPI } from '../api/patientAPI'

function PatientForm() {
  const navigate = useNavigate()
  const [formData, setFormData] = useState({
    patientName: '',
    age: 0,
    gender: 'MALE',
    dateOfBirth: '',
    height: 0,
    weight: 0,
    bloodPressureSystolic: 120,
    bloodPressureDiastolic: 80,
    cholesterolLevel: 200,
    glucoseLevel: 100,
    smokingStatus: 'NEVER',
    alcoholConsumption: 'NONE',
    medicalHistory: '',
    familyHistory: '',
  })
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement | HTMLTextAreaElement>) => {
    const { name, value } = e.target
    setFormData((prev) => ({
      ...prev,
      [name]: isNaN(parseFloat(value)) ? value : parseFloat(value),
    }))
  }

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    setLoading(true)
    setError('')

    try {
      await patientAPI.createPatient(formData)
      navigate('/dashboard')
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to create patient')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="min-h-screen bg-gray-100 p-6">
      <div className="max-w-2xl mx-auto bg-white rounded-lg shadow-lg p-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-6">Add New Patient</h1>
        {error && <div className="bg-red-100 text-red-700 p-3 rounded mb-4">{error}</div>}
        <form onSubmit={handleSubmit} className="grid grid-cols-2 gap-4">
          <input type="text" name="patientName" placeholder="Patient Name" value={formData.patientName} onChange={handleChange} className="col-span-2 px-3 py-2 border rounded" required />
          <input type="number" name="age" placeholder="Age" value={formData.age} onChange={handleChange} className="px-3 py-2 border rounded" required />
          <select name="gender" value={formData.gender} onChange={handleChange} className="px-3 py-2 border rounded">
            <option value="MALE">Male</option>
            <option value="FEMALE">Female</option>
            <option value="OTHER">Other</option>
          </select>
          <input type="date" name="dateOfBirth" value={formData.dateOfBirth} onChange={handleChange} className="col-span-2 px-3 py-2 border rounded" required />
          <input type="number" name="height" placeholder="Height (cm)" value={formData.height} onChange={handleChange} className="px-3 py-2 border rounded" required />
          <input type="number" name="weight" placeholder="Weight (kg)" value={formData.weight} onChange={handleChange} className="px-3 py-2 border rounded" required />
          <input type="number" name="bloodPressureSystolic" placeholder="Systolic BP" value={formData.bloodPressureSystolic} onChange={handleChange} className="px-3 py-2 border rounded" required />
          <input type="number" name="bloodPressureDiastolic" placeholder="Diastolic BP" value={formData.bloodPressureDiastolic} onChange={handleChange} className="px-3 py-2 border rounded" required />
          <input type="number" name="cholesterolLevel" placeholder="Cholesterol" value={formData.cholesterolLevel} onChange={handleChange} className="px-3 py-2 border rounded" required />
          <input type="number" name="glucoseLevel" placeholder="Glucose" value={formData.glucoseLevel} onChange={handleChange} className="px-3 py-2 border rounded" required />
          <select name="smokingStatus" value={formData.smokingStatus} onChange={handleChange} className="px-3 py-2 border rounded">
            <option value="NEVER">Never Smoked</option>
            <option value="FORMER">Former Smoker</option>
            <option value="CURRENT">Current Smoker</option>
          </select>
          <select name="alcoholConsumption" value={formData.alcoholConsumption} onChange={handleChange} className="px-3 py-2 border rounded">
            <option value="NONE">None</option>
            <option value="MODERATE">Moderate</option>
            <option value="HEAVY">Heavy</option>
          </select>
          <textarea name="medicalHistory" placeholder="Medical History" value={formData.medicalHistory} onChange={handleChange} className="col-span-2 px-3 py-2 border rounded h-20" required></textarea>
          <textarea name="familyHistory" placeholder="Family History" value={formData.familyHistory} onChange={handleChange} className="col-span-2 px-3 py-2 border rounded h-20"></textarea>
          <button type="submit" disabled={loading} className="col-span-2 bg-blue-500 hover:bg-blue-600 text-white font-bold py-2 rounded">
            {loading ? 'Creating...' : 'Create Patient'}
          </button>
        </form>
      </div>
    </div>
  )
}

export default PatientForm
