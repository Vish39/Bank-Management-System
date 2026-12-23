package com.util;

public class SessionManager {
	
	private static int loggedInUserId = 0;

	public static void login(int userId) {
	    loggedInUserId = userId;
	}

	public static int getLoggedInUserId() {
	    return loggedInUserId;
	}

	public static boolean isLoggedIn() {
	    return loggedInUserId != 0;
	}

	public static void logout() {
	    loggedInUserId = 0;
	}

}
