public class ExerciseString {
    public static void main(String[] args) {
        System.out.println(reverseString("abc"));
        System.out.println(sortString("bcabb"));
        System.out.println(checkAnagram("ananas", "nnaass"));
        System.out.println(splitAndReverseSentence("ab ab ab"));

    }

    static String reverseString(String st) {
        return new StringBuilder(st).reverse().toString();
    }

    static String sortString(String st) {
        char[] ch = st.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            for (int j = 0; j < ch.length - i - 1; j++) {
                char tmp;
                if (ch[j] > ch[j + 1]) {
                    tmp = ch[j + 1];
                    ch[j + 1] = ch[j];
                    ch[j] = tmp;
                }
            }
        }
        return new String(ch);
    }

    static boolean checkAnagram(String st1, String st2) {
        return (sortString(st1).compareTo(sortString(st2)) == 0) ? true : false;
    }

    static String splitAndReverseSentence(String st) {

        // Split sentence

        String[] sta;
        char[] cha;
        int cnt = 0;

        for (int i = 0; i < st.length(); i++) {
            if (st.charAt(i) == ' ') {
                cnt++;
            }
        }

        sta = new String[cnt + 1];
        cha = new char[st.length()];
        int wordIndex = 0;
        int charIndex = 0;

        for (int i = 0; i < st.length(); i++) {
            if (st.charAt(i) == ' ') {
                sta[wordIndex++] = new String(cha, 0, charIndex);
                charIndex = 0;
            } else {
                cha[charIndex++] = st.charAt(i);
            }
        }

        sta[wordIndex] = new String(cha, 0, charIndex);

        // Reverse sentence

        for(int n = 0; n < sta.length; n++){
            sta[n] = reverseString(sta[n]);
        }

        return toTheString(sta);
    }
    public static String toTheString(String[] st) {
    StringBuffer sb = new StringBuffer();
    for (int i = 0; i < st.length; i++) {
        sb.append(st[i]);
        if (i < st.length - 1) {
            sb.append(" ");
        }
    }
    return sb.toString();
}


}

// ! Best exercises for String ( Daha da varsa yapmam a)