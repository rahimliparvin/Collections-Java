import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        List<Integer> numberList = new ArrayList<>();
//
//        numberList.add(1);
//        numberList.add(2);
//        numberList.add(3);
//
//        System.out.println(numberList.get(2));
//
//        numberList.set(2, 78);
//        Integer integer = numberList.get(2);
//        System.out.println(integer);

//        System.out.println(numberList);

//        for (int i = 0; i < numberList.size(); i++) {
//            System.out.println(numberList.get(i));
//        }

//      for(Integer i : numberList){
//          System.out.println(i);
//      }

//        List<Integer> myFirstList = new ArrayList<>();
//        myFirstList.add(1);
//        myFirstList.add(2);
//        myFirstList.add(3);
//
//        List<Integer> mySecondList = new ArrayList<>();
//        mySecondList.add(4);
//        mySecondList.add(5);
//        mySecondList.add(6);
//
//        myFirstList.addAll(mySecondList);
//
//        System.out.println(myFirstList);
//
//        myFirstList.removeAll(mySecondList);
//
//        System.out.println(myFirstList);
//
//        Object[] array1 = myFirstList.toArray();
//        Integer[] array2 = mySecondList.toArray(new Integer[5]);
//        //Integer[] array2 = mySecondList.toArray(Integer[]::new);
//       for (Object num : array2) {
//           System.out.println(num);
//       }
//
//       myFirstList.remove(myFirstList.indexOf(3));
//        System.out.println(myFirstList);
//
//        LinkedList<Integer> linkedList = new LinkedList<>();

//        Node<Integer> node1 = new Node<>();
//        node1.setData(1);
//        Node<Integer> node2 = new Node<>();
//        node2.setData(2);
//        Node<Integer> node3 = new Node<>();
//        node3.setData(3);
//
//        System.out.println(node1.next.getData());
//        System.out.println(node2.previous.getData());

//        LinkedList<Node<Integer>> linkedList = new LinkedList<>();
//        node1.next = node2;
//        node2.previous = node1;
//        node2.next = node3;
//        node3.previous = node2;
        //       node3.next = node1;
//        node1.previous = node3;

//        linkedList.add(node1);
//        linkedList.add(node2);
//        linkedList.add(node3);
//
//        for (Node<Integer> node : linkedList) {
//            System.out.println(node.getData());
//        }

//       Node<Integer> head = node1;
//
//        while(head != null) {
//            System.out.println(head.getData());
//            head = head.next;
//        }

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Nece ad daxil etmek isteyirsiniz ? ");
//        Integer count = scanner.nextInt();
//        ArrayList<String> names = new ArrayList<>();
//        for (int i = 0; i < count; i++) {
//            System.out.println("Ad daxilin edin !");
//            names.add(scanner.next());
//        }
//
//        List<String> longerThan4 = names.stream().filter(n -> n.length() > 4).collect(Collectors.toList());
//
//        System.out.println(longerThan4);


//        Set<Integer> set = new HashSet<>();
//        set.add(1);
//        set.add(2);
//        set.add(3);
//        set.add(1);
//        set.add(16);
//        set.add(20);
//
//        System.out.println(set);x
//
//
//        Set<String> set2 = new HashSet<>();
//        set2.add("1");
//        System.out.println("1".hashCode()%16);
//        set2.add("2");
//        System.out.println("2".hashCode()%16);
//        set2.add("Muxtar");
//        System.out.println("Muxtar".hashCode()%16);
//        set2.add("Malik");
//        System.out.println("Malik".hashCode()%16);
//
//        System.out.println(set2);
//         set2.clear();
//         set2.remove();

//        Set<Integer> numbersSet = new TreeSet<>();
//
//        numbersSet.add(1);
//        numbersSet.add(4);
//        numbersSet.add(3);
//        numbersSet.add(5);
//        numbersSet.add(2);
//        numbersSet.add(6);
//        System.out.println(numbersSet);
//
//        List<String> list = new ArrayList<>();
//        list.add("A");
//        list.add("B");
//        list.add("C");
//        list.add("Dana");
//        list.add("A");
//        list.add("B");
//        list.add("C");
//        list.add("A");
//        Set<String> equalList = new HashSet<>(list);
//        System.out.println(equalList);
//        Set<String> equalTreeSet = new TreeSet<>(list);
//        System.out.println(equalTreeSet);


//        Queue<String> queue = new LinkedList<>();
//        queue.add("a");
//        queue.add("b");
//        queue.offer("c");
//        queue.offer("d");
//        System.out.println(queue);
//        var a = queue.poll();
//        System.out.println(a);
//        System.out.println(queue);
//
//        Queue<Integer> queue2 = new PriorityQueue<>();
//        queue2.add(1);
//        queue2.add(2);
//        queue2.offer(3);
//        queue2.offer(4);
//        System.out.println(queue2);
//
//        PriorityQueue<String> queue3 = new PriorityQueue<>();
//        queue3.add("hesen");
//        queue3.add("akif");
//        queue3.add("valeh");
//        queue3.add("sakit");
//
//        System.out.println(queue3);

//        Map<String, Integer> map = new TreeMap<>();
//        map.put("B", 1);
//        map.put("A", 2);
//        map.put("C", 3);
//        map.put("A", 4);
//
//        System.out.println(map);

//        Map<String, Integer> map2 = new HashMap<>();
//
//        System.out.println(map2.put("E", 0)); // geriye value-nun evvelki deyerini qaytarir. null
//        System.out.println(map2.put("E", 1)); // geriye value-nun evvelki deyerini qaytarir. 0
//        System.out.println(map2.get("E")); // geriye key-i E olanin value-sun qaytarir. 1
//        map2.put("B", 1);
//        map2.put("A", 2);
//        map2.put("C", 3);
//        map2.put("A", 4);
//        map2.put("B", 5);

//        System.out.println(map2.keySet());
//        System.out.println(map2.values());
//        System.out.println(map2);
//        System.out.println(map2.get("A"));
//        System.out.println(map2.entrySet());


        Map<Integer, String> mapString = new HashMap<>();
        mapString.put(1, "A");
        mapString.put(2, "B");
        mapString.put(3, "C");
        mapString.put(4, "D");
        mapString.put(5, "E");

        System.out.println(mapString.replace(8, "D"));
        System.out.println(mapString.replace(4, "F", "B"));
        System.out.println(mapString.replace(9, "A", "B"));
        System.out.println(mapString.values());




//        System.out.println(mapString.get(9));
//        System.out.println(mapString.getOrDefault(9, "Z")); // eger key-i 9 olan element olmazsa geriye defaultValue-nu qaytarir.

//        System.out.println(mapString.keySet());

        //Eger bize sirf key-ler lazimdisa bu daha duzgun variantdir.
//        for ( var key : mapString.keySet()) {
//            System.out.println(key);
//        }
//
//        //Eger bize  key ve value-lar birge lazimdisa bu daha duzgun variantdir.
//        for(Map.Entry<Integer, String> entry: mapString.entrySet()) {
//            // Map.Entry<Integer, String> bele yazdiqda Entry geriye key ve value-nu hansi tipleri teyin etmisikse o tipde qaytarir.
//            //Map.Entry bele yazsaydiq ise Entry geriye key ve value-nu object tipinde qaytaracaqdi.
//            System.out.println(entry.getKey());
//        }
//
//        for(Map.Entry entry: mapString.entrySet()) {
//            System.out.println(entry.getValue());
//        }



    }


}