package oops;

public class ifcondition {
     //100-75 frist rank
	//74-50 - second rank
	//35-49-third
	public void marks() {
		int marks =50;
		//condition ==true/false
		if(marks<35) {
			System.out.println("student failed");
		}else if (marks>=40 && marks<50) {
			System.out.println("pass in 3rd rank");
		}else if (marks>=50 &&marks<75) {
			System.out.println("pass in 2nd rank");
		}else if (marks >=75 && marks<=100) {
			System.out.println("pass in 1rd rank");
		}
		else {
			System.out.println("student just pass");
		}
			}
	
	public static void main(String[] args) {
		ifcondition s=new ifcondition();
		s.marks();
	}
	

}
