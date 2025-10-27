/**
 * @Filename- MyString.java
 * @Description - This will perform most of the String operations
 * @author - Abhishree Vijay
 */
public class MyString {
    private String str;

    public MyString(String str){
this.str=str;
    }
     @Override
    public String toString() {
        return this.str;
    }
    public String append(String extra){
       return  this.str+=extra;
    }
    public int countWords(){
           int count = 0;
        boolean inWord = false;

        for (int i = 0; i < this.str.length(); i++) {
            char c = this.str.charAt(i);
            boolean isSpace = (c == ' ' || c == '\t' || c == '\n' || c == '\r');

            if (isSpace) {
                inWord = false;
            } else if (!inWord) {
                count++;
                inWord = true;
            }
        }
        return count;
    }
   public String reverse() {
        if (this.str == null) {
            return null;
        }
        int n = this.str.length();
        if (n <= 1) {
            return this.str;
        }

        char[] out = new char[n];
        for (int i = 0; i < n; i++) {
            out[i] = this.str.charAt(n - 1 - i);
        }
        return new String(out);
    }

 public  String replace(String pattern, String replacement) {
        if (pattern == null || pattern.length() == 0) {
            return this.str;
        }
        if (replacement == null) {
            replacement = "";
        }

        String result = "";
        int i = 0, n = this.str.length(), m = pattern.length();

        while (i < n) {
            boolean found = false;
            if (i + m <= n) {
                found = true;
                for (int j = 0; j < m; j++) {
                    if (this.str.charAt(i + j) != pattern.charAt(j)) {
                        found = false;
                        break;
                    }
                }
            }

            if (found) {
                result = result + replacement;
                i += m;
            } else {
                result = result + this.str.charAt(i);
                i++;
            }
        }
        return result;
    }
 public boolean isPalindrome() {
        int l = 0, r = this.str.length() - 1;
        while (l < r) {
            if (this.str.charAt(l) != this.str.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

public String splice(int start, int length) {
        int n = this.str.length();
        if (start < 0) {
            start = 0;
        }
        if (length < 0) {
            length = 0;
        }
        if (start > n) {
            start = n;
        }
        if (start + length > n) {
            length = n - start;
        }

        char[] out = new char[n - length];
        int k = 0;
        for (int i = 0; i < start; i++) {
            out[k++] = this.str.charAt(i);
        }
        for (int i = start + length; i < n; i++) {
            out[k++] = this.str.charAt(i);
        }

        return new String(out);
    }
    public char maxRepeat() {
        if (this.str == null || this.str.length() == 0) {
            return '\0';
        }
        int n = this.str.length(), maxCount = 0;
        char maxChar = this.str.charAt(0);

        for (int i = 0; i < n; i++) {
            char c = this.str.charAt(i);
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (this.str.charAt(j) == c) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                maxChar = c;
            }
        }
        System.out.println("'" + maxChar + "' -> " + maxCount);
        return maxChar;
    }
        public String sort() {
        int n = this.str.length();
        char[] arr = new char[n];
        for (int i = 0; i < n; i++) {
            arr[i] = this.str.charAt(i);
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    char t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
            }
        }
        return new String(arr);
    }
 public  String[] split() {
        if (this.str == null || this.str.length() == 0) {
            return new String[0];
        }

        int n = countWords();
        String[] arr = new String[n];

        String word = "";
        int index = 0;

        for (int i = 0; i < this.str.length(); i++) {
            char ch = this.str.charAt(i);
            boolean isSpace = (ch == ' ' || ch == '\t' || ch == '\n' || ch == '\r');

            if (isSpace) {
                if (!word.isEmpty()) {
                    arr[index++] = word;
                    word = "";
                }
            } else {
                word += ch;
            }
        }
        if (!word.isEmpty()) {
            arr[index++] = word;
        }

        return arr;
    }
     public String shift(int n) {
    int len = this.str.length();
    if (len == 0) return this.str;
    if (n == 0 || n == len) return this.str; // assuming 0 <= n <= len

    String result = "";
    // take s[n..len-1]
    for (int i = n; i < len; i++) {
        result += this.str.charAt(i);
    }
    // then s[0..n-1]
    for (int i = 0; i < n; i++) {
        result += this.str.charAt(i);
    }
    return result;
}
}