package iostreams.task02;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку:");
        String line = scanner.nextLine();

        try(Writer out = new FileWriter("src/streamapi/task02/user.txt", StandardCharsets.UTF_8, true)) {
            out.write(line);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Reader in = new FileReader("src/streamapi/task02/user.txt", StandardCharsets.UTF_8);
        int i = 0;
        while ((i = in.read()) != -1){
            System.out.print((char) i);
        }
        in.close();
    }
}
