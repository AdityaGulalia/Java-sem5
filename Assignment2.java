//Q1
public class LibraryApp {

    static abstract class LibraryResource {
        private int resourceId;
        private String title;
        private String author;
        protected static String libraryName = "Smart Library";
        private static int resourceCounter = 0;

        public LibraryResource(int resourceId, String title, String author) {
            this.resourceId = resourceId;
            this.title = title;
            this.author = author;
            resourceCounter++;
        }

        public int getResourceId() { return resourceId; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }

        public abstract double calculateFine(int overdueDays);
        public static void displayTotalResources() {
            System.out.println("Total Resources: " + resourceCounter);
        }
    }
    
    interface Printable {
        void printDetails();
    }

    static class Book extends LibraryResource implements Printable {
        public Book(int resourceId, String title, String author) {
            super(resourceId, title, author);
        }

        @Override
        public double calculateFine(int overdueDays) {
            return overdueDays * 5.0; 
        }

        @Override
        public void printDetails() {
            System.out.println("Book ID: " + getResourceId() +
                               ", Title: " + getTitle() +
                               ", Author: " + getAuthor() +
                               ", Library: " + libraryName);
        }
    }

    static class DigitalResource extends LibraryResource implements Printable {
        public DigitalResource(int resourceId, String title, String author) {
            super(resourceId, title, author);
        }

        @Override
        public double calculateFine(int overdueDays) {
            return overdueDays * 2.0; 
        }

        @Override
        public void printDetails() {
            System.out.println("Digital Resource ID: " + getResourceId() +
                               ", Title: " + getTitle() +
                               ", Author: " + getAuthor() +
                               ", Library: " + libraryName);
        }
    }

    static class InputValidator {
        public static boolean validateResourceId(int id) {
            return id > 0;
        }

        public static boolean validateFineDays(int days) {
            return days >= 0;
        }
    }

    public static void main(String[] args) {
        LibraryResource[] resources = new LibraryResource[5];

        resources[0] = new Book(1, "Java Programming", "James Gosling");
        resources[1] = new Book(2, "Data Structures", "Robert Lafore");
        resources[2] = new DigitalResource(3, "AI Basics", "Andrew Ng");
        resources[3] = new DigitalResource(4, "Cloud Computing", "Tim Berners-Lee");
        resources[4] = new Book(5, "Operating Systems", "Silberschatz");

        double totalFine = 0;

        for (LibraryResource res : resources) {
            if (InputValidator.validateResourceId(res.getResourceId())) {
                res.printDetails();
                int overdueDays = (res instanceof Book) ? 3 : 2; 
                if (InputValidator.validateFineDays(overdueDays)) {
                    double fine = res.calculateFine(overdueDays);
                    System.out.println("Fine for overdue days: Rs. " + fine);
                    totalFine += fine;
                }
                System.out.println("-----------------------------------");
            }
        }

        LibraryResource.displayTotalResources();
        System.out.println("Total Fine of all overdue resources: Rs. " + totalFine);
    }
}

//Q2
public class LibraryApp {
    static abstract class LibraryResource {
        private int resourceId;
        private String title;
        private String author;
        protected static String libraryName = "Smart Library";
        private static int resourceCounter = 0;

        public LibraryResource(int resourceId, String title, String author) {
            this.resourceId = resourceId;
            this.title = title;
            this.author = author;
            resourceCounter++;
        }

        public int getResourceId() { return resourceId; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }

        public abstract double calculateFine(int overdueDays);
        public abstract void printDetails();
        public static void displayTotalResources() {
            System.out.println("Total Resources: " + resourceCounter);
        }
    }

    interface Printable {
        void printDetails();
    }

    static class Book extends LibraryResource implements Printable {
        public Book(int resourceId, String title, String author) {
            super(resourceId, title, author);
        }

        @Override
        public double calculateFine(int overdueDays) {
            return overdueDays * 5.0; //
        }

        @Override
        public void printDetails() {
            System.out.println("Book ID: " + getResourceId() +
                               ", Title: " + getTitle() +
                               ", Author: " + getAuthor() +
                               ", Library: " + libraryName);
        }
    }

    static class DigitalResource extends LibraryResource implements Printable {
        public DigitalResource(int resourceId, String title, String author) {
            super(resourceId, title, author);
        }

        @Override
        public double calculateFine(int overdueDays) {
            return overdueDays * 2.0; // 
        }

        @Override
        public void printDetails() {
            System.out.println("Digital Resource ID: " + getResourceId() +
                               ", Title: " + getTitle() +
                               ", Author: " + getAuthor() +
                               ", Library: " + libraryName);
        }
    }

    static class InputValidator {
        public static boolean validateResourceId(int id) {
            return id > 0;
        }

        public static boolean validateFineDays(int days) {
            return days >= 0;
        }
    }

    public static void main(String[] args) {
        LibraryResource[] resources = new LibraryResource[5];

        resources[0] = new Book(1, "Java Programming", "James Gosling");
        resources[1] = new Book(2, "Data Structures", "Robert Lafore");
        resources[2] = new DigitalResource(3, "AI Basics", "Andrew Ng");
        resources[3] = new DigitalResource(4, "Cloud Computing", "Tim Berners-Lee");
        resources[4] = new Book(5, "Operating Systems", "Silberschatz");

        double totalFine = 0;

        for (LibraryResource res : resources) {
            if (InputValidator.validateResourceId(res.getResourceId())) {
                res.printDetails(); // 
                int overdueDays = (res instanceof Book) ? 3 : 2; // Example overdue days
                if (InputValidator.validateFineDays(overdueDays)) {
                    double fine = res.calculateFine(overdueDays);
                    System.out.println("Fine for overdue days: Rs. " + fine);
                    totalFine += fine;
                }
                System.out.println("-----------------------------------");
            }
        }

        LibraryResource.displayTotalResources();
        System.out.println("Total Fine of all overdue resources: Rs. " + totalFine);
    }
}

