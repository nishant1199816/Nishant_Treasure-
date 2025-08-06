import java.util.*;
public class LL {
    public static void main(String[] args){
        LinkedList<String> list= new LinkedList<>();
        list.add("this");
        list.add("is");
        list.add("a");
        list.add("list");

        System.out.println(list);
        System.out.println(list.size());

        for(int i=0;i<list.size(); i++){
            System.out.print(list.get(i)+"->");
        }
        System.out.println("Null");

        int middleDelete= list.size()/2;
        list.remove(middleDelete);
        System.out.println("after delete middle Node : "+ list);

    }
}
