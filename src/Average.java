
public class Average {

	public static void main(String[] args) {
		double[] scores = {88.5, 92.0, 79.5};
		double total = 0;
		double highest = scores[0];
		double lowest = scores[0];
		for (double score : scores) {
			total += score;
			if (score > highest) {
				highest = score;
			}
			if (score < lowest) {
				lowest = score;
			}
		}

		System.out.println("Average: " + total / scores.length);
		System.out.println("Highest:" + highest);
		System.out.println("Lowest:" + lowest);
	}

}
