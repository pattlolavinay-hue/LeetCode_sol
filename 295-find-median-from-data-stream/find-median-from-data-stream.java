class MedianFinder {
    PriorityQueue<Integer> mnh;
    PriorityQueue<Integer> mxh;
    public MedianFinder() {
        mnh = new PriorityQueue<>();
        mxh = new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        if(mxh.size()==0){
            mxh.offer(num);
            return;
        }
        if(num>mxh.peek()){
            mnh.offer(num);
        }else{
            mxh.offer(num);
        }
        if(mxh.size()-mnh.size()==2){
            int k = mxh.poll();
            mnh.offer(k);
        }
        if(mnh.size()>mxh.size()){
            int k = mnh.poll();
            mxh.offer(k);
        }
        return;
    }
    
    public double findMedian() {
        int n = mnh.size()+mxh.size();
        if(n%2==0){
            double d = mxh.peek(), b = mnh.peek(), k = 2;
            double res = d/k + b/k;
            return res;
        }else{
            return mxh.peek();
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */