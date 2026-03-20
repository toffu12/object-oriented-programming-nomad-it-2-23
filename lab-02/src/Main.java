public class Main {
    public static void main(String[] args) {
        CustomArrayList list = new CustomArrayList();

        int[] values = {10, 3, 54, 1, 22};
        for (int v : values) {
            list.add(v);
        }

        System.out.println("Исходные данные: " + list);

        list.sort();
        System.out.println("Сортировка (возрастание): " + list);

        list.sort((n1, n2) -> n2.compareTo(n1));
        System.out.println("Сортировка (убывание): " + list);
    }
}