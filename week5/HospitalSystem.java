// Base class for common patient details
class Patient {
    protected String name;
    protected int age;

    public Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// InPatient class inherits Patient
class InPatient extends Patient {
    private int roomNumber;
    private int daysAdmitted;

    public InPatient(String name, int age, int roomNumber, int daysAdmitted) {
        super(name, age);
        this.roomNumber = roomNumber;
        this.daysAdmitted = daysAdmitted;
    }

    public void displayInPatientInfo() {
        displayInfo(); // inherited method
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Days Admitted: " + daysAdmitted);
    }
}

// OutPatient class inherits Patient
class OutPatient extends Patient {
    private String appointmentDate;

    public OutPatient(String name, int age, String appointmentDate) {
        super(name, age);
        this.appointmentDate = appointmentDate;
    }

    public void displayOutPatientInfo() {
        displayInfo(); // inherited method
        System.out.println("Appointment Date: " + appointmentDate);
    }
}

// Main class
public class HospitalSystem {
    public static void main(String[] args) {
        InPatient ip = new InPatient("Srishti", 25, 101, 5);
        OutPatient op = new OutPatient("Aarav", 30, "2025-10-15");

        System.out.println("InPatient Details:");
        ip.displayInPatientInfo();
        System.out.println();

        System.out.println("OutPatient Details:");
        op.displayOutPatientInfo();
    }
}
