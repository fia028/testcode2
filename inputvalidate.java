void main(){
    Scanner scanner = new Scanner(System.in);
    int age = -1;

    while (age < 0 || age >150){
        IO.print("Input age (0-150)");
        age = scanner.nextInt();
    } 
    IO.println("Register Successful!!! \n you age is " + age);
}