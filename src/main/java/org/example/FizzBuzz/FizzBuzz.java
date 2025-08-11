package org.example.FizzBuzz;

public class FizzBuzz {

    public String check(int number) {
        if(number % 3 == 0 & number % 5 == 0){
            return FizzBuzzEnum.FIZZBUZZ.getValue();
        }
        if(number % 3 == 0){
            return FizzBuzzEnum.FIZZ.getValue();
        }
        if(number % 5 == 0){
            return FizzBuzzEnum.BUZZ.getValue();
        }
        return String.valueOf(number);
    }
}
