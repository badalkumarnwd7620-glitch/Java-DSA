class Solution {
    static String longestCommonPrefix(String [] a){
        String ans="";
        for(int i=0;i<a[0].length();i++){
            char ch=a[0].charAt(i);
            for(int j=1;j<a.length;j++){
                if(i >= a[j].length() || a[j].charAt(i) !=ch){
                    return ans;
                }
            }
            ans=ans+ch;
        }
        return ans;
    }
        public static void main(String[] args)  {
        String [] a={"flower","flow","flight"};
        System.out.println(longestCommonPrefix(a));
    }    
}