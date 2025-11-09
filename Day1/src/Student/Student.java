package Student;

public class Student {
	
	int age;
	int rollNo;
	
	public void display1() {
		System.out.println("I am Display 1 Method.");
	}
	
	public void display2() {
		System.out.println("I am Display 2 Method.");
	}
	
	public static void main(String[] args) {
		Student deepak = new Student();
		Student akki = new Student();
		deepak.age = 30;
		deepak.rollNo = 8200;
		System.out.println("Deepak age is " + deepak.age + " and Roll Number is " + deepak.rollNo);
		akki.age = 29;
		akki.rollNo = 8205;
		System.out.println("Akki age is " + akki.age + " and Roll Number is " + akki.rollNo);
//		deepak.display1();
//		deepak.display2();
		
	}
	
	
}
