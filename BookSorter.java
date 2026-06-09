import java.util.ArrayList;

public class BookSorter {
    // 2D array to put the book names and the average ratings of each
    String[][] booksAndRatings;
    // 2D array to put the book names and the average ratings of each but now from the highest rated to the lowest
    String[][] topBooksAndRatings;

    public BookSorter(ArrayList<String> books, ArrayList<String> ratings){ //Main method to state the variables and call the sortBooks method
      // Setting the size of the booksAndRatings array
        String[][] booksAndRatings = new String[books.size()][2];
        // calls the sortBooks method to sort the books and ratings ArrayLists into the booksAndRatings array
        sortBooks(booksAndRatings, books, ratings);

    }// end of the BookSorter method

    // Method to sort the arraylists into the 2d array
    public void sortBooks(String[][] booksAndRats,ArrayList<String> books, ArrayList<String> ratings ){
        int avgRat = 0; // variable to store the current average rating
        int usersWhoRated = 0;// variable to store the amount of users who rated (are not 0) for the current book

        for (int i = 0; i < books.size(); i++){ // for loop
            for (int j = 0; j < ratings.size(); j++){ // sub-for loop
               String currentRats = ratings.get(j);
               String[] rats = currentRats.split(" ");
               if (Integer.parseInt(rats[i]) == 0){ // if statement where if the current rating value is 0 it skips it
               }
               else {
                   avgRat += Integer.parseInt(rats[i]); //adds the current rating to the average rating
                   usersWhoRated ++; // adds one to the users who rated the current book
               }
            }// end of sub-for loop
            avgRat /= usersWhoRated; // divides the current rating with the amount of users who rated it to get the average
            booksAndRats[i][0] = books.get(i); // adds the current book name to the 2d array
            booksAndRats[i][1] = String.valueOf(avgRat); // adds the average rating of the current book to the 2d array
            avgRat = 0; // resets the average rating so it doesn't interfere with the next set of ratings
            usersWhoRated = 0; // resets the counted users so the next set of ratings are not affected
        }// end of the for loop
        sortByAverage(booksAndRats); // calls the sortByAverage method so it can sort the books highest to lowest based on what their average rating was
    }// end of the sortBooks method

    // Method to sort the books and ratings into an array by the greatest to weakest average
    public void sortByAverage(String[][] booksAndRats){
        ArrayList<String> ratingAvg = new ArrayList<>();
        ArrayList<String> bookNames = new ArrayList<>();
        // for loop to put the average ratings into an array and check to see if the last rating was higher/lower than the current one
        for(int i = 0; i < booksAndRats.length; i++){
            // if statement to check if i == 0 so it can safely put the first rating in the array without causing the code in the else to work
            if (i == 0){
                ratingAvg.add(booksAndRats[i][1]);
                bookNames.add(booksAndRats[i][0]);
            }else{
                ratingAvg.add(booksAndRats[i][1]);
                bookNames.add(booksAndRats[i][0]);

                    for( int j = ratingAvg.size() - 1; j > 0; j--){
                        if (Double.parseDouble(ratingAvg.get(j)) > Double.parseDouble(ratingAvg.get(j - 1))){
                            String firstNum = ratingAvg.get(j);
                            String secondNum = ratingAvg.get(j - 1);
                            ratingAvg.set(j, secondNum);
                            ratingAvg.set(j - 1, firstNum);

                            String firstBook = bookNames.get(j);
                            String secondBook = bookNames.get(j - 1);
                            bookNames.set(j, secondBook);
                            bookNames.set(j - 1, firstBook);
                        }
                }
            }// end of if statement
        }// end of for loop


       topBooksAndRatings = new String[booksAndRats.length][2];
        for (int i = 0; i < ratingAvg.size(); i++){
            topBooksAndRatings[i][1] = ratingAvg.get(i);
            topBooksAndRatings[i][0] = bookNames.get(i);
        }


    }// end of the sortByAverage method
}// end of the BookSorter class