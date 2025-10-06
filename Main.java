import java.util.Scanner;

class LabPP4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите зашифрованный текст: ");
        String encryptedText = scanner.nextLine();

        String decryptedText = decode(encryptedText);

        System.out.println("Расшифрованный текст: " + decryptedText);

        scanner.close();
    }

    public static String decode(String encryptedText) {
        if (encryptedText == null || encryptedText.isEmpty()) {
            return encryptedText;
        }

        int length = encryptedText.length();
        char[] result = new char[length];

        int group1Size = (length + 2) / 3;
        int group2Size = (length + 1) / 3;
        int group3Size = length / 3;

        int index = 0;

        for (int i = 0; i < group1Size; i++) {
            result[i * 3] = encryptedText.charAt(index++);
        }

        for (int i = 0; i < group2Size; i++) {
            result[i * 3 + 1] = encryptedText.charAt(index++);
        }

        for (int i = 0; i < group3Size; i++) {
            result[i * 3 + 2] = encryptedText.charAt(index++);
        }

        return new String(result);
    }
}
