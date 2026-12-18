package hackathon_round_bank_set.section_one.problem_three;

class PickupOrder extends FoodOrder implements Payment, OrderTracking {

	PickupOrder(int orderId, String customerName, double orderAmount) {
		super(orderId, customerName, orderAmount);
	}

	@Override
	double calculateDeliveryCharges() {
		return 0;
	}

	@Override
	void displayOrderDetails() {
		System.out.println("\n--- Pickup Order ---");
		System.out.println("Order ID: " + orderId);
		System.out.println("Customer Name: " + customerName);
		System.out.println("Order Amount: " + orderAmount);
		System.out.println("Delivery Charges: " + calculateDeliveryCharges());
		System.out.println("Total Amount: " + (orderAmount + calculateDeliveryCharges()));
	}

	@Override
	public void makePayment(double amount) {
		System.out.println("Payment of Rs. " + amount + " successful.");
	}

	@Override
	public void trackOrder() {
		System.out.println("Order Status: Ready for Pickup");
	}
}
