package Payment;

public class UpiPayment extends Pay {
	@Override
	public void pay(double amount) {
		System.out.println("UPI payment successfully");
		System.out.println("Amount paid:"+amount);
	}
	
}
