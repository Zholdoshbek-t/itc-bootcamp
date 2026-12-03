package classwork.objects;

public class Book {
    private int isbn;
    private String title;
    private int price;

    public Book(int isbn, String title, int price) {
        this.isbn = isbn;
        this.title = title;
        this.price = price;
    }
    public int getIsbn() { return this.isbn; }
    public String getTitle() { return this.title; }
    public int getPrice() { return this.price; }

    @Override
    public boolean equals(Object book) {
        if (!(book instanceof Book)) {
            return false;
        }
        Book givenBook = (Book) book;
        if (getIsbn() == givenBook.getIsbn()) return true;
        else return false;
    }
}
