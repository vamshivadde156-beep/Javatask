public class Car {
    // this is sixth question ans
        String brand;

        Car() {
            brand = "TATA";
        }

        Car(String brand) {
            this.brand = brand;
        }

        void show() {
            System.out.println("Brand: " + brand);
        }

        public static void main(String[] args) {
            Car c1 = new Car();
            c1.show();

            Car c2 = new Car("Audi");
            c2.show();
        }

}
