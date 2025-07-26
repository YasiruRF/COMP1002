import java.util.Arrays;

public class Prac1 {

    static void MinMax() {
        int[] Input = {22,30,25,28,35,31,27};

        int min = Input[0];
        int max = Input[0];

        for (int i=0; i < Input.length; i++) {
            if (Input[i] < min) min = Input[i];
            if (Input[i] > max) max = Input[i];
        };

         System.out.println("Maximum: " + max);
         System.out.println("Minimum: " + min); 
    };

    public static void main(String[] args) {
        MinMax();      
    };
};

