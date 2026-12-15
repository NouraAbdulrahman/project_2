public class Subscriber extends Passenger{

        public Subscriber(String name, String ID) {
            super(name, ID);
        }

        @Override
        public void reserveCar(Car car) throws Exception {

            if (car.getMaximumCapacity() == 0) {
                throw new Exception("Car is full");
            }

            reservedCar = car;
            tripCost = car.getRoute().getPrice() * 0.5;

            car.decreaseCapacity();
        }

        @Override
        public void displayInfo() {

            System.out.println("Subscriber Passenger");
            System.out.println("Name: " + name);
            System.out.println("ID: " + ID);
            System.out.println("Car Code: " + reservedCar.getCode());
            System.out.println("Route Price: " + reservedCar.getRoute().getPrice());
            System.out.println("Trip Cost: " + tripCost);
            System.out.println("--------------------------");
        }
    }
