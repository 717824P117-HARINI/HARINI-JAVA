package javaAssign;

	public class ReturnRequest {
	    private String rmaId;
	    private String orderId;
	    private String reason;
	    private String condition;
	    private String status; // REQUESTED → APPROVED/DENIED → REFUNDED

	    public ReturnRequest(String rmaId, String orderId, String reason, String condition) {
	        this.rmaId = rmaId;
	        this.orderId = orderId;
	        this.reason = reason;
	        this.condition = condition;
	        this.status = "REQUESTED";
	    }

	    // Getters
	    public String getRmaId() { return rmaId; }
	    public String getOrderId() { return orderId; }
	    public String getReason() { return reason; }
	    public String getCondition() { return condition; }
	    public String getStatus() { return status; }

	    // Encapsulated setters (status transition only)
	    private void setStatus(String newStatus) { this.status = newStatus; }

	    public void approve() {
	        if (status.equals("REQUESTED")) {
	            setStatus("APPROVED");
	        }
	    }

	    public void deny() {
	        if (status.equals("REQUESTED")) {
	            setStatus("DENIED");
	        }
	    }

	    public void markRefunded() {
	        if (status.equals("APPROVED")) {
	            setStatus("REFUNDED");
	        }
	    }

	    public void printRequest() {
	        System.out.println("RMA: " + rmaId + ", Order: " + orderId + ", Status: " + status + ", Reason: " + reason);
	    }
	}



