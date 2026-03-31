import java.util.Scanner;
import java.util.ArrayList;

// 入力用のクラス
public class Input {
    Scanner keyBoardScanner = new Scanner(System.in);

    // 1桁の入力した数字を返す
    public int input1Number(){
            int retv =0;
            boolean isValid = false;
            while (!isValid) {
                if(keyBoardScanner.hasNextInt()) {
                    retv = keyBoardScanner.nextInt();
                    if (retv >=0 && retv<10){
                        isValid =true;
                    } else {
                        System.out.println("範囲外です");
                    }
                } else {
                    System.out.println("整数を入力してください");
                    keyBoardScanner.next();
                }
            }
            
            return retv;
        }

    public ArrayList<Integer> inputNumber(){
        ArrayList<Integer> threeNum = new ArrayList<>();
        for(int i=0;i < 3;i++) {
            System.out.printf("%dの位を入力：\n",(int)Math.pow(10, i));
            int value = input1Number();
            if(!(threeNum.contains(value))){
                threeNum.add(value); 
            } else{
                System.out.println("同じ数字は使えません。もう一度入力してください");
                i--;
            }

        }
        return threeNum;
    }
}
