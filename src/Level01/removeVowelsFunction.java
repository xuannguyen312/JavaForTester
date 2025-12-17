package Level01;

public class removeVowelsFunction {

    public static String removeVowels(String inputValue) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < inputValue.length(); i++) {
            char c = Character.toLowerCase(inputValue.charAt(i));
            switch (c) {
                case 'a': case 'e': case 'i': case 'o': case 'u':
                    break;
                default:
                    result.append(inputValue.charAt(i));
            }
        }
        return result.toString();
    }
}





