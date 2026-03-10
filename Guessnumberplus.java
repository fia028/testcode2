void main(){
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);
    int guessNumber = random.nextInt(100);
    int inputNumber;
    boolean result = true;
    int count = 0;
    int score = 100;

    while(result){
        IO.print("Input Guess Number: ");
        inputNumber = scanner.nextInt();
        if(inputNumber > guessNumber){
            IO.println("Too much");
            count++;
        }else if(inputNumber < guessNumber){
            IO.println("Lower number");
            count++;
        }else{
            result = false;
        }
    }

    IO.println("Correct Guess!!! ");
    IO.println("your score is :"+ (score - count));
}