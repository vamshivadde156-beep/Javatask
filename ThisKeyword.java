public class ThisKeyword {
    // THIS IS THIRD QUESTION ANS
    int a = 20;// instance variable

    void local() {
        int a = 56; // local variable
        System.out.println("Local a: " + a);
    }

    void instance() {
        System.out.println("Instance a: " + a);
    }


    public static void main(String[] args) {
        ThisKeyword t = new ThisKeyword();
        t.local();
        t.instance();
    }
}
