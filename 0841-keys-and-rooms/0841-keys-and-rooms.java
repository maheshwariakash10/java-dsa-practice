class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int arr[]= new int[rooms.size()];
        Queue<Integer> q= new LinkedList<>();

        q.offer(0);
        arr[0]=1;

        while(!q.isEmpty()){

            List<Integer> li= rooms.get( q.poll());

            for(int ele:li){
                if(arr[ele]==0){
                    arr[ele]=1;
                   q.offer(ele); 
                }
            }
        }
        for(int i=0; i< arr.length; i++){
            if(arr[i]==0) return false; 
        }
        return true; 
    }
}