public class Main {
    public static void main(String[] args) {

        // ========================== REGULAR CAR ==========================
        // ==================== MOBIL JDM ====================
        Engine engine1 = new Engine("Inline-6", 2.6, 280);
        JDMCar jdm = new JDMCar("Nissan", "Skyline GT-R R34", 2002, engine1);
        Modification turbo = new Modification("Twin Turbo Upgrade", jdm, 150000000);

        // ==================== MUSCLE CAR ====================
        Engine engine2 = new Engine("V8", 5.0, 450);
        MuscleCar muscle = new MuscleCar("Ford", "Mustang GT", 2024, engine2);
        Modification supercharger = new Modification("Supercharger Upgrade", muscle);

        // ==================== EUROPEAN CAR ====================
        Engine engine3 = new Engine("Inline-6", 3.0, 473);
        EuropeanCar european = new EuropeanCar("BMW", "M3", 2024, engine3);
        Modification bodyKit = new Modification("Carbon Fiber Body Kit", european);


        // ========================== RACING CAR ==========================
        // ==================== MUSCLE NASCAR ====================
        Engine engineNASCAR = new Engine("V8 NASCAR Spec", 5.8, 750);
        MuscleNASCAR nascarCar = new MuscleNASCAR("Ford", "Mustang NASCAR", 2023, engineNASCAR, 5, true);
        Modification mod1 = new Modification("Roll Cage Professional", nascarCar, 25000000);

        // ==================== JDM DRIFT ====================
        Engine engineDrift = new Engine("2JZ-GTE Tuned", 3.0, 600);
        JDMDrift driftCar = new JDMDrift("Nissan", "Silvia S15", 2002, engineDrift, 55, "2-Way LSD");
        Modification mod2 = new Modification("Hydraulic Handbrake", driftCar); // Menggunakan constructor overloading (harga default)

        // ==================== EUROPEAN RALLY ====================
        Engine engineRally = new Engine("Turbo Inline-4", 1.6, 300);
        EuropeanRally rallyCar = new EuropeanRally("Skoda", "Fabia RS", 2023, engineRally, "Gravel Suspension", true);


        System.out.println("==================== MENAMPILKAN INFORMASI MOBIL ====================");
        System.out.println("========== JDM CAR ==========");
        jdm.tampilkanInfo();

        System.out.println("\n========== MUSCLE CAR ==========");
        muscle.tampilkanInfo();

        System.out.println("\n========== EUROPEAN CAR ==========");
        european.tampilkanInfo();


        System.out.println("\n\n==================== MENAMPILKAN INFORMASI MODIFIKASI ====================");
        System.out.println("========== MODIFIKASI JDM ==========");
        turbo.tampilkanInfo();

        System.out.println("\n========== MODIFIKASI MUSCLE CAR ==========");
        supercharger.tampilkanInfo();

        System.out.println("\n========== MODIFIKASI EUROPEAN CAR ==========");
        bodyKit.tampilkanInfo();


        System.out.println("\n\n==================== INFORMASI MOBIL RACING ====================");
        System.out.println("========== INFO MUSCLE NASCAR ==========");
        nascarCar.displayMuscleNascarInfo();
        nascarCar.tuneForOvalTrack();

        System.out.println("\n========== INFO JDM DRIFT ==========");
        driftCar.displayJDMDriftInfo();
        driftCar.initiateDrift();

        System.out.println("\n========== INFO EUROPEAN RALLY ==========");
        rallyCar.displayEuropeanRallyInfo();
        rallyCar.switchDriveMode("Tanah Berkerikil (Gravel)");


        System.out.println("\n====================");
        System.out.println("Total Modifikasi: " + Modification.getTotalModification());
    }
}
