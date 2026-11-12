public class MuscleNASCAR extends MuscleCar {
    private int downforceLevel;
    private boolean isRestrictorPlateActive;

    // Perhatikan parameter keempat menggunakan Engine, sesuai class MuscleCar
    public MuscleNASCAR(String brand, String model, int year, Engine engine, int downforceLevel, boolean isRestrictorPlateActive) {
        super(brand, model, year, engine);
        this.downforceLevel = downforceLevel;
        this.isRestrictorPlateActive = isRestrictorPlateActive;
    }

    public void tuneForOvalTrack() {
        System.out.println("/* " + getBrand() + " " + getModel() + " disetel untuk balap \n" +
                "oval dengan level downforce: " + downforceLevel);
    }

    // Jika ingin menampilkan info, pastikan class parent memiliki method serupa atau buat method baru tanpa @Override jika tidak ada di parent
    public void displayMuscleNascarInfo() {
        System.out.println("Type              : " + getCarType());
        System.out.println("Brand             : " + getBrand());
        System.out.println("Model             : " + getModel());
        System.out.println("Tahun             : " + getYear());
        System.out.println("Downforce Level   : " + downforceLevel);
        System.out.println("Restrictor Plate  : " + (isRestrictorPlateActive ? "Aktif" : "Tidak Aktif"));
    }

    @Override
    public String getCarType() {
        return "Muscle NASCAR";
    }

    @Override
    public String getSpecificInfo() {
        return "Deskripsi:\n" +
                "Muscle NASCAR mencerminkan karakter mobil balap\n" +
                "Amerika yang dirancang untuk kompetisi lintasan\n" +
                "oval dengan kecepatan tinggi. Mobil ini identik\n" +
                "dengan mesin bertenaga besar, body aerodinamis,\n" +
                "serta pengaturan suspensi untuk balapan.";
    }
}