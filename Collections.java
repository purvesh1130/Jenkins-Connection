import java.util.ArrayList;
import java.util.List;

public class Collections {
    public static void main(String[] args) {
        
        List<Integer> li=new ArrayList<>();
        li.add(21);
        li.add(22);
        li.add(23);

        if(li.contains(31))System.out.println("Founded...");
        else System.out.println("Not Founded...");

        for(int i=0;i<li.size();i++)
        {
            System.out.println(li.get(i));
        }
    }
}
