//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.LinkedList;

/**
 *  Лямбда - выражения - это более короткая запись анонимного объекта,
 *  но есть условие: должен быть только ОДИН метод для переопределения,
 *  если 2 и более - нужен классический анонимный объект
 *
 */

public class Main {

    public static void main(String[] args) {

        SmartList<Book> books = new SmartList<>();
        books.filter((book) -> book.authors.size() > 3);        // можно убрать тип данных (в нашем случае класс Book (Book book1, Book book2) - > (book1, book2)
        books.sort((book1, book2) -> book1.getPageCount() - book2.getPageCount());                                                            // если условие - это одна строка, то можно убрать {} и return
        books.<BookCard>map((book) -> new BookCard(book.getName(), book.getIsbn(), book.authors.size()));                               // во что хотим преобразовать

        SmartList<BookCard> cards = books.filter((b) -> b.getPageCount() > 4)
                .sort((a, b) -> a.authors.size() - b.authors.size())
                .map((b) -> new BookCard(()));

        LinkedList<String> list = new LinkedList<>();
        list.stream().map().filter().sorted();

    }
}