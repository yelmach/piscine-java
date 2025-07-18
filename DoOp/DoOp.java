package DoOp;

public class DoOp {
    public static String operate(String[] args) {
        if (args.length < 3) {
            return "it depend on the input.";
        }

        String op = args[1];
        try {
            int num1 = Integer.parseInt(args[0]);
            int num2 = Integer.parseInt(args[2]);

            switch (op) {
                case "+":
                    return "" + (num1 + num2);
                case "-":
                    return "" + (num1 - num2);
                case "*":
                    return "" + (num1 * num2);
                case "/":
                    if (num2 == 0) {
                        return "Error";
                    }
                    return "" + (num1 / num2);
                case "%":
                    if (num2 == 0) {
                        return "Error";
                    }
                    return "" + (num1 % num2);
                default:
                    return "Error";
            }
        } catch (Exception e) {
            return "Error";
        }

    }
}
