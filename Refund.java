package javaAssign;

	import java.time.LocalDate;

	public class Refund {
	    protected String refundId;
	    protected String rmaId;
	    protected String method;
	    protected double amount;
	    protected LocalDate processedDate;

	    public Refund(String refundId, String rmaId, String method, double amount) {
	        this.refundId = refundId;
	        this.rmaId = rmaId;
	        this.method = method;
	        this.amount = amount;
	    }

	    // Getters
	    public String getRefundId() { return refundId; }
	    public String getRmaId() { return rmaId; }
	    public String getMethod() { return method; }
	    public double getAmount() { return amount; }

	    public void processRefund() {
	        this.processedDate = LocalDate.now();
	        System.out.println("Refund processed: " + refundId + ", Method: " + method + ", Amount: " + amount);
	    }
	}



