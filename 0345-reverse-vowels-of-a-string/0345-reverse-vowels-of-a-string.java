class Solution {
    public String reverseVowels(String s) {

        int left = 0;
        int right = s.length() - 1;

        char[] arr = s.toCharArray();

        while (left < right) {

            // Move left if character is not a vowel
            if (!isVowel(arr[left])) {
                left++;
            }

            // Move right if character is not a vowel
            else if (!isVowel(arr[right])) {
                right--;
            }

            // Swap vowels
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }

    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' ||
               ch == 'O' || ch == 'U';
    }
}
