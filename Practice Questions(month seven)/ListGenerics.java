import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListGenerics {
      public static void main(String[] args){
           List<String> names = new ArrayList<>();
           names.add("Donald");
           names.add("Mariam");
           names.add("Majek");
           System.out.println(names.size());
           for(int index = 0; index < names.size(); index++){
                 System.out.println(names.get(index));
           }
            
      }
}
