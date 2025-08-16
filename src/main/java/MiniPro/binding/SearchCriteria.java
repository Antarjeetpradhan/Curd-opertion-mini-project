package MiniPro.binding;

import java.time.LocalDate;

public class SearchCriteria {
private String planName;
private String planStatus;
private String gender;
private LocalDate planStartDate;
private LocalDate planEndDate;
@Override
public String toString() {
	return "SearchCriteria [gender=" + gender + ", planEndDate=" + planEndDate + ", planName=" + planName
			+ ", planStartDate=" + planStartDate + ", planStatus=" + planStatus + ", getClass()=" + getClass()
			+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
}
public String getPlanName() {
	return planName;
}
public void setPlanName(String planName) {
	this.planName = planName;
}
public String getPlanStatus() {
	return planStatus;
}
public void setPlanStatus(String planStatus) {
	this.planStatus = planStatus;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public LocalDate getPlanStartDate() {
	return planStartDate;
}
public void setPlanStartDate(LocalDate planStartDate) {
	this.planStartDate = planStartDate;
}
public LocalDate getPlanEndDate() {
	return planEndDate;
}
public void setPlanEndDate(LocalDate planEndDate) {
	this.planEndDate = planEndDate;
}

}
