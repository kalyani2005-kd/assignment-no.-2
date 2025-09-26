package ASSIGNMENTNO2;

class Paint {
 protected int x,y;
 
  Point() {
	 this.x = 0;
	 this.y = 0;	 
 }
 
  Point(int x,int y) {
	 this.x = x;
	 this.y = y;	 
 }
 
 void display() {
	 System.out.println("paint coordinate:"+x+" " +y);
	 
 }
}

  class ColorPaint extends Main{
	 private String color;
	 
	 public  ColorPaint(int x, int y, String color) {
		 super(x, y);
		 this.color = color;
	 }
	
	 @Override
	 public void display() {
		 super.display();
		 System.out.println("color paint coordinate:" +x+","+y+"color:"+color);
		 
	 }
 }
  class Paint3D extends Main{
	 private int z;
	 
	 public Paint3D(int x, int y, int z) {
		 super();
		 this.z = z;
		 }
	 @Override
	 public void display() {
		 super.display();
		 System.out.println("paint 3D coordinate:" +x+","+y+","+z);
	 }
 }
 
 public class Main{
	public static void main(String[] args) {
Main p = new Main(7,14);
p.display();

ColorPaint cp = new ColorPaint(7,14,"blue");
cp.display();

Paint3D p3D = new Paint3D(2, 4, 6);
p3D.display();

	}

}
