package task2;

import java.util.*;

public class BracketChecker {

    public static boolean checkBrackets(String input) {
        Stack<Character> stack = new Stack<>();

        Map<Character, Character> brackets = new HashMap<>();
        brackets.put(')', '(');
        brackets.put(']', '[');
        brackets.put('}', '{');

        Set<Character> openingBrackets = new HashSet<>(Arrays.asList('(', '[', '{'));

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (openingBrackets.contains(ch)) {
                stack.push(ch);
            } else if (brackets.containsKey(ch)) {
                if (stack.isEmpty()) {
                    System.out.println("Ошибка: лишняя закрывающая скобка '" + ch + "' на позиции " + i);
                    return false;
                }

                char lastOpening = stack.pop();
                if (lastOpening != brackets.get(ch)) {
                    System.out.println("Ошибка: несоответствие скобок: '" + lastOpening + "' и '" + ch + "' на позиции " + i);
                    return false;
                }
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Ошибка: остались незакрытые скобки: " + stack);
            return false;
        }

        return true;
    }

    public static void demo() {
        String[] tests = {
                "()",
                "[]{}()",
                "({[]})",
                "({[})",
                "(",
                ")]",
                "function(a, b) { return a + b; }",
                "[(])"
        };

        for (String test : tests) {
            System.out.println("\nПроверка: " + test);
            boolean result = checkBrackets(test);
            System.out.println("Результат: " + (result ? "ВЕРНО" : "НЕВЕРНО"));
        }
    }
}