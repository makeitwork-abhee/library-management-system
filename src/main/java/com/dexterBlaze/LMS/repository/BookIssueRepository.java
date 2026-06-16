package com.dexterBlaze.LMS.repository;

import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.entity.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    @Query("""
                select bi from BookIssue bi where bi.status = "ISSUED"
            """)
    List<BookIssue> activeIssues();

    @Query("""
            select b from Book b join BookIssue bi on b.id = bi.book.id where bi.status = "ISSUED"
            """)
    List<Book> issuedBooks();
}
