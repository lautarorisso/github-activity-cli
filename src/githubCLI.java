import java.util.List;

public class githubCLI {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a GitHub username as an argument.");
            return;
        }

        String username = args[0];
        String json = GithubService.fetchEvents(username);
        if (json == null) {
            System.out.println("Error fetching events.");
            return;
        }
        List<String> events = EventFormatter.formatEvents(json);
        for (String event : events) {
            System.out.println(event);
        }
    }
}
