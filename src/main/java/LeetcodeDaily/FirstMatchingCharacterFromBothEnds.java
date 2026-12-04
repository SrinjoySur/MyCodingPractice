package LeetcodeDaily;

public class FirstMatchingCharacterFromBothEnds {
    public int firstMatchingIndex(String s) {
        char c1,c2;
        int n=s.length();
        for(int i=0;i<n;i++){
            c1=s.charAt(i);
            c2=s.charAt(n-i-1);
            if(c1==c2){
                return i;
            }
        }
        return -1;
    }
}
