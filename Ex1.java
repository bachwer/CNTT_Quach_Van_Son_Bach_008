import java.util.*;

public class Ex1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<String> nameArray = new ArrayList<>();

        System.out.print("Nhập số lượng tên: ");
        int n = input.nextInt();
        input.nextLine();

        String nameLongest = "";
        int count = 0;
        int countStudents = 0;


        // Xử lý logic nhập vào list, và viết hoa chữ cái đầu
        for(int i = 0; i < n; i++){
            String str = input.nextLine();


            char first = str.charAt(0);
            first = Character.toUpperCase(first);
            StringBuilder strUpper = new StringBuilder();

            strUpper.append(first);
            for(int j = 1; j < str.length(); j++){
                strUpper.append(Character.toLowerCase(str.charAt(j)));
            }

            String formattedName = strUpper.toString();
            nameArray.add(formattedName);


            if(first == 'A'){
                countStudents++;
            }

            if(count < formattedName.length()){
                nameLongest = formattedName;
                count = formattedName.length();
            }
        }



        System.out.println("Longest Name: " + nameLongest );

        //sort = Collections C1
        Collections.sort(nameArray);

        //sort = thuat toan C2
        for(int i = 0; i < n - 1; i++){
            for(int j = 0; j < n - 1 - i; j++){
                String word1 = nameArray.get(j);
                String word2 = nameArray.get(j + 1);

                if(word1.compareToIgnoreCase(word2) > 0){
                    nameArray.set(j, word2);
                    nameArray.set(j + 1, word1);
                }
            }
        }

        System.out.println("Sorted List [A -> Z]: " + nameArray);
        System.out.println("Number of name staring with A: " + countStudents );

    }
}
