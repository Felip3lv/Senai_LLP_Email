import java.util.HashSet;
import java.util.Set;

public class Main {

    public static int numUniqueEmails(String[] emails) {
        Set<String> uniqueEmails = new HashSet<>();

        for (String email : emails) {
            String[] parts = email.split("@");
            String local = parts[0];
            String domain = parts[1];

            // Regra do '+': ignora tudo após o primeiro '+'
            if (local.contains("+")) {
                local = local.substring(0, local.indexOf("+"));
            }

            // Regra do '.': remove todos os pontos
            local = local.replace(".", "");

            // Adiciona ao Set (o Set não permite duplicatas)
            uniqueEmails.add(local + "@" + domain);
        }

        return uniqueEmails.size();
    }

    public static void main(String[] args) {
        String[] emails = {
            "test.email+alex@leetcode.com",
            "test.e.mail+bob.cathy@leetcode.com",
            "testemail+david@lee.tcode.com"
        };
        
        System.out.println("Total de e-mails únicos: " + numUniqueEmails(emails));
    }
}