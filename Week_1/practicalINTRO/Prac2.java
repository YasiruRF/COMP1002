import java.util.Arrays;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Prac2 {

    public static void main(String[] args) {
        try {
            File myData = new File("temperatures_356_days.csv");
            Scanner tempData = new Scanner(myData);
            while (tempData.hasNextLine()) {
                String  data = tempData.nextLine();
                System.out.println(data);
            }
            tempData.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("An Error occured");
            e.printStackTrace();
        }
    };


    static void readTemperatureData() {

    };

    static void findExtremeDays() {

    };
    
}

