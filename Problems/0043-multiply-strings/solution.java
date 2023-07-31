class Solution {
    public String multiply(String num1, String num2) { 
        // if(num1.length()==0 || num2.length()==0){
        //     return "0";
        // }
        // StringBuilder sb1 = new StringBuilder(num1);
        // StringBuilder sb2 = new StringBuilder(num2);
        // num1 = sb1.reverse()+"";
        // num2 = sb2.reverse()+"";
        // long totalSUM = 0;
        // int lowerIndices = 1;
        // int upperIndices = 1;
        // for(int i=0;i<num2.length();i++){
        //     for(int j=0;j<num1.length();j++){
        //         int n = Integer.parseInt(num1.charAt(j)+"");
        //         int m = Integer.parseInt(num2.charAt(i)+"");
        //         totalSUM+=(n*m*lowerIndices*upperIndices);
        //         System.out.println("--------------");
        //         System.out.println(n);
        //         System.out.println(m);
        //         System.out.println(totalSUM);
        //         System.out.println("---------------");
        //         lowerIndices*=10;
        //     }
        //     upperIndices*=10;
        //     lowerIndices=1;
        // }


         if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        int n = num1.length();
        int m = num2.length();
        int[] result = new int[n + m];

        for (int i=n-1;i>=0;i--) {
            int x=num1.charAt(i)-'0';
            for (int j=m-1;j>=0;j--) {
                int y=num2.charAt(j)-'0';
                int product=x*y;
                int sum=product+result[i+j+1];
                result[i+j]+=sum/10;
                result[i+j+1]=sum%10;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int value : result) {
            if (!(sb.length() == 0 && value == 0)) {
                sb.append(value);
            }
        }
        return sb.toString();
    }
}
