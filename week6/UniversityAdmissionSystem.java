// Base class
class UniversityAdmission {
    public void admissionProcess() {
        System.out.println("General admission process.");
    }
}

// UndergraduateAdmission class overrides admissionProcess()
class UndergraduateAdmission extends UniversityAdmission {
    @Override
    public void admissionProcess() {
        System.out.println("Admission based on Merit + Entrance Test.");
    }
}

// PostgraduateAdmission class overrides admissionProcess()
class PostgraduateAdmission extends UniversityAdmission {
    @Override
    public void admissionProcess() {
        System.out.println("Admission based on Written Test + Interview.");
    }
}

// Main class
public class UniversityAdmissionSystem {
    public static void main(String[] args) {
        UniversityAdmission ug = new UndergraduateAdmission();
        UniversityAdmission pg = new PostgraduateAdmission();

        System.out.println("Undergraduate Admission Process:");
        ug.admissionProcess();

        System.out.println("\nPostgraduate Admission Process:");
        pg.admissionProcess();
    }
}
