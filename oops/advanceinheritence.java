class Shape {
    public void Area(){
        System.out.println("display area :");
    }
}
//herical inheritance
class circle extends Shape {
    public void Area(int r){
        System.out.println("circle area:" + 3.14 * r * r);
    }
}
class triangle extends Shape {
    public void Area(int h , int l){
        System.out.println("triangle area :" + 0.5 * l * h);
    }
}
//htbrid inheritance 
class EqulatrialTriangle extends triangle{
    public void Area(int h1, int l1){
        System.out.println("triagle area : " + 0.5 * l1 * h1 );
    }
}
public class advanceinheritence {
    public static void main(String args[]){
            Shape s1 = new Shape();
            s1.Area();

            circle c1 = new circle();
            c1.Area(10);

            triangle t1 = new triangle();
            t1.Area(20,15);

            EqulatrialTriangle et1 = new EqulatrialTriangle();
            et1.Area(15, 15);
    }
    
}
