package Payment;

public class CardPayment extends Pay{
	@Override
	public void pay(double amount) {
		System.out.println("CardPayment Successsfully");
		System.out.println("Amount Paid:"+amount);
	}

}
