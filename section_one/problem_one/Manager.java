package hackathon_round_bank_set.section_one.problem_one;

public class Manager extends Employee {

	private String department;

	public Manager() {

	}

	public Manager(int employeeId, String employeeName, double basicSalary, String department) {
		super(employeeId, employeeName, basicSalary);
		this.department = department;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Manager [department=" + department + ", getEmployeeId()=" + getEmployeeId() + ", getEmployeeName()="
				+ getEmployeeName() + ", getBasicSalary()=" + getBasicSalary() + "]";
	}

	@Override
	public double calculateBonus(double per) {
		return this.getBasicSalary() * per / 100;
	}

}
