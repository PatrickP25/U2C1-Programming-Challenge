public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        //implement code here
        String finalString = "";

        for (int i = 0; i < str.length(); i += 2) {
            if (str.substring(i, i + 1).equals(" ")) {
            } else {
                finalString += str.substring(i, i + 1);
            }
        }

        return finalString;
    }

    public int halvingSteps(int num) {
        //implement code here
        if (num <= 1) {
            return 0;
        }
        
        int divisions = 0;
        
        while (num > 1) {
            num /= 2;
            divisions += 1;
        }

        return divisions;
    }

    public double factorial(int num) {
        //implement code here
        double finalNum = 1;

        if (num == 0) {
            return 1;
        }

        for (int i = 1; i <= num; i++) {
            finalNum *= i;
        }
        
        return finalNum;
    }

    public String rightTriangle(int rows, String symbol) {
        //implement code here
        String triangle = "";

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                triangle += "*";
            }
        triangle += "\n";
        }

        return triangle;
    }

}
