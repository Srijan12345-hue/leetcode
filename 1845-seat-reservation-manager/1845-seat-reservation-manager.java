class SeatManager {
    PriorityQueue<Integer> pq= new PriorityQueue<>();
    int seatMarker;
    public SeatManager(int n) {
        // for(int i=1; i<= n;i++){
        //     pq.offer(i);
        // }
        seatMarker=1;
        
    }
    
    public int reserve() {
        // int seat= pq.peek();
        // pq.poll();
        // return seat;   
        if(!pq.isEmpty()){
            int seat= pq.peek();
            pq.poll();
            return seat;
        } 
        int seat= seatMarker;
        seatMarker ++;
        return seat;    
        
    }
    
    public void unreserve(int seatNumber) {
        pq.offer(seatNumber);
    }
}

/**
 * Your SeatManager object will be instantiated and called as such:
 * SeatManager obj = new SeatManager(n);
 * int param_1 = obj.reserve();
 * obj.unreserve(seatNumber);
 */