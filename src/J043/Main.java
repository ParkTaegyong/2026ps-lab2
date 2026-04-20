package J043;

import J043.model.Lotto;

public class Main {
    public static void main(String[] args){
        Lotto lotto = new Lotto();
        lotto.printNumbers();
        lotto.remake();
        lotto.printNumbers();
        lotto.checkWin();


    }
}
