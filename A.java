package svpcet;
	class A1 {
		void run() {
			System.out.println("running");
		}
	}
	class B extends A1{
		void stop() {
			System.out.println("stopped");
		}
	}
		public class A{
			public static void main(String[] args) {
				B b=new B();
				b.run();
				b.stop();
			}

}
