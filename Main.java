//  680610748 Nattawut Khunwaen
public class Main {
    public static void main(String[] args) {
        // ของเดิมจาก Lab 3.1
        Patient lisha = new Patient(1, "Lisandro Martinez", 2006, 170, 59);
        System.out.println(lisha.getDetails(2026));
        System.out.printf("Patient BMI: %.2f%n", lisha.getBMI());

        // ใส่กรุ๊ปเลือดกับเบอร์โทร
        Patient patient = new Patient(1001, "David Beckham", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println();
        System.out.println(patient.getDetails(2026));
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());

        // ลองใส่ข้อมูลมั่วๆ ดูว่า validation ทำงานมั้ย
        Patient test = new Patient(1003, "Bad Data", 2000, 170, 60, "Z", "abc");
        System.out.println();
        System.out.println("Blood group: " + test.getBloodGroup());
        System.out.println("Phone: " + test.getPhoneNumber());
    }
}
