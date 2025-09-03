package Training_files;

public class Training {
//	coherts co;
//	public Training(coherts co) {
//		this.co=co;
//		
//	}
//	public void getProjectDetails() {
//		this.co.projectDetails();
//	}

//	private sedet st;
	
	
	private coherts cohert;
	
public Training() {
		
	}
	public Training(coherts cohert) {
		this.cohert=cohert;
	}
	
	
	
	public coherts getCohert() {
		return cohert;
	}
	public void setCohert(coherts cohert) {
		this.cohert=cohert;
	}
	
	public void getProjectDetails() {
		this.cohert.projectDetails();
	}
	
	@Override
	public String toString() {
		return "Training [st=" + cohert + "]";
	}
}
