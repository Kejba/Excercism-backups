class Leap {

    boolean isLeapYear(int year) {
         boolean isLeapYear = false;
        if (year % 4 != 0)
            isLeapYear = false;
        else if (year % 100 == 0) {
            if (year % 400 == 0)
                isLeapYear = true;
            else isLeapYear = false;
        }
        else isLeapYear = true;
         
        return isLeapYear;
    }

}
