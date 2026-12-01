package com.azaika;

import com.azaika.day01.DustyShed;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException, URISyntaxException {
        DustyShed dustyShed = new DustyShed();
        URI fileUri = Main.class.getClassLoader().getResource("input.txt").toURI();
        String i = Files.readString(Paths.get(fileUri));
        String[] split = i.split("\n");
        int[] array = Arrays.stream(split).mapToInt(Integer::parseInt)
                .toArray();
        int result = dustyShed.solve(array);
        System.out.println(result);
    }

}