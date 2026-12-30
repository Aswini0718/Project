
const accountForm = document.getElementById("accountForm");

accountForm.addEventListener("submit", function(event) {


    // Get account details
    const username = document.getElementById("username").value.trim();

    const followers = Number(document.getElementById("followers").value);

    const following = Number(document.getElementById("following").value);

    const posts = Number(document.getElementById("posts").value);

    const age = Number(document.getElementById("age").value);

    const hasProfilePicture =
        document.getElementById("profilePicture").value === "true";

    // Calculate suspicious score
    let score = 0;

    let indicators = [];

    if (age < 30) {
        score += 25;
        indicators.push("New account (less than 30 days)");
    }

    if (posts < 5) {
        score += 20;
        indicators.push("Very few posts");
    }

    if (following > 5 * followers) {
        score += 25;
        indicators.push("Following is much higher than followers");
    }

    if (!hasProfilePicture) {
        score += 15;
        indicators.push("Profile picture is not available");
    }

    // Determine account status
    let result;
    let statusClass;
    let message;

    if (score >= 50) {
        result = "Potentially Fake Account";
        statusClass = "fake";
        message = "This account has several suspicious indicators.";
    }
    else if (score >= 25) {
        result = "Suspicious Account";
        statusClass = "suspicious";
        message = "This account requires further investigation.";
    }
    else {
        result = "Genuine Account";
        statusClass = "genuine";
        message = "Few suspicious indicators were detected.";
    }

    // Display score
    document.getElementById("score").textContent = score;

    // Display status
    const statusElement = document.getElementById("status");

    statusElement.textContent = result;
    statusElement.className = "status " + statusClass;

    document.getElementById("resultMessage").textContent = message;

    // Display indicators
    const indicatorsList = document.getElementById("indicatorsList");

    indicatorsList.innerHTML = "";

    if (indicators.length === 0) {
        indicatorsList.innerHTML =
            "<li>No suspicious indicators found</li>";
    }
    else {
        indicators.forEach(function(indicator) {
            const li = document.createElement("li");
            li.textContent = indicator;
            indicatorsList.appendChild(li);
        });
    }

    // Add account to temporary history
    const historyBody = document.getElementById("historyBody");

    const emptyRow = historyBody.querySelector("td[colspan='3']");

    if (emptyRow) {
        historyBody.innerHTML = "";
    }

    const row = document.createElement("tr");

    const usernameCell = document.createElement("td");
    usernameCell.textContent = username;

    const scoreCell = document.createElement("td");
    scoreCell.textContent = score + " / 85";

    const statusCell = document.createElement("td");
    statusCell.textContent = result;

    row.appendChild(usernameCell);
    row.appendChild(scoreCell);
    row.appendChild(statusCell);

    historyBody.prepend(row);

});
