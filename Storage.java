import java.io.*;
import java.util.ArrayList;


public class Storage {

    public int numberOfBooks = 0; //public variable for all the methods to use (goes through the main first to change it)
    public Storage() throws IOException {
        ArrayList<String> books = new FilesReader().books; //variable for the arraylist of books

        numberOfBooks = books.size(); //changes the public variable to accurately show the total number of books
    }

    // method fpr adding new users to the ratings55 file. takes in a variable for the username the new user wants
    public void addNewUser(String user) throws IOException{

        //BufferedWriter variable to write into the "ratings55" file
        BufferedWriter wrt = new BufferedWriter(new FileWriter("src/ratings55.txt", true));
        wrt.newLine(); //makes a new line in the file
        wrt.write(user); //adds the new username to the file
        //for loop that adds a 0 for each book rating for the new user
        for (int i = 0; i < numberOfBooks; i++ ){
            wrt.write(" 0");
        }//end of for loop
        wrt.close(); // closes the writer so it actually writes it in the file
    }//end of the addNewUser method

    //method for adding a new rating for any book for any user. it takes in the users name, the rating they gave, and the number of the book they rated
    public void addNewRating(String username, String rating, int bookNumber) throws IOException{

        BufferedReader reader = new BufferedReader(new FileReader("src/ratings55.txt")); //bufferedReader to read the ratings55 file
        ArrayList<String> users = new FilesReader().users; //arraylist that takes in all the users names
        int numberOfUsers = users.size(); //integer that stores how many users there are in the "database"
        ArrayList<String> ratingFileLines = new ArrayList<>(); //arraylist that stores each line of the ratings55 file before it gets overwritten

        //for loop for adding each line of the ratings55 file to the ratingFileLines arraylist
        for (int i = 0; i < numberOfUsers; i++){
            ratingFileLines.add(reader.readLine());
        }// end of for loop

        //for loop for changing the rating in the ratingFileLines arraylist
        for (int i = 0; i < ratingFileLines.size(); i++){
            //if statement that checks if the current user in the ratingFileLine arraylist is the user that is making the rating
            if (users.get(i).equals(username)){
                int currentLineLength = ratingFileLines.get(i).length(); //variable to get the current ratingFileLine Line length
               String currentLine = ratingFileLines.get(i); //variable for getting the current line of the ratingFileLines arraylist
               String currentLineBooks = currentLine.substring(username.length() + 1, currentLineLength); //variable for just getting the book ratings of the currentLine variable
               String[] ratingsArray = currentLineBooks.split(" "); //array for each book rating
                String newRatingsLine = username; //variable for the new line with the changed rating

               ratingsArray[bookNumber] = rating; //changes the old rating to the new rating

                //sub-for loop for adding every rating to the newRatingLine
               for (int j = 0; j < ratingsArray.length; j++){
                    newRatingsLine += " " + ratingsArray[j];
               } //end of sub-for loop

               ratingFileLines.set(i, newRatingsLine); //changes the old rating line of the user with the new ratings line
            }//end of if statement
        }//end of for loop

        BufferedWriter writer = new BufferedWriter(new FileWriter("src/ratings55.txt")); //bufferedWriter to write into the ratings55 file
        //for loop that overwrites every line in the ratings55 file with the lines from the ratingFileLines arraylist
        for (int i = 0; i < ratingFileLines.size(); i++){
            writer.write(ratingFileLines.get(i)); //writes the current line in ratingFileLines into the ratings55 file
            if (i == ratingFileLines.size()-1){ //if statement so it doesn't write an extra line at the end
            }else {
                writer.newLine(); //starts a new line
            }//end of if statement
        }//end of for loop
        writer.close(); //closes the writer so it actually writes it in the file
    }//end of the addNewRating method
}//end of the Storage class