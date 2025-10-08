public class OneHundredBottlesOfBeer {
  public static void main(String[] args) {
    for(int i =100; i >= 0; i--){
      System.out.println(i + "bottles of beer on the wall"
      + i + "bottles of beer" +
      "if one of those bottles should happen to fall" +
      i-- + "bottles of beer on the wall");
    }
  }
}
