package interfacex;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;
import java.util.Stack;
import java.util.*;
public class ExceptionExample {
    public static void main(String[] args) {
        //String s="1";
        //int n=Integer.parseInt(s);
        //System.out.println(n);
        //String s1="one";
        //int b=Integer.parseInt(s1);//NumberFormatException
        //System.out.println(b);
        // try{
        //System.out.println(100/0);
        // }catch(ArithmeticException e){
        //System.out.println(e);
        //e.printStackTrace();
        //System.out.println(e.getMessage());
        //}
        //int age=15;
        //if(age<18){
        //  throw new ArithmeticException("Not eligible");
        //}
        //else{
        //System.out.println("eligible");
        // }
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(1);
        al.add(8);
        al.add(9);
        //al.add(null);
        System.out.println(al);
        System.out.println((al.size()));
        al.remove(2);
        System.out.println(al);

        LinkedList li = new LinkedList();
        li.add(10);
        li.add(30.1);
        li.add("hello");
        li.addFirst("first");
        li.add('h');
        li.addLast("last");
        System.out.println(li);

        Vector v = new Vector();
        v.add(10);
        v.add(20.90);
        v.add("java");
        v.add('a');
        System.out.println(v);
        System.out.println(v.capacity());

        Stack<String> stack = new Stack<>();
        stack.push("a");
        stack.push("b");
        stack.push("C");
        stack.push("D");
        System.out.println("Stack:" + stack);
        System.out.println("Popped element:" + stack.pop());
        System.out.println("stack after pop:" + stack);
        System.out.println("peek element:" + stack.peek());
        System.out.println("after peek" + stack);
        System.out.println("B");
        System.out.println(stack.search("g"));
        System.out.println(stack.search("B"));
        System.out.println(stack.indexOf("B"));

        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(null);
        System.out.println(set);

        LinkedHashSet<Integer> st = new LinkedHashSet<>();
        st.add(10);
        st.add(20);
        st.add(30);
        st.add(null);
        System.out.println("LinkedHashSet:" + set);

        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(10);
        ts.add(20);
        ts.add(40);
        System.out.println("TreeSet" + set);
        System.out.println("First element:" + ts.first());
        System.out.println("last element:" + ts.last());
        System.out.println("HeadSet (less than 30):" + ts.headSet(2));
        System.out.println("Tailset(greater than or equal to 30):" + ts);

        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
        System.out.println(Collections.max(al));
        System.out.println(Collections.min(al));
        //Collections.swap(al,2,4);
        System.out.println(al);
        Collections.shuffle(al);
        System.out.println(al);
        Collections.reverse(al);
        System.out.println(al);
        Collections.sort(al, Collections.reverseOrder());

        //enumeration
        Stack<String> s = new Stack<String>();
        s.push("bb");
        s.push("cc");
        s.push("mm");
        s.push("kk");
        s.push("YY");
        System.out.println("Stack:" + s);
        //Enumeration<String> e = s.elements();
        //while (e.hasMoreElements()) {
            //System.out.println(e.nextElement());
        //}

        //LinkedHashSet
        LinkedHashSet<Integer> lhs=new LinkedHashSet<Integer>();
        lhs.add(45);
        lhs.add(100);
        lhs.add(4);
        lhs.add(5);
        lhs.add(288);
        lhs.add(78);
        System.out.println(lhs);
        Iterator<Integer> it=lhs.iterator();
        //while(it.hasNext()){
            //int a=5;
            //if(a==5){
                //it.remove();
            //}
        //}
        //Hashmap
        HashMap<Integer, String>hs=new HashMap<Integer, String>();
        hs.put(345,"abc");
        hs.put(125,"bcd");
        hs.put(797,"def");
        hs.put(567,"cde");
        hs.put(100,"efg");
        System.out.println(hs);
        System.out.println(hs.get(125));
        hs.remove(797);
        System.out.println(hs);
        Set<Integer> keys=hs.keySet();
        System.out.println(keys);
        Collection<String> values=hs.values();
        for(String t: values){
            System.out.println(t);
        }
        hs.containsKey(797);
        hs.containsValue("efg");
        Set<Map.Entry<Integer,String>>entrySet=hs.entrySet();
        for(Map.Entry<Integer,String> e:entrySet) {
            System.out.println(e.getKey() + "----" + e.getValue());
        }

    }
}
