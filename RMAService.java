package javaAssign;

	import java.util.*;

	public class RMAService {
	    private List<Order> orders = new ArrayList<>();
	    private List<ReturnRequest> requests = new ArrayList<>();
	    private List<Refund> refunds = new ArrayList<>();

	    // Load sample orders
	    public void addOrder(Order order) {
	        orders.add(order);
	    }

	    // Method Overloading: createRMA
	    public ReturnRequest createRMA(String orderId, String reason) {
	        return createRMA(orderId, reason, "GOOD", new ArrayList<>());
	    }

	    public ReturnRequest createRMA(String orderId, String reason, String condition, List<String> photos) {
	        String rmaId = "RMA" + (requests.size() + 1);
	        ReturnRequest req = new ReturnRequest(rmaId, orderId, reason, condition);
	        requests.add(req);
	        System.out.println("Created RMA: " + rmaId);
	        return req;
	    }

	    // Inspect item
	    public void inspectItem(ReturnRequest req, String condition) {
	        System.out.println("Inspecting item for RMA: " + req.getRmaId());
	        if (condition.equalsIgnoreCase("GOOD") || condition.equalsIgnoreCase("DAMAGED")) {
	            req.approve();
	            System.out.println("RMA Approved.");
	        } else {
	            req.deny();
	            System.out.println("RMA Denied.");
	        }
	    }

	    // Process refund (Polymorphism: Refund reference → overridden method called)
	    public void processRefund(ReturnRequest req, double amount, String type) {
	        if (!req.getStatus().equals("APPROVED")) {
	            System.out.println("Refund cannot be processed. Status: " + req.getStatus());
	            return;
	        }

	        Refund refund;
	        if (type.equalsIgnoreCase("CARD")) {
	            refund = new CardRefund("RF" + (refunds.size() + 1), req.getRmaId(), amount, "****1234");
	        } else {
	            refund = new WalletRefund("RF" + (refunds.size() + 1), req.getRmaId(), amount, "WLT9876");
	        }

	        refund.processRefund();
	        refunds.add(refund);
	        req.markRefunded();
	    }

	    // Daily Summary
	    public void printSummary() {
	        System.out.println("\n--- Daily Summary ---");
	        System.out.println("Total Orders: " + orders.size());
	        System.out.println("Total RMA Requests: " + requests.size());
	        System.out.println("Total Refunds: " + refunds.size());
	    }
	}



