class Solution {
    public int compress(char[] chars) {
        int l=0;
        StringBuilder sb=new StringBuilder();
        while(l<chars.length){
            int count=0;
            int r=l;

            while(r<chars.length && chars[l]==chars[r]){
                count++;
                r++;
            }
            if(count>1){
                sb.append(chars[l]);
                sb.append(count);
            }
            else sb.append(chars[l]);

            l=r;
        }
        for(int i=0;i<sb.length();i++){
            chars[i]=sb.charAt(i);
        }
        return sb.length();
    }
}