public class Grandfather {
    //THIS IS EIGHTH QUESTION ANS
        void gfMethod() {
            System.out.println("Grandfather method");
        }
    }

    class Father extends Grandfather {
        void fMethod() {
            System.out.println("Father method");
        }
    }

    class Son extends Father {
        void sMethod() {
            System.out.println("Son method");
        }

        public static void main(String[] args) {
            Son s = new Son();
            s.gfMethod();
            s.fMethod();
            s.sMethod();
        }

}
