
package fakeaccount.main;

import fakeaccount.model.SocialMediaAccount;
import fakeaccount.service.AccountDetectionService;
import fakeaccount.dao.AccountDAO;

public class Main {

    public static void main(String[] args) {

        // Create a social media account
        SocialMediaAccount account = new SocialMediaAccount(
                "user12345",
                120,
                950,
                3,
                15,
                false
        );

        // Create detection service object
        AccountDetectionService service =
                new AccountDetectionService();

        // Calculate suspicious score
        int score = service.calculateSuspiciousScore(account);

        // Get detection result
        String result = service.detectAccount(score);
        AccountDAO dao = new AccountDAO();

        dao.saveAccount(account, score, result);

        // Display account details
        System.out.println("================================");
        System.out.println(" FAKE ACCOUNT DETECTION SYSTEM ");
        System.out.println("================================");

        System.out.println("Username: " + account.getUsername());
        System.out.println("Followers: " + account.getFollowers());
        System.out.println("Following: " + account.getFollowing());
        System.out.println("Total Posts: " + account.getTotalPosts());
        System.out.println("Account Age: " + account.getAccountAge() + " days");
        System.out.println("Profile Picture: " +
                (account.isHasProfilePicture() ? "Available" : "Not Available"));

        System.out.println("--------------------------------");

        System.out.println("Suspicious Score: " + score);
        System.out.println("Detection Result: " + result);

        System.out.println("================================");
    }
}
