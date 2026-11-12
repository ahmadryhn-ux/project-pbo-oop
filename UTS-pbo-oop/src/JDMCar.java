// INHERITANCE
public class JDMCar extends Car {

    // CONSTRUCTOR + SUPER(...)
    public JDMCar(String brand, String model, int year,
                  Engine engine) {
        // Memanggil constructor parent class Car.
        super(brand, model, year, engine);
    }

    // POLYMORPHISM: implementasi khusus untuk mobil JDM.
    @Override
    public String getCarType() {
        return "JDM Car";
    }

    @Override
    public String getSpecificInfo() {
        return "Deskripsi:\n" +
                "JDM Car merupakan identitas otomotif Jepang\n" +
                "dalam budaya modifikasi mobil, mulai dari peningkatan\n" +
                "performa mesin hingga tampilan yang khas.";
    }
}
