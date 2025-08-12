private final int id;
private String title;
private int authorId;
private int year;
private String isbn;
private boolean borrowed;
private Integer borrowedByMemberId; // null when available

public Book(int id, String title, int authorId, int year, String isbn) {
    this.id = id;
    this.title = title;
    this.authorId = authorId;
    this.year = year;
    this.isbn = isbn;
    this.borrowed = false;
    this.borrowedByMemberId = null;
}

public int getId() { return id; }
public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }
public int getAuthorId() { return authorId; }
public void setAuthorId(int authorId) { this.authorId = authorId; }
public int getYear() { return year; }
public void setYear(int year) { this.year = year; }
public String getIsbn() { return isbn; }
public void setIsbn(String isbn) { this.isbn = isbn; }
public boolean isBorrowed() { return borrowed; }
public Integer getBorrowedByMemberId() { return borrowedByMemberId; }

void markBorrowed(Integer memberId) {
    // why: keep single source of truth for borrow state
    this.borrowed = true;
    this.borrowedByMemberId = memberId;
}

void markReturned() {
    this.borrowed = false;
    this.borrowedByMemberId = null;
}

@Override public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Book book = (Book) o;
    return id == book.id;
}

@Override public int hashCode() { return Objects.hash(id); }

@Override public String toString() {
    String status = borrowed ? ("[borrowed by " + borrowedByMemberId + "]") : "[available]";
    return id + ": " + title + " (" + year + ") by " + authorId + "  " + status;
}