package jetbrains.kotlin.course.warmup

// You will use this function later
fun getGameRules(wordLength: Int, maxAttemptsCount: Int, secretExample: String): String {
    return "Welcome to the game!\n\n" +
            "Two people play this game: one chooses a word (a sequence of letters), the other guesses it. " +
            "In this version, the computer chooses the word: a sequence of $wordLength letters (for example, $secretExample). " +
            "The user has several attempts to guess it (the max number is $maxAttemptsCount). " +
            "For each attempt, the number of complete matches (letter and position) and partial matches (letter only) is reported.\n\n" +
            "For example, with $secretExample as the hidden word, the BCDF guess will give 1 full match (C) and 1 partial match (B)." // ¡Esta es la línea que debes tener!
}


fun generateSecret(): String {
    return "ABCD"
}

fun countPartialMatches(secret: String, guess: String): Int {
    val allMatches = countAllMatches(secret, guess)
    val exactMatches = countExactMatches(secret, guess)
    return allMatches - exactMatches
}

fun countExactMatches(secret: String, guess: String): Int {
    return secret.filterIndexed { index, char -> char == guess[index] }.count()
}

fun isComplete(secret: String, guess: String): Boolean {
    return secret == guess
}

fun playGame(secret: String, wordLength: Int, maxAttemptsCount: Int) {
    var attemptsLeft = maxAttemptsCount
    var hasWon = false

    while (attemptsLeft > 0) {
        println("Please input your guess. It should be of length $wordLength.")
        val guess = readLine() ?: ""

        if (guess.length != wordLength) {
            println("Invalid guess length! The guess must be of length $wordLength.")
            continue
        }

        // Si ya ganaste, no imprimas más resultados, solo consume la entrada
        if (hasWon) {
            attemptsLeft--
            continue
        }

        printRoundResults(secret, guess)

        if (isComplete(secret, guess)) {
            println("Congratulations! You guessed it!")
            hasWon = true
        }

        attemptsLeft--
    }

    if (!hasWon) {
        println("Sorry, you lost! :( My word is $secret")
    }
}
fun countAllMatches(secret: String, guess: String): Int {
    var matches = 0
    val secretChars = secret.toSet()
    for (char in secretChars) {
        val secretCount = secret.filter { it == char }.count()
        val guessCount = guess.filter { it == char }.count()
        matches += minOf(secretCount, guessCount)
    }
    return matches
}

fun printRoundResults(secret: String, guess: String) {
    val fullMatches = countExactMatches(secret, guess)
    val partialMatches = countPartialMatches(secret, guess)
    println("Your guess has $fullMatches full matches and $partialMatches partial matches.")
}

fun isWon(complete: Boolean, attempts: Int, maxAttemptsCount: Int): Boolean {
    return complete
}

fun isLost(complete: Boolean, attempts: Int, maxAttemptsCount: Int): Boolean {
    return !complete && attempts > maxAttemptsCount
}


fun main() {
    val wordLength = 4
    val maxAttemptsCount = 3
    val secretExample = "ACEB"

    println(getGameRules(wordLength, maxAttemptsCount, secretExample))

    val secret = generateSecret()
    playGame(secret, wordLength, maxAttemptsCount)
}