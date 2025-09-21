void main() {

//    printTree("OpenText");
    printReverse2("Ramu is a good boy");
    isAPalindrome("ManaM");
    palindrome("ManaM");
}

private static void isAPalindrome(String manaM) {
    StringBuilder builder = new StringBuilder(manaM);
    if (builder.reverse().toString().contains(manaM))
        System.out.println(manaM + " is a palindrome");
    else System.out.println("It's not a palindrome");
}

private static void palindrome(String text)
{
    String summy = "";
    for (int i = text.length()-1; i >= 0 ; i--) {
        summy=summy+text.charAt(i);
    }
    if(summy.equals(text))
        System.out.println("It is a palindrome");
}

public static void printReverse(String sentence) {
    String sentence2 = "";
    List<String> list;
    list = List.of(sentence.split(" "));
    for (String s : list) {
        String dummy = "";
        for (int i = s.length(); i > 0; i--) {
            dummy = dummy + s.charAt(i - 1);
        }
        sentence2 = sentence2 + " " + dummy;
        System.out.println("Sent : " + sentence2);
    }
    System.out.println(sentence2);
}

public static void printReverse2(String sentence) {
    List<String> dummy = List.of(sentence.split(" "));
    StringBuilder revSentence = new StringBuilder();
    for (String s : dummy) {
        revSentence.append(new StringBuilder(s).reverse().append(" "));
    }
    System.out.println("Reverse : " + revSentence);
}

public static void printTree(String text) {
    int len = text.length();
    int j = 0;
    String dummy = "";
    String[] dummy1 = new String[len];
    while (j < len) {
        for (int i = 0; i < len; i++) {
            dummy = dummy + text.charAt(i);
            dummy1[i] = dummy;
            j++;
            System.out.println(dummy);
        }

        while (len != 0) {
            for (int i = len - 1; i >= 1; i--) {
                System.out.println(dummy1[i - 1]);
                len--;
                break;
            }
//                if(len==0)
//                    break;
        }
    }
}
