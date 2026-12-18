package hackathon_round_bank_set.section_one.problem_three;


abstract class FoodOrder {

	int orderId;
	String customerName;
	double orderAmount;

	FoodOrder(int orderId, String customerName, double orderAmount) {
		this.orderId = orderId;
		this.customerName = customerName;
		this.orderAmount = orderAmount;
	}

	// Abstract methods
	abstract double calculateDeliveryCharges();

	abstract void displayOrderDetails();
}
