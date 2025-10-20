/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import static org.junit.Assert.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class SocialNetworkTest {

    /*
     * Testing strategy for guessFollowsGraph():
     * 
     * Partition the inputs as follows:
     * - tweets.size(): 0, 1, >1
     * - mentions in tweet: 0, 1, >1
     * - case of usernames: same case, different case
     * - self-mentions: present, absent
     * - repeated mentions: same user mentioned multiple times by same author
     * 
     * Cover each part for comprehensive testing coverage.
     * 
     * Testing strategy for influencers():
     * 
     * Partition the inputs as follows:
     * - followsGraph.size(): 0, 1, >1
     * - follower counts: all 0, all same (tied), all different
     * - order: verify descending order by follower count
     * 
     * Cover each part for comprehensive testing coverage.
     */
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    // Test Case 1: Empty List of Tweets
    @Test
    public void testGuessFollowsGraphEmpty() {
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(new ArrayList<>());
        
        assertTrue("expected empty graph", followsGraph.isEmpty());
    }
    
    // Test Case 2: Tweets Without Mentions
    @Test
    public void testGuessFollowsGraphNoMentions() {
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alice", "Hello world", d1);
        Tweet tweet2 = new Tweet(2, "bob", "No mentions here", d1);
        
        List<Tweet> tweets = new ArrayList<>();
        tweets.add(tweet1);
        tweets.add(tweet2);
        
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
        
        // Graph can be empty or contain users with empty follow sets
        for (Set<String> follows : followsGraph.values()) {
            assertTrue("expected all follow sets to be empty", follows.isEmpty());
        }
    }
    
    // Test Case 3: Single Mention
    @Test
    public void testGuessFollowsGraphSingleMention() {
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alice", "Hey @bob how are you?", d1);
        
        List<Tweet> tweets = new ArrayList<>();
        tweets.add(tweet1);
        
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
        
        // Normalize to lowercase for case-insensitive comparison
        String aliceKey = findUserInGraph(followsGraph, "alice");
        assertNotNull("expected alice to be in graph", aliceKey);
        
        Set<String> aliceFollows = followsGraph.get(aliceKey);
        assertNotNull("expected alice to have a follow set", aliceFollows);
        
        boolean followsBob = false;
        for (String user : aliceFollows) {
            if (user.equalsIgnoreCase("bob")) {
                followsBob = true;
                break;
            }
        }
        assertTrue("expected alice to follow bob", followsBob);
    }
    
    // Test Case 4: Multiple Mentions
    @Test
    public void testGuessFollowsGraphMultipleMentions() {
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alice", "Hey @bob and @charlie!", d1);
        
        List<Tweet> tweets = new ArrayList<>();
        tweets.add(tweet1);
        
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
        
        String aliceKey = findUserInGraph(followsGraph, "alice");
        assertNotNull("expected alice to be in graph", aliceKey);
        
        Set<String> aliceFollows = followsGraph.get(aliceKey);
        
        boolean followsBob = false;
        boolean followsCharlie = false;
        for (String user : aliceFollows) {
            if (user.equalsIgnoreCase("bob")) followsBob = true;
            if (user.equalsIgnoreCase("charlie")) followsCharlie = true;
        }
        
        assertTrue("expected alice to follow bob", followsBob);
        assertTrue("expected alice to follow charlie", followsCharlie);
    }
    
    // Test Case 5: Multiple Tweets from One User
    @Test
    public void testGuessFollowsGraphMultipleTweetsFromOneUser() {
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alice", "Hey @bob", d1);
        Tweet tweet2 = new Tweet(2, "alice", "Hi @charlie", d2);
        
        List<Tweet> tweets = new ArrayList<>();
        tweets.add(tweet1);
        tweets.add(tweet2);
        
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
        
        String aliceKey = findUserInGraph(followsGraph, "alice");
        assertNotNull("expected alice to be in graph", aliceKey);
        
        Set<String> aliceFollows = followsGraph.get(aliceKey);
        
        boolean followsBob = false;
        boolean followsCharlie = false;
        for (String user : aliceFollows) {
            if (user.equalsIgnoreCase("bob")) followsBob = true;
            if (user.equalsIgnoreCase("charlie")) followsCharlie = true;
        }
        
        assertTrue("expected alice to follow bob", followsBob);
        assertTrue("expected alice to follow charlie", followsCharlie);
    }
    
    // Additional test: Case Insensitivity
    @Test
    public void testGuessFollowsGraphCaseInsensitive() {
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "ALICE", "Hey @bob", d1);
        Tweet tweet2 = new Tweet(2, "alice", "Hi @BOB", d1);
        
        List<Tweet> tweets = new ArrayList<>();
        tweets.add(tweet1);
        tweets.add(tweet2);
        
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
        
        // Should have only one entry for alice (case-insensitive)
        int aliceCount = 0;
        for (String key : followsGraph.keySet()) {
            if (key.equalsIgnoreCase("alice")) {
                aliceCount++;
            }
        }
        
        assertTrue("expected alice to appear at most once in graph", aliceCount <= 1);
    }
    
    // Additional test: No Self-Follow
    @Test
    public void testGuessFollowsGraphNoSelfFollow() {
        Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
        
        Tweet tweet1 = new Tweet(1, "alice", "Hey @alice and @bob", d1);
        
        List<Tweet> tweets = new ArrayList<>();
        tweets.add(tweet1);
        
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
        
        String aliceKey = findUserInGraph(followsGraph, "alice");
        if (aliceKey != null) {
            Set<String> aliceFollows = followsGraph.get(aliceKey);
            for (String user : aliceFollows) {
                assertFalse("expected alice not to follow herself", user.equalsIgnoreCase("alice"));
            }
        }
    }
    
    // Test Case 6: Empty Graph for influencers()
    @Test
    public void testInfluencersEmpty() {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        List<String> influencers = SocialNetwork.influencers(followsGraph);
        
        assertTrue("expected empty list", influencers.isEmpty());
    }
    
    // Test Case 7: Single User Without Followers
    @Test
    public void testInfluencersSingleUserNoFollowers() {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        followsGraph.put("alice", new HashSet<>());
        
        List<String> influencers = SocialNetwork.influencers(followsGraph);
        
        assertEquals("expected one user in list", 1, influencers.size());
        assertTrue("expected alice in list", influencers.get(0).equalsIgnoreCase("alice"));
    }
    
    // Test Case 8: Single Influencer
    @Test
    public void testInfluencersSingleInfluencer() {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        
        Set<String> aliceFollows = new HashSet<>();
        aliceFollows.add("bob");
        followsGraph.put("alice", aliceFollows);
        
        List<String> influencers = SocialNetwork.influencers(followsGraph);
        
        assertTrue("expected bob to be in list", containsIgnoreCase(influencers, "bob"));
        assertTrue("expected alice to be in list", containsIgnoreCase(influencers, "alice"));
        
        // bob has 1 follower, alice has 0, so bob should be first
        assertTrue("expected bob to be first (most influential)", influencers.get(0).equalsIgnoreCase("bob"));
    }
    
    // Test Case 9: Multiple Influencers
    @Test
    public void testInfluencersMultipleInfluencers() {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        
        Set<String> aliceFollows = new HashSet<>();
        aliceFollows.add("charlie");
        aliceFollows.add("bob");
        
        Set<String> bobFollows = new HashSet<>();
        bobFollows.add("charlie");
        
        followsGraph.put("alice", aliceFollows);
        followsGraph.put("bob", bobFollows);
        
        List<String> influencers = SocialNetwork.influencers(followsGraph);
        
        // charlie has 2 followers (alice and bob)
        // bob has 1 follower (alice)
        // alice has 0 followers
        assertTrue("expected charlie first", influencers.get(0).equalsIgnoreCase("charlie"));
        
        int bobIndex = -1;
        int aliceIndex = -1;
        for (int i = 0; i < influencers.size(); i++) {
            if (influencers.get(i).equalsIgnoreCase("bob")) bobIndex = i;
            if (influencers.get(i).equalsIgnoreCase("alice")) aliceIndex = i;
        }
        
        assertTrue("expected bob before alice", bobIndex < aliceIndex);
    }
    
    // Test Case 10: Tied Influence
    @Test
    public void testInfluencersTiedInfluence() {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        
        Set<String> aliceFollows = new HashSet<>();
        aliceFollows.add("charlie");
        
        Set<String> bobFollows = new HashSet<>();
        bobFollows.add("dave");
        
        followsGraph.put("alice", aliceFollows);
        followsGraph.put("bob", bobFollows);
        
        List<String> influencers = SocialNetwork.influencers(followsGraph);
        
        // charlie and dave both have 1 follower
        // alice and bob both have 0 followers
        assertEquals("expected 4 users", 4, influencers.size());    
        
        // First two should be charlie and dave (in any order)
        assertTrue("expected charlie or dave first", 
                   influencers.get(0).equalsIgnoreCase("charlie") || influencers.get(0).equalsIgnoreCase("dave"));
        assertTrue("expected charlie or dave second", 
                   influencers.get(1).equalsIgnoreCase("charlie") || influencers.get(1).equalsIgnoreCase("dave"));
    }

    /*
     * Warning: all the tests you write here must be runnable against any
     * SocialNetwork class that follows the spec. It will be run against several
     * staff implementations of SocialNetwork, which will be done by overwriting
     * (temporarily) your version of SocialNetwork with the staff's version.
     * DO NOT strengthen the spec of SocialNetwork or its methods.
     * 
     * In particular, your test cases must not call helper methods of your own
     * that you have put in SocialNetwork, because that means you're testing a
     * stronger spec than SocialNetwork says. If you need such helper methods,
     * define them in a different class. If you only need them in this test
     * class, then keep them in this test class.
     */
    
    // Helper method to find a user in the graph (case-insensitive)
    private static String findUserInGraph(Map<String, Set<String>> graph, String username) {
        for (String key : graph.keySet()) {
            if (key.equalsIgnoreCase(username)) {
                return key;
            }
        }
        return null;
    }
    
    // Helper method to check if list contains a string (case-insensitive)
    private static boolean containsIgnoreCase(List<String> list, String str) {
        for (String item : list) {
            if (item.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

}
