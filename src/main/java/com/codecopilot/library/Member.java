package com.codecopilot.library;
import java.io.Serializable; import java.util.*;
public class Member implements Serializable {
  private static final long serialVersionUID = 1L;
  private final int id; private String name; private String email;
  private final Set<Integer> borrowedBookIds=new HashSet<>();
  public Member(int id,String name,String email){this.id=id;this.name=name;this.email=email;}
  public int getId(){return id;} public String getName(){return name;} public void setName(String name){this.name=name;}
  public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
  public Set<Integer> getBorrowedBookIds(){return borrowedBookIds;}
  void addBorrowedBook(int bookId){borrowedBookIds.add(bookId);} void removeBorrowedBook(int bookId){borrowedBookIds.remove(bookId);}
  @Override public boolean equals(Object o){ if(this==o)return true; if(o==null||getClass()!=o.getClass())return false; Member m=(Member)o; return id==m.id; }
  @Override public int hashCode(){ return Objects.hash(id); }
  @Override public String toString(){ return id + ": " + name + " <" + email + ">"; }
}