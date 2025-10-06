import java.util.Scanner;

class LabPP3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст (пустая строка для завершения ввода):");

        StringBuilder textBuilder = new StringBuilder();

        String line;
        while (!(line = scanner.nextLine()).isEmpty()) {
            textBuilder.append(line).append(" ");
        }

        String text = textBuilder.toString();

        if (text.trim().isEmpty()) {
            System.out.println("Текст не был введен.");
            return;
        }

        char[] uniqueLetters = new char[text.length()];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') ||
                    (c >= 'а' && c <= 'я') || (c >= 'А' && c <= 'Я')) {

                char lowerChar = Character.toLowerCase(c);

                boolean alreadyExists = false;
                for (int j = 0; j < count; j++) {
                    if (uniqueLetters[j] == lowerChar) {
                        alreadyExists = true;
                        break;
                    }
                }

                if (!alreadyExists) {
                    uniqueLetters[count] = lowerChar;
                    count++;
                }
            }
        }

        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (uniqueLetters[j] > uniqueLetters[j + 1]) {
                    char temp = uniqueLetters[j];
                    uniqueLetters[j] = uniqueLetters[j + 1];
                    uniqueLetters[j + 1] = temp;
                }
            }
        }

        if (count == 0) {
            System.out.println("В тексте не найдено букв.");
        } else {
            System.out.println("Уникальные буквы в алфавитном порядке:");
            for (int i = 0; i < count; i++) {
                System.out.print(uniqueLetters[i] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}