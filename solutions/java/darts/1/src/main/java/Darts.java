class Darts {
    int score(double xOfDart, double yOfDart) {
        double x = Math.abs(xOfDart);
        double y = Math.abs(yOfDart);

        double point = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        
        if (point > 10)
            return 0;
        else if (point > 5)
            return 1;
        else if (point > 1)
            return 5;
        else return 10;
    }
}
