package zad1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {

        URL url = new URL("https://web.archive.org/web/20240920144647id_/http://wiki.puzzlers.org/pub/wordlists/unixdict.txt");
        URLConnection conn = url.openConnection();
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");

        BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        Map<Integer, List<List<String>>> grouped = br.lines()
                .collect(Collectors.groupingBy(w -> {
                    char[] chars = w.toCharArray();
                    Arrays.sort(chars);
                    return new String(chars);
                }))
                .values().stream()
                .filter(g -> g.size() > 1)
                .collect(Collectors.groupingBy(List::size));

        int max = Collections.max(grouped.keySet());
        grouped.get(max).forEach(a -> System.out.println(String.join(" ", a)));

        br.close();
    }
}
