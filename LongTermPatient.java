//Shatha Saif eddien Abualrub_1231279_1L_1

import java.util.ArrayList;
class LongTermPatient extends PatientBase {
  
	private int daysAdmitted;
	private double dailyRate;

	public LongTermPatient() {
        super();
        this.daysAdmitted = 0;
        this.dailyRate = 0.0;
    }
	

	public LongTermPatient(String patientId, String name, int age, String medicalHistory, Department department , int daysAdmitted, double dailyRate) {
		super(patientId , name, age, medicalHistory, department);
		this.daysAdmitted = daysAdmitted;
		this.dailyRate = dailyRate;
	}



	public int getDaysAdmitted() {
		return daysAdmitted;
	}

	public void setDaysAdmitted(int daysAdmitted) {
		this.daysAdmitted = daysAdmitted;
	}

	public double getDailyRate() {
		return dailyRate;
	}

	public void setDailyRate(double dailyRate) {
		this.dailyRate = dailyRate;
	}

	@Override
	public double calculateBill() {
	    double totalServiceCosts = 0; 
	    ArrayList<HospitalService> services = getServices();
	    
	    	    for (HospitalService service : services) {
	        totalServiceCosts += service.getServiceCost(); 
	    }
	    return (daysAdmitted * dailyRate + totalServiceCosts)* (1 + TAX_RATE); 
	}
	}
