
package com.example;

import org.apache.commons.lang3.StringUtils;

public class App {

    public static void main(String[] args) {

        String rawName = "   java   architect   ";

        String normalizedName =
                StringUtils.normalizeSpace(rawName);

        System.out.println(normalizedName);
    }

}
