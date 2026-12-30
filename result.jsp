
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Detection Result</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

    <div class="result-container detection-result">
        <h1>Fake Account Detection Result</h1>

        <h3>Username: ${username}</h3>

        <p>Suspicious Score: ${score} / 85</p>

        <h2 class="detection-status ${score >= 50 ? 'fake-status' : (score >= 25 ? 'suspicious-status' : 'genuine-status')}">
    ${result}
</h2>

        <a href="index.html">Analyze Another Account</a>
    </div>

</body>
</html>
