let startTime = null;
let whistlePlayed = false;
let whistleTimer = null;
let whistleAudio = new Audio("Whistle.wav")
let gameRunning = false
let reactionRecorded = false;

function startGame(){
    if(gameRunning) return
    gameRunning = true
    document.getElementById("start").disabled = true
    reactionRecorded = false
    whistlePlayed = false;
    startTime = null;
    document.getElementById("reaction").innerText = ""
    document.getElementById("gameStatus").innerText = "Wait for the whistle"
    let delay = 1000 + Math.random()*4000;

    if(whistleTimer)
    {
        clearTimeout(whistleTimer)
    }
    whistleTimer = setTimeout(() => {
        whistleTimer = null
        whistleAudio.pause()
        whistleAudio.currentTime = 0
        whistleAudio.play()
        startTime = performance.now()
        whistlePlayed = true
        document.getElementById("gameStatus").innerText = "Press Spacebar!"
    }, delay)
}

document.addEventListener("keydown", function(event){
    if(event.repeat) return;
    if(event.code === "Space" && !reactionRecorded && gameRunning){
        if(!whistlePlayed){
            gameRunning = false
            document.getElementById("start").disabled = false
            clearTimeout(whistleTimer)
            whistleTimer = null
            document.getElementById("gameStatus").innerText = "False Start! Wait for the whistle"
            startTime = null;
            return
        }
        if(startTime !== null){
            reactionRecorded = true
            clearTimeout(whistleTimer)
            let reactionTime = Math.round(performance.now()) - Math.round(startTime);
            whistlePlayed = false
            gameRunning = false
            startTime = null;
            document.getElementById("reaction").innerText = "Reaction Time: " + reactionTime + " ms"
            document.getElementById("gameStatus").innerText = "Reaction Recorded! Click Start to play again."
            document.getElementById("start").disabled = false
            let user = document.getElementById("username").value.trim();
            fetch(`/api/reactions/submit?userID=${encodeURIComponent(user)}&reactionTime=${reactionTime}`,{method: "POST"})
            .then(response => {
                if(!response.ok) {
                    throw new Error("Failed to save reaction time");
                }

                loadLeaderboard();
            })
            .catch(error => {
                console.error("Error submitting reaction time:", error);

                document.getElementById("gameStatus").innerText = "Error submitting reaction time. Please try again.";
            })
        }
    }
})

function loadLeaderboard(){
    fetch("/api/reactions/leaderboard")
    .then(res => res.json())
    .then(data => {
        let board = document.getElementById("leaderboard")
        board.innerHTML = ""
        data.forEach((player,index) => {
            let li = document.createElement("li")
            li.innerText = player.userID + " - " + player.reactionTime + " ms"
            board.appendChild(li);
        });
    });
}