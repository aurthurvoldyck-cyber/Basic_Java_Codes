import java.util.Scanner;
class Box{
	int length,breadth,height;
	Box(int a,int b,int c){
		length=a;
		breadth=b;
		height=c;
	}
	int calculateVolume(){
		return length*breadth*height;
	}
}
class RectangularBox{
	public static void main(String args[]){
		int l,b,h;
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter length,breadth and height of the Box");
		l=s.nextInt();
		b=s.nextInt();
		h=s.nextInt();
		Box r=new Box(l,b,h);
		
		System.out.println("Volume of the Box is "+r.calculateVolume());
	}
}