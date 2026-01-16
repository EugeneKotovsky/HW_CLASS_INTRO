
public class Book {
    public String title;
    public int releaseYear;
    public Author author;
    public int pages;

    public Book(String title, int releaseYear, Author author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }

    public boolean isBig() {
        return pages > 500;
    }

    public boolean matches(String word) {
        if (title.contains(word) || author.name.contains(word) || author.surname.contains(word)) {
            return true;
        }
        return false;
    }

    public int estimatePrice() {
        int price = pages * 3 * (int) Math.floor(Math.sqrt(author.rating));
        return (price < 250) ? 250 : price;
    }

}
