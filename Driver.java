//Shatha Saif eddien Abualrub_1231279_1L_1

import java.util.*;

public class Driver {
	
	public static void sortDoctorsBySalary(ArrayList<Doctor> doctors) {
        Collections.sort(doctors);
    }
	
	public static double calculateTotalPatientsBill(ArrayList<PatientBase> patients) {
        double totalBill = 0.0;
        for (PatientBase patient : patients) {
            totalBill += patient.calculateBill();
        }
        
        return totalBill;
    }
	
	public static void generateBill(PatientBase patient) {
	    double billAmount = patient.calculateBill();
	    
	    System.out.println("Patient ID: " + patient.getPatientId());
	    System.out.println("Patient Name: " + patient.getName());
	    System.out.println("Total Bill Amount: $" + billAmount);
	}
	
	
	public static void main(String[] args) {
		
		ArrayList <PatientBase> Patients = new ArrayList<>();
		
		Department orthopedicDepartment = new Department("DO00", "Orthopedic");
        Department dermatologyDepartment = new Department("DD01", "Dermatology");
        Department internalMedicineDepartment = new Department("DI02", "Internal Medicine");
        
        Patients.add(new EmergencyPatient("E001", "Alice Johnson", 30, "Cirrhosis", internalMedicineDepartment, 150.0));
        Patients.add(new EmergencyPatient("E002", "Kou Mabuchi", 70, "osteoarthritis", orthopedicDepartment, 200.0));
        Patients.add(new LongTermPatient("L001", " Meg Brown", 24, "Psoriasis", dermatologyDepartment , 43 , 100.0));
        
        Doctor doctor1 = new Doctor("B001", "Dr.Saif edien Abualrub", "Orthopedic", "Master", 120000, 5, 50, orthopedicDepartment);
        Doctor doctor2 = new Doctor("B002", "Dr.Mark Dunphy", "Dermatology", "Phd", 100000, 3, 40, dermatologyDepartment);
        
        ArrayList <Doctor> Doctors = new ArrayList<>();
        Doctors.add(doctor1);
        Doctors.add(doctor2);
        
        ArrayList<HospitalService> Services = new ArrayList<>();

        Services.add(new HospitalService("Ultrasound", 250.0, Patients.get(0)));;
        Services.add(new HospitalService("MRI", 500.0, Patients.get(1)));
        Services.add(new HospitalService("Lab Test", 150.0, Patients.get(2)));
        
        System.out.println("Third Patient's Bill:");
        generateBill(Patients.get(2));
        
        Collections.sort(Patients);
        Collections.sort(Doctors);
        
        System.out.println("\nThe Names & Ages for the Sorted Patients:");
        for (int i = 0; i < Patients.size(); i++) {
            PatientBase patient = Patients.get(i);
            System.out.println("Name: "+patient.getName() + ", Age: "+patient.getAge());
        }
        
        
        System.out.println("\n\nSorted Doctors' Department Names and Salaries:");
        for (int i = 0; i < Doctors.size(); i++) {
            Doctor doctor = Doctors.get(i);
            System.out.println("Department: "+ doctor.getDepartment().getName()+" Salary: $"+doctor.calculateSalary());
        }
        
        
        double Bills = calculateTotalPatientsBill(Patients);
        System.out.println("\n\nThe Sum of All the  Patients' Bills: $" + Bills);
    }
        
        
        
        
        
	}


