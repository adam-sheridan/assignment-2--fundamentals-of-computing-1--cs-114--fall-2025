public class TheTwelveDaysOfChristmas{
  public static void main(String[] args) {
    for(int i = 1; i <= 12; i++){
      //------------------------------------------
      // These lyrics stay constant the whole song
      //------------------------------------------
      String startingWordsOnThe = "On the ";
      String middleLyrics = " day of Christmas, my true love sent to me";
      //------------------------------------------
      // Lyrics for each day's gift
      //------------------------------------------
      String firstDayGift = "A partrige in a pear tree.";
      String secondDayGift = "Two turtle doves,";
      String thirdDayGift = "Three French hens,";
      String fourthDayGift = "Four calling birds,";
      String fifthDayGift = "Five gold rings,";
      String sixthDayGift = "Six geese a-laying,";
      String seventhDayGift = "Seven swans a-swimming,";
      String eighthDayGift = "Eight maids a-milking,";
      String ninthDayGift = "Nine ladies dancing,";
      String tenthDayGift = "Ten lords a-leaping,";
      String eleventhDayGift = "Eleven pipers piping,";
      String twelfthDayGift = "Twelve drummers drumming,";

      switch(i){

        case 1:
          System.out.printf("%s%n", startingWordsOnThe + i + "st" + middleLyrics);

        break;

        case 2:
          System.out.printf("%s%n", startingWordsOnThe + i + "nd" + middleLyrics);

        break;

        case 3:
          System.out.printf("%s%n", startingWordsOnThe + i + "rd" + middleLyrics);

        break;

        default:
          System.out.printf("%s%n", startingWordsOnThe + i + "th" + middleLyrics);

        break;

      }
      for(int j = i; j >0; j--){
        switch(j){

          case 1:
            System.out.printf("%s%n", firstDayGift);

          case 2:
            System.out.printf("%s%n", secondDayGift);

          case 3:
            System.out.printf("%s%n", thirdDayGift);

          case 4:
            System.out.printf("%s%n", fourthDayGift);

          case 5:
            System.out.printf("%s%n", fifthDayGift);

          case 6:
            System.out.printf("%s%n", sixthDayGift);

          case 7:
            System.out.printf("%s%n", seventhDayGift);

          case 8:
            System.out.printf("%s%n", eighthDayGift);

          case 9:
            System.out.printf("%s%n", ninthDayGift);

          case 10:
            System.out.printf("%s%n", tenthDayGift);

          case 11:
            System.out.printf("%s%n", eleventhDayGift);

          case 12:
            System.out.printf("%s%n", twelfthDayGift);
        }
      }
    }
  }
}
