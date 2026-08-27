import api from './axios'

export interface RiskAssessmentDTO {
  id?: number
  patientId: number
  patientName: string
  diseaseType: string
  riskScore: number
  riskLevel: string
  riskFactors: string
  recommendations: string
  assessmentDate: string
  notes?: string
}

export const assessmentAPI = {
  calculateRisk: (patientId: number, diseaseType: string) =>
    api.post<RiskAssessmentDTO>('/assessments/calculate', null, {
      params: { patientId, diseaseType },
    }),
  getAssessmentsByPatient: (patientId: number) =>
    api.get<RiskAssessmentDTO[]>(`/assessments/patient/${patientId}`),
  getAssessment: (id: number) => api.get<RiskAssessmentDTO>(`/assessments/${id}`),
  getAssessmentsByDisease: (diseaseType: string) =>
    api.get<RiskAssessmentDTO[]>(`/assessments/disease/${diseaseType}`),
}
