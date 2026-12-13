package calculator;
class rectangle{
	int l ;
	int b ;
	void area(){
	int a = l*b;
	System.out.println("area " + a);
	}
	void setdata(int l, int b){
	this.l = l;
	this.b = b;
	}
	void getdata(){
	System.out.println("lenghth " + l);
	System.out.println("Breadth " + b);
	}
}
class square{
	int a ;
	
	void area(){
	int sa = a*a;
	System.out.println("area " + sa);
	}
	void setdata(int a){
	this.a = a;
	}
	void getdata(){
	System.out.println("Side " + a);
	}

}
class circle{
	int r ;

	void area(){
	double ca =  3.14*r*r;
	System.out.println("area " + ca);
	}
	
	void setdata(int r){
	this.r = r;
	}
	void getdata(){
	System.out.println("radius " + r);
	
	}

}
class sphere{
	int r ;
	void area(){
	double area = 4*3.14*r*r;
	System.out.println("area " + area);
	}
	void volume(){
	double volume = (4/3)*3.14*r*r*r;
	System.out.println("volume " + volume);
	}
	
	void setdata(int r){
	this.r = r;
	}
	void getdata(){
	System.out.println("radius " + r);
	
	}

}

class cylinder{
	int r ;
	int h ;
	void area(){
	double area = 2*3.14*r*(h+r);
	System.out.println("area " + area);
	}
	void volume(){
	double volume = 3.14*r*r*h;
	System.out.println("volume " + volume);
	}
	
	
	void setdata(int r , int h){
	this.r = r;
	this.h = h;
	}
	void getdata(){
	System.out.println("radius " + r);
	System.out.println("Height " + h);
	}
}


public class tut68{

	public static void main (String[] args){
		System.out.println("Hello World");
		cylinder obj1 = new cylinder();
		obj1.setdata(4,5);
		obj1.getdata();
		obj1.area();
		
	}
}