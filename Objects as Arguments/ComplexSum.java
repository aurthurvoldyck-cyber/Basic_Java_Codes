import java.util.*;

class Complex{
	int re,im;
	
	Complex(int x, int y){
		re = x;
		im = y;
	}
	Complex addComp(Complex a, Complex b){
		Complex c=new Complex(a.re + b.re,a.im + b.im);
		return c;
	}
	void display(){
		System.out.println(+re+"+"+im+"i");
	}
}
class ComplexSum{
	public static void main(String args[]){
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter the real and imaginery part of the first Complex number");
		int r1=s.nextInt();
		int img1=s.nextInt();
		
		System.out.println("Enter the real and imaginery part of the second Complex number");
		int r2=s.nextInt();
		int img2=s.nextInt();
		
		Complex a=new Complex(r1,img1);
		Complex b=new Complex(r2,img2);
		Complex c=b.addComp(a,b);
		
		System.out.println("First Complex Number");
		a.display();
		
		System.out.println("Second Complex Number");
		b.display();
		
		System.out.println("Resultant Complex Number");
		c.display();
	}
}