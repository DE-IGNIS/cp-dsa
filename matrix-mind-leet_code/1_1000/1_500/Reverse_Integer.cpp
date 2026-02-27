#include<bits/stdc++.h>
using namespace std ; 
class Solution {
public:
    int reverse(int x) {
        int lastDigit ;
        long long revNum = 0 ;

        int temp = x ; 
        while (x != 0 ){
            lastDigit = x % 10 ; 
            revNum = (revNum * 10 )+ lastDigit ; 
            x /= 10 ;
        }

       if (revNum < INT_MIN || revNum > INT_MAX) {
            return 0;
        }

        return (int)revNum;
    }
}