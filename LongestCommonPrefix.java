import java.util.ArrayList;
import java.util.HashSet;

public class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs){
        int n = strs[0].length();
        int i = 0;
        int m = strs.length;
        StringBuilder res = new StringBuilder();
        while(i < n){
            int j = 1;
            char ch = strs[0].charAt(i);
            while(j < m) {

                if (i >= strs[j].length() || strs[j].charAt(i) != ch) {
                    return res.toString();
                }
                j++;
            }
            res.append(ch);
            i++;
        }
        return res.toString();
    }
}
