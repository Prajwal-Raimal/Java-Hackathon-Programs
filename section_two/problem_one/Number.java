package hackathon_round_bank_set.section_second.problem_one;

public class Number {

	public static void main(String[] args) {

		String str = "Room 204, Block 17, Floor 6";

		String[] numbers = str.split("\\D+");

		int largest = Integer.MIN_VALUE;
		int smallest = Integer.MAX_VALUE;

		for (int i = 0; i < numbers.length; i++) {

			if (numbers[i].isEmpty()) {
				continue;
			}

			int num = Integer.parseInt(numbers[i]);

			if (num > largest) {
				largest = num;
			}

			if (num < smallest) {
				smallest = num;
			}
		}

		System.out.println("Largest number = " + largest);
		System.out.println("Smallest number = " + smallest);
	}
}
