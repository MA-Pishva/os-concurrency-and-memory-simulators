public class Main {
    public static void main(String[] args) throws InterruptedException {
        Reader reader = new Reader();
        Accenture accenture = new Accenture(reader.readVolunteers());

        accenture.openCompany();
    }
}
