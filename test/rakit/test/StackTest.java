package rakit.test;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.Random;
import rakit.stack.ArrayStack;
import rakit.stack.Expression;
import rakit.stack.LinkedStack;
import rakit.stack.Stack;

final class StackTest {

    private StackTest() {
    }

    static void run() {
        contract("linked", new LinkedStack<>());
        contract("array", new ArrayStack<>());
        expression();
    }

    private static void contract(String name, Stack<Integer> stack) {
        Check.raises(name + " pop kosong", NoSuchElementException.class, stack::pop);
        Check.raises(name + " peek kosong", NoSuchElementException.class, stack::peek);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        Check.equal(name + " teks puncak dulu", "[3, 2, 1]", stack.toString());
        Check.equal(name + " peek", 3, stack.peek());
        Check.equal(name + " peek tidak menghapus", 3, stack.size());
        Check.equal(name + " pop", 3, stack.pop());
        stack.pop();
        stack.pop();
        Check.isTrue(name + " kosong lagi", stack.isEmpty());

        ArrayDeque<Integer> expected = new ArrayDeque<>();
        Random random = new Random(11);
        boolean same = true;
        for (int i = 0; i < 5000 && same; i++) {
            if (expected.isEmpty() || random.nextInt(5) < 3) {
                expected.push(i);
                stack.push(i);
            } else {
                same = expected.pop().equals(stack.pop());
            }
            same = same && expected.size() == stack.size();
        }
        Check.isTrue(name + " sama dengan ArrayDeque pada 5000 operasi acak", same);
    }

    private static void expression() {
        postfix("3 + 4 * 2", "[3, 4, 2, *, +]");
        postfix("(3 + 4) * 2", "[3, 4, +, 2, *]");
        postfix("2 ^ 3 ^ 2", "[2, 3, 2, ^, ^]");
        postfix("10 - 4 - 3", "[10, 4, -, 3, -]");
        value("3 + 4 * 2", 11);
        value("(3 + 4) * 2", 14);
        value("2 ^ 3 ^ 2", 512);
        value("10 - 4 - 3", 3);
        value("((1.5 + 2.5)) * (8 / 4)", 8);
        value("7", 7);
        String[] invalid = {"", "3 +", "* 3", "(3 + 4", "3 + 4)", "3 4 +", "2 (3)", "()", "3 $ 4", "1.2.3"};
        for (String text : invalid) {
            Check.raises("ekspresi salah: '" + text + "'", IllegalArgumentException.class,
                    () -> Expression.evaluate(text));
        }
        Check.raises("bagi nol", ArithmeticException.class, () -> Expression.evaluate("1 / 0"));
    }

    private static void postfix(String infix, String expected) {
        Check.equal("postfix " + infix, expected, Expression.toPostfix(infix).toString());
    }

    private static void value(String infix, double expected) {
        Check.equal("nilai " + infix, expected, Expression.evaluate(infix));
    }
}
