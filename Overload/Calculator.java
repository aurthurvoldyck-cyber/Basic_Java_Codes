import java.util.*;

class VolumeCalculator{

	int calculateVolume(int side){
		return side*side*side;
	}
	
	int calculateVolume(int length,int breadth,int height){
		return length*breadth*height;
	}
	
	double calculateVolume(int radius,int height){
		return Math.round(3.14*radius*radius*height*100.0)/100.0;
	}
}

class Calculator{
	public static void main(String args[]){
		int si,le,br,h1;
		Scanner s=new Scanner(System.in);
	
		VolumeCalculator v1=new VolumeCalculator();
	
		System.out.println("Enter the side of the cube");
		si=s.nextInt();
		System.out.println("Volume of the cube="+v1.calculateVolume(si));
	
		VolumeCalculator v2=new VolumeCalculator();
		System.out.println("Enter the length,breadth and height of the Rectangular box");
		le=s.nextInt();
		br=s.nextInt();
		h1=s.nextInt();
		System.out.println("Volume of the Rectangular box="+v2.calculateVolume(le,br,h1));
	
		VolumeCalculator v3=new VolumeCalculator();
		System.out.println("Enter the radius and height of the cylinder");
		int rad=s.nextInt();
		int h2=s.nextInt();
		System.out.println("Volume of the Cylinder="+v3.calculateVolume(rad,h2));
	}
}