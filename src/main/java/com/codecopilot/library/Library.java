package com.codecopilot.library;
import java.io.IOException; import java.nio.file.Path; import java.util.*; import java.util.stream.Collectors;
public class Library {
  private final Persistence persistence; private final LibraryData data;
  public Library(Path baseDir){
    this.persistence = new Persistence(baseDir);
    LibraryData loaded;
    try { loaded = persistence.loadOrNull(); } catch (IOException e) { loaded = null; }
    if (loaded == null) { this.data = new LibraryData(); seed(); save(); } else { this.data = loaded; }
  }
  public void save(){ try { persistence.save(data); } catch (IOException e) { throw new RuntimeException("Failed to save data", e); } }
  public Author addAuthor(String name){ Objects.requireNonNull(name); int id=data.nextAuthorId++; Author a=new Author(id, name.trim()); data.authors.put(id,a); return a; }
  public boolean removeAuthor(int authorId){ boolean inUse=data.books.values().stream().anyMatch(b->b.getAuthorId()==authorId); if(inUse) return false; return data.authors.remove(authorId)!=null; }
  public List<Author> getAllAuthors(){ return sortById(data.authors.values()); }
  public Optional<Author> getAuthor(int id){ return Optional.ofNullable(data.authors.get(id)); }
  public List<Author> findAuthorByName(String q){ String s=q.toLowerCase(); return data.authors.values().stream().filter(a->a.getName().toLowerCase().contains(s)).sorted(Comparator.comparingInt(Author::getId)).collect(Collectors.toList()); }
  public Book addBook(String title,int authorId,int year,String isbn){ if(!data.authors.containsKey(authorId)) throw new IllegalArgumentException("Author not found: "+authorId); int id=data.nextBookId++; Book b=new Book(id, title.trim(), authorId, year, isbn.trim()); data.books.put(id,b); return b; }
  public boolean removeBook(int bookId){ Book b=data.books.get(bookId); if(b==null) return false; if(b.isBorrowed()) return false; return data.books.remove(bookId)!=null; }
  public List<Book> getAllBooks(){ return sortById(data.books.values()); }
  public Optional<Book> getBook(int id){ return Optional.ofNullable(data.books.get(id)); }
  public List<Book> findBooksByTitle(String q){ String s=q.toLowerCase(); return data.books.values().stream().filter(b->b.getTitle().toLowerCase().contains(s)).sorted(Comparator.comparingInt(Book::getId)).collect(Collectors.toList()); }
  public Member addMember(String name,String email){ int id=data.nextMemberId++; Member m=new Member(id, name.trim(), email.trim()); data.members.put(id,m); return m; }
  public boolean removeMember(int memberId){ Member m=data.members.get(memberId); if(m==null) return false; if(!m.getBorrowedBookIds().isEmpty()) return false; return data.members.remove(memberId)!=null; }
  public List<Member> getAllMembers(){ return sortById(data.members.values()); }
  public Optional<Member> getMember(int id){ return Optional.ofNullable(data.members.get(id)); }
  public void borrowBook(int bookId,int memberId){ Book b=data.books.get(bookId); if(b==null) throw new IllegalArgumentException("Book not found: "+bookId); Member m=data.members.get(memberId); if(m==null) throw new IllegalArgumentException("Member not found: "+memberId); if(b.isBorrowed()) throw new IllegalStateException("Book already borrowed"); b.markBorrowed(memberId); m.addBorrowedBook(bookId); }
  public void returnBook(int bookId,int memberId){ Book b=data.books.get(bookId); if(b==null) throw new IllegalArgumentException("Book not found: "+bookId); Member m=data.members.get(memberId); if(m==null) throw new IllegalArgumentException("Member not found: "+memberId); if(!b.isBorrowed() || !Objects.equals(b.getBorrowedByMemberId(), memberId)) throw new IllegalStateException("Book not borrowed by this member"); b.markReturned(); m.removeBorrowedBook(bookId); }
  private static <T> List<T> sortById(Collection<T> c){ return c.stream().sorted((a,b)->Integer.compare(getId(a), getId(b))).collect(Collectors.toList()); }
  private static int getId(Object o){ if(o instanceof Author a) return a.getId(); if(o instanceof Book b) return b.getId(); if(o instanceof Member m) return m.getId(); return 0; }
  private void seed(){ Author a1=addAuthor("Robert C. Martin"); Author a2=addAuthor("Joshua Bloch"); addBook("Clean Code", a1.getId(), 2008, "9780132350884"); addBook("Effective Java", a2.getId(), 2018, "9780134685991"); addMember("Alice","alice@example.com"); addMember("Bob","bob@example.com"); }
}