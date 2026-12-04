class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] answer = new String[n];
        int alice = 0 ; 
        int bob = 0;
        for(int i = 0 ; i < n ; i++){
            boolean aliceNeed = (i< n - 1 && rain[i] == 1 && rain[i+1] == 1);
            boolean bobNeed = (rain[i] == 1);
            if(aliceNeed && bobNeed){
                if(alice <= bob){
                    answer[i] = "Alice";
                    alice++;
                }else{
                    answer[i] = "Bob";
                    bob++;
                }
            }else if(aliceNeed){
                answer[i] = "Alice";
                alice++;
            }else if(bobNeed){
                answer[i] = "Bob";
                bob++;
            }
            else{
                answer[i] = "None";
            }
        }
        return answer;
    }
}