package practice;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamsPractice {

    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");
        fruits.add("Orange");
        fruits.add("Cherry");

        String ans = fruits.stream().filter(s -> s.startsWith("C")).map(String::toUpperCase).reduce("names are: ", (s1,s2) -> s1+s2+" ");
        System.out.println(ans);

        fruits.forEach(s -> System.out.println(s));

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(21);
        numbers.add(33);
        numbers.add(45);
        numbers.add(67);
        numbers.add(33);
        numbers.add(88);

        ArrayList<Integer> ans1 = numbers.stream().filter(n -> (n%2 != 0)).sorted().collect(Collectors.toCollection(ArrayList::new));
        ans1.forEach(s -> System.out.println(s));

        int sum = numbers.stream().sorted().reduce(0, (n1,n2) -> n1+n2);
        System.out.println("Sum of numbers: "+sum);

        Stream.iterate(2, n -> n*2).limit(5).forEach(s -> System.out.println(s));


        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(22);
        arrayList.add(45);
        arrayList.add(7);
        arrayList.add(35);
        arrayList.add(56);
        arrayList.add(78);
        arrayList.add(99);

        arrayList.stream().parallel().forEach(s -> System.out.println(s+ " "+ Thread.currentThread().getName()));
        arrayList.parallelStream().forEach(s -> System.out.println(s+ " "+ Thread.currentThread().getName()));

        System.out.println("=======================================================");

        IntStream.iterate(1 , n -> n+1).limit(10).forEach(s -> System.out.print(s+ " "));

    }
}
