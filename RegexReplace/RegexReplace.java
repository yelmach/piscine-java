public class RegexReplace {
    public static String removeUnits(String s) {
        return s.replaceAll("(\\d+)\\s*(cm|€)(?=\\s|$|[!?.])", "$1");
    }
    
    public static String obfuscateEmail(String s) {
        String[] parts = s.split("@");

        String username = parts[0];
        String domain = parts[1]; 

        return handleUsername(username) + "@" + handleDomain(domain);
    }

    private static String handleUsername(String str) {
        StringBuilder username = new StringBuilder();

        if (str.contains(".") || str.contains("-") || str.contains("_")) {
            boolean isAfter = false;
            for (Character ch: str.toCharArray()) {
                if (ch == '.' || ch == '-' || ch == '_') {
                    username.append(ch);
                    isAfter = true;
                } else if (isAfter) {
                    username.append("*");
                } else {
                    username.append(ch);
                }
            }
        } else {
            int counter = 0;
            for (Character ch: str.toCharArray()) {
                if (counter > 2) {
                    username.append("*");
                } else {
                    username.append(ch);
                }
                counter++;
            }
        }

        return username.toString();
    }

    private static String handleDomain(String str) {
        String[] domainParts = str.split("\\.");
        StringBuilder domain = new StringBuilder();

        if (domainParts.length == 3) {
            domain.append("*".repeat(domainParts[0].length()));
            domain.append(".");
            domain.append(domainParts[1]);
            domain.append(".");
            domain.append("*".repeat(domainParts[2].length()));

        } else if (domainParts.length == 2) {
            if (domainParts[1].equals("com") || domainParts[1].equals("org") || domainParts[1].equals("net")) {
                domain.append("*".repeat(domainParts[0].length()));
                domain.append(".");
                domain.append(domainParts[1]);
            } else {
                domain.append("*".repeat(domainParts[0].length()));
                domain.append(".");
                domain.append("*".repeat(domainParts[1].length()));
            }
        }

        return domain.toString();
    }
}
