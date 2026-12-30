
package fakeaccount.service;

import fakeaccount.model.SocialMediaAccount;

public class AccountDetectionService {

    public int calculateSuspiciousScore(SocialMediaAccount account) {

        int score = 0;

        // Check account age
        if (account.getAccountAge() < 30) {
            score += 25;
        }

        // Check total posts
        if (account.getTotalPosts() < 5) {
            score += 20;
        }

        // Check followers and following ratio
        if (account.getFollowing() > 5L * account.getFollowers()) {
            score += 25;
        }

        // Check profile picture
        if (!account.isHasProfilePicture()) {
            score += 15;
        }

        return score;
    }

    public String detectAccount(int score) {

        if (score >= 50) {
            return "Potentially Fake Account";
        }
        else if (score >= 25) {
            return "Suspicious Account";
        }
        else {
            return "Genuine Account";
        }
    }
}
