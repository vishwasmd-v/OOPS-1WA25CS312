import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID      : " + patientID);
        System.out.println("Doctor Assigned : " + doctorAssigned);
    }
}

public class HospitalDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Record 1: alphanumeric Patient ID
        PatientRecord<String, String> r1 = new PatientRecord<String, String>();
        System.out.print("Enter alphanumeric Patient ID: ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc1 = br.readLine();
        r1.addRecord(id1, doc1);

        // Record 2: numeric Patient ID (read as String)
        PatientRecord<String, String> r2 = new PatientRecord<String, String>();
        System.out.print("Enter numeric Patient ID: ");
        String id2 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc2 = br.readLine();
        r2.addRecord(id2, doc2);

        System.out.println("\n--- Patient Records ---");
        System.out.println("Record 1");
        r1.displayRecord();
        System.out.println("\nRecord 2");
        r2.displayRecord();
    }
}
