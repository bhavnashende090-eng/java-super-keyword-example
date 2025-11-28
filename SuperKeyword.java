package superkeyword;

class Papa{
	
	// Instance variable
	int a= 10;
	int b =20;
	
	//Normal method
	void parentmethod() 
	{
		System.out.println("parent method");
	}
	// Default constructor
	Papa()
	{
		
		System.out.println("Parent default constructor method");
	}
	//this.a = a; → assigns passed value to the constructor a which is 25.
	//Parameterized constructor
	Papa (int a)    
	{
		//this.a = a;    //If I comment this.a then parent variable always remain 10.
		System.out.println("Parent parameterized constructor method" +a);   //This is constructor local variable thats why printing 25.
	}
}
//Beti inherits all properties and methods of Papa.
class Beti extends Papa{
	int a= 30;                          // child variable
	
	//Child method
	void childmethod() 
	{
		System.out.println("Child method");
	}
	//Child default constructor
	Beti()
	{
		//super();  // if we not add super java automatically call super().
		System.out.println("child default construcor method");
		
	}
	//child parameterized constructor
	 Beti(int a)
	 {
		 super(a);     // calls parent parameterized constructor   so value become 25
		 this.a =a;    // assign values to child variable a = 25.
		 System.out.println("Child parameterized constructor" +a);   //25
		 System.out.println(this.a);   //print child a value 25 bcz already assigned the value 25
		 System.out.println(super.a);  // print parent a value   25
	}
	
	void displayvariable() {
		System.out.println(super.a);     // 25
		System.out.println(this.a);     //25
	}
	
}



public class SuperKeyword {

	public static void main(String[] args) {
		
/* Prints "---- Object 1 ----" 
  new Beti() → child default constructor is called
  Parent default constructor runs first
  Child default constructor runs second
  c.childmethod() → prints "Child method" */
		
		System.out.println("---- Object 1 ----");
		Beti c = new Beti();
		c.childmethod();
		
		
		System.out.println("\n---- Object 2 ----");
		Beti c1 = new Beti(25);
		c1.displayvariable();
		
		/* System.out.println("\n---- Parent Object ----");
		Papa p= new Papa(10);
		p.parentmethod();*/
		
		Beti c2= new Beti();
		c2.displayvariable();
	
		

	}

}



