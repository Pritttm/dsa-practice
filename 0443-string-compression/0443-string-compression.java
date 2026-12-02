class Solution {
    public int compress(char[] chars) {

        StringBuilder sb=new StringBuilder();

        int l=0;
        while(l<chars.length){
            int r=l;
            int count=0;
            while(r<chars.length && chars[l]==chars[r]){
                count++;
                r++;
            }
            if(count>1){
                sb.append(chars[l]);
                sb.append(count);
            }else{
                sb.append(chars[l]);
            }
            l=r;
        }
        for(int i=0;i<sb.length();i++){
            chars[i]=sb.charAt(i);
        }
        return sb.length();
    }
}