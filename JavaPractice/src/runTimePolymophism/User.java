package runTimePolymophism;

public class User {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		GooglePay pt = new Paytm();
		pt.bankbalance();
		pt.banktransfer();
		pt.search();
		
		GooglePay pp = new PhonePe();
		pp.receivemoney();
		pp.recharhge();
		pp.rewards();
		
		GooglePay ip = new IppoPay();
		ip.Qrcode();
		ip.sendmoney();
		ip.transactionhistory();

	}

}
