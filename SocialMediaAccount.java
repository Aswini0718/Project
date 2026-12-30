package fakeaccount.model;

public class SocialMediaAccount {
	
	    private String username;
	    private int followers;
	    private int following;
	    private int totalPosts;
	    private int accountAge;
	    private boolean hasProfilePicture;
	    
	    
		public SocialMediaAccount(String username, int followers, int following, int totalPosts, int accountAge,
				boolean hasProfilePicture) {
			super();
			this.username = username;
			this.followers = followers;
			this.following = following;
			this.totalPosts = totalPosts;
			this.accountAge = accountAge;
			this.hasProfilePicture = hasProfilePicture;
		}


		public String getUsername() {
			return username;
		}


		public void setUsername(String username) {
			this.username = username;
		}


		public int getFollowers() {
			return followers;
		}


		public void setFollowers(int followers) {
			this.followers = followers;
		}


		public int getFollowing() {
			return following;
		}


		public void setFollowing(int following) {
			this.following = following;
		}


		public int getTotalPosts() {
			return totalPosts;
		}


		public void setTotalPosts(int totalPosts) {
			this.totalPosts = totalPosts;
		}


		public int getAccountAge() {
			return accountAge;
		}


		public void setAccountAge(int accountAge) {
			this.accountAge = accountAge;
		}


		public boolean isHasProfilePicture() {
			return hasProfilePicture;
		}


		public void setHasProfilePicture(boolean hasProfilePicture) {
			this.hasProfilePicture = hasProfilePicture;
		}
		
		
	    
	    

	}


