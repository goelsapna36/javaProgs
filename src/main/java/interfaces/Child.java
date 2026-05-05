package interfaces;
//inheritance program 
class Parent {
    void display() {
        System.out.println("test");
        //this.display();
    }
}

  public class Child extends Parent {
    void add() {
    	//super.add();
    	//super.display();
        System.out.println("test99");
    }
    

    public static void main(String[] args) {
    	Child p = new Child();
         p.display();
         p.add();
        
         
         
 
       
        
    }
}
 