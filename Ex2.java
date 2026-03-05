import java.util.*;

public class Ex2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<Integer, Integer> map = new HashMap<>();


        System.out.print("Nhập Số lượng: ");
        int n = input.nextInt();
        if(n == 0){
            System.out.println("invalid !!!");
        }

        for(int i = 0; i < n; i++){
            int x = input.nextInt();
            if(!map.containsKey(x)){
                map.put(x, 0);
            }
            map.put(x, map.get(x) + 1);
        }


        int max = 0;
        int number = 0;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + " xuất hiện: " + entry.getValue()  +"lần");

            if(max < entry.getValue()){
                max = entry.getValue();
                number = entry.getKey();
            }
        }

        System.out.println("Số lần xuất hiện nhiều nhất:  " +  number + max + "lần");

    }
}
