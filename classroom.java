import java.util.*;

public class classroom{
    public static void main(String args[]){
        
    ArrayList<Integer> list = new ArrayList<>();
    ArrayList<String> list2= new ArrayList<>();
    ArrayList<Boolean> list3=new ArrayList<>();

    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);
    list.add(5);

    list.add(1,9);

    System.out.println(list);

    //get operation
  //  int element =list.get(2);
    //System.out.println(element);

     //delete
     list.remove(2);
     System.out.println(list);

     //set
      list.set(2,10);
      System.out.println(list);

      //contain
      System.out.println(list.contains(1));
      System.out.println(list.contains(11));
    }
    
}