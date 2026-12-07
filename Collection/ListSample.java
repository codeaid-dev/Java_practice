import java.util.ArrayList;
import java.util.List;

public class ListSample {
  public static void main(String[] args) {
    List<String> list = new ArrayList<String>();
    list.add("桜");
    list.add("ひまわり");
    list.add("紅葉");
    IO.println("list: "+list);
    String str = list.get(1);
    IO.println("list[1]: "+str);
    IO.println("list size: "+list.size());
    list.set(1, "あさがお");
    IO.println("list: "+list);
    List<String> copylist = new ArrayList<String>(list);
    IO.println("copylist: "+copylist);
    list.set(1, "ひまわり");
    IO.println("list: "+list);
    IO.println("copylist: "+copylist);
    list.clear();
    IO.println("list: "+list);
    IO.println("list size: "+list.size());
    List<Integer> nums = new ArrayList<Integer>();
    for (int i=0; i<5; i++) {
      nums.add((int)Math.ceil(Math.random()*10));
    }
    IO.println("nums: "+nums);
    nums.sort(java.util.Comparator.reverseOrder());
    IO.println("nums: "+nums);
  }
}
