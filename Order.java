package javaAssign;

	import java.time.LocalDate;
	import java.util.List;

	public class Order {
	    private String orderId;
	    private String buyer;
	    private List<String> items;
	    private double totalAmount;
	    private LocalDate purchaseDate;

	    public Order(String orderId, String buyer, List<String> items, double totalAmount, LocalDate purchaseDate) {
	        this.orderId = orderId;
	        this.buyer = buyer;
	        this.items = items;
	        this.totalAmount = totalAmount;
	        this.purchaseDate = purchaseDate;
	    }

	    // Getters & Setters
	    public String getOrderId() { return orderId; }
	    public String getBuyer() { return buyer; }
	    public List<String> getItems() { return items; }
	    public double getTotalAmount() { return totalAmount; }
	    public LocalDate getPurchaseDate() { return purchaseDate; }

	    public void setTotalAmount(double amt) { this.totalAmount = amt; }

	    public void printOrder() {
	        System.out.println("OrderID: " + orderId + ", Buyer: " + buyer + ", Amount: " + totalAmount);
	    }
	}



