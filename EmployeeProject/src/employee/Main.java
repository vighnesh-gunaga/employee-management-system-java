package employee;

import java.io.*;
import java.util.*;

public class Main {
	
	public static void saveToFile(ArrayList<Employee> employee)
	{
	    try
	    {
	        BufferedWriter bw = new BufferedWriter(new FileWriter("employees.txt"));

	        for(Employee e : employee)
	        {
	            bw.write(e.getName() + "," +
	                     e.getEmp_id() + "," +
	                     e.getDepartment() + "," +
	                     e.getPost() + "," +
	                     e.getSalary() + "," +
	                     e.getPhno() + "," +
	                     e.getAddress());
	            bw.newLine();
	        }

	        bw.close();
	    }
	    catch(IOException e)
	    {
	        System.out.println("Error saving file");
	    }
	}
	public static void loadFromFile(ArrayList<Employee> employee)
	{
	    try
	    {
	        BufferedReader br = new BufferedReader(new FileReader("employees.txt"));
	        String line;

	        while((line = br.readLine()) != null)
	        {
	            String[] data = line.split(",");

	            String name = data[0];
	            String emp_id = data[1];
	            String department = data[2];
	            String post = data[3];
	            double salary = Double.parseDouble(data[4]);
	            long phno = Long.parseLong(data[5]);
	            String address = data[6];

	            Employee e = new Employee(name, emp_id, department, post, salary, phno, address);
	            employee.add(e);
	        }

	        br.close();
	    }
	    catch(IOException e)
	    {
	        System.out.println("No previous data found.");
	    }
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		ArrayList<Employee> employee = new ArrayList<>();
		loadFromFile(employee);
		int choice;
		while(true)
		{
			System.out.println("Staff management");
			System.out.println("1.Add Staff");
			System.out.println("2.Display All staff");
			System.out.println("3.Search Staff");
			System.out.println("4.Update Staff");
			System.out.println("5.Delete staff");
			System.out.println("6.Exit");
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice)
			{
			case 1 : System.out.println("Enter the number of employees");
					int n = sc.nextInt();
					sc.nextLine();
					for(int i=0;i<n;i++)
					{
						System.out.println("Enter the Full Name of the Employee");
						String name = sc.nextLine();
						System.out.println("Enter the Employee ID");
						String emp_id = sc.nextLine();
						boolean idexists = false;
						for(Employee emp : employee)
						{
							if(emp.getEmp_id().equalsIgnoreCase(emp_id))
							{
								idexists = true;
								break;
							}
						}
						if(idexists)
						{
							System.out.println("Employee id Exists Already ! try again");
							i--;
							continue;
						}
						System.out.println("Enter the Department");
						String department = sc.nextLine();
						System.out.println("Enter the Post of the Employee");
						String post = sc.nextLine();
						System.out.println("Enter the Salary of the Employee");
						double salary = sc.nextDouble();
						System.out.println("Enter the Phno of the Employee");
						long phno = sc.nextLong();
						sc.nextLine();
						System.out.println("Enter the address of the Employee");
						String address = sc.nextLine();
						Employee e = new Employee(name,emp_id,department,post,salary,phno,address);
						employee.add(e);
						saveToFile(employee);
						System.out.println("Employee added successfully");
						System.out.println();
					}
					break;
			case 2: System.out.println("Employee Details");
					if(employee.isEmpty())
					{
						System.out.println("No employees available");
						break;
					}
					else
					{
						for(Employee e : employee)
						{
							e.display();
						}
					}
					break;
			case 3: System.out.println("Enter the Employee ID to Search Employee");
					String emp_id = sc.nextLine();
					boolean found = false;
					for(Employee emp : employee)
					{
						if(emp.getEmp_id().equalsIgnoreCase(emp_id))
						{
							emp.display();
							found = true;
							break;
						}
					}
					if(!found)
					{
						System.out.println("Not found");
					}
					break;
			case 4: System.out.println("Enter the Employee ID to Search Employee");
					String emp_id1 = sc.nextLine();
					boolean found1 = false;
					for(Employee emp : employee)
					{
						if(emp.getEmp_id().equalsIgnoreCase(emp_id1))
						{
							System.out.println("Enter the Full Name of the Employee");
							String name = sc.nextLine();
							System.out.println("Enter the Department");
							String department = sc.nextLine();
							System.out.println("Enter the Post of the Employee");
							String post = sc.nextLine();
							System.out.println("Enter the Salary of the Employee");
							double salary = sc.nextDouble();
							System.out.println("Enter the Phno of the Employee");
							long phno = sc.nextLong();
							sc.nextLine();
							System.out.println("Enter the address of the Employee");
							String address = sc.nextLine();
							emp.setName(name);
							emp.setDepartment(department);
							emp.setPost(post);
							emp.setSalary(salary);
							emp.setPhno(phno);
							emp.setAddress(address);
							saveToFile(employee);
							found1=true;
						}
					}
					if(!found1)
					{
						System.out.println("Employee not found to update");
					}
					break;
			case 5: System.out.println("Enter the Employee ID to Delete Employee");
					String emp_id2 = sc.nextLine();
					boolean founddelete= false;
					Iterator<Employee> iterator = employee.iterator();
					while(iterator.hasNext())
					{
						Employee emp = iterator.next();
						if(emp.getEmp_id().equalsIgnoreCase(emp_id2))
						{
							iterator.remove();
							saveToFile(employee);
							founddelete=true;
							System.out.println("Deleted successfully");
							break;
							
						}
					}
					if(!founddelete)
					{
						System.out.println("Not found");
					}
					break;
			case 6 : System.out.println("Exiting..............");
					return;
			default : System.out.println("Invalid choice entered");
					
			}
		}
	}
}
