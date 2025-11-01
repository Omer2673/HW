public class TimeFormat {
    public static void main(String[] args) {
        String[] parts = args[0].split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);

        String suffix = "AM";
        if (hours >= 12) {
            suffix = "PM";
            if (hours > 12) {
                hours -= 12;
            }
        }

        System.out.printf("%d:%02d %s\n", hours, minutes, suffix);
    }
}
