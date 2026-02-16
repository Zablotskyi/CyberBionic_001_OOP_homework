public class Author {
    private String author;

    public Author(String author) {
        this.author = author;
    }

    public Author() {
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Author{" +
                "author='" + author + '\'' +
                '}';
    }

    public void show() {
        System.out.println("Author: " + author);
    }
}
