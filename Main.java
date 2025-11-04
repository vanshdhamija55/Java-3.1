import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("============ Simulated HTML Login Form ============");
        System.out.println("<form action='LoginServlet' method='post'>");
        System.out.println("   Username: <input type='text' name='username'>");
        System.out.println("   Password: <input type='password' name='password'>");
        System.out.println("</form>");
        System.out.println("====================================================");
        System.out.println("\n(Enter your details below as if submitting the form)\n");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("12345")) {
            System.out.println("\n================= SERVER RESPONSE =================");
            System.out.println("<h2>Welcome, " + username + "!</h2>");
            System.out.println("==================================================");
        } else {
            System.out.println("\n================= SERVER RESPONSE =================");
            System.out.println("<h3 style='color:red;'>Invalid username or password.</h3>");
            System.out.println("<a href='login.html'>Try again</a>");
            System.out.println("==================================================");
        }

        sc.close();
    }
}
