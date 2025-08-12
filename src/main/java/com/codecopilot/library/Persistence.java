package com.codecopilot.library;
import java.io.*; import java.nio.file.*;
class Persistence {
  private final Path dataDir; private final Path dataFile;
  Persistence(Path baseDir){ this.dataDir=baseDir.resolve("data"); this.dataFile=dataDir.resolve("library.dat"); }
  void ensureDataDir() throws IOException { if(!Files.exists(dataDir)) Files.createDirectories(dataDir); }
  void save(LibraryData data) throws IOException {
    ensureDataDir();
    try (ObjectOutputStream oos=new ObjectOutputStream(new BufferedOutputStream(Files.newOutputStream(dataFile)))) { oos.writeObject(data); }
  }
  LibraryData loadOrNull() throws IOException {
    if(!Files.exists(dataFile)) return null;
    try (ObjectInputStream ois=new ObjectInputStream(new BufferedInputStream(Files.newInputStream(dataFile)))) {
      Object o; try { o=ois.readObject(); } catch (ClassNotFoundException e) { throw new IOException("Corrupted data file", e); }
      return (LibraryData) o;
    }
  }
}