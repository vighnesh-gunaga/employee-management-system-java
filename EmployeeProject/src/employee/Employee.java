package employee;

public class Employee {
	
	private String name;
	private String emp_id;
	private String department;
	private String post;
	private double salary;
	private long phno;
	private String address;
	public Employee(String name, String emp_id, String department, String post, double salary, long phno,
			String address) {
		super();
		this.name = name;
		this.emp_id = emp_id;
		this.department = department;
		this.post = post;
		this.salary = salary;
		this.phno = phno;
		this.address = address;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(String emp_id) {
		this.emp_id = emp_id;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getPost() {
		return post;
	}
	public void setPost(String post) {
		this.post = post;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public long getPhno() {
		return phno;
	}
	public void setPhno(long phno) {
		this.phno = phno;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public void display() {
		System.out.println("Full-Name : "+name);
		System.out.println("Employee ID : "+emp_id);
		System.out.println("Department : "+department);
		System.out.println("Post : "+post);
		System.out.println("Salary : "+salary);
		System.out.println("Ph_no : "+phno);
		System.out.println("Adress : "+address);
		System.out.println();
		
	}
	

}
