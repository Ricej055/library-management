package com.codecopilot.library;
import java.io.Serializable; import java.util.Objects;
public class Author implements Serializable {
  private static final long serialVersionUID = 1L;
  private final int id; private String name;
  public Author(int id,String name){this.id=id;this.name=name;}
  public int getId(){return id;} public String getName(){return name;}
  public void setName(String name){this.name=name;}
  @Override public boolean equals(Object o){ if(this==o)return true; if(o==null||getClass()!=o.getClass())return false; Author a=(Author)o; return id==a.id; }
  @Override public int hashCode(){ return Objects.hash(id); }
  @Override public String toString(){ return id + ": " + name; }
}