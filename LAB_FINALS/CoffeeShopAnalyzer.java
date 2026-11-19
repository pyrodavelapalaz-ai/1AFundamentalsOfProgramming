package LAB_FINALS;

/*
Activity: The Coffee Shop Sales Tracker
    - Objective: Practice working with 1D arrays, for loops, basic arithmetic operations,
    and finding minimum/maximum values in Java.
    - The Scenario: You are the manager of a new campus coffee shop, Java Beans.
    You want to analyze your sales from the first week of operation.
    You have the daily cup sales data from Monday to Sunday, and you need to write a Java program to process this data.
    - The Data (Cups sold per day):
        Monday: 120
        Tuesday: 145
        Wednesday: 130
        Thursday: 155
        Friday: 180
        Saturday: 210
        Sunday: 195
 */

public class CoffeeShopAnalyzer {
    public static void main(String[] args) { // Ang main method: dito nagsisimulang tumakbo ang buong program

        // ===== Part 1: Pag-set up ng mga array =====
        int[] weeklySales = {120, 145, 130, 155, 180, 210, 195};
        // Gumagawa at nag-i-initialize ng int array na may 7 elemento: ang cups na naibenta kada araw (Lunes hanggang Linggo)
        String[] daysOfWeek = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        // Parallel array ng mga pangalan ng araw; pareho ang index ng araw at ng benta nito (index 0 = Monday = 120)

        // ===== Part 2: Pag-print ng araw-araw na benta =====
        System.out.println("--- Daily Sales ---");
        // Nagpi-print ng heading para sa listahan ng araw-araw na benta (base sa ppt)
        for (int x = 0; x < weeklySales.length; x++) {
            // Looping mula index 0 hanggang 6; titigil kapag hindi na mas maliit ang x sa haba ng array (7)
            System.out.println(daysOfWeek[x] + " sales: " + weeklySales[x]);
            // Pini-print ang pangalan ng araw at ang benta nito gamit ang parehong index x
        }

        // ===== Part 3: Kabuuan (total) at average =====
        int totalSales = 0;
        // Variable na taga-ipon (accumulator) ng kabuuang benta; nagsisimula sa 0 para tama ang pagsasama-sama
        for (int dailySale : weeklySales) {
            // For-each loop: kinukuha isa-isa ang bawat elemento ng weeklySales at inilalagay sa dailySale
            totalSales += dailySale;
            // Idinadagdag ang benta ng kasalukuyang araw sa totalSales (kapareho ng totalSales = totalSales + dailySale)
        }

        double averageSales = (double) totalSales / weeklySales.length;
        // Kino-convert muna ang totalSales sa double bago hatiin sa haba ng array para hindi maputol ang decimal (iwas integer division)
        System.out.println("\n--- Weekly Summary ---");
        // Nagpi-print ng heading; ang \n ay naglalagay ng blangkong linya bago ang text
        System.out.println("Total Sales: " + totalSales + " cups");
        // Pini-print ang kabuuang benta ng buong linggo kasama ang yunit na "cups"
        System.out.println("Average Daily Sales: " + averageSales + " cups");
        // Pini-print ang karaniwang benta kada araw (base sa ppt)
        System.out.printf("Trimmed Average Daily Sales: %.2f cups%n", averageSales);
        // Gumamit ng printf upang ma-trim ang excess decimals sa Average Daily Sales (style points sheesh)


        // ===== Part 4: Pinakamataas at pinakamababang benta =====
        int maxSales = weeklySales[0];
        // Sinisimulan ang pinakamataas na benta sa index 0 bilang panimulang paghahambing
        int minSales = weeklySales[0];
        // Sinisimulan din ang pinakamababang benta sa index 0
        String bestDay = daysOfWeek[0];
        // Taga-tala ng pangalan ng araw na may pinakamataas na benta; nagsisimula sa Monday
        String worstDay = daysOfWeek[0];
        // Taga-tala ng pangalan ng araw na may pinakamababang benta; nagsisimula rin sa Monday

        for (int i = 1; i < weeklySales.length; i++) {
            // Nagsisimula sa index 1 dahil ang index 0 ay nagamit na bilang panimulang max at min
            if (weeklySales[i] > maxSales) {
                // Tinitingnan kung mas mataas ba ang benta ngayong araw kaysa sa maxSales
                maxSales = weeklySales[i];
                // Pinapalitan ang maxSales ng bagong pinakamataas na benta
                bestDay = daysOfWeek[i];
                // Itinatala ang pangalan ng araw na iyon bilang bestDay (parehong index sa parallel array)
            }
            if (weeklySales[i] < minSales) {
                // Tinitingnan kung mas mababa ang benta ngayong araw kaysa sa minSales
                minSales = weeklySales[i];
                // Pinapalitan ang minSales ng bagong pinakamababang benta
                worstDay = daysOfWeek[i];
                // Itinatala ang pangalan ng araw na iyon bilang worstDay
            }
        }

        System.out.println("\n--- Bests and Worsts ---");
        // Nagpi-print ng heading para sa pinakamabenta at pinakamabagal na araw (base sa ppt)
        System.out.println("Best day was " + bestDay + " with " + maxSales + " cups.");
        // Pini-print ang araw na pinakamataas ang benta at kung ilang cups ito (base sa ppt)
        System.out.println("Slowest day was " + worstDay + " with " + minSales + " cups.");
        // Pini-print ang araw na pinakamababa ang benta at kung ilang cups ito (base sa ppt)
    }
}
