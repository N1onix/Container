public class Main {
    public static void main(String[] args) {
        Container<String> container = new Container<>();

        container.add("Hello");
        container.add("World");

        System.out.println("Size: " + container.size());
        System.out.println("Element 0: " + container.get(0));
        System.out.println("Element 1: " + container.get(1));

        container.remove(0);
        System.out.println("After remove - Size: " + container.size());
        System.out.println("Element 0: " + container.get(0));
    }
}
