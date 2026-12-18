package hackathon_round_bank_set.section_one.problem_two;

public class Main {

	public static void main(String[] args) {

		Patient p6 = new Patient(6, "BBB", 25, "High Fever");

		Hospital hospital = new Hospital();

		hospital.addPatient(p6);

		hospital.getByPatientId(6);

		hospital.getAllPatient();

		hospital.removePatient(6);

	}
}
