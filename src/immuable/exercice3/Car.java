package immuable.exercice3;
import java.util.Objects;

public final class Car {

    private final String brand;
    private final String model;
    private final int year;

    private Car(Builder builder) {
        this.brand = Objects.requireNonNull(builder.brand, "Brand cannot be null");
        this.model = Objects.requireNonNull(builder.model, "Model cannot be null");
        this.year = builder.year;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return String.format("Car{brand='%s', model='%s', year=%d}", brand, model, year);
    }

    // ? Classe interne Builder
    public static class Builder {
        private String brand;
        private String model;
        private int year;

        public Builder brand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder model(String model) {
            this.model = model;
            return this;
        }

        public Builder year(int year) {
            this.year = year;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}
