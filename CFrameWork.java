import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

//---------------------Collection FrameWork List --------------------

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
     //----------------------List(ArrayList)-----------------
     //arraylist  can implements all of list methods as well . here is some ArrayList specific mrthods -->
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
    
     //----------------List(LinkedList)---------------------------
     // linkedlist also can emplements all of upper methods that are introduce in list and arraylist except(clone). here is some linkedlist specifice methods-->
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

     //-------------------------List(Java Vector Class) ------------------------
     // vector also can implements all of upper methods as well.

     //---------------List(stack)----------------------
     // stack also can implements all of upper methods as well.
     // The stack class extends the vector class . here is some stack specific methods-->
     // creation of stack --> 
     Stack<Integer> s = new Stack<>(); 
     s.push(10);
     s.push(20);
     s.push(30);
     System.out.println(s);
     System.out.println(s.pop());
     System.out.println(s.peek());
     s.push(20);
     s.push(30);
      System.out.println(s);
     System.out.println(s.search(10));
     System.out.println(s.empty());



     //-----------------------------collection framework  Queue---------------------------------------------
    // Method -1 of creating a Queue------->
     Queue<Integer> q=new LinkedList<>() ;
     q.offer(100);
     q.offer(200);
     q.offer(300);
     System.out.println("Queue " + q);
     System.out.println("Poll " + q.poll());
     System.out.println("Queue " + q);
     System.out.println("peeking " + q.peek());
     
     // Method - 2 of craeting h Queue-----
     Deque<Integer> dq = new ArrayDeque<>();
     dq.offer(1);
     dq.offerFirst(0);
     dq.offerLast(2);
     System.out.println("Deque " + dq);
     System.out.println(dq.pollLast());
      System.out.println("Deque " + dq);
     System.out.println(dq.pollFirst());
      System.out.println("Deque " + dq);

       System.out.println("peak " + dq.peekFirst());
       System.out.println("peak " + dq.peekLast());

      ///------------------- creating stack using Deque -------------------
      ///  Stack / Queue Operations usigArrayDeque---->
      /// Stack Operatios: push(),pop()
      /// Queue Operations : add(),remove()
      Deque<Integer> stack = new ArrayDeque<>();
      stack.push(10);
      stack.push(20);
      stack.push(30);
      System.out.println("Stack using ArrayDeque : " + stack);


      stack.pop();
      System.out.println("Stack using ArrayDeque : " + stack);
      System.out.println(stack.peek());
      

      //----------------------priorityQueue---------------
      // default behaviour -> integer -> Less value -> high priority -> minheap
      Queue<Integer> pq = new PriorityQueue<>();
      //maxheap -> Integer ->high value -> high priority
      Queue<Integer> maxheap = new PriorityQueue<>((a,b) -> a-b);
      //pq-> String -> comparator
      pq.offer(40);
      pq.offer(30);
      pq.offer(10);
      pq.offer(20);
      System.out.println("Priority Queue : " + pq);
      System.out.println(pq.poll());
      System.out.println("Priority Queue : " + pq);
      System.out.println(pq.poll());
      System.out.println("Priority Queue : " + pq);




      //----------------------------java set Interface ---------------------
       
      Set<Integer> st = new HashSet<>();
      st.add(10);
      st.add(10);
      st.add(10);
      st.add(20);
      st.add(20);
      st.add(30);
      st.add(50);
      st.add(100);
      st.add(101);
      System.out.println("Set " + st);
      
      // 1. retainAll() --------------------------------------
      Set<Integer> st1 = new HashSet<>();
      st1.add(20);
      st1.add(30);
      
      st.retainAll(st1);
      System.out.println(st1);
      System.out.println(st);

      // 2. containsAll() -----------------------------------
      System.out.println(st.containsAll(st1));


      // creating Set Using LinkedHashSet() --> it stor value sequencialy (jis order me values add hongi usi order me store hongi )
      // time complexity --> 0(n)
      Set<Integer> set1 = new LinkedHashSet<>();
      set1.add(10);
      set1.add(10);
      set1.add(10);
      set1.add(20);
      set1.add(20);
      set1.add(30);
      set1.add(50);
      set1.add(100);
      set1.add(101);
      System.out.println("Set1 " + set1);  // [10,20,30,50,100,101]


      // TreeSet - > values order wise store karta h no matter o kis order me insert
      //  ki ja rahi h , i inser first 40 after that 10,20,30 ThreeSet Print it in order like -- [10,20,30,40] .
      // time complexity --> BST --> 0(logn)
      Set<Integer> ts = new TreeSet<>();



      //--------------------------- Map/ Comparale / Comparator--------------------------
      // Map --> Collection of key-value pairs

      Map<String, String> mapping = new HashMap<>();
      mapping.put("in", "India");
      mapping.put("us","united States");
      mapping.put("en","England");
      System.out.println("Mapping = " + mapping);
      // method - 1 put(key,value)
      Map<String,String> m = new HashMap<>();
      m.put("br" , "Brazil");
      System.out.println("Befor : "+ m);

      // Method - 2 putAll()
      m.putAll(mapping);
      System.out.println("After "+ m );

      // method-3 putIfAbsent(key,value)
      m.putIfAbsent("uk", "united kingdom");
      System.out.println(m);

      // method - 4 get(key)
      System.out.println(m.get("us"));

      // method -5 getOrDefault(k,v)
      System.out.println(m.getOrDefault("en", "None"));

      // method -6 Containskey(key)
      System.out.println(m.containsKey("en"));

      // method - 7 containsValue()
      System.out.println(m.containsValue("Brazil"));

      // method - 8 remove()
      m.remove("en");
      System.out.println("after removing : " + m);

      // method - 9 clear()
      m.clear();
      System.out.println("after clear : " + m);

      // method - 10 size
      System.out.println(m.size());

      // method -11 replace(key, value)
      m.put("in" , "india");
      m.put("br","brazil");
      m.put("en","england");
      System.out.println(m);
      m.replace("in", "indonesia");
      System.out.println(m);

      // method - 12 replace(key,oldValue,newValue)
      m.replace("br", "brazil","Brazil");

      // method - 13 keySet()
      System.out.println(m.keySet());

      // method - 14 values()
      System.out.println(m.values());

      // method - 15 entrySet() -> returns a set of all the key/value mapping present in map
      System.out.println(m.entrySet());

      // method -16 iterating over a map 
      Map<Integer , String> map = new HashMap<>();
      map.put(1,"one");
      map.put(2,"two");
      for(Map.Entry<Integer,String> entry : map.entrySet()){
          System.out.println("key : " + entry.getKey()  + ", Vlaue :" + entry.getValue());

      }


      //----------------------------- Creating Map using LinkedHashMap() ---------------------------
       Map<String, String> mapping1 = new LinkedHashMap<>();
      mapping1.put("in", "India");
      mapping1.put("us","united States");
      mapping1.put("en","England");
      System.out.println("Mapping = " + mapping);
      // method - 1 put(key,value)
      Map<String,String> m1 = new HashMap<>();
      m1.put("br" , "Brazil");
      System.out.println("Befor : "+ m1);

      // Method - 2 putAll()
      m1.putAll(mapping);
      System.out.println("After "+ m1 );

      // method-3 putIfAbsent(key,value)
      m1.putIfAbsent("uk", "united kingdom");
      System.out.println(m1);

      // method - 4 get(key)
      System.out.println(m1.get("us"));

      // method -5 getOrDefault(k,v)
      System.out.println(m1.getOrDefault("en", "None"));

      // method -6 Containskey(key)
      System.out.println(m1.containsKey("en"));

      // method - 7 containsValue()
      System.out.println(m1.containsValue("Brazil"));

      // method - 8 remove()
      m1.remove("en");
      System.out.println("after removing : " + m1);

      // method - 9 clear()
      m1.clear();
      System.out.println("after clear : " + m1);

      // method - 10 size
      System.out.println(m1.size());

      // method -11 replace(key, value)
      m1.put("in" , "india");
      m1.put("br","brazil");
      m1.put("en","england");
      System.out.println(m1);
      m1.replace("in", "indonesia");
      System.out.println(m1);

      // method - 12 replace(key,oldValue,newValue)
      m1.replace("br", "brazil","Brazil");

      // method - 13 keySet()
      System.out.println(m1.keySet());

      // method - 14 values()
      System.out.println(m1.values());

      // method - 15 entrySet() -> returns a set of all the key/value mapping present in map
      System.out.println(m1.entrySet());

      // method -16 iterating over a map 
      Map<Integer , String> map1 = new HashMap<>();
      map1.put(1,"one");
      map1.put(2,"two");
      for(Map.Entry<Integer,String> entry : map1.entrySet()){
          System.out.println("key : " + entry.getKey()  + ", Vlaue :" + entry.getValue());

      }

      //---------------------------------- creating Map using TreeMap() -------------------------------
       Map<String, String> tm = new TreeMap<>();
       // all of Map Methods can be implement nothing will be change 



      //------------------------ Camparable InterFace --------------------------


      
     
     } 
     
}

