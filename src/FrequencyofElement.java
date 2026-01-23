import java.util.ArrayList;

public class FrequencyofElement {

    public static ArrayList<Integer> freq (int[] arr){
        ArrayList<Integer> list = new ArrayList<>();
        for(int num : arr){
            list.add(num);
        }
        ArrayList<Integer> frequentNumber = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            int count = 0;
            for (int j = 0; j < list.size(); j++) {
                if(list.get(i).equals(list.get(j))) count ++;
            }
            frequentNumber.add(count);

        }
        for (int i = 0; i < frequentNumber.size(); i++) {
            for (int j = i+1; j < frequentNumber.size(); j++) {
                if(frequentNumber.get(i)<frequentNumber.get(j)){
                    int tempf = frequentNumber.get(i);
                    frequentNumber.set(i, frequentNumber.get(j));
                    frequentNumber.set(j,tempf);

                    int templ = list.get(i);
                    list.set(i,list.get(j));
                    list.set(j,templ);

                }
            }

        }return list;

    }

    public static void main(String[] args) {
        int[] arr = {1,2,1,2,1,5,5,5,6,4,2,2,3,4};
        System.out.println(freq(arr));
    }
}
