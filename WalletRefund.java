package javaAssign;

	public class WalletRefund extends Refund {
	    private String walletId;

	    public WalletRefund(String refundId, String rmaId, double amount, String walletId) {
	        super(refundId, rmaId, "WALLET", amount);
	        this.walletId = walletId;
	    }

	    @Override
	    public void processRefund() {
	        this.processedDate = java.time.LocalDate.now();
	        System.out.println("Wallet refund credited to wallet " + walletId + " | Amount: " + amount);
	    }
	}



