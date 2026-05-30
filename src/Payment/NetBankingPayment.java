package Payment;

public class NetBankingPayment extends Pay {
	@Override
	public void pay(double amount) {
		System.out.println("NetBanking Successfully");
		System.out.println("AmountPaid:"+amount);
	}

}
