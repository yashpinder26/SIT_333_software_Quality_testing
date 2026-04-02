package sit707_week2;

public class Main {
    public static void main(String[] args) {

        // Officeworks
        SeleniumOperations.officeworks_registration_page(
                "https://www.officeworks.com.au/app/identity/create-account"
        );

        // Second website
        SeleniumOperations.demo_registration_page(
                "https://demo.automationtesting.in/Register.html"
        );
    }
}