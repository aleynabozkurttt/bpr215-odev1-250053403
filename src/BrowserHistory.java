public class BrowserHistory {
    LinkedStack<String> backStack = new LinkedStack<>();
    LinkedStack<String> forwardStack = new LinkedStack<>();
    String currentPage;

    public BrowserHistory(String url) {
        checkUrl(url);
        currentPage = url;
    }

    private void checkUrl(String url) {
        if (url == null || !url.startsWith("https://"))
            throw new IllegalArgumentException("Geçersiz adres");
    }

    public void visit(String url) {
        checkUrl(url);
        backStack.push(currentPage);
        forwardStack.clear();
        currentPage = url;
    }

    public boolean back() {
        if (backStack.isEmpty())
            return false;

        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty())
            return false;

        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return true;
    }

    public void printState() {
        System.out.println(currentPage + " Geri: " + backStack
                + " İleri: " + forwardStack);
    }
}
