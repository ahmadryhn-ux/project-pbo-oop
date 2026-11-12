// INHERITANCE
public class EuropeanCar extends Car {

    // CONSTRUCTOR + SUPER(...)
    public EuropeanCar(String brand, String model, int year, Engine engine) {
        // Memanggil constructor parent class Car.
        super(brand, model, year, engine);
    }

    // POLYMORPHISM: implementasi khusus untuk European Car.
    @Override
    public String getCarType() {
        return "European Car";
    }

    @Override
    public String getSpecificInfo() {
        return "Deskripsi:\n" +
                "Eropean Car hadir dengan menawarkan perpaduan teknologi,\n" +
                "kenyamanan, desain elegan, dan kemampuan berkendara yang presisi\n" +
                "serta keunggulan rekayasa otomotif dan menghadirkan Banyak model";
    }
}
