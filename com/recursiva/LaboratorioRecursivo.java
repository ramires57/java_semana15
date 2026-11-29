package com.recursiva;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;

public class LaboratorioRecursivo {
    private static final int MAX_BODY_SIZE = 16_384;

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
        server.createContext("/api/solve", LaboratorioRecursivo::solveRequest);
        server.createContext("/", LaboratorioRecursivo::serveFile);
        server.setExecutor(Executors.newCachedThreadPool());
        server.start();
        System.out.println("Laboratorio Recursivo disponible en el puerto " + port);
    }

    private static void solveRequest(HttpExchange exchange) throws IOException {
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            respond(exchange, 405, "Usa el método POST para ejecutar un ejercicio.");
            return;
        }

        try {
            byte[] body = exchange.getRequestBody().readNBytes(MAX_BODY_SIZE + 1);
            if (body.length > MAX_BODY_SIZE) {
                respond(exchange, 413, "Los datos enviados son demasiado extensos.");
                return;
            }
            Map<String, String> values = parseForm(new String(body, StandardCharsets.UTF_8));
            int id = Integer.parseInt(required(values, "id"));
            String result = solve(id, values);
            respond(exchange, 200, result);
        } catch (IllegalArgumentException exception) {
            respond(exchange, 400, exception.getMessage());
        }
    }

    private static void serveFile(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        if ("/".equals(path)) {
            path = "/index.html";
        }
        if (path.contains("..")) {
            respond(exchange, 400, "Ruta no válida.");
            return;
        }
        try (InputStream resource = LaboratorioRecursivo.class.getResourceAsStream("/public" + path)) {
            if (resource == null) {
                respond(exchange, 404, "No se encontró el recurso solicitado.");
                return;
            }
            byte[] content = resource.readAllBytes();
            String contentType = path.endsWith(".css") ? "text/css; charset=utf-8"
                    : path.endsWith(".js") ? "text/javascript; charset=utf-8"
                    : "text/html; charset=utf-8";
            exchange.getResponseHeaders().set("Content-Type", contentType);
            exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
            exchange.sendResponseHeaders(200, content.length);
            exchange.getResponseBody().write(content);
        } finally {
            exchange.close();
        }
    }

    private static void respond(HttpExchange exchange, int status, String message) throws IOException {
        byte[] content = message.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(status, content.length);
        exchange.getResponseBody().write(content);
        exchange.close();
    }

    private static Map<String, String> parseForm(String body) {
        Map<String, String> values = new HashMap<>();
        for (String pair : body.split("&")) {
            String[] parts = pair.split("=", 2);
            String key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
            String value = parts.length > 1 ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8) : "";
            values.put(key, value);
        }
        return values;
    }

    private static String required(Map<String, String> values, String key) {
        String value = values.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Completa los datos solicitados.");
        }
        return value.trim();
    }

    private static String solve(int id, Map<String, String> values) {
        return switch (id) {
            case 1 -> join(countUp(number(values, "n", 1, 1000)), " ");
            case 2 -> join(countDown(number(values, "n", 1, 1000)), " ");
            case 3 -> Long.toString(sum(number(values, "n", 0, 1000)));
            case 4 -> Long.toString(factorial(number(values, "n", 0, 20)));
            case 5 -> power(number(values, "n", -1000, 1000),
                    number(values, "m", 0, 1000)).toString();
            case 6 -> Long.toString(fibonacci(number(values, "n", 0, 92), new long[93]));
            case 7 -> Long.toString(sumDigits(number(values, "n", 0, Integer.MAX_VALUE)));
            case 8 -> reverseNumber(number(values, "n", Integer.MIN_VALUE, Integer.MAX_VALUE));
            case 9 -> Integer.toString(countDigits(number(values, "n", Integer.MIN_VALUE, Integer.MAX_VALUE)));
            case 10 -> Long.toString(gcd(number(values, "n", 0, Integer.MAX_VALUE),
                    number(values, "m", 0, Integer.MAX_VALUE)));
            case 11 -> reverseText(required(values, "text"));
            case 12 -> isPalindrome(required(values, "text")) ? "Sí, es palíndromo." : "No es palíndromo.";
            case 13 -> Integer.toString(find(parseArray(required(values, "text")),
                    number(values, "m", Integer.MIN_VALUE, Integer.MAX_VALUE), 0));
            case 14 -> Long.toString(arraySum(parseArray(required(values, "text")), 0));
            case 15 -> Integer.toString(maximum(parseArray(required(values, "text")), 0));
            case 16 -> hanoi(number(values, "n", 1, 10), "A", "C", "B", new ArrayList<>());
            case 17 -> Integer.toString(binarySearch(parseArray(required(values, "text")),
                    number(values, "m", Integer.MIN_VALUE, Integer.MAX_VALUE), 0,
                    parseArray(required(values, "text")).length - 1));
            case 18 -> permutations(required(values, "text"));
            case 19 -> solveMaze(required(values, "text"));
            case 20 -> treeTraversals(required(values, "text"));
            default -> throw new IllegalArgumentException("El ejercicio seleccionado no existe.");
        };
    }

    private static int number(Map<String, String> values, String key, int min, int max) {
        try {
            int result = Integer.parseInt(required(values, key));
            if (result < min || result > max) {
                throw new IllegalArgumentException("El valor debe estar entre " + min + " y " + max + ".");
            }
            return result;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Ingresa un número entero válido.");
        }
    }

    private static List<Integer> countUp(int n) {
        List<Integer> result = new ArrayList<>();
        countUp(1, n, result);
        return result;
    }

    private static void countUp(int current, int n, List<Integer> result) {
        if (current > n) return;
        result.add(current);
        countUp(current + 1, n, result);
    }

    private static List<Integer> countDown(int n) {
        List<Integer> result = new ArrayList<>();
        countDown(n, result);
        return result;
    }

    private static void countDown(int current, List<Integer> result) {
        if (current < 1) return;
        result.add(current);
        countDown(current - 1, result);
    }

    private static long sum(int n) {
        return n <= 1 ? n : n + sum(n - 1);
    }

    private static long factorial(int n) {
        return n <= 1 ? 1 : n * factorial(n - 1);
    }

    private static BigInteger power(int base, int exponent) {
        return exponent == 0 ? BigInteger.ONE : BigInteger.valueOf(base).multiply(power(base, exponent - 1));
    }

    private static long fibonacci(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = fibonacci(n - 1, memo) + fibonacci(n - 2, memo);
        return memo[n];
    }

    private static long sumDigits(int n) {
        return n < 10 ? n : n % 10 + sumDigits(n / 10);
    }

    private static String reverseNumber(int n) {
        String value = Integer.toString(n);
        boolean negative = value.startsWith("-");
        String digits = negative ? value.substring(1) : value;
        String reversed = reverseText(digits);
        return (negative ? "-" : "") + reversed;
    }

    private static int countDigits(int n) {
        return n > -10 && n < 10 ? 1 : 1 + countDigits(n / 10);
    }

    private static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private static String reverseText(String text) {
        if (text.length() > 1000) throw new IllegalArgumentException("El texto no puede superar 1000 caracteres.");
        if (text.length() <= 1) return text;
        return reverseText(text.substring(1)) + text.charAt(0);
    }

    private static boolean isPalindrome(String text) {
        String normalized = text.replaceAll("\\s+", "").toLowerCase();
        return isPalindrome(normalized, 0, normalized.length() - 1);
    }

    private static boolean isPalindrome(String text, int left, int right) {
        if (left >= right) return true;
        return text.charAt(left) == text.charAt(right) && isPalindrome(text, left + 1, right - 1);
    }

    private static int[] parseArray(String text) {
        try {
            int[] values = Arrays.stream(text.split("[,\\s]+")).mapToInt(Integer::parseInt).toArray();
            if (values.length > 1000) throw new IllegalArgumentException("El arreglo no puede superar 1000 elementos.");
            return values;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Escribe enteros separados por comas o espacios.");
        }
    }

    private static int find(int[] values, int target, int index) {
        if (index >= values.length) return -1;
        return values[index] == target ? index : find(values, target, index + 1);
    }

    private static long arraySum(int[] values, int index) {
        return index == values.length ? 0 : values[index] + arraySum(values, index + 1);
    }

    private static int maximum(int[] values, int index) {
        if (values.length == 0) throw new IllegalArgumentException("El arreglo no puede estar vacío.");
        if (index == values.length - 1) return values[index];
        return Math.max(values[index], maximum(values, index + 1));
    }

    private static String join(List<Integer> values, String separator) {
        return String.join(separator, values.stream().map(String::valueOf).toList());
    }

    private static String hanoi(int n, String from, String to, String auxiliary, List<String> moves) {
        if (n == 0) return "";
        hanoi(n - 1, from, auxiliary, to, moves);
        moves.add("Mover disco " + n + " de " + from + " a " + to);
        hanoi(n - 1, auxiliary, to, from, moves);
        return String.join("\n", moves);
    }

    private static int binarySearch(int[] values, int target, int left, int right) {
        if (left > right) return -1;
        int middle = left + (right - left) / 2;
        if (values[middle] == target) return middle;
        return values[middle] > target
                ? binarySearch(values, target, left, middle - 1)
                : binarySearch(values, target, middle + 1, right);
    }

    private static String permutations(String text) {
        if (text.length() > 8) throw new IllegalArgumentException("Usa una palabra de máximo 8 caracteres.");
        List<String> results = new ArrayList<>();
        permute("", text, results);
        return String.join("\n", results);
    }

    private static void permute(String prefix, String remaining, List<String> results) {
        if (remaining.isEmpty()) {
            results.add(prefix);
            return;
        }
        for (int i = 0; i < remaining.length(); i++) {
            permute(prefix + remaining.charAt(i),
                    remaining.substring(0, i) + remaining.substring(i + 1), results);
        }
    }

    private static String solveMaze(String input) {
        String[] rows = input.strip().split("\\s*/\\s*|\\R");
        if (rows.length == 0 || rows[0].isEmpty()) {
            throw new IllegalArgumentException("Separa las filas del laberinto con /.");
        }
        char[][] maze = Arrays.stream(rows).map(String::toCharArray).toArray(char[][]::new);
        int cells = Arrays.stream(maze).mapToInt(row -> row.length).sum();
        if (cells > 400) throw new IllegalArgumentException("El laberinto no puede superar 400 casillas.");
        int startRow = -1, startColumn = -1;
        for (int row = 0; row < maze.length; row++) {
            for (int column = 0; column < maze[row].length; column++) {
                if (maze[row][column] == 'S') {
                    startRow = row;
                    startColumn = column;
                }
            }
        }
        if (startRow < 0) throw new IllegalArgumentException("El laberinto necesita un inicio S y una salida E.");
        List<String> path = new ArrayList<>();
        if (!findPath(maze, startRow, startColumn, path)) return "No se encontró una ruta de salida.";
        Collections.reverse(path);
        return String.join(" -> ", path);
    }

    private static boolean findPath(char[][] maze, int row, int column, List<String> path) {
        if (row < 0 || row >= maze.length || column < 0 || column >= maze[row].length
                || maze[row][column] == '#' || maze[row][column] == 'v') return false;
        if (maze[row][column] == 'E') {
            path.add("(" + row + "," + column + ")");
            return true;
        }
        char current = maze[row][column];
        maze[row][column] = 'v';
        if (findPath(maze, row, column + 1, path) || findPath(maze, row + 1, column, path)
                || findPath(maze, row, column - 1, path) || findPath(maze, row - 1, column, path)) {
            path.add("(" + row + "," + column + ")");
            return true;
        }
        maze[row][column] = current;
        return false;
    }

    private static String treeTraversals(String input) {
        String[] values = input.split("[,\\s]+");
        TreeNode root = buildTree(values, 0);
        List<String> preorder = new ArrayList<>();
        List<String> inorder = new ArrayList<>();
        List<String> postorder = new ArrayList<>();
        preorder(root, preorder);
        inorder(root, inorder);
        postorder(root, postorder);
        return "Preorden: " + String.join(", ", preorder) + "\n"
                + "Inorden: " + String.join(", ", inorder) + "\n"
                + "Postorden: " + String.join(", ", postorder);
    }

    private static TreeNode buildTree(String[] values, int index) {
        if (index >= values.length || values[index].equalsIgnoreCase("#")) return null;
        TreeNode node;
        try {
            node = new TreeNode(Integer.parseInt(values[index]));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Usa números y # para representar nodos vacíos.");
        }
        node.left = buildTree(values, index * 2 + 1);
        node.right = buildTree(values, index * 2 + 2);
        return node;
    }

    private static void preorder(TreeNode node, List<String> values) {
        if (node == null) return;
        values.add(Integer.toString(node.value));
        preorder(node.left, values);
        preorder(node.right, values);
    }

    private static void inorder(TreeNode node, List<String> values) {
        if (node == null) return;
        inorder(node.left, values);
        values.add(Integer.toString(node.value));
        inorder(node.right, values);
    }

    private static void postorder(TreeNode node, List<String> values) {
        if (node == null) return;
        postorder(node.left, values);
        postorder(node.right, values);
        values.add(Integer.toString(node.value));
    }

    private static final class TreeNode {
        private final int value;
        private TreeNode left;
        private TreeNode right;

        private TreeNode(int value) {
            this.value = value;
        }
    }
}
