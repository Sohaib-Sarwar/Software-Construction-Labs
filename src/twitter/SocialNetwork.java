/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * SocialNetwork provides methods that operate on a social network.
 * 
 * A social network is represented by a Map<String, Set<String>> where map[A] is
 * the set of people that person A follows on Twitter, and all people are
 * represented by their Twitter usernames. Users can't follow themselves. If A
 * doesn't follow anybody, then map[A] may be the empty set, or A may not even exist
 * as a key in the map; this is true even if A is followed by other people in the network.
 * Twitter usernames are not case sensitive, so "ernie" is the same as "ERNie".
 * A username should appear at most once as a key in the map or in any given
 * map[A] set.
 * 
 * DO NOT change the method signatures and specifications of these methods, but
 * you should implement their method bodies, and you may add new public or
 * private methods or classes if you like.
 */
public class SocialNetwork {

    /**
     * Guess who might follow whom, from evidence found in tweets.
     * 
     * @param tweets
     *            a list of tweets providing the evidence, not modified by this
     *            method.
     * @return a social network (as defined above) in which Ernie follows Bert
     *         if and only if there is evidence for it in the given list of
     *         tweets.
     *         One kind of evidence that Ernie follows Bert is if Ernie
     *         @-mentions Bert in a tweet. This must be implemented. Other kinds
     *         of evidence may be used at the implementor's discretion.
     *         All the Twitter usernames in the returned social network must be
     *         either authors or @-mentions in the list of tweets.
     */
    public static Map<String, Set<String>> guessFollowsGraph(List<Tweet> tweets) {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        
        // Pattern to match @-mentions
        // @username where username is letters, digits, underscore, or hyphen
        // Must not be preceded or followed by valid username characters
        Pattern mentionPattern = Pattern.compile("(?:^|[^a-zA-Z0-9_-])@([a-zA-Z0-9_-]+)");
        
        for (Tweet tweet : tweets) {
            String author = tweet.getAuthor().toLowerCase(); // Normalize to lowercase
            String text = tweet.getText();
            
            // Find all @-mentions in the tweet
            Matcher matcher = mentionPattern.matcher(text);
            Set<String> mentions = new HashSet<>();
            
            while (matcher.find()) {
                String mentionedUser = matcher.group(1).toLowerCase(); // Normalize to lowercase
                
                // Don't allow self-follows
                if (!mentionedUser.equals(author)) {
                    mentions.add(mentionedUser);
                }
            }
            
            // Add to the follows graph
            if (!mentions.isEmpty()) {
                if (followsGraph.containsKey(author)) {
                    followsGraph.get(author).addAll(mentions);
                } else {
                    followsGraph.put(author, new HashSet<>(mentions));
                }
            }
        }
        
        return followsGraph;
    }

    /**
     * Find the people in a social network who have the greatest influence, in
     * the sense that they have the most followers.
     * 
     * @param followsGraph
     *            a social network (as defined above)
     * @return a list of all distinct Twitter usernames in followsGraph, in
     *         descending order of follower count.
     */
    public static List<String> influencers(Map<String, Set<String>> followsGraph) {
        // Count followers for each user
        Map<String, Integer> followerCount = new HashMap<>();
        
        // Initialize all users with 0 followers
        for (String user : followsGraph.keySet()) {
            followerCount.put(user, 0);
        }
        
        // Count how many people follow each user
        for (String follower : followsGraph.keySet()) {
            Set<String> following = followsGraph.get(follower);
            for (String followedUser : following) {
                followerCount.put(followedUser, followerCount.getOrDefault(followedUser, 0) + 1);
            }
        }
        
        // Sort users by follower count in descending order
        List<String> influencers = new ArrayList<>(followerCount.keySet());
        influencers.sort((a, b) -> {
            int countA = followerCount.get(a);
            int countB = followerCount.get(b);
            // Sort in descending order
            if (countB != countA) {
                return countB - countA;
            }
            // For tied influence, maintain consistent ordering (alphabetical)
            return a.compareTo(b);
        });
        
        return influencers;
    }

}
