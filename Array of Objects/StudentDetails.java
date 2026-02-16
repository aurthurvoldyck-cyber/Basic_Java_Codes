import java.util.*;
class Student{
	int rollNo,m1,m2,m3,total;
	String name;
	
	Student(int r,String n,int a,int b,int c){
		rollNo=r;
		name=n;
		m1=a;
		m2=b;
		m3=c;
		total=m1+m2+m3;
	}
	void displayDetails(){
		System.out.println("Roll no="+rollNo);
		System.out.println("Name="+name);
		System.out.println("Mark1="+m1);
		System.out.println("Mark2="+m2);
		System.out.println("Mark3="+m3);
		System.out.println("Total Marks="+total);
		
	}
}
class StudentDetails{
	public static void main(String args[]){
	
		Scanner s=new Scanner(System.in);
	
		System.out.println("Enter the number of Students");
		int n=s.nextInt();
	
		Student st[]=new Student[n];
	
		for (int i = 0;i < n;i++){
			System.out.println("Enter details of Student"+(i+1));
			System.out.println("Enter Roll No:");
			int roll=s.nextInt();
		
			System.out.println("Enter Name");
			s.nextLine();
			String name=s.nextLine();
			
			System.out.println("Enter marks of three subjects");
			int ma1=s.nextInt();
			int ma2=s.nextInt();
			int ma3=s.nextInt();
			
			st[i] = new Student(roll,name,ma1,ma2,ma3);
		}
		for (int i = 0;i < n;i++){
			System.out.println("Details of Student"+(i+1));
			st[i].displayDetails();
		}
	}
}
