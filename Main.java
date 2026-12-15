public class Main {

        public static void main(String[] args) {

            Route r1 = new Route("Riyadh", 100);
            Route r2 = new Route("Jeddah", 200);

            Car c1 = new Car("C101", r1, 3);
            Car c2 = new Car("C202", r2, 0);

            Passenger[] passengers = new Passenger[2];

            passengers[0] = new Subscriber("Nora", "111");
            passengers[1] = new NonSubscriber("Sara", "222", true);

            try {
                passengers[0].reserveCar(c1);
                passengers[0].displayInfo();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            try {
                passengers[1].reserveCar(c2);
                passengers[1].displayInfo();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
