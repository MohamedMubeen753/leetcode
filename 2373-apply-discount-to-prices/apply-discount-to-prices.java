class Solution {
    public String discountPrices(String sentence, int discount) {
        String s1="",s2="";
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)!=' '){
                s1=s1+sentence.charAt(i);
            } else if(sentence.charAt(i)==' '){
                if(isValid(s1)){
                    s1=applyDiscount(s1,discount);
                }
                s2=s2+s1+" ";
                s1="";
            }
        }
        if(isValid(s1)){
            s1=applyDiscount(s1,discount);
        }
        s2=s2+s1;
        return s2;
    }
    boolean isValid(String s){
        try{
            Long i = Long.parseLong(s.substring(1,s.length()));
        } catch(Exception e){
            return false;
        }
        if(s.charAt(0)!='$'){
            return false;
        }
        return true;
    }
    String applyDiscount(String s,int discount){
        Long i =Long.parseLong(s.substring(1,s.length()));
        double d=i-(i*((discount/(double)100)));
        return "$"+String.format("%.2f", d);
    }
}