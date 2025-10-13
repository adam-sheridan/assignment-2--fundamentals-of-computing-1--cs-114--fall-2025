public class CountFlips {
  public static void main(String[] args){
    //--------------------------------------------------------
    // Coin class gets brought in
    //--------------------------------------------------------
    Coin coin1;

    coin1 = new Coin();

    //--------------------------------------------------------
    // Variables are created for the counters
    //--------------------------------------------------------
    int counterForHeads = 0;
    int counterForTails = 0;

    //--------------------------------------------------------
    // Creates a loop for the coin to flip all 100 times
    //--------------------------------------------------------
    for(int i = 0; i < 100; i++){
      coin1.flip();
      if(coin1.isHeads()){
        System.out.println("Heads:" + counterForHeads++);
      }
      else{
        System.out.println("Tails:" + counterForTails++);
      }
    }
  }
}
