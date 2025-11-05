
    import java.util.*;

    class ArrayListExample {
        public static void main(String[] args) {
            ArrayList<String> list = new ArrayList<>();
            list.add("Apple");
            list.add("Banana");
            list.add("Mango");
            list.add("Orange");

            System.out.println(list);

            list.remove("Mango");
            System.out.println(list);

            System.out.println(list.get(1));

            System.out.println(list.size());
        }
    }

