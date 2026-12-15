public class NonSubscriber extends Passenger{

        private boolean discountCoupon;

        public NonSubscriber(String name, String ID, boolean discountCoupon) {
            super(name, ID);
            this.discountCoupon = discountCoupon;
        }

        @Override
        public void reserveCar(Car car) throws Exception {

            if (car.getMaximumCapacity() == 0) {
                throw new Exception("Car is full");
            }

            reservedCar = car;

            if (discountCoupon) {
                tripCost = car.getRoute().getPrice()
                        - (car.getRoute().getPrice() * 0.1);
            } else {
                tripCost = car.getRoute().getPrice();
            }

            car.decreaseCapacity();
        }

        @Override
        public void displayInfo() {

            System.out.println("Non-Subscriber Passenger");
            System.out.println("Name: " + name);
            System.out.println("ID: " + ID);
            System.out.println("Car Code: " + reservedCar.getCode());
            System.out.println("Route Price: " + reservedCar.getRoute().getPrice());
            System.out.println("Trip Cost: " + tripCost);
            System.out.println("--------------------------");
        }
    }
