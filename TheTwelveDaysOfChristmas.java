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
      String firstDayGift = "A partridge in a pear tree.\n";
      String secondDayGift = "Two turtle doves, and";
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

      //----------------------------------------------------------------
      // Switch statement for the first lyrics and the suffix on the day
      //----------------------------------------------------------------
      switch(i){

        case 1:
          if(i == 1)
          System.out.printf("%s%n", startingWordsOnThe + i + "st" + middleLyrics);

        case 2:
          if(i == 2)
          System.out.printf("%s%n", startingWordsOnThe + i + "nd" + middleLyrics);

        case 3:
          if(i == 3)
          System.out.printf("%s%n", startingWordsOnThe + i + "rd" + middleLyrics);

        default:
          if(i > 3)
          System.out.printf("%s%n", startingWordsOnThe + i + "th" + middleLyrics);
      }

      //----------------------------------------------------------------
      // Switch statement that prints out the gifts for each of the days
      //----------------------------------------------------------------
      switch(i){

        case 12:
          System.out.printf("%s%n", twelfthDayGift);

        case 11:
          System.out.printf("%s%n", eleventhDayGift);

        case 10:
          System.out.printf("%s%n", tenthDayGift);

        case 9:
          System.out.printf("%s%n", ninthDayGift);

        case 8:
          System.out.printf("%s%n", eighthDayGift);

        case 7:
          System.out.printf("%s%n", seventhDayGift);

        case 6:
          System.out.printf("%s%n", sixthDayGift);

        case 5:
          System.out.printf("%s%n", fifthDayGift);

        case 4:
          System.out.printf("%s%n", fourthDayGift);

        case 3:
          System.out.printf("%s%n", thirdDayGift);

        case 2:
          System.out.printf("%s%n", secondDayGift);

        case 1:
          System.out.printf("%s%n", firstDayGift);
      }
    }
  }
}
