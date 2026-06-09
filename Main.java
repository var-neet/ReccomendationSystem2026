//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try{
         //   new SuggestionGui();
            for (int i = 0; i < 55; i++){
                System.out.println(new BookSorter(new FilesReader().books, new FilesReader().ratings).topBooksAndRatings[i][1] + " " );

            }
           // new BookSorter(new FilesReader().books, new FilesReader().ratings);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
/*\\\
        try{
            //new FilesReader();
            new BookSorter(new FilesReader().books, new FilesReader().ratings);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } */
    } // end of the main method
}// end of the main class