class SnapshotArray {
    class SnapPair{
        int sId, value;
        public SnapPair(int id,int val){this.sId = id;this.value=val;}
    }
    List<SnapPair>[] history;
    int sTime;
    public SnapshotArray(int length) {
        history = new ArrayList[length];
        sTime=0;
        for(int index=0;index<length;index++){
            history[index]=new ArrayList();
            history[index].add(new SnapPair(0,0));
        }
    }
    public void set(int index, int val) {
        List<SnapPair> curr = history[index];
        if(curr.get(curr.size()-1).sId==sTime) curr.get(curr.size()-1).value = val;
        else curr.add(new SnapPair(sTime,val));
    }
    public int snap() {return sTime++;}
    public int get(int index, int snap_id) {
        List<SnapPair> curr = history[index];
        int start=0, end=curr.size()-1,result=0;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(curr.get(mid).sId<=snap_id){
                result=curr.get(mid).value;
                start=mid+1;
            }else end=mid-1;
        }
        return result;
    }
}