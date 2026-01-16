import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Author ourAuthor = new Author("Peter", "Watts", 10);
        Book authorsBook = new Book("Blindsight", 2006, ourAuthor, 384);

        //проверяем большая ли книга
        System.out.println("Эта книга большая? " + ((authorsBook.isBig()) ? "Да" : "Нет"));

        //берем любой текстовый ввод от пользователя и проверяем
        //есть ли вхождения в наименовании или имени или фамилии автора
        System.out.print("Введите пожалуйста текст для поиска. ");
        Scanner input = new Scanner(System.in);
        String text = input.nextLine();

        System.out.println("Эта книга содержит текст: " + text + "? " + ((authorsBook.matches(text)) ? "Да" : "Нет"));

        //получаем оценку книги
        System.out.println("Оценочная стоимость книги составляет: " + authorsBook.estimatePrice());
    }
}
