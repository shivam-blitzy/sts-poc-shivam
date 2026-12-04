package com.example;

/**
 * Prints the Blitzy wordmark and the greeting.
 */
public class HelloWorld {

    private static final String GREETING = "Hello, Blitzy!";

    // BLITZY-LOGO-START
    private static final String[] LOGO = {
        "####  #      ###  ##### ####  #   #",
        "#   # #       #     #      #   # #",
        "####  #       #     #     #     #",
        "#   # #       #     #    #      #",
        "####  #####  ###    #   ####    #"
    };
    // BLITZY-LOGO-END

    public static void main(String[] args) {
        for (String line : LOGO) {
            System.out.println(line);
        }
        System.out.println(GREETING);
    }
}
