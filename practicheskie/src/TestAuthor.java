public class TestAuthor {
    public static void main(String[] args) {
        Author author = new Author(
                "Анна Иванова",
                "anna@mail.ru",
                'f'
        );

        System.out.println(author);

        System.out.println("Имя: " + author.getName());
        System.out.println("Email: " + author.getEmail());
        System.out.println("Пол: " + author.getGender());

        author.setEmail("newmail@mail.ru");

        System.out.println("Новый email: " + author.getEmail());
    }
}
