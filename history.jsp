<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="fakeaccount.model.SocialMediaAccount" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Account History</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="result-container history-card">

    <h1>Account History</h1>

    <table border="1" cellpadding="10">
        <tr>
            <th>Username</th>
            <th>Followers</th>
            <th>Following</th>
            <th>Total Posts</th>
            <th>Account Age</th>
        </tr>

        <%
            List<SocialMediaAccount> accounts =
                (List<SocialMediaAccount>) request.getAttribute("accounts");

            if (accounts != null && !accounts.isEmpty()) {
                for (SocialMediaAccount account : accounts) {
        %>

        <tr>
            <td><%= account.getUsername() %></td>
            <td><%= account.getFollowers() %></td>
            <td><%= account.getFollowing() %></td>
            <td><%= account.getTotalPosts() %></td>
            <td><%= account.getAccountAge() %> days</td>
        </tr>

        <%
                }
            } else {
        %>

        <tr>
            <td colspan="5">❌No account history available❌.</td>
        </tr>

        <%
            }
        %>

    </table>

    <br>
    <a href="index.html">Back to Dashboard</a>

</div>

</body>
</html>