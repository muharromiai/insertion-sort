public class Main {
    public static void main(String[] args) {
        Insertion list = new Insertion();

        list.addLast(9);
        list.addLast(2);
        list.addLast(5);
        list.addLast(1);
        list.addLast(3);
        list.addLast(4);
        list.addLast(11);
        list.addLast(12);
        list.addLast(17);
        list.addLast(13);
        list.addLast(14);

        System.out.println("Data sebelum sorting:");
        list.listData();

        list.insertionSort();

        System.out.println("Data setelah sorting:");
        list.listData();
    }
}