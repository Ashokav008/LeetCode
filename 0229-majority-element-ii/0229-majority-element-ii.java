class Solution {
    public List<Integer> majorityElement(int[] arr) {
       int n=arr.length;
        Arrays.sort(arr);
        List<Integer>ans=new ArrayList<>();
        int i=0,j=0,minCnt=n/3,currCnt=0;
        //2 3 3  

        while(i<n && j<n){
            if(arr[i]==arr[j]){
                System.out.println("same - "+ "i:"+i + "j:"+j);
                i++;
            }
            else{
                System.out.println("Diff - "+ "i:"+i + "j:"+j);

                if((i-j)>minCnt){
                System.out.println("Adding - "+ "i:"+i + "j:"+j);
                      ans.add(arr[j]);
                }
                j=i;
                i++;
              
            }
           
        }
                 System.out.println("End Before  Adding - "+ "i:"+i + "j:"+j +"minCnt:"+minCnt);
                if((i-j)>minCnt){
                    System.out.println("End Adding - "+ "i:"+i + "j:"+j);
                      ans.add(arr[j]);
                }

        return ans;
    }
}