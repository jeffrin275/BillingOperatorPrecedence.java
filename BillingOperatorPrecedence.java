import java.util.*;

public class BillingOperatorPrecedence {

    // Function to return precedence
    static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    // Apply operator
    static double applyOp(char op, double b, double a) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0)
                    throw new ArithmeticException("Division by zero!");
                return a / b;
        }
        return 0;
    }

    // Evaluate expression using two stacks
    static double evaluateExpression(String exp) {

        Stack<Double> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {

            char ch = exp.charAt(i);

            if (ch == ' ') continue;

            // If number
            if (Character.isDigit(ch) || ch == '.') {
                StringBuilder sb = new StringBuilder();

                while (i < exp.length() &&
                        (Character.isDigit(exp.charAt(i)) || exp.charAt(i) == '.')) {
                    sb.append(exp.charAt(i++));
                }
                i--;
                values.push(Double.parseDouble(sb.toString()));
            }

            // If '('
            else if (ch == '(') {
                ops.push(ch);
            }

            // If ')'
            else if (ch == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    values.push(applyOp(ops.pop(),
                            values.pop(),
                            values.pop()));
                }
                ops.pop();
            }

            // If operator
            else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                while (!ops.isEmpty() &&
                        precedence(ops.peek()) >= precedence(ch)) {
                    values.push(applyOp(ops.pop(),
                            values.pop(),
                            values.pop()));
                }
                ops.push(ch);
            }
        }

        // Apply remaining operators
        while (!ops.isEmpty()) {
            values.push(applyOp(ops.pop(),
                    values.pop(),
                    values.pop()));
        }

        return values.pop();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Integer, String> dish = new HashMap<>();
        Map<Integer, Integer> price = new HashMap<>();

        // Menu Items
        dish.put(1, "Dosa");
        dish.put(2, "Idli");
        dish.put(3, "Fried Rice");
        dish.put(4, "Noodles");
        dish.put(5, "Vada");   // ✅ Vada added properly

        price.put(1, 50);
        price.put(2, 30);
        price.put(3, 100);
        price.put(4, 90);
        price.put(5, 20);      // ✅ Vada price updated to 20

        System.out.println("------ MENU ------");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + ". " + dish.get(i) + " - Rs." + price.get(i));
        }

        double total = 0;

        while (true) {
            System.out.print("Enter dish number (0 to stop): ");
            int choice = sc.nextInt();

            if (choice == 0)
                break;

            if (!price.containsKey(choice)) {
                System.out.println("Invalid dish number! Try again.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            total += price.get(choice) * qty;
        }

        double discount = 0;

        if (total >= 200) {
            discount = total * 0.10; // 10% discount
        }

        double tax = (total - discount) * 0.05; // 5% GST

        String expression = "(" + total + "-" + discount + ")+" + tax;

        System.out.println("\nExpression Used: " + expression);

        double finalAmount = evaluateExpression(expression);

        System.out.println("\n----- BILL -----");
        System.out.printf("Total Amount : Rs. %.2f\n", total);
        System.out.printf("Discount     : Rs. %.2f\n", discount);
        System.out.printf("GST (5%%)     : Rs. %.2f\n", tax);
        System.out.printf("Final Pay    : Rs. %.2f\n", finalAmount);

        sc.close();
    }
}
