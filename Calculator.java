public class Calculator {
    //THIS IS TENTH QUESTION ANS
        void add(int a, int b) {
            System.out.println("Sum of 2 numbers = " + (a + b));
        }

        void add(int a, int b, int c) {
            System.out.println("Sum of 3 numbers = " + (a + b + c));
        }

        public static void main(String[] args) {
            Calculator cal = new Calculator();
            cal.add(17, 20);
            cal.add(5, 10, 15);
        }

}
