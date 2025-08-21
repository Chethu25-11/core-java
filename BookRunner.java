public class BookRunner {
    public static void main(String[] args) {
       
        Author author = new Author();
        author.setName("Chetan Bhagat");
        author.setCountry("India");
        Book book = new Book();
        book.setTitle("2 States");
        book.setAuthor(author);
        book.printDetails();
    }
}
