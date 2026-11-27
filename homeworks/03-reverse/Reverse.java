import java.util.ArrayList;
import java.util.Scanner;

public class Reverse {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<ArrayList<Integer>> numbers = new ArrayList<>();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) break;
            
            String[] parts = line.split("\\s+");

            numbers.add(new ArrayList<>());
            for (String part : parts) {
                int num = Integer.parseInt(part);
                numbers.get(numbers.size() - 1).add(num);
            }
        }
        for(int i = numbers.size() - 1;i >= 0; i--){
            for(int j = numbers.get(i).size() - 1; j >= 0; j--){
                System.out.print(numbers.get(i).get(j).toString() + " ");
            }
            System.out.println("");
        }
    }
}
