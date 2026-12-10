package leetcode;

// A phrase is a palindrome if, after converting all uppercase letters into lowercase letters
// and removing all non-alphanumeric characters, it reads the same forward and backward.
// Alphanumeric characters include letters and numbers.
// Given a string s, return true if it is a palindrome, or false otherwise.
// Constraints: 1 <= s.length <= 2 * 10^5; s consists only of printable ASCII characters.

// A complexidade é O(n), sendo n o tamanho da String. Os dois ponteiros só andam em direção ao meio,
// e em cada iteração pelo menos um dele avança, então cada caractere é visitado uma vez.
// A complexidade de espaço é O(1), porque só uso duas variáveis de índice e duas de caractere
// sem criar uma String nova.

public class ValidPalindrome {

    public boolean isPalindrome(String s) {

        // Cria os ponteiros
        int p1 = 0;
        int p2 = s.length() - 1;

        // O laço roda enquanto os ponteiros não se encontraram
        while (p1 < p2) {

            // Guardam os caracteres das posições dos ponteiros
            char left = s.charAt(p1);
            char right = s.charAt(p2);

            // Verifica se o caractere é letra ou dígito
            // Método estático da classe Character
            if (!Character.isLetterOrDigit(left)) {
                p1++;
                continue;
            }

            if (!Character.isLetterOrDigit(right)) {
                p2--;
                continue;
            }

            // Se as letras forem diferentes, encerra logo
            // Se forem iguais, p1 vai para direita e p2 para a esquerda
            if (Character.toLowerCase(right) != Character.toLowerCase(left)) {
                return false;
            } else {
                p1++;
                p2--;
            }
        }

        // Se forem todos iguais, o algoritmo vai até o fim e retorna true
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome solution = new ValidPalindrome();

        // Test 01
        boolean result01 = solution.isPalindrome("A man, a plan, a canal: Panama");
        System.out.println(result01);

        // Test 02
        boolean result02 = solution.isPalindrome("race a car");
        System.out.println(result02);

        // Test 03
        boolean result03 = solution.isPalindrome(" ");
        System.out.println(result03);
    }
}
