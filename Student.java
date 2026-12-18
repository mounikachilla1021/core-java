package svpcet;

public class Student {
	String college;
	String name;
	int age;
	Student(String college,String name,int age){
		this.college=college;
		this.name=name;
		this.age=age;
	}
	void display() {
		System.out.println(college);
		System.out.println(name);
		System.out.println(age);
	}
public static void main(String[] args) {
	Student s=new Student("svpcet","Mouni",19);
	s.display();
	Student s1=new Student("svpcet","Krishna",6);
	s.display();
}

}
