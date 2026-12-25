class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        //sort position array while maintaining relationship with speed
        //use 2d array
        int[][] cars = new int[position.length][2];
        for(int i=0;i<position.length;i++){
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        //sort cars in descending order (closest to target v/s farthest)
        Arrays.sort(cars,(a,b)->b[0]-a[0]); // a and b are different rows 
        
        //time = distance/speed
        double time[] = new double[position.length];
        
        for(int i=0;i<position.length;i++){
            time[i] = (double)(target-cars[i][0])/cars[i][1]; //10 4.5 3 3 
        }

        Stack<Double> stack = new Stack<>();
        
        for(int i=0;i<time.length;i++){
            // if current car takes less than or equal time to reach target than car ahead of it, it joins the fleet, else new fleet 
            if(stack.isEmpty() || time[i]>stack.peek()){
                stack.push(time[i]); 
            }
        }
        return stack.size();

    }
}
