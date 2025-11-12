public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Дюма", "Александр");
        Author author2 = new Author("Кристи", "Агата");
        Book book1 = new Book("Граф Монте-Кристо", author1, 1846);
        Book book2 = new Book("10 негритят", author2, 1939);
        System.out.println("Книга №1");
        System.out.println("Название: " + book1.getTitle());
        System.out.println("Автор: " + book1.getAuthor().getLastName() + " " + book1.getAuthor().getFirstName());
        System.out.println("Год публикации: " + book1.getPublicationYear());
        System.out.println("Книга №2");
        System.out.println("Название: " + book2.getTitle());
        System.out.println("Автор: " + book2.getAuthor().getLastName() + " " + book2.getAuthor().getFirstName());
        System.out.println("Год публикации: " + book2.getPublicationYear());
        book1.setPublicationYear(1844);
        System.out.println("Обновленный год публикации книги №1 " + book1.getPublicationYear());
    }
}