
//Shatha Saif eddien Abualrub_1231279_1L__1

import java.util.*;

abstract class PatientBase implements Billable, Comparable<PatientBase> {
	private String patientId;
	private String name ;
	private int age;
	private String medicalHistory;
	private Department department;
	private ArrayList<HospitalService> services = new ArrayList<>();
	
	public abstract double calculateBill();
	public int compareTo(PatientBase x) {
	    return Double.compare(this.calculateBill(), x.calculateBill());
	}
	
	
	public PatientBase(){
		}	
	
	public PatientBase(String patientId, String name, int age, String medicalHistory, Department department, ArrayList<HospitalService> services) {
		this.patientId = patientId;
		this.name = name;
		this.age = age;
		this.medicalHistory = medicalHistory;
		this.department = department;
		this.services = services;
	}
	
	public PatientBase(String patientId, String name, int age, String medicalHistory, Department department) {
		super();  
		this.patientId = patientId;
		this.name = name;
		this.age = age;
		this.medicalHistory = medicalHistory;
		this.department = department;
	}
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getMedicalHistory() {
		return medicalHistory;
	}
	public void setMedicalHistory(String medicalHistory) {
		this.medicalHistory = medicalHistory;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public ArrayList<HospitalService> getServices() {
		return services;
	}
	public void setServices(ArrayList<HospitalService> services) {
		this.services = services;
	}
	
	
	@Override
	public String toString() {
		return "PatientBase [patientId=" + patientId + ", name=" + name + ", age=" + age + ", medicalHistory="
				+ medicalHistory + ", department=" + department + ", services=" + services + "]";
	}


}
