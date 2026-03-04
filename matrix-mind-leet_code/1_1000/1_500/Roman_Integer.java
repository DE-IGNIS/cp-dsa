// import java.util.HashMap;
import java.util.*;

class Solution {
    public int romanToInt(String s) {
        char data[] = s.toCharArray(); // convert string to characters

        Map<Character, Integer> roman_values = new HashMap<Character, Integer>(); //Hash table for roman values 
        roman_values.put('I', 1);
        roman_values.put('V', 5);
        roman_values.put('X', 10);
        roman_values.put('L', 50);
        roman_values.put('C', 100);
        roman_values.put('D', 500);
        roman_values.put('M', 1000);

        int result = 0; // final result variable

        int size = data.length;
        if (size == 1) {
            Integer n = roman_values.get(data[0]);
            result += n;
        } else {
            for (int i = 0; i < size ; i++) {
                Integer n1 = roman_values.get(data[i]);
                if ( i + 1 < size ){
                    Integer n2 = roman_values.get(data[i + 1]);
                    if (n1 >= n2) {
                        result += n1;
                    } else {
                        result += (n2 - n1);
                        i++;
                    }
                    continue ;
                }
                result += n1 ;
            }
        }
        return result;
    }
}