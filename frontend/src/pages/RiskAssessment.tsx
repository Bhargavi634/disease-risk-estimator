import React, { useState } from 'react'
import { useParams } from 'react-router-dom'
import { assessmentAPI } from '../api/assessmentAPI'

function RiskAssessment() {
  const { id } = useParams<{ id: string }>()
  const [diseaseType, setDiseaseType] = useState('HEART_DISEASE')
  const [assessment, setAssessment] = useState<any>(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const handleCalculate = async () => {
    setLoading(true)
    setError('')
    try {
      const response = await assessmentAPI.calculateRisk(parseInt(id!), diseaseType)
      setAssessment(response.data)
    } catch (err: any) {
      setError('Failed to calculate risk')
    } finally {
      setLoading(false)
    }
  }

  const getRiskColor = (level: string) => {
    switch (level) {
      case 'LOW':
        return 'text-green-600'
      case 'MEDIUM':
        return 'text-yellow-600'
      case 'HIGH':
        return 'text-orange-600'
      case 'CRITICAL':
        return 'text-red-600'
      default:
        return 'text-gray-600'
    }
  }

  return (
    <div className="min-h-screen bg-gray-100 p-6">
      <div className="max-w-4xl mx-auto bg-white rounded-lg shadow-lg p-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-6">Risk Assessment</h1>
        <div className="flex gap-4 mb-6">
          <select value={diseaseType} onChange={(e) => setDiseaseType(e.target.value)} className="px-4 py-2 border rounded">
            <option value="HEART_DISEASE">Heart Disease</option>
            <option value="DIABETES">Diabetes</option>
            <option value="STROKE">Stroke</option>
            <option value="HYPERTENSION">Hypertension</option>
            <option value="CANCER">Cancer</option>
            <option value="COPD">COPD</option>
            <option value="ALZHEIMERS">Alzheimer's</option>
            <option value="KIDNEY_DISEASE">Kidney Disease</option>
          </select>
          <button onClick={handleCalculate} disabled={loading} className="bg-green-500 hover:bg-green-600 text-white font-bold py-2 px-6 rounded">
            {loading ? 'Calculating...' : 'Calculate Risk'}
          </button>
        </div>
        {error && <div className="bg-red-100 text-red-700 p-3 rounded mb-4">{error}</div>}
        {assessment && (
          <div className="space-y-6">
            <div className="grid grid-cols-2 gap-4">
              <div className="bg-gray-50 p-4 rounded">
                <p className="text-gray-600 font-semibold">Risk Score</p>
                <p className="text-4xl font-bold text-blue-600">{assessment.riskScore.toFixed(1)}</p>
              </div>
              <div className="bg-gray-50 p-4 rounded">
                <p className="text-gray-600 font-semibold">Risk Level</p>
                <p className={`text-3xl font-bold ${getRiskColor(assessment.riskLevel)}`}>{assessment.riskLevel}</p>
              </div>
            </div>
            <div className="bg-yellow-50 border-l-4 border-yellow-400 p-4">
              <p className="font-bold text-gray-800 mb-2">Risk Factors:</p>
              <p className="text-gray-700">{assessment.riskFactors}</p>
            </div>
            <div className="bg-blue-50 border-l-4 border-blue-400 p-4">
              <p className="font-bold text-gray-800 mb-2">Recommendations:</p>
              <p className="text-gray-700 whitespace-pre-wrap">{assessment.recommendations}</p>
            </div>
          </div>
        )}
      </div>
    </div>
  )
}

export default RiskAssessment
