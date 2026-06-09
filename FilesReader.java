import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class FilesReader  {
    // ArrayLists to store the books and ratings (outside so it can be used with the BookSorter method)
    ArrayList<String> books = new ArrayList<>();
    ArrayList<String> ratings = new ArrayList<>();
    ArrayList<String> users = new ArrayList<>();

    public FilesReader() throws IOException { // Main method that has all the variables needed for sorting files
        // BufferedReaders to read the books55 and ratings55 files, 2 just to count the number of lines of each file
        BufferedReader bookLinesReader = new BufferedReader(new FileReader("src/books55.txt"));
        BufferedReader ratingLinesReader = new BufferedReader(new FileReader("src/ratings55.txt"));
        BufferedReader bookReader = new BufferedReader(new FileReader("src/books55.txt"));
        BufferedReader ratingReader = new BufferedReader(new FileReader("src/ratings55.txt"));

        // variables to store the counted lines of each file
        long bookLines = bookLinesReader.lines().count();
        long ratingLines = ratingLinesReader.lines().count();

        // calling the sortFiles method to sort the information within books55 and ratings55 into both of the ArrayLists
        sortFiles(bookReader, ratingReader, bookLines, ratingLines, books, ratings);

    } // end of FilesReader method

    public void sortFiles(BufferedReader bookNames, BufferedReader ratingsNames, long bookLines, long ratingLines, ArrayList<String> books, ArrayList<String> ratings)
    throws IOException{ // method for sorting the information from the books55 and ratings55 files into ArrayLists

        for (int i = 0; i < bookLines; i++){ // for loop to put the names of each book into a ArrayList
            books.add(bookNames.readLine()); // adds the current name of the book to the ArrayList
        }// end of for loop

        for (int i = 0; i < ratingLines; i++){ // for loop to put the ratings into a ArrayList
            int nameSpace = 0; // variable to see where the name of the user ends
            String currentRatingLine = ratingsNames.readLine(); // variable for storing the current line of the ratings55 file
            for(int j = 0; j < currentRatingLine.length(); j++){ // Sub-for loop to find where the name from the current line of ratings is
                if (currentRatingLine.charAt(j) == ' '){ // if statement for when it first finds a space inside the current line of ratings
                    nameSpace = j + 1; // makes the nameSpace variable into the number of the first rating


                    j = currentRatingLine.length() + 1; // makes it so the for loop to find the name stops
                }// end of if statement
            }// end of for loop to find the name
            users.add(currentRatingLine.substring(0, nameSpace - 1));
        ratings.add(currentRatingLine.substring(nameSpace)); // adds each line of ratings to the ArrayList without the names
        }// end of for loop to put the ratings into an ArrayList
    }// end of sortFiles class
}// end of FilesReader class