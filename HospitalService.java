//Shatha Saif eddien Abualrub_1231279_1L_1


public class HospitalService {
	private String serviceName;
	private double serviceCost;
	private PatientBase patient;
	
	public HospitalService(){
		
	}	
	
	public HospitalService(String serviceName, double serviceCost, PatientBase patient) {
		this.serviceName = serviceName;
		this.serviceCost = serviceCost;
		this.patient = patient;
	}

	
	
	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public double getServiceCost() {
        return serviceCost; // Ensure this method is defined
    }

	public void setServiceCost(double serviceCost) {
		this.serviceCost = serviceCost;
	}

	public PatientBase getPatient() {
		return patient;
	}

	public void setPatient(PatientBase patient) {
		this.patient = patient;
	}

	@Override
	public String toString() {
		return "HospitalService [serviceName=" + serviceName + ", serviceCost=" + serviceCost + ", patient=" + patient
				+ "]";
	}

	
	
	
	
	
	
}
