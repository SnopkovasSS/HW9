//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class App {

    public static void main(String[] args) {
        Author author1 = new Author("Лев", "Толстой");
        Author author2 = new Author("Фёдор", "Достоевский");

        Book book1 = new Book("Война и мир", author1, 1869);
        Book book2 = new Book("Преступление и наказание", author2, 1866);

        System.out.println(book1.getTitle() + ", автор " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", издан " + book1.getPublicationYear());
        System.out.println(book2.getTitle() + ", автор " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName() + ", издан " + book2.getPublicationYear());


    }
}




