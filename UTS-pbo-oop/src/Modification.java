import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

public class Modification {

    // ENCAPSULATION
    private String modificationName;
    private Car car;
    private double price;

    // STATIC
    private static int totalModification = 0;

    // CONSTRUCTOR 1
    public Modification(String modificationName, Car car, double price) {
        setModificationName(modificationName);
        setCar(car);
        setPrice(price);
        totalModification++;
    }

    // CONSTRUCTOR OVERLOADING
    public Modification(String modificationName, Car car) {
        this(modificationName, car, 5000000);
    }

    private void setModificationName(String modificationName) {
        if (modificationName == null || modificationName.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama modifikasi tidak boleh kosong.");
        }
        this.modificationName = modificationName.trim();
    }

    private void setCar(Car car) {
        this.car = Objects.requireNonNull(car, "Mobil tidak boleh null.");
    }

    public String getModificationName() {
        return modificationName;
    }

    public Car getCar() {
        return car;
    }

    public double getPrice() {
        return price;
    }

    // VALIDASI
    public void setPrice(double price) {
        if (price < 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Harga modifikasi harus berupa angka valid dan tidak negatif.");
        }
        this.price = price;
    }

    // METHOD
    public void tampilkanInfo() {
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        rupiah.setMaximumFractionDigits(0);

        System.out.println("Brand             : " + car.getBrand());
        System.out.println("Model             : " + car.getModel());
        System.out.println("Tahun             : " + car.getYear());
        System.out.println("Modification      : " + modificationName);
        System.out.println("Price             : " + rupiah.format(price));
    }

    public static int getTotalModification() {
        return totalModification;
    }
}
