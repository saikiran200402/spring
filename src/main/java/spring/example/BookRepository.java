
package spring.example;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.Entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}