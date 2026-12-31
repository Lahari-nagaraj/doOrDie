class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Arrays.fill(result, 0);
        for(int i=0;i<temperatures.length;i++){
             int count =0;
            for(int j=i+1;j<temperatures.length;j++){
               
                if(temperatures[j]>temperatures[i]){
                    result[i]= count+1;
                    break;
                }else{
                    count++;
                }
            }
        }
        return result;
    }
}
