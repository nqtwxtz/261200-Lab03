//  680610748 Nattawut Khunwaen
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // กรุ๊ปเลือด เช่น A, B, AB, O
    private String phoneNumber; // เบอร์โทรของคนไข้

    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        if (validateNameLength(name))
            this.name = name;
        else
            this.name = "Unknown";
        if (birthYear <= 2026)                       // this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;
        if (30 <= height && height <= 300)           // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160;                       // average Thai height based on wikipedia
        if (0.5 <= weight && weight <= 500)          // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;                        // average Thai weight based on wikipedia
        if (validateBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup.trim().toUpperCase();  // แปลงเป็นตัวใหญ่ให้เหมือนกันหมด
        else
            this.bloodGroup = "Unknown";             // กรอกมาผิด ก็ใส่ Unknown ไป
        if (validatePhoneNumber(phoneNumber))
            this.phoneNumber = phoneNumber.trim();
        else
            this.phoneNumber = "N/A";                // เบอร์ผิดรูปแบบ ก็ใส่ N/A
    }

    // อันนี้เหมือน Lab 3.1 คือไม่มีกรุ๊ปเลือดกับเบอร์โทร ใช้ค่า default แทน
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "N/A");
    }

    // ไม่ส่งอะไรมาเลย ก็ใช้ค่า default ทั้งหมด
    public Patient() {
        this(0, "Unknown", 2000, 160, 60);
    }

    // name length must be less than 30 characters
    private boolean validateNameLength(String name) {
        return name != null && !name.trim().isEmpty() && name.length() <= 30;
    }

    // กรุ๊ปเลือดต้องเป็น A, B, AB, O และมี + หรือ - ต่อท้ายได้ (ไม่สนตัวพิมพ์เล็กใหญ่)
    private boolean validateBloodGroup(String bloodGroup) {
        return bloodGroup != null && bloodGroup.trim().toUpperCase().matches("(A|B|AB|O)[+-]?");
    }

    // เบอร์โทรต้องมีแค่ตัวเลขกับ - ยาว 9-15 ตัว (โจทย์ไม่ได้บอกรูปแบบ เลยกำหนดเอง)
    private boolean validatePhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.trim().matches("[0-9-]{9,15}");
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getBirthYear() { return birthYear; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public String getBloodGroup() { return bloodGroup; }
    public String getPhoneNumber() { return phoneNumber; }

    public double getAge(int currentYear) {
        if (currentYear >= birthYear)
            return currentYear - birthYear;
        return -1;                                   // invalid currentYear
    }

    // BMI = น้ำหนัก (kg) / (ส่วนสูง (m))^2
    public double getBMI() {
        double heightInMeters = height / 100.0;      // height เก็บเป็น cm เลยต้องหาร 100 ให้เป็นเมตรก่อน
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber;
    }
}
