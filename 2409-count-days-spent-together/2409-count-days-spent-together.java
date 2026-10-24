class Solution {
int convert(String s){
    int[] days={
        31, 28,31,30,31,30,31,31,30,31, 30,31
    };
    int month= Integer.parseInt(s.substring(0, 2));
    int day= Integer.parseInt(s.substring(3, 5));
    int total=0;
    total += day;

    for(int i=0; i< month -1; i++){
        total += days[i];
    }
    return total;
}
    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int alices=convert(arriveAlice);
        int alicee= convert(leaveAlice);
        int bobs=convert(arriveBob);
        int bobe= convert(leaveBob);

        int start= Math.max(alices, bobs);
        int end= Math.min(alicee, bobe);

        if(start > end){
            return 0;
        }

        return end - start + 1;
        
        
        
    }
}