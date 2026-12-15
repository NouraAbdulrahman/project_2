public class Route {

        private String destinationAddress;
        private double price;

        public Route(String destinationAddress, double price) {
            this.destinationAddress = destinationAddress;
            this.price = price;
        }

        public String getDestinationAddress() {
            return destinationAddress;
        }

        public double getPrice() {
            return price;
        }
    }


