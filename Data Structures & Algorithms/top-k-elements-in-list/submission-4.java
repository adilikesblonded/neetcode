class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int ele : nums){
            freq.put(ele,freq.getOrDefault(ele,0)+1);
        }
        PriorityQueue<int[]> minheap = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1],b[1])); //store the integer, freq pair
             // last line makes the minheap based on the freq a[1] is the freq
        int i=0;
        for(int key : freq.keySet()){
            minheap.add(new int[]{key,freq.get(key)});
            i++;
            if(i>k){
                minheap.poll(); //minheap keeps smallest element at the top 
                //so we keep removing elements until the smallestn frequency that 
                //is the kth largest frequency is at the top
                i--;
            }
        }
        int[] elements = new int[k];
        for(int j=0;j<k;j++){
            elements[j] = minheap.poll()[0];
        }
        return elements;
    }
}
