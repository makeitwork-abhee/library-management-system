package com.dexterBlaze.LMS.service.impl;

import com.dexterBlaze.LMS.dto.BookIssueDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.entity.BookIssue;
import com.dexterBlaze.LMS.entity.Member;
import com.dexterBlaze.LMS.enums.IssueStatus;
import com.dexterBlaze.LMS.exception.BookUnavailableException;
import com.dexterBlaze.LMS.exception.IssueRecordNotFoundException;
import com.dexterBlaze.LMS.exception.MaximumBookLimitExceededException;
import com.dexterBlaze.LMS.repository.BookIssueRepository;
import com.dexterBlaze.LMS.service.BookIssueService;
import com.dexterBlaze.LMS.service.BookService;
import com.dexterBlaze.LMS.service.MemberService;
import com.dexterBlaze.LMS.utils.GenericMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookIssueServiceImpl implements BookIssueService {
    @Autowired
    BookService bookService;

    @Autowired
    MemberService memberService;


    public final BookIssueRepository bookIssueRepository;
    public final GenericMapper mapper;

    public BookIssueServiceImpl(BookIssueRepository bookIssueRepository, GenericMapper mapper) {
        this.bookIssueRepository = bookIssueRepository;
        this.mapper = mapper;
    }


    @Override
    @Transactional
    public Result<BookIssue> issueBook(BookIssueDto bookIssueDto) {
        Book book = bookService.getBookByBookId(bookIssueDto.getBookId()).getData();
        boolean isBookPresent = book != null;

        Member member = memberService.getMemberByMemberId(bookIssueDto.getMemberId()).getData();
        boolean isMemberPresent = member != null;

        if(isBookPresent && isMemberPresent) {

            boolean  hasMaximumIssueLimitExceeded =  hasMaximumIssueLimitExceeded(member);

            if(isBookAvailable(book) && !hasMaximumIssueLimitExceeded) {
                book.setAvailableCopies(book.getAvailableCopies() - 1);

                BookIssue bookIssue = BookIssue.builder()
                        .issueDate(bookIssueDto.getIssueDate())
                        .returnDate(bookIssueDto.getReturnDate())
                        .book(book)
                        .member(member)
                        .status(IssueStatus.ISSUED.toString())
                        .build();
//                book.getBookIssues().add(bookIssue);
//                member.getBookIssues().add(bookIssue);
                Long issueId = bookIssueRepository.save(bookIssue).getId();

                System.out.println(member.getBookIssues().size());
                for(BookIssue b : bookIssue.getMember().getBookIssues()) {
                    System.out.print(b.getId() + " ");
                }
                System.out.println();

                return new Result<>("201", "Book " + book.getTitle() +
                        " to member " + member.getName()  +
                        " has been ISSUED. Issue ID : " + issueId, bookIssue);
            }
        }
        return new Result<>("400", "Book not issued");
    }

    @Override
    @Transactional
    public Result<BookIssueDto> returnBook(Long issueId) {
        Optional<BookIssue> bookIssueOptional = bookIssueRepository.findById(issueId);
        if(bookIssueOptional.isEmpty()) {
            throw new IssueRecordNotFoundException("Issue record for issue id : " + issueId + " not found.");
        }
        else if(bookIssueOptional.get().getStatus().equals(IssueStatus.RETURNED.toString())){
            return new Result<>("400", "Book already returned for Issue ID : " + issueId);
        }else {
            BookIssue bookIssue = bookIssueOptional.get();
            bookIssue.setReturnDate(LocalDate.now());
            bookIssue.setStatus(IssueStatus.RETURNED.toString());
            bookIssue.getBook().setAvailableCopies(bookIssue.getBook().getAvailableCopies()+1);
//            System.out.println("Before removing : ");
//            for(BookIssue b : bookIssue.getMember().getBookIssues()) {
//                System.out.print(b.getId() + " ");
//            }
//            System.out.println();
//            List<BookIssue> revisedList =
//                    bookIssue.getMember().getBookIssues()
//                            .stream()
//                            .filter(bookIssue1 -> !Objects.equals(bookIssue1.getId(), bookIssue.getId()))
//                            .collect(Collectors.toList());
//            bookIssue.getMember().setBookIssues(revisedList);
//            System.out.println("After removing : ");
//            for(BookIssue b : bookIssue.getMember().getBookIssues()) {
//                System.out.print(b.getId() + " ");
//            }
//            System.out.println();
//            System.out.println("Size :  " + bookIssue.getMember().getBookIssues().size());

            bookIssueRepository.save(bookIssue);
            BookIssueDto bookIssueDto = BookIssueDto.builder()
                    .issueDate(bookIssue.getIssueDate())
                    .returnDate(bookIssue.getReturnDate())
                    .status(bookIssue.getStatus())
                    .build();

            return new Result<>("200", "Book returned.", bookIssueDto);
        }
    }

    @Override
    public Result<List<BookIssue>> activeIssues() {
        List<BookIssue> activeIssues = bookIssueRepository.activeIssues();
        if(activeIssues.isEmpty()) {
            return new Result<>("404",  "No active issues found");
        } else {
            return new Result<>("200", "Found active issues", activeIssues);
        }
    }

    @Override
    public Result<List<Book>> memberIssuedBooks() {
        List<Book> issuedBooks =  bookIssueRepository.issuedBooks();
        if(issuedBooks.isEmpty()) {
            return new Result<>("404", "No issued books found");
        } else {
            return new Result<>("200", "Found issued books", issuedBooks);
        }
    }

    private boolean hasMaximumIssueLimitExceeded(Member member) {
        if (bookIssueRepository.noOfBooksIssuedCurrentlyToAMember(member.getId()) >= 3) {
            throw new MaximumBookLimitExceededException("Book issue limit for member id :" + member.getId() + "has reached maximum");
        } else {
            return false;
        }
    }

    private boolean isBookAvailable(Book book) {
        if (book.getAvailableCopies() <= 0) {
            throw new BookUnavailableException("Book with book id : " + book.getId() + " is not available currently");
        } else {
            return true;
        }
    }
}