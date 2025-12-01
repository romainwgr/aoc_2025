import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

import static java.lang.Integer.parseInt;


public class Main {
    public static final int MAX_SIZE = 100;

    public static void main(String[] args)
    {
        File myObj = new File("input.txt");
        int to_find = 0;
        int counter = 0;
        int number = 50;
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {

                String data = myReader.nextLine();
                String[] data_managed = manageData(data);
                String operation = data_managed[0];
                int number_to_calculate = parseInt(data_managed[1]);
                number = calculate(operation, number_to_calculate, number);
                if(number == to_find)
                {
                    counter++;
                }
            }
            System.out.println(counter);

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred. "+e.getMessage());
        }

    }

    private static int calculate(String operation, int numberToCalculate, int number) {
        if (operation.equals("R")) {
            return addNumber(number, numberToCalculate);
        }
        else {
            return subtractNumber(number, numberToCalculate);
        }
    }

    public static String[] manageData(String data){
        if(data.charAt(0)=='R'){
            String[] doonnes= data.split("[RL]");
            doonnes[0]="R";
            return doonnes;
        }
        String[] doonnes=  data.split("[RL]");
        doonnes[0]="L";
        return doonnes;


    }
    public static int addNumber(int initial_number, int to_calculate) {
        int result = (initial_number + to_calculate) % MAX_SIZE;
        return result;
    }

    public static int subtractNumber(int initial_number, int to_calculate) {
        int result = (initial_number - to_calculate) % MAX_SIZE;
        if (result < 0) {
            result += MAX_SIZE;
        }
        return result;
    }

}