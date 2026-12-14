public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Aleyna Bozkurt | 250053403");

        BrowserHistory browser = new BrowserHistory("https://google.com");
        browser.printState();

        String[] pages = {
            "https://kronikkitap.com",
            "https://youtube.com",
            "https://wikipedia.org",
            "https://github.com"
        };

        for (String page : pages) {
            browser.visit(page);
            browser.printState();
        }

        browser.back();
        browser.printState();
        browser.back();
        browser.printState();
        browser.forward();
        browser.printState();

        browser.visit("https://instagram.com");
        browser.printState();

        while (browser.back())
            browser.printState();

        try {
            browser.visit("http://kitap.com");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        DownloadManager manager = new DownloadManager();

        String[] files = {
            "Aleyna.pdf", "Bizans.pdf", "Cengiz.pdf",
            "Divan.pdf", "Edebiyat.pdf", "Fatih.pdf",
            "Gokturkler.pdf", "Hunlar.pdf", "Istanbul.pdf"
        };

        for (int i = 0; i < 6; i++) {
            manager.add(new Download(files[i], 10));
            manager.printState();
        }

        for (int i = 0; i < 3; i++) {
            manager.processNext();
            manager.printState();
        }

        for (int i = 6; i < 9; i++) {
            manager.add(new Download(files[i], 10));
            manager.printState();
        }

        for (int i = 0; i < 7; i++) {
            manager.processNext();
            manager.printState();
        }
    }
}
