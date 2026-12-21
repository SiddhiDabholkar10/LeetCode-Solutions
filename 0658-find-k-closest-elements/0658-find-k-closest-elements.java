class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        for(int i=0;i<arr.length;i++){
            int distance = Math.abs(arr[i]-x);
            if(heap.size()<k){
                heap.offer(new int[]{-distance,arr[i]});
            }
            else if(!heap.isEmpty() && distance < (- heap.peek()[0])){
                heap.poll();
                heap.offer((new int[]{-distance,arr[i]}));
            }
        }
        List<Integer> result = new ArrayList<>();
        while(!heap.isEmpty()){
            result.add(heap.poll()[1]);
        }
       Collections.sort(result);
       return result;
    }
}