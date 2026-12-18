package hackathon_round_bank_set.section_second.problem_one;

public class Pattern {

	public static void main(String[] args) {

		int row = 5;
		for (int i = 1; i <= row; i++) {
			int temp = i;
			for (int j = 1; j <= i; j++) {
				System.out.print((j * temp) + " ");
			}
			System.out.println();
		}

	}
}
