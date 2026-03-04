class Solution {
    public StringBuilder convertToBinary(int x) {
        StringBuilder remain = new StringBuilder();
        while (x != 0) {
            int mod = x % 2;
            remain.append(Integer.toString(mod));
            x /= 2;
        }
        return remain.reverse();
    }

    public int decimalValue(String binary) {
    long decimal_value = 0;
    int MOD = 1000000007;

    for (int i = 0; i < binary.length(); i++) {
        int bit = binary.charAt(i) - '0';
        decimal_value = (decimal_value * 2 + bit) % MOD;
    }

    return (int) decimal_value;
}
    public int concatenatedBinary(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        StringBuilder binaryRepresentation = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            StringBuilder binary = convertToBinary(i);
            binaryRepresentation.append(binary);
        }

        String temp = "" + binaryRepresentation;
        int dv = decimalValue(temp);
        return dv;   
    }
}