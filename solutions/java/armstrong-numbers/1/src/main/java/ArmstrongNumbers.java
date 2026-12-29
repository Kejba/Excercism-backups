import java.lang.Math;

class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        return (double)numberToCheck == calculate(numberToCheck);
    }

    double calculate(int numberToCheck) {
        Integer input = numberToCheck;
        String number = input.toString();
        char[] digit = number.toCharArray();
        double result = 0;

        for (int i = 0; i < number.length(); i++) {
            int value = Character.getNumericValue(digit[i]);
            result += Math.pow(value, number.length());
        }
        return result;
    }
}
