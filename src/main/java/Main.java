import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        Shell shell = new Shell();

        BufferedReader reader =
                new BufferedReader(new InputStreamReader(System.in));

while (true) {

    shell.reapJobs();

    System.out.print("$ ");
    System.out.flush();

    String line = reader.readLine();

    if (line == null) {
        break;
    }

    shell.run(line);

    if (!line.trim().equals("jobs")) {
        shell.reapJobs();
    }
}
    }
}