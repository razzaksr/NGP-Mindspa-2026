class Twitter {
    static int stamp=0;
    HashMap<Integer,List<Tweet>> tweets;
    HashMap<Integer,Set<Integer>> followers;
    class Tweet{
        int tId, time;
        public Tweet(int id,int tm){
            this.tId = id;this.time = tm;
        }
    }
    public Twitter() {
        tweets = new HashMap();
        followers = new HashMap();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId,new ArrayList());
        tweets.get(userId).add(new Tweet(tweetId,stamp++));
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> mHeap = new PriorityQueue<Tweet>((t1,t2)->t2.time-t1.time);
        if(tweets.containsKey(userId))
            mHeap.addAll(tweets.get(userId));
        if(followers.containsKey(userId)){
            for(int followeeId:followers.get(userId)){
                if(tweets.containsKey(followeeId)){
                    mHeap.addAll(tweets.get(followeeId));
                }
            }
        }
        List<Integer> feed = new ArrayList<Integer>();
        int count=0;
        while(!mHeap.isEmpty()&&count<10){
            feed.add(mHeap.poll().tId);count++;
        }
        return feed;
    }

    public void follow(int followerId, int followeeId) {
        followers.putIfAbsent(followerId,new HashSet());
        followers.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if(followers.containsKey(followerId)){
            followers.get(followerId).remove(followeeId);
        }
    }
}