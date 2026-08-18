package com.challenge;



import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Proyecto Java básico ===");

        int[] numbers = { 2, 5, 8, 11, 17, 20 };
        System.out.println("Suma del arreglo: " + sumArray(numbers));
        System.out.println("Factorial de 5: " + factorial(5));
        System.out.println("Fibonacci(10): " + fibonacci(10));
        System.out.println("¿Es primo 29? " + isPrime(29));
        System.out.println("Arreglo ordenado: " + Arrays.toString(bubbleSort(numbers.clone())));
        twoSum();
        System.out.println("¿Está balanceado \"())(\"? " + isBalanced("())("));
        System.out.println("\n=== LRU Cache ===");
        LRU();
    }

    public static int sumArray(int[] numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("El factorial no está definido para números negativos");
        }
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static int fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser mayor o igual a 0");
        }
        if (n == 0 || n == 1) {
            return n;
        }

        int previous = 0;
        int current = 1;
        for (int i = 2; i <= n; i++) {
            int next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int[] bubbleSort(int[] array) {
        int[] sorted = array.clone();
        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - i - 1; j++) {
                if (sorted[j] > sorted[j + 1]) {
                    int temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        return sorted;
    }

    public static void twoSum() {

        int[] nums = { 2, 7, 11, 15 };
        int target = 9;

        Map<Integer, Integer> maphash = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int lessValue = target - nums[i];
            if (maphash.containsKey(lessValue)) {
                System.out.println("Índices: " + maphash.get(lessValue) + "," + i);
                break;
            } else {
                maphash.put(nums[i], i);
            }
        }

    }

    /*
     * 2. Paréntesis balanceados (Stack)
     * Problema: Dado un string que contiene solo (, ), {, }, [, ],
     * determina si está balanceado (cada apertura tiene su cierre correspondiente
     * en el
     * orden correcto).
     * Ejemplo:
     * 
     * Input: "{[()]}" -> Output: True
     * Input: "{[(])}" -> Output: False
     * Input: "(((" -> Output: False
     */
    public static boolean isBalanced(String s) {
        String aperturas = "({[";
        String cierres = ")}]";
        boolean isBalanced = true;
        HashMap<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');
        char[] stack = s.toCharArray();
        if (stack.length == 0) {
            return true;
        }
        ArrayDeque<Character> tempStak = new ArrayDeque<>();
        for (int i = 0; i < stack.length; i++) {
            char temp = stack[i];
            if (aperturas.contains(temp + "")) {
                tempStak.push(temp);
            } else if (cierres.contains(temp + "")) {
                if (!tempStak.isEmpty() && Objects.equals(map.get(tempStak.getFirst()), temp)) {
                    isBalanced = true;
                    tempStak.pop();
                } else {
                    isBalanced = false;
                    break;
                }
            }
        }
        /*
         * System.out.println("Aperturas: " + aperturaTemp);
         * System.out.println("Cierres: " + closureTemp);
         * if((aperturaTemp.size() != closureTemp.size()) || (aperturaTemp.isEmpty() &&
         * closureTemp.isEmpty()) ){
         * return false;
         * }
         * while(!aperturaTemp.isEmpty() && !closureTemp.isEmpty()){
         * char open = aperturaTemp.getFirst();
         * System.out.println("open to search: " + open);
         * char complement = map.get(open);
         * System.out.println("complement: " + complement);
         * char closure = closureTemp.get(0);
         * System.out.println("closure: " + closure);
         * if((closure == complement) ){
         * System.out.println("Respuesta Apertura: " + open + " Cierre: " +
         * closureTemp.get(0) );
         * isBalanced = true;
         * 
         * }else{
         * isBalanced = false;
         * break;
         * }
         * closureTemp.remove(0);
         * aperturaTemp.removeFirst();
         * }
         */

        return tempStak.isEmpty() && isBalanced;
    }

    public static void LRU() {
        int capacity = 2;
        LRUCache cache = new LRUCache(capacity);

        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println("get(1): 1" + cache.get(1));
        cache.put(3, 3);
        System.out.println("get(2): -1" + cache.get(2));
        cache.put(4, 4);
        System.out.println("get(1): -1 " + cache.get(1));
        System.out.println("get(3): 3" + cache.get(3));
        System.out.println("get(4): 4" + cache.get(4));
    }

}
