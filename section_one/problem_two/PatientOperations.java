package hackathon_round_bank_set.section_one.problem_two;

import java.util.List;

public interface PatientOperations {

	public String addPatient(Patient patient);
	
	public Patient getByPatientId(int id);
	
	public List<Patient> getAllPatient();
	
	public void removePatient(int id);
	
}
