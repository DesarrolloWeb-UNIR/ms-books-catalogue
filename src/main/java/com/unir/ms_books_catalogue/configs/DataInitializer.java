package com.unir.ms_books_catalogue.configs;

import com.unir.ms_books_catalogue.data.model.Book;
import com.unir.ms_books_catalogue.data.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BookRepository repository;

    public DataInitializer(BookRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        if (repository.count() > 0) {
            System.out.println("📚 Catálogo ya tiene libros cargados, no se insertan de nuevo.");
            return;
        }

        List<Book> books = List.of(
                createBook(1L, "Clean Code", "Robert C. Martin", "Software", "9780132350884", 5,
                        29.99, 50, 464,
                        "https://covers.openlibrary.org/b/isbn/9780132350884-L.jpg",
                        "Una guía de principios ágiles de software para escribir código limpio y mantenible."),

                createBook(2L, "Design Patterns", "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides (GoF)",
                        "Arquitectura", "9780201633610", 5,
                        34.99, 30, 416,
                        "https://covers.openlibrary.org/b/isbn/9780201633610-L.jpg",
                        "Elementos de software reutilizable orientado a objetos - El libro clásico de patrones de diseño."),

                createBook(3L, "Refactoring", "Martin Fowler", "Software", "9780201485677", 5,
                        39.99, 25, 448,
                        "https://covers.openlibrary.org/b/isbn/9780201485677-L.jpg",
                        "Mejorando el diseño de código existente."),

                createBook(4L, "Spring in Action", "Craig Walls", "Frameworks", "9781617294945", 4,
                        32.99, 40, 520,
                        "https://covers.openlibrary.org/b/isbn/9781617294945-L.jpg",
                        "Spring Framework 5 y Spring Boot 2"),

                createBook(5L, "Effective Java", "Joshua Bloch", "Java", "9780134685991", 5,
                        27.99, 60, 412,
                        "https://covers.openlibrary.org/b/isbn/9780134685991-L.jpg",
                        "Mejores prácticas para la plataforma Java"),

                createBook(6L, "Domain Driven Design", "Eric Evans", "Arquitectura", "9780321125217", 5,
                        42.99, 20, 560,
                        "https://covers.openlibrary.org/b/isbn/9780321125217-L.jpg",
                        "Abordando la complejidad en el corazón del software"),

                createBook(7L, "Microservices Patterns", "Chris Richardson", "Microservicios", "9781617294549", 4,
                        37.99, 35, 520,
                        "https://covers.openlibrary.org/b/isbn/9781617294549-L.jpg",
                        "Con ejemplos en Java"),

                createBook(8L, "Kubernetes Up & Running", "Kelsey Hightower", "DevOps", "9781492046530", 4,
                        31.99, 45, 320,
                        "https://covers.openlibrary.org/b/isbn/9781492046530-L.jpg",
                        "Sumérgete en el futuro de la infraestructura"),

                createBook(9L, "The Pragmatic Programmer", "Andrew Hunt", "Programación", "9780201616224", 5,
                        33.99, 55, 352,
                        "https://covers.openlibrary.org/b/isbn/9780201616224-L.jpg",
                        "De aprendiz a maestro"),

                createBook(10L, "Building Event-Driven Microservices", "Adam Bellemare", "Microservicios", "9781492057895", 4,
                        35.99, 25, 400,
                        "https://covers.openlibrary.org/b/isbn/9781492057895-L.jpg",
                        "Aprovechando datos organizacionales a escala")
        );

        repository.saveAll(books);
        System.out.println("✅ 10 libros de prueba con imágenes de Open Library insertados correctamente.");

        // Mostrar los libros insertados para verificar
        System.out.println("📊 Libros insertados:");
        repository.findAll().forEach(book ->
                System.out.println("   - " + book.getTitle() + " | ISBN: " + book.getIsbn())
        );
    }

    private Book createBook(Long id, String title, String author, String category,
                            String isbn, int rating, double price, int stock,
                            int pages, String imageUrl, String description) {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setIsbn(isbn);
        book.setRating(rating);
        book.setVisible(true);
        book.setPublicationDate(LocalDate.now().minusYears(1));
        book.setPrice(price);
        book.setStock(stock);
        book.setPages(pages);
        book.setImageUrl(imageUrl);
        book.setDescription(description);
        return book;
    }
}