public class Audi extends Car{

    private String model;

    public Audi(String model) {
        this.model = model;
    }

    @Override
    public void drive() {
        System.out.println("Audi " + model + " drive!!!");
    }
}
