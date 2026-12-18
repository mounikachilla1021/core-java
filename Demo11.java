package svpcet;
import java.util.*;
public class Demo11 {
    public static void main(String[] args) {
        ArrayList<String> s = new ArrayList<>();
        s.add("mouni");
        s.add("krishna");
        s.add("raju");
        s.add("sai");
        System.out.println("students " + s);
        System.out.println(s.get(0));
        s.set(1, "chitti");
        System.out.println("students " + s);
        s.remove("raju");
        System.out.println("students " + s);
        System.out.println("size " + s.size());
        System.out.println("is mouni present " + s.contains("mouni"));
    }
}