class SqueakyClean {
    static String clean(String identifier) {
        StringBuilder builder = new StringBuilder();
        char[] cleanedIdentifier = identifier.toCharArray();

        for (int i = 0; i < cleanedIdentifier.length; i++) {
            if (Character.isWhitespace(cleanedIdentifier[i])) {
                cleanedIdentifier[i] = '_';
                builder.append(cleanedIdentifier[i]);
            }
            else if(cleanedIdentifier[i] == '-') {
                i++;
                cleanedIdentifier[i] = Character.toUpperCase(cleanedIdentifier[i]);
                builder.append(cleanedIdentifier[i]);
            }
            else if(cleanedIdentifier[i] == '4') {
                cleanedIdentifier[i] = 'a';
                builder.append(cleanedIdentifier[i]);
            }
            else if(cleanedIdentifier[i] == '3') {
                cleanedIdentifier[i] = 'e';
                builder.append(cleanedIdentifier[i]);
            }
            else if(cleanedIdentifier[i] == '0') {
                cleanedIdentifier[i] = 'o';
                builder.append(cleanedIdentifier[i]);
            }
            else if(cleanedIdentifier[i] == '1') {
                cleanedIdentifier[i] = 'l';
                builder.append(cleanedIdentifier[i]);
            }
            else if(cleanedIdentifier[i] == '7') {
                cleanedIdentifier[i] = 't';
                builder.append(cleanedIdentifier[i]);
            }
            else if (!Character.isAlphabetic(cleanedIdentifier[i])) {
                continue;
            }
            else 
                builder.append(cleanedIdentifier[i]);
        }
        

        return builder.toString();
    }
}
