public class Download {
    String fileName;
    int sizeMb;

    public Download(String fileName, int sizeMb) {
        if (fileName == null || fileName.isBlank() || sizeMb <= 0)
            throw new IllegalArgumentException("Geçersiz dosya");

        this.fileName = fileName;
        this.sizeMb = sizeMb;
    }

    public String toString() {
        return fileName + " (" + sizeMb + " MB)";
    }
}
