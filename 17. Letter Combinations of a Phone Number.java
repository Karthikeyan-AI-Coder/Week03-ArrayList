import java.util.*;

class Solution {
    public List<String> letterCombinations(String d) {
        List<String> r = new ArrayList<>();
        if(d.length()==0) return r;

        String[] m = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        f(d,0,"",r,m);
        return r;
    }

    void f(String d,int i,String s,List<String> r,String[] m){
        if(i==d.length()){
            r.add(s);
            return;
        }

        String t = m[d.charAt(i)-'0'];
        for(int j=0;j<t.length();j++){
            f(d,i+1,s+t.charAt(j),r,m);
        }
    }
}