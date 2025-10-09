public class OneHundredBottlesOfBeer {
  public static void main(String[] args) {
    //--------------------------------------------
    // Creates the loop and prints the lyrics.
    //--------------------------------------------
    for(int i =100; i >= 1;){
      System.out.println(i + " bottles of beer on the wall\n" +
      i + " bottles of beer\n" +
      "if one of those bottles should happen to fall\n" +
      --i + " bottles of beer on the wall\n");
    }
  }
}
