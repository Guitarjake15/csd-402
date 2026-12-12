/*
 * Name: Jake Richman
 * Course: CSD-402
 * Module 10 Assignment
 * UseDivision Application
 */

public class UseDivision {

    public static void main(String[] args) {

        // Two international divisions
        InternationalDivision intDiv1 =
                new InternationalDivision(
                        "Europe Operations",
                        1001,
                        "Germany",
                        "German");

        InternationalDivision intDiv2 =
                new InternationalDivision(
                        "Asia Operations",
                        1002,
                        "Japan",
                        "Japanese");

        // Two domestic divisions
        DomesticDivision domDiv1 =
                new DomesticDivision(
                        "Southeast Division",
                        2001,
                        "Georgia");

        DomesticDivision domDiv2 =
                new DomesticDivision(
                        "West Coast Division",
                        2002,
                        "California");

        // Display all divisions
        intDiv1.display();
        intDiv2.display();
        domDiv1.display();
        domDiv2.display();
    }
}