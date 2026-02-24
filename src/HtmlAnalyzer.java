
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Stack;

public class HtmlAnalyzer {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("URL connection erro");
            return;
        }

        try {
            URL url = new URL(args[0]);
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream())
            );

            Stack<String> stack = new Stack<>();
            int currentDepth = 0;
            int maxDepth = 0;
            String deepestText = null;


            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                if (line.startsWith("</") && line.endsWith(">")) {
                    if (stack.isEmpty()) {
                        System.out.println("malformed HTML");
                        return;
                    }
                    String tagName = line.substring(2, line.length() - 1);
                    String lastOpened = stack.pop();

                    if (!tagName.equals(lastOpened)) {
                        System.out.println("malformed HTML");
                        return;
                    }

                    currentDepth--;
                    continue;
                }

                if (line.startsWith("<") && line.endsWith(">")) {
                    String tagName = line.substring(1, line.length() - 1);
                    stack.push(tagName);
                    currentDepth++;
                    continue;
                }

                if (currentDepth > maxDepth) {
                    maxDepth = currentDepth;
                    deepestText = line;
                }
            }

            reader.close();

            if (!stack.isEmpty() || currentDepth != 0) {
                System.out.println("malformed HTML");
                return;
            }

            if (deepestText != null) {
                System.out.println(deepestText);
            }


        } catch (Exception e) {
            System.out.println("URL connection erro");
        }
    }
}