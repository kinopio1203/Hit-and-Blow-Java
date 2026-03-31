import java.util.ArrayList;

public class test {
    public static void main(String[] args) {
        // [i]は10^iの位
        ArrayList<Integer> p1Num = new ArrayList<>();
        ArrayList<Integer> p2Num = new ArrayList<>();
        Input input = new Input();
        System.out.println("p1は3桁の整数を入力してください");
        p1Num = input.inputNumber(); 
        System.out.print("p2は3桁の整数を入力してください");
        p2Num = input.inputNumber(); 
        Numbers p1Numbers = new Numbers(p1Num);
        Numbers p2Numbers = new Numbers(p2Num);
        ArrayList<Integer> turnP1 = new ArrayList<>(); // p1が予測した3桁
        ArrayList<Integer> hitBlow = new ArrayList<>();  // hitとblowの数
        ArrayList<Integer> turnP2 = new ArrayList<>();

        // バトル開始
        boolean retvP1= false;
        boolean retvP2 = false;
        while (!retvP1 && !retvP2) {
            System.out.println("p1のターンです");
            System.out.println("p2の3桁の数字を予測してください");
            turnP1 = input.inputNumber();
            hitBlow = p2Numbers.getHitBrowNum(turnP1);
            System.out.printf("H: %d, B: %d\n",hitBlow.get(0),hitBlow.get(1));
            retvP1 = p2Numbers.endCheck(hitBlow.get(0));
            System.out.println("p2のターンです");
            System.out.println("p1の3桁の数字を予測してください");
            turnP2 = input.inputNumber();
            hitBlow = p1Numbers.getHitBrowNum(turnP2);
            System.out.printf("H: %d, B: %d\n",hitBlow.get(0),hitBlow.get(1));
            retvP2 = p1Numbers.endCheck(hitBlow.get(0));
        }
        if (retvP1 && !retvP2){
            System.out.println("p1の勝利！");
        }

        if (!retvP1 && retvP2){
            System.out.println("p2の勝利！");
        }

        if (retvP1 && retvP2){
            System.out.println("引き分け");
        }
    }
}
