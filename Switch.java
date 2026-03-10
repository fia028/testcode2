void main(){
    IO.println("Switch");
    int day = 3;
    String dayString;
    switch(day){
        case 1:dayString = "Monday"; break;
        case 2:dayString = "Tuseday"; break;
        case 3:dayString = "Wednesday"; //breack;;
        case 4:dayString = "Thursday"; break;
        case 5:dayString = "Friday"; break;
        case 6:dayString = "Saturday"; break;
        case 7:dayString = "Sunday"; break;
        default:dayString = "Invalid day"; break;
    }
    IO.println(day+" Day String : "+dayString);
}

