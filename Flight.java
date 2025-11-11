package flightbookingsystem;

public class Flight {
	
		private String flightNo;
		private String source;
		private String destiny;
		private double price;
		
		public Flight(String flightNo, String source, String destiny, double price) {
			this.flightNo = flightNo;
			this.source = source;
			this.destiny = destiny;
			this.price = price;
		}
		
		public String getFlightNo() {
			return flightNo;
		}
		public String getSource() {
			return source;
		}
		public double getPrice() {
			return price;
		}

		public String getDestiny() {
			return destiny;
		}

	
		
		
}
