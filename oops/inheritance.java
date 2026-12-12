import bank.Account;

class Shape {
    public void Area(){
        System.out.println("Display Area :");
    }
}
//sigle inheritence

class Triangle extends Shape{
    public void Area(int l , int h){
        System.out.println(0.5 * l *h);
    }
}
//multi level inheritance
class EqulatrialTriangle extends Triangle{
        public void Area(int l, int h){
            System.out.println(0.5 * l * h);
        }
}
public class inheritance {
    public static void main (String args[]){
        
        // Shape s1 = new Shape();
        // s1.Area();

        // Triangle t1 = new Triangle();
        // t1.Area(15 ,20);

        // EqulatrialTriangle et1 = new EqulatrialTriangle();
        // et1.Area(15, 15);
        bank.Account a1 = new  bank.Account();
        a1.name = "muklish";
        
    }
}
