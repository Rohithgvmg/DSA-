class Solution {
    public String multiply(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if (s1.equals("0") || s2.equals("0")) return "0";

        int[] ans = new int[n+m];
        int[] product = new int[n+m];
        String a = "";

        for (int j = m-1; j >= 0; j--) {
            int shift = m-1-j;
            int carry = 0;
            int k1 = s2.charAt(j) - '0';

            for (int i = 0; i < n+m; i++) {
                product[i] = 0;
            }

            int pos = n+m-1-shift;
            for (int i = n-1; i >= 0; i--, pos--) {
                int k2 = s1.charAt(i) - '0';
                int pro = k1 * k2 + carry;
                product[pos] = pro % 10;
                carry = pro / 10;
            }
            if (carry > 0) {
                product[pos] = carry;  
            }

            carry = 0;
            for (int i = n+m-1; i >= 0; i--) {
                int sum = product[i] + ans[i] + carry;
                ans[i] = sum % 10;
                carry = sum / 10;
            }
        }

        int i = 0;
        while (i < n+m && ans[i] == 0) i++;
        if (i == n+m) return "0"; 

        StringBuilder sb = new StringBuilder();
        for (; i < n+m; i++) {
            sb.append(ans[i]);
        }

        return sb.toString();
    }
}
