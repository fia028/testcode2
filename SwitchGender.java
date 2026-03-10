void main(){
    char gender = 'm';
    String genderString;

    switch(gender){
        case 'M', 'm': genderString = "Male";
            break;
        case 'F', 'f': genderString = "Female";
            break;
        default: genderString = "LGBTQ+";
            break;
    }
    IO.println(genderString);
}