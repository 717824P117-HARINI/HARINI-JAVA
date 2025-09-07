package javaAssign;

	public class CardRefund extends Refund {
	    private String cardNumber;

	    public CardRefund(String refundId, String rmaId, double amount, String cardNumber) {
	        super(refundId, rmaId, "CARD", amount);
	        this.cardNumber = cardNumber;
	    }

	    @Override
	    public void processRefund() {
	        this.processedDate = java.time.LocalDate.now();
	        System.out.println("Card refund processed to card " + cardNumber + " | Amount: " + amount);
	    }
	}



