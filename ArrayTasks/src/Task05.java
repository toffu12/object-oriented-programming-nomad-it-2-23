import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

class Book {
    String name;
    String writer;

    Book(String name, String writer) {
        this.name = name;
        this.writer = writer;
    }
}

public class Task05 {
    public static void main(String[] args) {
        List<Book> shelf = new ArrayList<>();

        shelf.add(new Book("Мастер и Маргарита", "Булгаков"));
        shelf.add(new Book("Руслан и Людмила", "Пушкин"));
        shelf.add(new Book("Война и мир", "Толстой"));
        shelf.add(new Book("Преступление и наказание", "Достоевский"));
        shelf.add(new Book("Белые ночи", "Достоевский"));

        Scanner input = new Scanner(System.in);
        System.out.print("Какого автора ищем? ");
        String targetAuthor = input.nextLine();

        findBooksByAuthor(shelf, targetAuthor);
    }

    private static void findBooksByAuthor(List<Book> books, String authorName) {
        System.out.println("Результаты поиска для: " + authorName);
        int matchCount = 0;

        for (Book item : books) {
            if (item.writer.equalsIgnoreCase(authorName)) {
                System.out.println(" > " + item.name);
                matchCount++;
            }
        }

        if (matchCount == 0) {
            System.out.println("К сожалению, произведений данного автора не найдено.");
        } else {
            System.out.println("Всего найдено: " + matchCount);
        }
    }
}