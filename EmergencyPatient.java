//Shatha Saif eddien Abualrub_1231279_1L_1

import java.util.*;

class EmergencyPatient extends PatientBase {
private double emergencyFee;


public EmergencyPatient() {
	super();
	this.emergencyFee=0.0;
	}

	public EmergencyPatient(String patientId, String name, int age, String medicalHistory, Department department, double emergencyFee) {
        super(patientId, name, age, medicalHistory, department);
        this.emergencyFee = emergencyFee;
	}

@Override
public double calculateBill() {
    	double totalServiceCosts = 0; 
    	ArrayList<HospitalService> services = getServices();
    	int i = 0;
    while (i < services.size()) {
        totalServiceCosts += services.get(i).getServiceCost(); 
        i++;
        }
    	return (emergencyFee + totalServiceCosts) * (1 + TAX_RATE);
}



public EmergencyPatient(double emergencyFee) {
	super();
	this.emergencyFee = emergencyFee;
}


}
	


