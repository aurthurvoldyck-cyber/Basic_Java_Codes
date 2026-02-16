import java.util.*;
class Vehicle{
	String brand;
	double speed;
	Scanner s=new Scanner(System.in);
	void inputDetails(){
		
		System.out.println("Enter brand:");
		brand=s.nextLine();
		
		System.out.println("Enter Speed:");
		speed=s.nextDouble();
	}
	
	void displayDetails(){
		System.out.println("Brand:"+brand);
		System.out.println("Speed:"+speed);
	}

}

class Car extends Vehicle{
	String fuel;
	
	void readDetails(){

		System.out.println("Enter Fuel type(Petrol/Diesel/Electric");
		fuel=s.next();
	}
	
	void printDetails(){
		System.out.println("Fuel Type:"+fuel);
	}
}

class SportsCar extends Car{
	double acceleration;
	
	void getDetails(){
		
		System.out.println("Enter Acceleration time in sec:");
		acceleration=s.nextDouble();
	}
	
	void display(){
	
		System.out.println("Acceleration time in sec:"+acceleration);
		
	}
}

class Cars{
	public static void main(String args[]){
		SportsCar sc=new SportsCar();
		
		//Input
		sc.inputDetails();
		sc.readDetails();
		sc.getDetails();
		
		//Output
		sc.displayDetails();
		sc.printDetails();
		sc.display();
	}
}