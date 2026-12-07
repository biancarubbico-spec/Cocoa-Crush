// might need updates to account for the different modes
public class Customer {
	private Order order;
	private String reaction;

	public Customer() {
		order = new Order();
		reaction = "neutral";
	}

	public Order getOrder() {
		return order;
	}

	public void updateReaction() {
		if(order.isOrderExpired()) {
			reaction = "sad";
		}
		else if(order.checkOrder()) {
			reaction = "happy";
		}
		else if(order.getTimeRemaining() <= 5) {
			reaction = "angry";
		}
		else {
			reaction = "neutral";
		}
	}

	public String getReaction() {
		return reaction;
	}
}