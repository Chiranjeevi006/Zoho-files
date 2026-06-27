package mini;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class RandomQuoteAPIViewer {

    public static void getQuote() {

        try {

            //String apiURL = "https://zenquotes.io/api/random";

            //URL url = new URI(apiURL).toURL();
            URL url=new URL("https://zenquotes.io/api/random");

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));

            String line;
            String response = "";

            while ((line = reader.readLine()) != null) {
                response += line;
            }

            reader.close();

            // Example JSON:
            // [{"q":"Quote text","a":"Author"}]
            System.out.println(response);

            String quote = response.split("\"q\":\"")[1].split("\",")[0];
            String author = response.split("\"a\":\"")[1].split("\"")[0];

            System.out.println("\nQuote: " + quote);
            System.out.println("Author: " + author);

        } catch (Exception e) {
            System.out.println("Error fetching quote: " + e.getMessage());
        }
    }
}