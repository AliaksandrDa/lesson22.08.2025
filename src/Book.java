import java.util.ArrayList;

public class Book {

    // поля класса
    private String isbn;
    private String name;
    private int pageCount;
    public ArrayList<String> authors;    // = new ArrayList<>(); - можно было выделить память вот так

    Book() {
        this.authors = new ArrayList<>();
    }

    private String genre;

    // геттеры и сеттеры для полей
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    //


}
