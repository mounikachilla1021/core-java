package svpcet;
abstract class Animals{
	abstract void sound();
	void eat(){
		System.out.println("animal is  eating");
	}
}

class Fox extends Animals{
	//@Override
	void sound() {
		System.out.println("Fox fahhh");
	}
}
class Fish extends Animals{
	//@Override
	void sound() {
		System.out.println("fish fahh ");
   }
}
public class Demo9{
	public static void main(String[] args) {
		Fox a=new Fox();
		a.sound();
	    Fish c=new Fish();
		c.sound();
	}

}
