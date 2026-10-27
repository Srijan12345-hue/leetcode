
import java.util.*;

class Tweet implements Comparable<Tweet> {
    int time;
    int tweetId;

    Tweet(int time, int tweetId) {
        this.time = time;
        this.tweetId = tweetId;
    }

    @Override
    public int compareTo(Tweet that) {
        return Integer.compare(that.time, this.time);
    }
}

class User {
    int userId;
    HashSet<Integer> st;
    List<Tweet> lt;

    User(int userId) {
        this.userId = userId;
        st = new HashSet<>();
        st.add(userId); // A user follows themselves
        lt = new LinkedList<>();
    }

    public void addTweet(Tweet t) {
        lt.add(0, t); // Add newest tweet at the beginning
    }

    public void addFollower(int followeeId) {
        st.add(followeeId);
    }

    public void removeFollower(int followeeId) {
        st.remove(followeeId);
    }
}

class Twitter {
    HashMap<Integer, User> usermap;
    int timecounter;

    public Twitter() {
        usermap = new HashMap<>();
        timecounter = 0;
    }

    public void postTweet(int userId, int tweetId) {
        if (!usermap.containsKey(userId)) {
            usermap.put(userId, new User(userId));
        }

        User user = usermap.get(userId);
        user.addTweet(new Tweet(timecounter++, tweetId));
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();

        if (!usermap.containsKey(userId)) {
            return res;
        }

        PriorityQueue<Tweet> pq = new PriorityQueue<>();

        User user = usermap.get(userId);

        // Check tweets from the user and everyone they follow
        for (int followeeId : user.st) {
            User followee = usermap.get(followeeId);

            if (followee == null) {
                continue;
            }

            int count = 0;

            for (Tweet tweet : followee.lt) {
                pq.offer(tweet);
                count++;

                // Only need the 10 newest tweets from each user
                if (count == 10) {
                    break;
                }
            }
        }

        // PriorityQueue returns the newest tweets first
        while (!pq.isEmpty() && res.size() < 10) {
            Tweet tweet = pq.poll();
            res.add(tweet.tweetId);
        }

        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (!usermap.containsKey(followerId)) {
            usermap.put(followerId, new User(followerId));
        }

        if (!usermap.containsKey(followeeId)) {
            usermap.put(followeeId, new User(followeeId));
        }

        User user = usermap.get(followerId);
        user.addFollower(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (!usermap.containsKey(followerId)) {
            return;
        }

        // A user must continue following themselves
        if (followerId == followeeId) {
            return;
        }

        User user = usermap.get(followerId);
        user.removeFollower(followeeId);
    }
}
