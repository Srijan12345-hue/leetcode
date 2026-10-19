class Solution {
    public int trap(int[] hight) {
        int n= hight.length;
        int l=0;
        int r=n-1;
        int maxleft=0;
        int maxright=0;
        int res=0;
    while(l<= r){
        if(hight[l] <= hight[r]){
            if(hight[l] >= maxleft) maxleft=hight[l];
            else res += maxleft- hight[l];
            l++;
        }
        else{
            if(hight[r] >= maxright) maxright= hight[r];
            else res += maxright- hight[r];
            r--;
        }
    }
    return res;
        
    }
}