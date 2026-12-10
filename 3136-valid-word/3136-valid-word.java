
class Solution {
    public boolean isValid(String word) {

        if (word.length() < 3) {
            return false;
        }

        boolean hasVowel = false;
        boolean hasConsonant = false;

        for (int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            // Check if character is a letter or digit
            if (!Character.isLetterOrDigit(ch)) {
                return false;
            }

            // Check if character is a vowel
            if (isVowel(ch)) {
                hasVowel = true;
            }

            // Check if character is a consonant
            else if (Character.isLetter(ch)) {
                hasConsonant = true;
            }
        }

        return hasVowel && hasConsonant;
    }

    public boolean isVowel(char ch) {

        ch = Character.toLowerCase(ch);

        return ch == 'a' || ch == 'e' ||
               ch == 'i' || ch == 'o' ||
               ch == 'u';
    }
}
