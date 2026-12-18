package hackathon_round_bank_set.section_one.problem_one;

public class Main {

	public static void main(String[] args) {

		Manager m1 = new Manager(1, "prajwal", 50000, "Junior Manager");
		double bonusM1 = m1.calculateBonus(5);
		System.out.println(bonusM1);

		Manager m2 = new Manager(2, "om", 80000, "Senior Manager");
		double bonusM2 = m2.calculateBonus(10);
		System.out.println(bonusM2);

	}
}
