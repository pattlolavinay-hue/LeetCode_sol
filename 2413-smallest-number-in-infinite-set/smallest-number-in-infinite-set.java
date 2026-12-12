class SmallestInfiniteSet {
    PriorityQueue<Integer> pq;
    HashSet<Integer> hs;
    int c;
    public SmallestInfiniteSet() {
        pq = new PriorityQueue<>();
        hs = new HashSet<>();
        c = 1;
    }
    
    public int popSmallest() {
        if(!pq.isEmpty()){
            int k = pq.poll();
            hs.remove(k);
            return k;
        }
        return c++;
    }
    
    public void addBack(int num) {
        if(num < c && !hs.contains(num)){
            pq.add(num);
            hs.add(num);
        }
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */