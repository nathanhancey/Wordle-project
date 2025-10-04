public class Guess {
    private String guess;
    private String letter1;
    private String letter2;
    private String letter3;
    private String letter4;
    private String letter5;
    private String result;

    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";

    private String answer;

    public Guess(Answer Answer, String Guess) {
        answer = Answer.getAnswer();
        guess = Guess;
        letter1 = String.valueOf(guess.charAt(0));
        letter2 = String.valueOf(guess.charAt(1));
        letter3 = String.valueOf(guess.charAt(2));
        letter4 = String.valueOf(guess.charAt(3));
        letter5 = String.valueOf(guess.charAt(4));
        result = getCorrectness();
    }

    public String getCorrectness() {
        StringBuilder sb = new StringBuilder();
        String answerCopy = answer;  // working copy so we can remove letters as we match them

        // ----- PASS 1: check greens -----
        if (letter1.equals(String.valueOf(answer.charAt(0)))) {
            letter1 = GREEN + letter1 + RESET;
            answerCopy = answerCopy.substring(0, 0) + "0" + answerCopy.substring(1);
        }
        if (letter2.equals(String.valueOf(answer.charAt(1)))) {
            letter2 = GREEN + letter2 + RESET;
            answerCopy = answerCopy.substring(0, 1) + "0" + answerCopy.substring(2);
        }
        if (letter3.equals(String.valueOf(answer.charAt(2)))) {
            letter3 = GREEN + letter3 + RESET;
            answerCopy = answerCopy.substring(0, 2) + "0" + answerCopy.substring(3);
        }
        if (letter4.equals(String.valueOf(answer.charAt(3)))) {
            letter4 = GREEN + letter4 + RESET;
            answerCopy = answerCopy.substring(0, 3) + "0" + answerCopy.substring(4);
        }
        if (letter5.equals(String.valueOf(answer.charAt(4)))) {
            letter5 = GREEN + letter5 + RESET;
            answerCopy = answerCopy.substring(0, 4) + "0";
        }

        // ----- PASS 2: check yellows -----
        if (!letter1.startsWith(GREEN) && answerCopy.contains(letter1)) {
            letter1 = YELLOW + letter1 + RESET;
            answerCopy = answerCopy.replaceFirst(letter1.replaceAll("\u001B\\[[;\\d]*m", ""), "0");
        }
        if (!letter2.startsWith(GREEN) && answerCopy.contains(letter2)) {
            letter2 = YELLOW + letter2 + RESET;
            answerCopy = answerCopy.replaceFirst(letter2.replaceAll("\u001B\\[[;\\d]*m", ""), "0");
        }
        if (!letter3.startsWith(GREEN) && answerCopy.contains(letter3)) {
            letter3 = YELLOW + letter3 + RESET;
            answerCopy = answerCopy.replaceFirst(letter3.replaceAll("\u001B\\[[;\\d]*m", ""), "0");
        }
        if (!letter4.startsWith(GREEN) && answerCopy.contains(letter4)) {
            letter4 = YELLOW + letter4 + RESET;
            answerCopy = answerCopy.replaceFirst(letter4.replaceAll("\u001B\\[[;\\d]*m", ""), "0");
        }
        if (!letter5.startsWith(GREEN) && answerCopy.contains(letter5)) {
            letter5 = YELLOW + letter5 + RESET;
            answerCopy = answerCopy.replaceFirst(letter5.replaceAll("\u001B\\[[;\\d]*m", ""), "0");
        }

        // return final string
        sb.append(letter1).append(letter2).append(letter3).append(letter4).append(letter5);
        return sb.toString();
    }

    public String getResult() {
        return result;
    }
}