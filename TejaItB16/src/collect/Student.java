package collect;

public class Student {//clone is using  to  copy the object
int id;
String name;         //custome methods s1 object axcess we using axcess to to string
@Override
public String toString() {
	return "Student [id=" + id + ", name=" + name + "]";
}
public static void main(String[] args) throws CloneNotSupportedException {
	Student s1=new Student(); //variable by variable copying is deep copy
	s1.id=123;
	s1.name="gopichand";
	
	System.out.println(s1);
	
	Student s2=s1; //object to object shallow copy
	System.out.println("s2 :: "+s2);
	Student s3=(Student)s1.clone(); //it gives more performance
	System.out.println("s3 ::"+s3);
	System.out.println(s3.getClass());

}
}

