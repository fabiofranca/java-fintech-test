package com.example.test.fintech_test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

public class LookAndSaySequenceTest {

    /*Input: n = 3
Output: 21
Input: n = 5
Output: 111221

     */
    @Test
    void giveTreeReturnTwoOne(){
        LookAndSaySequence lookAndSaySequence = new LookAndSaySequence();
        String sequence = lookAndSaySequence.findSequece(3);
        String expected = "21";
        Assertions.assertEquals(expected,sequence);
    }
}
