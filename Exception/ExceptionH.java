import java.util.*;
class ExceptionH{
	public static void main(String args[]){
		int a,b,c,x,y;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the values of a,b,c");
		a=s.nextInt();
		b=s.nextInt();
		c=s.nextInt();
		
		try{
			x=a/(b-c);
			System.out.println("x="+x);
		}
		
		catch(ArithmeticException e){
			System.out.println("Division by zero");
		}
		
		y=a/(b+c);
		System.out.println("y="+y);
	}
	
}