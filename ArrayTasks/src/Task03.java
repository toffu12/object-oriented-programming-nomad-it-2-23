import java.util.ArrayList;
import java.util.Random;
import java.util.List;

public class Task03 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Random rng = new Random();

        for (int i = 0; i < 10; i++) {
            list.add(rng.nextInt(50) + 1);
        }

        System.out.println("Исходные значения: " + list);

        List<Integer> evenOnly = new ArrayList<>();

        for (Integer val : list) {
            if (val % 2 == 0) {
                evenOnly.add(val);
            }
        }

        list = evenOnly;

        System.out.println("Результат после фильтрации: " + list);
    }
}