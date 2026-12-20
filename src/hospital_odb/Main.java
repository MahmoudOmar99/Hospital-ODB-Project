package hospital_odb;

public class Main {
    public static void main(String[] args) {
        if (DB.getAllDoctors().isEmpty()) {
            DB.addDoctor(new Doctor("Dr. Omar Hassan", "Cardiology"));
            DB.addDoctor(new Doctor("Dr. Mona Adel", "Dermatology"));

            DB.addPatient(new Patient("Karim Mahmoud", "01012345678"));
            DB.addPatient(new Patient("Nadia Tarek", "01198765432"));

            DB.addAppointment(1, 1, 350.0);
            DB.addAppointment(2, 2, 250.0);
        }

        System.out.println("=== Doctors ===");
        DB.getAllDoctors().forEach(System.out::println);

        System.out.println("\n=== Cardiology Doctors (Named Query) ===");
        DB.getDoctorsBySpecialty("Cardiology").forEach(System.out::println);

        System.out.println("\n=== Bookings >= 300 EGP (Ordinal Query) ===");
        DB.getAppointmentsAboveFee(300.0).forEach(System.out::println);

        System.out.println("\nTotal Bookings: " + DB.getTotalAppointmentsCount());
        System.out.println("Total Revenue: " + DB.getTotalRevenue());
        System.out.println("Average Fee: " + DB.getAverageFee());

        javax.swing.SwingUtilities.invokeLater(() -> new HospitalGUI().setVisible(true));
    }
}
