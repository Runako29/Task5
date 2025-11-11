import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    String word, reversedWord;
    char[] characters;
    char[] reversedArray;

    System.out.println("Palindrom Checker");
    System.out.println("A Palindrom a word, phrase, number, or sequence of characters that reads the same forwards and reversed");
    System.out.println();
    System.out.print("Please input a word: ");
    word = scanner.nextLine();
    word = word.trim().toLowerCase();
    characters = new char[word.length()];
    reversedArray = new char[word.length()];

    for (int i = 0; i < characters.length ; i++) {
        characters[i] = word.charAt(i);
    }

    int index = characters.length;
    for (int i = 0; i < characters.length; i++) {
        reversedArray[i] = characters[index - 1];
        index--;
    }

    reversedWord = toString(reversedArray);

    if (word.equals(reversedWord)){
        System.out.println("The word is an Palindrom!!");
    }else {
        System.out.println("The word is not a Palindrom!!");
        System.out.println("The reverse is : " + reversedWord);

    }

    scanner.close();
}

public static String toString(char[] a){
    String str = new String(a);
    return str;
}