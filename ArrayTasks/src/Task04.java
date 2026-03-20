import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task04 {
    public static void main(String[] args) {
        List<String> phoneStorage = new ArrayList<>();
        phoneStorage.add("Тахмина");
        phoneStorage.add("Сёма");

        List<String> simCard = new ArrayList<>();
        simCard.add("Сёма");
        simCard.add("Махнур");

        List<String> combinedList = new ArrayList<>();

        combinedList.addAll(phoneStorage);

        for (int i = 0; i < simCard.size(); i++) {
            String currentName = simCard.get(i);
            if (!combinedList.contains(currentName)) {
                combinedList.add(currentName);
            }
        }

        Collections.sort(combinedList);

        System.out.println("Синхронизированная книга контактов:");
        System.out.println(combinedList);
    }
}