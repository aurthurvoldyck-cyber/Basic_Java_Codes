import java.util.*;
class Employee{
	String name;
	double salary;
	Scanner s=new Scanner(System.in);
	void getData(){
		
		System.out.println("Enter Name:");
		//s.nextLine();
		name=s.nextLine();
		
		System.out.println("Enter Salary:");
		salary=s.nextDouble();
	}
	
	void putData(){
		System.out.println("Name:"+name);
		System.out.println("Salary:"+salary);
	}

}
class Manager extends Employee{
	String department;
	
	void getDept(){

		System.out.println("Enter Department:");
		//s.nextLine();
		department=s.next();
	}
	
	void display(){
		System.out.println("Department:"+department);
	}
}

class EmployeeDetails{
	public static void main(String args[]){
		Manager ma=new Manager();
		ma.getData();
		ma.getDept();
		ma.putData();
		ma.display();
	}
}