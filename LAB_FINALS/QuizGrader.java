package LAB_FINALS;

/*
Activity: The Automated Quiz Grader
    - Objective: Practice comparing multiple arrays of the same length, working with char primitives,
    and implementing conditional logic (if statements) inside a for loop.
    - The Scenario: You are a teaching assistant trying to automate your grading. You have a 10-question multiple-choice quiz.
    You need to write a program that compares a student's submitted answers against the master answer key, calculates their final score,
    and determines if they passed.
The Data:
    Answer Key: A, C, B, D, A, C, C, B, A, D
    Student's Answers: A, B, B, D, C, C, C, B, A, A
 */

public class QuizGrader {
    public static void main(String[] args) { // Ang main method: dito nagsisimulang tumakbo ang buong program

        // ===== Part 1: Pag-set up ng mga array =====
        char[] answerKey = {'A', 'C', 'B', 'D', 'A', 'C', 'C', 'B', 'A', 'D'};
        // char array ng tamang sagot (answer key); single quote ang gamit dahil char (isang karakter) ang bawat elemento
        char[] studentAnswers = {'A', 'B', 'B', 'D', 'C', 'C', 'C', 'B', 'A', 'A'};
        // char array ng mga sagot ng estudyante; magkapareho ang haba nito sa answerKey (10)

        // ===== Part 2: Pag-grade ng quiz =====
        int correctCount = 0;
        // Taga-bilang ng mga tamang sagot; nagsisimula sa 0
        System.out.println("--- Missed Questions ---");
        // Nagpi-print ng heading para sa listahan ng mga mali

        for (int i = 0; i < answerKey.length; i++) {
            // Looping mula index 0 hanggang 9; answerKey.length ang hangganan kaya hindi na kailangang i-type ang 10
            if (Character.toUpperCase(studentAnswers[i]) == Character.toUpperCase(answerKey[i])) {
                // Case insensitivity: ginagawang uppercase ang dalawang char bago pagkumparahin, kaya pantay ang 'a' at 'A'
                correctCount++;
                // Kapag magkapareho ang sagot, dinadagdagan ng 1 ang correctCount
            } else {
                // Kapag hindi magkapareho ang sagot, ito ang tatakbo
                System.out.println("Question " + (i + 1) + ": Incorrect. You answered '"
                        + studentAnswers[i] + "', correct answer is '" + answerKey[i] + "'.");
                // Missed questions tracker: pini-print ang numero ng tanong, ang sagot ng estudyante, at ang tamang sagot;
                // (i + 1) dahil nagsisimula sa 0 ang index pero sa 1 ang numero ng tanong
            }
        }

        // ===== Part 3: Pagkuwenta ng score =====
        double scorePercentage = (double) correctCount / answerKey.length * 100;
        // Kino-convert sa double ang correctCount para hindi maputol ang decimal, hinahati sa bilang ng tanong,
        // saka minumultiply ng 100 para maging percentage
        System.out.println("\n--- Quiz Result ---");
        // Nagpi-print ng heading; ang \n ay naglalagay ng blangkong linya bago ang text
        System.out.println("Correct Answers: " + correctCount + "/" + answerKey.length);
        // Pini-print ang bilang ng tamang sagot mula sa kabuuang bilang ng tanong (hal. 7/10)
        System.out.println("Score: " + scorePercentage + "%");
        // Pini-print ang final na percentage

        // ===== Part 4: Pass/Fail =====
        if (scorePercentage >= 70.0) {
            // Tinitingnan kung 70.0 pataas ang score (kasama ang eksaktong 70.0)
            System.out.println("Result: PASS");
            // Kapag 70.0 pataas, pasado ang estudyante
        } else {
            // Kapag mas mababa sa 70.0, ito ang tatakbo
            System.out.println("Result: FAIL");
            // Kapag mas mababa sa 70.0, bagsak ang estudyante
        }
    }
}
