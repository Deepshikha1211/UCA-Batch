import java.util.*;

class BruteCharReplacement{

public int characterReplacement(String s, int k){

for(int i=0;i<s.length();i++){
    StringBuilder str = new StringBuilder("");
    for(int j=i;j<s.length();j++){
        str.append(s.charAt(j)):

        Map<Character,Integer> map = new HashMap<>();
        for(int k=0;k<str.length();k++){
           int currCount = map.merge(str.charAt(k),map.getOrDeafault(str.charAt(k),0)+1);
           maxCount=Math.max(maxCount,currCount);

        }

        //max Substring That Can Be Created After Replacing Character
        int maxSubstring = Math.min(str.length(), maxCount+k);
     }
}

}

}
