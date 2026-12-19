class Twitter {
    private int timestamp;
    private Map<Integer, Set<Integer>> followMap;
    private Map<Integer, List<int[]>> tweetMap;

    public Twitter() {
        timestamp = 0;
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        // Store {timestamp, tweetId}
        tweetMap.get(userId).add(new int[]{timestamp++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        // Max-heap ordered by timestamp descending
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);

        // Gather all users whose tweets should appear (userId + everyone they follow)
        Set<Integer> users = new HashSet<>();
        users.add(userId);
        if (followMap.containsKey(userId)) {
            users.addAll(followMap.get(userId));
        }

        // Add each user's most recent 10 tweets to the heap
        for (int uid : users) {
            List<int[]> tweets = tweetMap.get(uid);
            if (tweets != null) {
                int start = Math.max(0, tweets.size() - 10);
                for (int i = start; i < tweets.size(); i++) {
                    maxHeap.offer(tweets.get(i));
                }
            }
        }

        // Extract top 10 most recent tweetIds
        List<Integer> feed = new ArrayList<>();
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            feed.add(maxHeap.poll()[1]);
        }
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        // Prevent a user from following themselves redundantly
        if (followerId == followeeId) return;
        followMap.putIfAbsent(followerId, new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followMap.containsKey(followerId)) {
            followMap.get(followerId).remove(followeeId);
        }
    }
}