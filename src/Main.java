public class Main {
    public static void main(String[] args) {
        Car audi = new Audi("A6");
        Car bmv = new Bmv();
        Car mers = new Mersedes();
        Car volvo = new Volvo();

        audi.drive();
        bmv.drive();
        mers.drive();
        volvo.drive();

    }
}
