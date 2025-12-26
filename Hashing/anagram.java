import java.util.*;
public class anagram {
    public static boolean isAnagram(String s,String t){
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> hm=new HashMap<>(); 
        for(char ch:s.toCharArray()){
            hm.put(ch, hm.getOrDefault (ch,0)+1);
        }
        for(char ch:t.toCharArray()){                
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)-1);
                if(hm.get(ch)==0){
                    hm.remove(ch);
                }
            }
            else{
                return false;
            }
        }
        return hm.isEmpty();
    }
    public static void main(String[] args) {
    String s="kntee";
    String t="keen";
    System.out.println(isAnagram(s, t)); 
    }
}
