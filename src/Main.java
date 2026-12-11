public class Main {
    public static <T> void swap(T[] array, int index1, int index2) {
        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    public static void main(String[] args) {

        String[] names = {"паша", "леша", "аня"};

        System.out.println("до перестановки");
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println();

        swap(names, 0, 2);

        System.out.println("после перестановки");
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println();

        Box<String, Integer, Float> box1 =
                new Box<>("первая", 10, 1.5f);

        Box<String, Integer, Float> box2 =
                new Box<>("вторая", 20, 2.5f);

        Box<String, Integer, Float> box3 =
                new Box<>("третья", 30, 3.5f);

        float sum = box1.getSecond() + box1.getThird()
                + box2.getSecond() + box2.getThird()
                + box3.getSecond() + box3.getThird();

        System.out.println("сумма всех чисел: " + sum);
    }
}