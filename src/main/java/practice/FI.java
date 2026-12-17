package practice;

import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@FunctionalInterface
interface Function {
    int operation(int a, int b);
}
public class FI {

    public static void main(String[] args) {
        Function f1 = (a, b) -> a + b;
        Function f2 = (a, b) -> a * b;
        Function f3 = (a, b) -> a - b;

        int add = f1.operation(7,6);
        int multiply = f2.operation(7,6);
        int subtract = f3.operation(7,6);

        System.out.println("Addition: " + add);
        System.out.println("Multiplication: " + multiply);
        System.out.println("Subtraction: " + subtract);

        System.out.println("====================================");

        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(15));

        System.out.println("====================================");

        Predicate<String> isEmpty = s -> s.isEmpty();
        System.out.println(isEmpty.test(""));
        System.out.println(isEmpty.test("Sumanvitha"));

        System.out.println("====================================");
        Predicate<String> isLowerCase = s-> s.equals(s.toLowerCase());
        Predicate<String> startWiths = s-> s.startsWith("s");
        System.out.println(isLowerCase.and(startWiths).test("sumanvitha"));

        System.out.println("====================================");
        System.out.println(isLowerCase.or(startWiths).test("radhika"));

        System.out.println("====================================");
        System.out.println(isLowerCase.negate().or(startWiths).test("Radhika"));



        System.out.println("====================================");
        Predicate<String> name = Predicate.isEqual("Sumanvitha");
        System.out.println(name.test("Sumanvitha"));
        System.out.println(name.test("Radhika"));

        System.out.println("====================================");
        Consumer<String> show = s -> System.out.println(s);
        show.accept("Hello Sumanvitha");

        System.out.println("====================================");
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        Consumer<ArrayList<Integer>> ops = list -> list.stream().map(n -> n * 2).forEach(n -> System.out.println(n));
        ops.accept(numbers);

        numbers.forEach(n -> System.out.println(n));
        System.out.println("====================================");
        ArrayList<Integer> newList = numbers.stream().map(n -> n*2).collect(Collectors.toCollection(ArrayList::new));
        numbers.forEach(n -> System.out.println(n));
        newList.forEach(n -> System.out.println(n));

        System.out.println("====================================");
        Supplier<String> wish = () -> "Hey hi, Sumanvitha";
        System.out.println(wish.get());

        System.out.println("====================================");
        ArrayList<String> names = new ArrayList<>();
        names.add("Sumanvitha");
        names.add("Radhika");
        names.add("Divya");
        names.forEach(FI::print);

        System.out.println("====================================");
        String[] flowers = new String[10];
        Optional<String> word = Optional.ofNullable(flowers[5]);
        if(word.isPresent()){
            System.out.println(word.get());
        } else{
            System.out.println("Character not found");
        }

        System.out.println("====================================");
        int[] arr = {1,2,3,4,5};
        Optional<Integer> max = Optional.ofNullable(arr[1]);
        System.out.println(max.get());
    }

    private static void print(String s){
        System.out.println(s);
    }
}
