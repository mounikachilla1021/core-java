package svpcet;
interface Animal{
void sound() ;
void eat();
}
class Tiger implements Mouni{
	public void sound() {
		System.out.println("tiger barks");
	}
	public void eat() {
		System.out.println("tiger eat biryani");
	}
}

public class Demo10{
	public static void main(String[] args) {
		Tiger d=new Tiger();
		d.sound();
		d.eat();
	}
}
