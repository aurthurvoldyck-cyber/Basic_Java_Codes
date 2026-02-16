import java.util.*;
class Employee{
	int empcode;
	String name;
	static Scanner s=new Scanner(System.in);
	void getData(){
		
		System.out.println("Enter Employee Code:");
		empcode=s.nextInt();
		
		System.out.println("Enter Employee Name:");
		s.nextLine();
		name=s.nextLine();
	}
	
	void putData(){
		System.out.println("Employee Code:"+empcode);
		System.out.println("Employee Name:"+name);
	}

}

class PermanentEmployee extends Employee{
	double basep,da,hra,grossp;
	
	void getSalary(){

		System.out.println("Enter Basic pay:");
		basep=s.nextDouble();
		
		System.out.println("Enter HRA:");
		hra=s.nextDouble();
		
		da = 0.5 * basep;
		grossp = basep + da + hra;
	}
	
	void putSalary(){
		System.out.println("Basic pay:"+basep);
		System.out.println("DA:"+da);
		System.out.println("HRA:"+hra);
		System.out.println("Gross Pay:"+grossp);
	}
}

class TemporaryEmployee extends Employee{
	double rph,total;
	int noh;
	
	void getWages(){
		
		System.out.println("Enter No of hours:");
		noh=s.nextInt();
		
		System.out.println("Enter Rate per hour:");
		rph=s.nextDouble();
		
		total = noh * rph;
	}
	
	void putWages(){
	
		System.out.println("No of hours:"+noh);
		System.out.println("Rate per hour:"+rph);
		System.out.println("Total Salary:"+total);
		
	}
}

class EmployeeDetails{
	public static void main(String args[]){
		PermanentEmployee pe=new PermanentEmployee();
		TemporaryEmployee te=new TemporaryEmployee();
		
		//Input PE
		System.out.println("Enter Permanent Employee Details");
		pe.getData();
		pe.getSalary();
		
		//Output PE
		System.out.println("Permanent Employee Details");
		pe.putData();
		pe.putSalary();
		
		//Input TE
		System.out.println("Enter Temporary Employee Details");
		te.getData();
		te.getWages();
		
		//Output TE
		System.out.println("Temporary Employee Details");
		te.putData();
		te.putWages();
	}
}