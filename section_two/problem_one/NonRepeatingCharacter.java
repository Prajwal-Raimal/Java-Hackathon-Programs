package hackathon_round_bank_set.section_second.problem_one;

import java.util.HashMap;
import java.util.Map;

public class NonRepeatingCharacter {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 10, 30, 40, 20, 50, 30 };
		boolean[] visited = new boolean[arr.length];

//		frequency count appraoch N(O)2
		for (int i = 0; i < arr.length; i++) {
			if (visited[i]) {
				continue;
			}

			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					visited[j] = true;
				}
			}
			if (count == 1) {
				System.out.println(arr[i]);
				break;
			}
		}

	}
}
