public class CountFlips
{  public static void main(String[] args){
  Coin coin1;
  int faceShown = 1;

  coin1 = new Coin();

  int counterForHeads = 0;
  int counterForTails = 0;

  for(int i = 0; i < 100; i++){
    coin1.flip();
    faceShown = coin1.get();
    }
  }
}
