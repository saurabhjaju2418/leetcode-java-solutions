package com.saurabhjaju.leetcode.heap;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * LeetCode 355. Design Twitter (Medium) - Heap / Priority Queue
 * Problem: https://leetcode.com/problems/design-twitter/
 *
 * Approach (original explanation):
 * Each user keeps their own tweets newest-first with a global timestamp. A feed
 * merges the heads of the followed users' lists with a max-heap, popping the
 * newest tweet and pushing that author's next one until ten are collected.
 *
 * Time: O(f log f) per feed
 * Space: O(users + tweets)
 */
public class P0355DesignTwitter {
    private record Tweet(int id, int time) {
    }

    private final Map<Integer, List<Tweet>> tweetsByUser = new HashMap<>();
    private final Map<Integer, Set<Integer>> following = new HashMap<>();
    private int clock = 0;

    public void postTweet(int userId, int tweetId) {
        tweetsByUser.computeIfAbsent(userId, id -> new ArrayList<>())
                .add(new Tweet(tweetId, clock++));
    }

    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> authors = new HashSet<>(following.getOrDefault(userId, Set.of()));
        authors.add(userId);
        // heap entries: {timestamp, authorId, index into that author's list}
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                Comparator.comparingInt((int[] e) -> e[0]).reversed());
        for (int author : authors) {
            List<Tweet> tweets = tweetsByUser.getOrDefault(author, List.of());
            if (!tweets.isEmpty()) {
                int idx = tweets.size() - 1;
                heap.offer(new int[] {tweets.get(idx).time(), author, idx});
            }
        }
        List<Integer> feed = new ArrayList<>();
        while (!heap.isEmpty() && feed.size() < 10) {
            int[] top = heap.poll();
            List<Tweet> tweets = tweetsByUser.get(top[1]);
            feed.add(tweets.get(top[2]).id());
            if (top[2] > 0) {
                int idx = top[2] - 1;
                heap.offer(new int[] {tweets.get(idx).time(), top[1], idx});
            }
        }
        return feed;
    }

    public void follow(int followerId, int followeeId) {
        following.computeIfAbsent(followerId, id -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> set = following.get(followerId);
        if (set != null) {
            set.remove(followeeId);
        }
    }
}
