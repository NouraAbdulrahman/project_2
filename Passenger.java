public abstract class Passenger {

        protected String name;
        protected String ID;
        protected Car reservedCar;
        protected double tripCost;

        public Passenger(String name, String ID) {
            this.name = name;
            this.ID = ID;
        }

        public abstract void reserveCar(Car car) throws Exception;

        public abstract void displayInfo();
    }
