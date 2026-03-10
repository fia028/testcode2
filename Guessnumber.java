void main(){

    Scanner scanner = new Scanner(System.in);
    int guessNumber = 67;
    int inputNumber;
    boolean result = true;

    while(result){
        IO.print("Input Guess Number: ");
        inputNumber = scanner.nextInt();
        if(inputNumber > guessNumber){
            IO.println("Too much");
        }else if(inputNumber < guessNumber){
            IO.println("Lower number");
        }else{
            result = false;
        }
    }

    IO.println("Correct Guess!!!");
}