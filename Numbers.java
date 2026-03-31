import java.util.*;

// あるプレイヤーの3桁の整数を管理するクラス
public class Numbers{
        private ArrayList<Integer> num;

        public Numbers(ArrayList<Integer> num){
            this.num = num;
        }

        
        private ArrayList<Boolean> hitCheck(ArrayList<Integer> choose){
            ArrayList<Boolean> retv = new ArrayList<>();
            for(int i =0;i< choose.size();i++){
                if (num.get(i) == choose.get(i)){
                    retv.add(true);
                } else {
                    retv.add(false);
                }
            }
                return retv;
        }
        /**
         * 
         * @param choose 検査したい3桁
         * @return それぞれの桁がblowかどうかを判別した配列
         */
        private ArrayList<Boolean> blowCheck(ArrayList<Integer> choose) {
            ArrayList<Boolean> retv = new ArrayList<>();
            // 予想した3桁を1桁ずつ確認
            for(int i=0;i < choose.size();i++){
                boolean foundBlow = false;
                // blowなので、本当の3桁を毎回全て確認
                for(int j=0; j < num.size();j++){
                    if(!(hitCheck(choose).get(i)) && choose.get(i) == num.get(j)){
                        foundBlow = true;
                        break;
                    }
                }
                retv.add(foundBlow);
            }
            return retv;
        }

        public ArrayList<Integer> getHitBrowNum(ArrayList<Integer> choose){
            ArrayList<Integer> nums = new ArrayList<>(List.of(0,0)); // {hit,brow}
            // hitを数えるループ
            for(int i = 0;i < hitCheck(choose).size();i++) {
                if(hitCheck(choose).get(i)){
                    int value = nums.get(0);
                    value++;
                    nums.set(0,value);
                }
                if(blowCheck(choose).get(i)){
                    int value = nums.get(1);
                    value++;
                    nums.set(1,value);
                }
            }

            return nums;
        }

        public boolean endCheck(int nums){
            boolean retv = false;
            if(nums == num.size()){
                retv = true;
            }

            return retv;
        }
}