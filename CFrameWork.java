import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
//---------------------Collection FrameWork-------

import java.util.ArrayList;

public class CFrameWork {
   public static void main(String[] args) {
     //List orr Collection -> interface

     //ArrayList -> concreate class
     // how to create ArrayList

     // method -1 
    //ArrayList<Integer> arr = new ArrayList<>();

     //method-2
     //List<Integer> list = new ArrayList<>();

     //method -3
     //Collection<Integer> collection = new ArrayList<>();

     //Arraylist ->concrete class
     ArrayList<Integer> list = new ArrayList<>();
     // 1.ADD()
     list.add(10);
     list.add(20);
     list.add(30);
     System.out.println(list); 
     list.add(40);
     System.out.println(list); 

     // 2.remove()
     list.remove(0);
     System.out.println(list); 

     // 3.AddAll
     List<Integer> list2=new ArrayList<>();
     list2.add(101);
     list2.add(102);

     list.addAll(list2);
     System.out.println(list);

     // 4.removeAll()
     list.removeAll(list2);
     System.out.println(list); 

     // 5.size()
     System.out.println(list.size()); 

     // 6.clear()
     list2.clear();
     System.out.println(list2.size());

     // 7. i want to traverse list using iterator()
     Iterator<Integer> iterator = list.iterator();
     while(iterator.hasNext()){
      System.out.println("Element: " + iterator.next());
     }

     // 8. get and set methods
     List<Integer> list3=new ArrayList<>();
     list3.add(11);
     list3.add(12);
     list3.add(13);
     System.out.println(list3.get(0));
     
     System.out.println("Before set :" + list3); 
     // set method
     list3.set(0,100);
     System.out.println("After set :" + list3); 

     // 9. toArray
     Object[] arr = list3.toArray();
     for(Object obj:arr){
      System.out.println(obj);
     }
     
     // 10.contain
     System.out.println(list3.contains(1000));
     
     // 11. sort
     List<Integer> list4 = new ArrayList<>();
     list4.add(12);
     list4.add(2);
     list4.add(15);

     // Acending order------------------------------
     System.out.println("before sort : " + list4);
     Collections.sort(list4);
     System.out.println("after sort : " + list4);

     // Decending order----------------------------

     Collections.sort(list4, Collections.reverseOrder());
     System.out.println(list4);

     // 12.clone
     ArrayList<Integer> newList = (ArrayList<Integer>)list.clone();
     System.out.println("After clone :"+ newList );

     // 13. ensureCapacity()
     ArrayList<Integer> marks = new ArrayList<>();
     marks.ensureCapacity(100);
     System.out.println(marks); 
     
     // 14. isEmpty()
     System.out.println(newList.isEmpty());
     System.out.println(marks.isEmpty());

     // 15. indexOf()
     System.out.println(newList.indexOf(30));

     // 16.lastIndexOF ----
     System.out.println(list);
     list.add(20);
     list.add(50);
     list.add(20);
     System.out.println(list.lastIndexOf(20));
     System.out.println(list);
    
     //----------------LinkedList---------------------------
     // 17. addFirst and addLast
     LinkedList<Integer> ll = new LinkedList<>();
     ll.add(10);
     ll.addFirst(1);
     ll.addLast(20);
     System.out.println(ll);

     // 18.removeFirst and removeLast 
    //  ll.removeFirst();
    //  ll.removeLast();
    //  System.out.println(ll);

    // 19.getFirst and getLast
     System.out.println(ll.getFirst());
     System.out.println(ll.getLast());

     //20.peek()-> return first element of the linkedlist
     System.out.println(ll.peek());

     //21.poll()-> return and remove first element head of the linkedlist
     System.out.println(ll);
     System.out.println(ll.poll());

     // 22.offer() -> adds the specified element at the end of the linked list
     System.out.println(ll.offer(20));
     System.out.println(ll);

     //-------------------------Java Vector Class ------------------------
     

    
     } 
}
