public class DownloadManager {
    CircularArrayQueue<Download> queue = new CircularArrayQueue<>();
    int pendingMb;

    public void add(Download download) {
        queue.enqueue(download);
        pendingMb += download.sizeMb;
    }

    public void processNext() {
        if (queue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }

        Download download = queue.dequeue();
        pendingMb -= download.sizeMb;
        System.out.println(download + " indirildi");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println(queue + " Sayı: " + queue.size()
                + " Kapasite: " + queue.capacity()
                + " Toplam: " + pendingMb + " MB");
    }
}
