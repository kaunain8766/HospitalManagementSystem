import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Add Patient");
        System.out.println("2. Add Doctor");
        System.out.println("3. Book Appointment");

        int ch = sc.nextInt();

        if (ch == 1)
            Patient.addPatient("Rahul", 25, "Fever");
        else if (ch == 2)
            Doctor.addDoctor("Dr. Sharma", "Cardiology");
        else if (ch == 3)
            Appointment.bookAppointment(1, 1, "12-02-2026");

        sc.close();
    }
}
