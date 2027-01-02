class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int secmax=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='0' || ch=='1' || ch=='2' || ch=='3'|| ch=='4'|| ch=='5'|| ch=='6' || ch=='7'|| ch=='8'|| ch=='9'){
                int n= ch- '0';
                if(n > max){
                    secmax=max;
                    max=n;
                }else if(n > secmax && n !=max){
                    secmax=n;
                }
            }
        }
        return secmax;
    }
}