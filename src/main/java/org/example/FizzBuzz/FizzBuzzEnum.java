package org.example.FizzBuzz;

public enum FizzBuzzEnum {

    FIZZ("Fizz"),
    BUZZ("Buzz"),
    FIZZBUZZ("FizzBuzz");

    private final String value;

    FizzBuzzEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
