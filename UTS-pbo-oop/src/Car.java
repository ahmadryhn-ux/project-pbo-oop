public abstract class Car {
    // ENCAPSULATION
    // Atribut dibuat private agar tidak dapat diakses
    // secara langsung dari class lain.
    private String brand;
    private String model;
    private int year;
    private Engine engine;

    // CONSTRUCTOR
    public Car(String brand, String model, int year, Engine engine) {
        setBrand(brand);
        setModel(model);
        setYear(year);
        setEngine(engine);
    }

    // Getter untuk mengambil nilai atribut yang private.
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public Engine getEngine() { return engine; }

    // Setter sekaligus validasi data.
    private void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand mobil tidak boleh kosong.");
        }
        this.brand = brand.trim();
    }

    private void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model mobil tidak boleh kosong.");
        }
        this.model = model.trim();
    }

    private void setYear(int year) {
        if (year < 1886 || year > java.time.Year.now().getValue() + 1) {
            throw new IllegalArgumentException("Tahun mobil tidak valid.");
        }
        this.year = year;
    }

    private void setEngine(Engine engine) {
        if (engine == null) {
            throw new IllegalArgumentException(
                    "Mesin mobil tidak boleh kosong."
            );
        }

        this.engine = engine;
    }

    // ABSTRACTION: setiap jenis mobil wajib menentukan kategori dan spesifikasinya.
    public abstract String getCarType();

    public abstract String getSpecificInfo();

    // Method umum yang dapat digunakan oleh semua jenis mobil.
    public void tampilkanInfo() {
        System.out.println("Jenis             : " + getCarType());
        System.out.println("Brand             : " + brand);
        System.out.println("Model             : " + model);
        System.out.println("Tahun             : " + year);
        System.out.println("Jenis Mesin       : " + engine.getEngineType());
        System.out.println("Kapasitas Mesin   : " + engine.getDisplacement() + " L");
        System.out.println("Horsepower        : " + engine.getHorsepower() + " HP");
        System.out.println(getSpecificInfo());
    }
}
