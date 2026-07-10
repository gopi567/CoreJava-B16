package oops;
public class animal{
	
	    void speak() {
	        System.out.println("Animal speaks");
	    }
	    
		public class Main {
		    public static void main(String[] args) {

		        Dog d = new Dog();
		        d.speak();

		        Cat c = new Cat ();
		        c.speak();
		    }
		}
	}

	class Dog extends animal {
	    void speak() {
	        System.out.println("Woof!");
	    }
	}

	class Cat extends animal {
	    void speak() {
	        System.out.println("Meow!");
	    }
	}




