public class Computer {
    private String model;

    public Computer(String model) {
        this.model = model;
    }

    public Computer() {
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "model='" + model + '\'' +
                '}';
    }
}
