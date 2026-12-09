public class Main {

    public static void main(String[] args) {


        // Book
        Book book1 = new Book("Clean Code", 99.99, "Uncle Bob");
        Book book2 = new Book("How to Java", 199.99, "Foo");
        Book book3 = new Book("BackEnd", 9.95, "Boo");

        System.out.println("Book: ");
        System.out.println(book1.getName() + " price before discount " + book1.getPrice() + ", after discount " + book1.getDiscount());
        System.out.println(book2.getName() + " price before discount " + book2.getPrice() + ", after discount " + book2.getDiscount());
        System.out.println(book3.getName() + " price before discount " + book3.getPrice() + ", after discount " + book3.getDiscount());

        System.out.println();

         // Movie
        Movie movie1 = new Movie("Mr.Robot", 9999, "Maher");
        Movie movie2 = new Movie("Fresh prince", 15, "Wille");
        Movie movie3 = new Movie("Sherlock Holmes", 9.95, "Arthur Conan doer");

        System.out.println("Movie: ");
        System.out.println(movie1.getName() + " price before discount " + movie1.getPrice() + ", after discount " + movie1.getDiscount());
        System.out.println(movie2.getName() + " price before discount " + movie2.getPrice() + ", after discount " + movie2.getDiscount());
        System.out.println(movie3.getName() + " price before discount " + movie3.getPrice() + ", after discount " + movie3.getDiscount());


    }
}
