public class Book {
    private String author;
    private String title;
    private double averageRating;

    public Book(String author, String title) {
        this.author = author;
        this.title = title;
        this.averageRating = 0.0; // Starts at 0.0 until rated
    }

    // Getters and Setters
    public String getAuthor() { return author; }
    public String getTitle() { return title; }
    public double getAverageRating() { return averageRating; }
    public void setAverageRating(double avg) { this.averageRating = avg; }
}