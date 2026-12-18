package svpcet;
import java.util.*;
public class Demo13 {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101, "mouni");
		s.put(102, "sai");
		s.put(103, "krishna");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("krishna"));
		System.out.println(s.size());
		s.remove("mouni");
		System.out.println(s);
	}

}
