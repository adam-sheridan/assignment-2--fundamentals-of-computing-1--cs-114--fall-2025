import java.util.Scanner;
public class PrintVowelsAndNonVowels {
  public static void main(String[] args) {

    System.out.println("Please enter a string of characters into the terminal.");

    //------------------------------------------------------------------
    // scanner is opened
    //------------------------------------------------------------------
    Scanner scan = new Scanner(System.in);

    //------------------------------------------------------------------
    // String is created
    //------------------------------------------------------------------
    String charactersGivenByUser = scan.next();

    //------------------------------------------------------------------
    // variables are named to create the counters
    //------------------------------------------------------------------
    int counterForA = 0;
    int counterForE = 0;
    int counterForI = 0;
    int counterForO = 0;
    int counterForU = 0;
    int counterForNonVowels = 0;

    //------------------------------------------------------------------
    // for loop is created to read all characters in the string
    //------------------------------------------------------------------
    for(int i = 0; i < charactersGivenByUser.length(); i++){
      char characterCheckedBySwitch = charactersGivenByUser.charAt(i);
      switch(characterCheckedBySwitch){
        case 'a':
          System.out.printf("%s%n", "a:" + ++counterForA);

          break;

        case 'e':
          System.out.printf("%s%n", "e:" + ++counterForE);

          break;

        case 'i':
          System.out.printf("%s%n", "i:" + ++counterForI);

          break;

        case 'o':
          System.out.printf("%s%n", "o:" + ++counterForO);

        break;

        case 'u':
          System.out.printf("%s%n", "u:" + ++counterForU);

        break;

        //---------------------------------------------------------------------------
        // Empty statements so the code does not cout uppercase vowels as Non-Vowels
        //---------------------------------------------------------------------------
        case 'A':

        break;

        case 'E':

        break;

        case 'I':

        break;

        case 'O':

        break;

        case 'U':

        break;

        //--------------------------------------------------------------
        // defalt in this code checks for any Non-Vowels
        //--------------------------------------------------------------
        default:
          System.out.printf("%s%n", "Non-Vowel:" + ++counterForNonVowels);

        break;
      }
    }
  scan.close();
  }
}
