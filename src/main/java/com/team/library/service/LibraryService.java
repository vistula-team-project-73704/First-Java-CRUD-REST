package com.team.library.service;

import com.team.library.model.Book;
import com.team.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class LibraryService {
    private final BookRepository repository;

    public LibraryService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> browseBooks(String query, boolean onlyAvailable) {
        List<Book> books = (query != null && !query.isBlank())
                ? repository.searchByKeyword(query.trim())
                : repository.findAll();

        if (onlyAvailable) {
            return books.stream()
                    .filter(b -> b.getAvailableCopies() > 0)
                    .toList();
        }
        return books;
    }

    public Book getBookById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Book #" + id + " does not exist on our shelf."));
    }

    public Book addBook(Book newBook) {
        validateBookInput(newBook);
        if (newBook.getGenre() == null || newBook.getGenre().isBlank()) {
            newBook.setGenre("General");
        }
        if (newBook.getVibeTag() == null || newBook.getVibeTag().isBlank()) {
            newBook.setVibeTag("Cozy Read");
        }
        newBook.setId(null);
        newBook.setAvailableCopies(newBook.getTotalCopies());
        return repository.save(newBook);
    }

    public Book updateBook(Long id, Book updatedBook) {
        validateBookInput(updatedBook);
        Book existing = getBookById(id);

        int currentlyBorrowed = existing.getTotalCopies() - existing.getAvailableCopies();
        if (updatedBook.getTotalCopies() < currentlyBorrowed) {
            throw new IllegalArgumentException(
                    "Total copies (" + updatedBook.getTotalCopies() + ") cannot be less than currently borrowed copies (" + currentlyBorrowed + ")."
            );
        }

        existing.setTitle(updatedBook.getTitle().trim());
        existing.setAuthor(updatedBook.getAuthor().trim());
        existing.setGenre((updatedBook.getGenre() == null || updatedBook.getGenre().isBlank())
                ? "General" : updatedBook.getGenre().trim());
        existing.setVibeTag((updatedBook.getVibeTag() == null || updatedBook.getVibeTag().isBlank())
                ? "Cozy Read" : updatedBook.getVibeTag().trim());
        existing.setTotalCopies(updatedBook.getTotalCopies());
        existing.setAvailableCopies(updatedBook.getTotalCopies() - currentlyBorrowed);

        return repository.save(existing);
    }

    public Book borrowBook(Long id, String readerName) {
        if (readerName == null || readerName.isBlank()) {
            throw new IllegalArgumentException("Tell us who is borrowing the book (readerName is required).");
        }
        Book book = getBookById(id);
        String cleanReader = readerName.trim();

        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("Sorry! All copies of '" + book.getTitle() + "' are currently checked out.");
        }
        if (book.getBorrowedBy().contains(cleanReader)) {
            throw new IllegalStateException(cleanReader + " already has a copy of '" + book.getTitle() + "' checked out.");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        book.getBorrowedBy().add(cleanReader);
        return repository.save(book);
    }

    public Book returnBook(Long id, String readerName, String reviewNote) {
        if (readerName == null || readerName.isBlank()) {
            throw new IllegalArgumentException("Please provide the readerName returning this book.");
        }
        Book book = getBookById(id);
        String cleanReader = readerName.trim();

        if (!book.getBorrowedBy().remove(cleanReader)) {
            throw new IllegalStateException(cleanReader + " does not have '" + book.getTitle() + "' checked out.");
        }

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        if (reviewNote != null && !reviewNote.isBlank()) {
            book.getReaderNotes().add(cleanReader + ": \"" + reviewNote.trim() + "\"");
        }
        return repository.save(book);
    }

    public void removeBook(Long id) {
        Book book = getBookById(id);
        if (book.getAvailableCopies() < book.getTotalCopies()) {
            throw new IllegalStateException("Cannot remove '" + book.getTitle() + "' while copies are still borrowed!");
        }
        repository.deleteById(id);
    }

    public long getTotalBookCount() {
        return repository.count();
    }

    public Map<String, Object> getShelfSummary() {
        List<Book> all = repository.findAll();
        int totalTitles = all.size();
        int totalCopies = all.stream().mapToInt(Book::getTotalCopies).sum();
        int availableCopies = all.stream().mapToInt(Book::getAvailableCopies).sum();

        return Map.of(
                "libraryName", "The Cozy Corner Community Library",
                "totalTitles", totalTitles,
                "totalPhysicalCopies", totalCopies,
                "availableOnShelf", availableCopies,
                "currentlyCheckedOut", totalCopies - availableCopies
        );
    }

    private void validateBookInput(Book book) {
        if (book == null || book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("Every book needs a title!");
        }
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("Author name cannot be empty.");
        }
        if (book.getTotalCopies() < 1) {
            throw new IllegalArgumentException("You must have at least 1 copy.");
        }
    }
}
