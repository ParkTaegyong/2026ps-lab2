package J062.model;

public class Book {
    String bookName;
    String author;
    String category;
    String price;
    String bookBirth;

    public Book() {
    }

    public Book(String bookName) {
        this.bookName = bookName;
    }

    public Book(String bookName, String author, String price, String bookBirth) {
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.bookBirth = bookBirth;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getBookBirth() {
        return bookBirth;
    }

    public void setBookBirth(String bookBirth) {
        this.bookBirth = bookBirth;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }
    public String toString(){
        return String.format("%s | 저자  %s | 카테고리 %s | 가격 %s | 출간년도 %s", bookName, author, category, price,bookBirth);
    }
}
