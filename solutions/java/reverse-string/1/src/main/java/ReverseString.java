class ReverseString {

    String reverse(String inputString) {
        char[] chars = inputString.toCharArray();
        StringBuilder builder = new StringBuilder();

        for (int i = chars.length - 1; i >= 0; i--) {
            builder.append(chars[i]);
        }

        return builder.toString();
    }
  
}
