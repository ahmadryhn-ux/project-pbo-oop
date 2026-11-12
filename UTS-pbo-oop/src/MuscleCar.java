// INHERITANCE
public class MuscleCar extends Car {

    // CONSTRUCTOR + SUPER(...)
    public MuscleCar(String brand, String model, int year, Engine engine) {
        // Memanggil constructor parent class Car.
        super(brand, model, year, engine);
    }

    // POLYMORPHISM: implementasi khusus untuk Muscle Car.
    @Override
    public String getCarType() {
        return "Muscle Car";
    }

    @Override
    public String getSpecificInfo() {
        return "Deskripsi:\n" +
                "Muscle Car mencerminkan karakter mobil America\n" +
                "dengan bodi yang solid dan mesin bertenaga\n" +
                "besar. Mobil ini identik dengan akselerasi kuat\n" +
                "serta desain yang terlihat gagah.";
    }
}
