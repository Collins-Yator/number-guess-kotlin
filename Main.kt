import kotlin.random.Random

fun main(){
    println("Welcome to NUmber Guessing Game!")
    println("I'm thinking of a number between 1 and 100. \n")

    do{
        playGame()
        print("\nDo you want to play the game again? (y/n): ")
        val playAgain=readLine()?.trim()?.lowercase()
    }
    while(playAgain =="y" || playAgain=="yes")

    println("Thanks for playing! Goodbye!")


}

fun playGame(){
    val secretNumber=Random.nextInt(1,101)
    var attempts=0
    var guess:Int?

    println("New game started! Try to guess the number.")

    do{
        print("Enter the guess: ")
        guess=readLine()?.toIntOrNull()
        attempts++

        when{
            guess==null -> println("Please enter a valid number!")
            guess< secretNumber -> println("Too low!. Try a higher number!")
            guess> secretNumber -> println("Too High!. Try a lower number!")

            else ->{
                println("Congratulations!, YOu guessed the correct number!")
                println("THe number was $secretNumber.")
                println("You took $attempts attempt${if (attempts==1) "" else "s"}.")

                when(attempts){
                    1-> println("Genius! First try!")
                    in 2..5-> println("Amazing! Great Guessing")
                    in 6..10 -> println("Good job!")
                    else-> println("You got there eventually!")
                }
            }
        }
    } while(guess!=secretNumber)
}