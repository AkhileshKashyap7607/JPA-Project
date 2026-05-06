
import javax.persistence.Access;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
@Entity
public class Employee {
	@Id
	private Integer empNo;
	@Column(length=25)
	private String empName;
	private Double empSal;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Access address;
	public Integer getEmpNo() {
		return empNo;
	}
	public void setEmpNo(Integer empId) {
		this.empNo = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public Double getEmpSal() {
		return empSal;
	}
	public void setEmpSal(Double empSal) {
		this.empSal = empSal;
	}
}
