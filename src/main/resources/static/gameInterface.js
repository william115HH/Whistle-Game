let startTime = null;
let whistlePlayed = false;
let whistleTimer = null;
let whistleAudio = new Audio("Whistle.wav")
let gameRunning = false
let reactionRecorded = false;
let roundId = 0;

function updateGameStatus(message, state) {
    const status = document.getElementById("gameStatus");

    status.innerText = message;
    status.className = state;
}

function updateReactButton(state) {
    const button = document.getElementById("react");

    button.className = state;
    button.disabled = state === "hidden";

    if (state === "waiting") {
        button.innerText = "Wait for Whistle...";
    } else if (state === "ready") {
        button.innerText = "TAP NOW!";
    }
}

function startGame(){
    if(gameRunning) return
    roundId++;
    gameRunning = true
    updateReactButton("waiting");
    document.getElementById("start").disabled = true
    reactionRecorded = false
    whistlePlayed = false;
    startTime = null;
    document.getElementById("reaction").innerText = ""
    updateGameStatus("Wait for the whistle", "waiting");
    let delay = 1000 + Math.random()*4000;

    if(whistleTimer)
    {
        clearTimeout(whistleTimer)
    }
const currentRoundId = roundId;

whistleTimer = setTimeout(async () => {
    whistleTimer = null;

    if (!gameRunning || currentRoundId !== roundId) {
        return;
    }

    try {
        whistleAudio.pause();
        whistleAudio.currentTime = 0;

        await whistleAudio.play();

        if (!gameRunning || currentRoundId !== roundId) {
            whistleAudio.pause();
            return;
        }

        startTime = performance.now();
        whistlePlayed = true;

        updateGameStatus("Press Spacebar!", "ready");
        updateReactButton("ready");

    } catch (error) {
        console.error("Whistle playback failed:", error);

        if (currentRoundId !== roundId || !gameRunning) {
            return;
        }

        gameRunning = false;
        whistlePlayed = false;
        startTime = null;

        document.getElementById("start").disabled = false;

        updateReactButton("hidden");

        updateGameStatus(
            "Whistle could not play. Please try again.",
            "false-start"
        );
    }
}, delay);
}

function handleReaction() {
    if (!gameRunning || reactionRecorded) {
        return;
    }

    if (!whistlePlayed) {
        gameRunning = false;

        clearTimeout(whistleTimer);
        whistleTimer = null;

        document.getElementById("start").disabled = false;
        updateReactButton("hidden");

        updateGameStatus(
            "False Start! Wait for the whistle.",
            "false-start"
        );

        startTime = null;
        return;
    }

    if (startTime !== null) {
        reactionRecorded = true;

        const reactionTime = Math.round(
            performance.now() - startTime
        );

        whistlePlayed = false;
        gameRunning = false;
        startTime = null;

        document.getElementById("reaction").innerText =
            "Reaction Time: " + reactionTime + " ms";

        updateGameStatus(
            "Saving reaction...",
            "completed"
        );

        document.getElementById("start").disabled = false;
        updateReactButton("hidden");

        const user = document.getElementById("username").value.trim();

        saveReaction(user, reactionTime, roundId);
    }
}

document.addEventListener("keydown", function(event) {
    if (event.code === "Space" && !event.repeat) {
        event.preventDefault();
        handleReaction();
    }
});

document.getElementById("react").addEventListener("click", handleReaction);

async function saveReaction(user, reactionTime, currentRoundId) {
    let previousBest;

    try {
        previousBest = await getPersonalBest(user);
    } catch (error) {
        console.error("Failed to retrieve personal best:", error);
        
        if (currentRoundId === roundId){
            updateGameStatus(
                "Could not retrieve personal best.",
                "false-start"
            );
        }
        return;
    }

    try {
        const response = await fetch(
            `/api/reactions/submit?userID=${encodeURIComponent(user)}&reactionTime=${reactionTime}`,
            { method: "POST" }
        );

        if (!response.ok) {
            throw new Error("Failed to save reaction");
        }
    } catch (error) {
        console.error("Failed to save reaction:", error);

        if (currentRoundId === roundId) {
            updateGameStatus(
                "Score could not be saved. Please try again.",
                "false-start");
        }

        return;
    }

    try {
        await loadLeaderboard();
    } catch (error) {
        console.error("Failed to refresh leaderboard:", error);
        if(currentRoundId === roundId){
            updateGameStatus(
                "Score saved, but leaderboard could not refresh.",
                "false-start"
            );
        }
        return;
    }

    if (previousBest === null || reactionTime < previousBest.reactionTime) {
        if (currentRoundId === roundId) {
            updateGameStatus(
                "New Personal Best! 🎉",
                "completed"
            );
        }
    } else {
        if (currentRoundId === roundId) {
            updateGameStatus(
                `Reaction recorded! Personal best: ${previousBest.reactionTime} ms`,
                "completed"
            );
        }
    }
}

function loadLeaderboard() {
    return fetch("/api/reactions/leaderboard")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load leaderboard");
            }

            return response.json();
        })
        .then(data => {
            const board = document.getElementById("leaderboard");
            board.innerHTML = "";

            data.forEach(player => {
                const li = document.createElement("li");

                li.innerText =
                    player.userID + " - " + player.reactionTime + " ms";

                board.appendChild(li);
            });
        });
}

async function getPersonalBest(user) {
    const response = await fetch(
        `/api/reactions/personal-best?userID=${encodeURIComponent(user)}`
    );

    if (response.status === 404) {
        return null;
    }

    if (!response.ok) {
        throw new Error("Failed to retrieve personal best");
    }

    return await response.json();
}

document.addEventListener("DOMContentLoaded", () => {
    loadLeaderboard().catch(error => {
        console.error("Failed to load leaderboard:", error);
    });
});