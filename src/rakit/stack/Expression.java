package rakit.stack;

import rakit.list.LinearList;
import rakit.list.SinglyLinkedList;

/**
 * Penerapan stack: mengubah ekspresi infix menjadi postfix (algoritma
 * shunting-yard) lalu menghitung hasilnya.
 *
 * <p>Mendukung angka desimal, + - * / ^ dan tanda kurung. Tanda minus di depan
 * angka (misalnya -5) belum didukung; tulis (0 - 5).
 */
public final class Expression {

    private Expression() {
    }

    /**
     * Mengubah infix menjadi daftar token postfix.
     *
     * @throws IllegalArgumentException jika susunan ekspresi salah
     */
    public static LinearList<String> toPostfix(String infix) {
        LinearList<String> output = new SinglyLinkedList<>();
        Stack<Character> operators = new LinkedStack<>();
        boolean needOperand = true; // apakah posisi ini seharusnya angka atau "("

        int i = 0;
        while (i < infix.length()) {
            char c = infix.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (isNumberPart(c)) {
                require(needOperand, "operator hilang sebelum posisi " + i);
                int start = i;
                while (i < infix.length() && isNumberPart(infix.charAt(i))) {
                    i++;
                }
                output.addLast(checkNumber(infix.substring(start, i)));
                needOperand = false;
            } else if (c == '(') {
                require(needOperand, "operator hilang sebelum posisi " + i);
                operators.push(c);
                i++;
            } else if (c == ')') {
                require(!needOperand, "angka hilang sebelum posisi " + i);
                while (!operators.isEmpty() && operators.peek() != '(') {
                    output.addLast(operators.pop().toString());
                }
                require(!operators.isEmpty(), "kurung tutup tanpa pasangan");
                operators.pop();
                i++;
            } else {
                int precedence = precedence(c);
                require(precedence > 0, "karakter tidak dikenal: " + c);
                require(!needOperand, "angka hilang sebelum posisi " + i);
                while (!operators.isEmpty() && mustPopFirst(operators.peek(), c)) {
                    output.addLast(operators.pop().toString());
                }
                operators.push(c);
                needOperand = true;
                i++;
            }
        }
        require(!needOperand, "ekspresi belum lengkap");
        while (!operators.isEmpty()) {
            char operator = operators.pop();
            require(operator != '(', "kurung buka tanpa pasangan");
            output.addLast(String.valueOf(operator));
        }
        return output;
    }

    /**
     * Menghitung nilai ekspresi infix.
     *
     * @throws IllegalArgumentException jika susunan ekspresi salah
     * @throws ArithmeticException jika terjadi pembagian dengan nol
     */
    public static double evaluate(String infix) {
        Stack<Double> values = new ArrayStack<>();
        for (String token : toPostfix(infix)) {
            if (isNumberPart(token.charAt(0))) {
                values.push(Double.valueOf(token));
            } else {
                double right = values.pop(); // yang terakhir masuk = operand kanan
                double left = values.pop();
                values.push(apply(token.charAt(0), left, right));
            }
        }
        return values.pop();
    }

    private static double apply(char operator, double left, double right) {
        switch (operator) {
            case '+': return left + right;
            case '-': return left - right;
            case '*': return left * right;
            case '^': return Math.pow(left, right);
            default:
                if (right == 0) {
                    throw new ArithmeticException("pembagian dengan nol");
                }
                return left / right;
        }
    }

    private static boolean mustPopFirst(char top, char incoming) {
        if (incoming == '^') {
            return false; // ^ dikerjakan dari kanan: 2^3^2 = 2^(3^2)
        }
        return precedence(top) >= precedence(incoming);
    }

    private static int precedence(char operator) {
        switch (operator) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
            default: return 0; // termasuk '('
        }
    }

    private static boolean isNumberPart(char c) {
        return (c >= '0' && c <= '9') || c == '.';
    }

    private static String checkNumber(String text) {
        try {
            Double.parseDouble(text);
            return text;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("angka tidak valid: " + text, e);
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
}
