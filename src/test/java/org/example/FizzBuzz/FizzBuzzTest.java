package org.example.FizzBuzz;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {

    FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    public void shouldReturnNotSpecialNumber(){
        String result = fizzBuzz.check(14);
        Assertions.assertEquals("14", result);
    }

    @Test
    void numbersThatAreDividedBy3(){
        String result = fizzBuzz.check(9);
        Assertions.assertEquals("Fizz", result);
    }

    @Test
    void numbersThatAreDividedBy5(){
        String result = fizzBuzz.check(10);
        Assertions.assertEquals("Buzz", result);
    }

    @Test
    void numbersThatAreDividedBy3And5(){
        String result = fizzBuzz.check(15);
        Assertions.assertEquals("FizzBuzz", result);
    }
}
