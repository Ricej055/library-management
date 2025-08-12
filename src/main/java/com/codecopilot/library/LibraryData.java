package com.codecopilot.library;
import java.io.Serializable; import java.util.*;
class LibraryData implements Serializable {
  private static final long serialVersionUID = 1L;
  Map<Integer, Author> authors = new HashMap<>();
  Map<Integer, Book> books = new HashMap<>();
  Map<Integer, Member> members = new HashMap<>();
  int nextAuthorId = 1; int nextBookId = 1; int nextMemberId = 1;
}