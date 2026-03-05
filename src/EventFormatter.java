import java.util.List;
import java.util.ArrayList;

public class EventFormatter {
    public static List<String> formatEvents(String json) {
        List<String> result = new ArrayList<>();
        String[] events = json.split("\\},\\{");
        for (String event : events) {
            if (event.contains("\"type\"")) {
                int typeindex = event.indexOf("\"type\"");
                int start = event.indexOf("\"", typeindex + 7) + 1;
                int end = event.indexOf("\"", start);
                String type = event.substring(start, end);

                int repoindex = event.indexOf("\"name\"");
                if (repoindex == -1)
                    continue;
                int startrepo = event.indexOf("\"", repoindex + 7) + 1;
                int endrepo = event.indexOf("\"", startrepo);
                String repo = event.substring(startrepo, endrepo);

                switch (type) {

                    case "PushEvent":
                        result.add("Pushed commits to " + repo);
                        break;

                    case "WatchEvent":
                        result.add("Starred " + repo);
                        break;

                    case "IssuesEvent":
                        result.add("Opened an issue in " + repo);
                        break;

                    case "ForkEvent":
                        result.add("Forked " + repo);
                        break;

                }
            }
        }
        return result;
    }
}
