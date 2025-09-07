package javaAssign;

		import java.time.LocalDate;
		import java.util.Arrays;

		public class RMAppMain {
		    public static void main(String[] args) {
		        RMAService service = new RMAService();

		        // Load sample orders
		        service.addOrder(new Order("O1", "Alice", Arrays.asList("Laptop", "Mouse"), 50000, LocalDate.now()));
		        service.addOrder(new Order("O2", "Bob", Arrays.asList("Phone"), 20000, LocalDate.now()));

		        // Create RMA requests
		        ReturnRequest r1 = service.createRMA("O1", "Not satisfied");
		        ReturnRequest r2 = service.createRMA("O2", "Screen cracked", "DAMAGED", Arrays.asList("photo1.jpg"));

		        // Inspect & Approve/Deny
		        service.inspectItem(r1, "GOOD");
		        service.inspectItem(r2, "DAMAGED");

		        // Process Refunds
		        service.processRefund(r1, 50000, "CARD");
		        service.processRefund(r2, 20000, "WALLET");

		        // Print Summary
		        service.printSummary();
		    }
		}

		// TODO Auto-generated method stub


