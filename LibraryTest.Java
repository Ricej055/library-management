@AfterEach
void cleanup() throws Exception {
    if (Files.exists(temp)) {
        Files.walk(temp)
            .sorted((a,b) -> b.getNameCount()-a.getNameCount())
            .forEach(p -> { try { Files.deleteIfExists(p); } catch (Exception ignored) {} });
    }
}

@Test
void addBorrowReturnFlow() {
    Library lib = new Library(temp);
    int initialBooks = lib.getAllBooks().size();
    Author a = lib.addAuthor("Tester");
    Book b = lib.addBook("Test-Driven Java", a.getId(), 2024, "X-1");
    Member m = lib.addMember("Unit", "unit@test");

    assertEquals(initialBooks + 1, lib.getAllBooks().size());
    lib.borrowBook(b.getId(), m.getId());
    assertTrue(lib.getBook(b.getId()).orElseThrow().isBorrowed());
    lib.returnBook(b.getId(), m.getId());
    assertFalse(lib.getBook(b.getId()).orElseThrow().isBorrowed());

    lib.save();
    // Reload to verify persistence
    Library reloaded = new Library(temp);
    assertTrue(reloaded.getBook(b.getId()).isPresent());
}