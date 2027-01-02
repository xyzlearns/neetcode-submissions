class Solution {
    public int climbStairs(int n) {
        int[] table = new int[n+1];
       

        table[0]=1;

        for(int i=0;i<table.length;i++){
            if(table[i]!=0){
                if(i+1<table.length) table[i+1] += table[i];
                if(i+2<table.length) table[i+2] += table[i];
            }
        }

        return table[n];
    }


}