

import java.util.Scanner;
class RectangleSide{
	int length,breadth;
	void getData(int a,int b){
		length=a;
		breadth=b;
	}
	void display(){
		System.out.println("Length="+length);
		System.out.println("Breadth="+breadth);
	}
	int area(){
		return length*breadth;
	}
	int perimeter(){
		return 2*(length+breadth);
	}
}
class Rectangle{
	public static void main(String args[]){
		int l,b;
		Scanner s=new Scanner(System.in);
		RectangleSide r=new RectangleSide();
	//	System.out.println("Enter length and breadth");
		l=s.nextInt();
		b=s.nextInt();
		r.getData(l,b);
		
		r.display();
		
		System.out.println("Area of the Rectangle is "+r.area());
		System.out.println("Perimeter of the Rectangle is "+r.perimeter());
	}
}
		
		
		
		