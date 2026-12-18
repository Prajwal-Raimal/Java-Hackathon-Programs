package hackathon_round_bank_set.section_one.problem_two;

import java.util.ArrayList;
import java.util.List;

public class Hospital implements PatientOperations {
//
	List<Patient> list = new ArrayList<>();

	Patient p1 = new Patient(1, "abc", 22, "Dibetes");
	Patient p2 = new Patient(2, "pqr", 25, "Dengue");
	Patient p3 = new Patient(3, "rst", 30, "High Fever");
	Patient p4 = new Patient(4, "uvw", 35, "Dengue");
	Patient p5 = new Patient(5, "xyz", 40, "Cancer");

	public void allPatients() {
		list.add(p1);
		list.add(p2);
		list.add(p3);
		list.add(p4);
		list.add(p5);
	}

	@Override
	public String addPatient(Patient patient) {
		list.add(patient);
		Patient pat = patient;
		return pat.getPatientName() + " Added successfully";
	}

	@Override
	public Patient getByPatientId(int id) {
		for (int i = 1; i <= list.size(); i++) {
			if (i == id) {
				return list.get(i);
			}
		}
		return null;
	}

	@Override
	public List<Patient> getAllPatient() {
		return list;
	}

	@Override
	public void removePatient(int id) {
		for (int i = 1; i <= list.size(); i++) {
			if (i == id) {
				list.remove(Integer.valueOf(i));
			}
		}
	}

}
