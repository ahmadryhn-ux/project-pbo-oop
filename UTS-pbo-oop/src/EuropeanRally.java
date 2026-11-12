public class EuropeanRally extends EuropeanCar {
    private String suspensionType;
    private boolean hasAWD;

    public EuropeanRally(String brand, String model, int year, Engine engine, String suspensionType, boolean hasAWD) {
        super(brand, model, year, engine);
        this.suspensionType = suspensionType;
        this.hasAWD = hasAWD;
    }

    public void switchDriveMode(String terrain) {
        System.out.println("/* " + getBrand() + " " + getModel() + " dimodifikasi agar bisa menyesuaikan mode \n" +
                "berkendara untuk medan " + terrain);
    }

    public void displayEuropeanRallyInfo() {
        System.out.println("Type              : " + getCarType());
        System.out.println("Brand             : " + getBrand());
        System.out.println("Model             : " + getModel());
        System.out.println("Tahun             : " + getYear());
        System.out.println("Suspensi          : " + suspensionType);
        System.out.println("Sistem Penggerak  : " + (hasAWD ? "AWD (All-Wheel Drive)" : "2WD"));
    }

    @Override
    public String getCarType() {
        return "European Rally";
    }

    @Override
    public String getSpecificInfo() {
        return "Deskripsi:\n" +
                "European Rally mencerminkan karakter mobil rally\n" +
                "Eropa yang dirancang untuk menghadapi berbagai\n" +
                "kondisi jalan. Mobil ini identik dengan sistem\n" +
                "penggerak AWD, suspensi khusus rally, serta\n" +
                "perlindungan body untuk medan ekstreme.";
    }
}