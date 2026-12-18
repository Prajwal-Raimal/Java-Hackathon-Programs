package hackathon_round_bank_set.section_one.problem_three;

public class Client {

	public static void main(String[] args) {

		// Home delivery order
		HomeDeliveryOrder home = new HomeDeliveryOrder(101, "Prajwal", 500);

		home.displayOrderDetails();
		home.makePayment(550);
		home.trackOrder();

		// Pickup order
		PickupOrder pickup = new PickupOrder(102, "Om", 300);

		pickup.displayOrderDetails();
		pickup.makePayment(300);
		pickup.trackOrder();
	}
}
