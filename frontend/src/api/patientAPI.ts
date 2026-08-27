import api from './axios'

export interface PatientDTO {
  id?: number
  patientName: string
  age: number
  gender: string
  dateOfBirth: string
  height: number
  weight: number
  bloodPressureSystolic: number
  bloodPressureDiastolic: number
  cholesterolLevel: number
  glucoseLevel: number
  smokingStatus: string
  alcoholConsumption: string
  medicalHistory: string
  familyHistory?: string
}

export const patientAPI = {
  createPatient: (data: PatientDTO) => api.post<PatientDTO>('/patients', data),
  getPatient: (id: number) => api.get<PatientDTO>(`/patients/${id}`),
  getPatients: () => api.get<PatientDTO[]>('/patients'),
  updatePatient: (id: number, data: PatientDTO) => api.put<PatientDTO>(`/patients/${id}`, data),
  deletePatient: (id: number) => api.delete(`/patients/${id}`),
}
