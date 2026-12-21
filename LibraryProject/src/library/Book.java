package library;

public class Book {
    private String title;
    private String author;
    private int pages;
    private boolean available;

    public Book() {
        this.title = "Untitled";
        this.author = "Unknown";
        this.pages = 1;
        this.available = true;
    }

    public Book(String title, String author, int pages, boolean available) {
        this.title = title;
        this.author = author;
        setPages(pages);
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Invalid page count. Must be greater than 0.");
            this.pages = 1;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }


    public String getInfo() {
        String status = available ? "Available" : "Checked Out";
        return "\"" + title + "\" by " + author + " (" + pages + " pages) - " + status;
    }


    public void checkOut() {
        if (available) {
            available = false;
            System.out.println("Checked out: " + title);
        } else {
            System.out.println(title + " is already checked out.");
        }
    }


    public void returnToShelf() {
        if (!available) {
            available = true;
            System.out.println("Returned to shelf: " + title);
        } else {
            System.out.println(title + " is already available.");
        }
    }
}