import java.util.*;

public class Ex3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.print("Nhập Số: ");
        int n = input.nextInt();

        if(n <= 0){
            System.out.println("invalid !!!");
            return;
        }


        int count = 0;
        while(n != 0){
            stack.add(n % 2);
            count++;
            n = n / 2;
        }

        for(int i = 0 ; i < count; i++ ){
            System.out.print(stack.pop());
        }

    }
}
