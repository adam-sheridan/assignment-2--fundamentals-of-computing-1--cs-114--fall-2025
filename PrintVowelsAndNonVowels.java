import java.util.Scanner;
public class PrintVowelsAndNonVowels {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    String charactersGivenByUser = scan.next();

    int counterForA = 0;
    int counterForE = 0;
    int counterForI = 0;
    int counterForO = 0;
    int counterForU = 0;
    int counterForNonVowels = 0;

    for(int i = 0; i < charactersGivenByUser.length(); i++){
      char characterCheckedBySwitch = charactersGivenByUser.charAt(i);
      switch(characterCheckedBySwitch){
        case 'a':
          System.out.printf("%s%n", "a:" + counterForA++);

          break;

        case 'e':
          System.out.printf("%s%n", "e:" + counterForE++);

          break;

        case 'i':
          System.out.printf("%s%n", "i:" + counterForI++);

          break;

        case 'o':
          System.out.printf("%s%n", "o:" + counterForO++);

        break;

        case 'u':
          System.out.printf("%s%n", "u:" + counterForU++);

        break;

        default:
          System.out.printf("%s%n", "Non-Vowel:" + counterForNonVowels++);

        break;
      }
    }
  scan.close();
  }
}
