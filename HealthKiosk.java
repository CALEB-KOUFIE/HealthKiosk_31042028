import java.util.Scanner;

public class HealthKiosk {
    public static void main(String[] args) {
        System.out.println("Welcome to Health Kiosk");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your service code (P/L/T/C)");
        String choice = input.nextLine();
        switch (choice) {
            case "P":
                System.out.print("Go to Pharmacy Desk");
                break;
            case "L":
                System.out.print("Go to Lab Desk");
                break;
            case "T":
                System.out.print("Go to Triage Desk");
                break;
            case "C":
                System.out.print("Go to Counseling Desk");
                break;
            default:
                System.out.println("Invalid choice");
        }
        String choice2 = "";

        int Healthmetric = 0;
        if (choice.equals("T")) {
            System.out.println("Health metric in the form 1 or 2 or 3");

            Healthmetric = input.nextInt();
            switch (Healthmetric) {
                case 1:
                    System.out.println("Enter your weight");
                    double Weight = input.nextDouble();
                    System.out.println("Enter your height");

                    double Height = input.nextDouble();
                    double bmi = Weight / (Height * Height);
                    bmi = Math.round(bmi * 10) / 10.0;


                    System.out.println("Your BMI is " + (bmi * 10));
                    if (bmi < 18.5) {
                        System.out.println("your are underweight");

                    } else if (bmi > 18.5 && bmi < 24.9) {
                        System.out.println("your are normal");

                    } else if (bmi > 24.9 && bmi < 29.9) {
                        System.out.println("your are overweight");

                    } else if (bmi >= 30) {
                        System.out.println("your are obese");
                    }
                    choice2 = "bmi=" + bmi;
                    break;


                case 2:
                    System.out.println("enter your dosage");
                    double Dosage = input.nextDouble();
                    double TabletNeeded = Math.ceil(Dosage / 250);
                    System.out.println("Your Tablet is " + (int) TabletNeeded);
                    choice2 = "tablet=" + TabletNeeded;
                    break;

                case 3:
                    System.out.println("enter an angle in degrees");
                    double Degrees = input.nextDouble();
                    double radians = Math.toRadians(Degrees);
                    double SinValue = Math.sin(radians);
                    double CosValue = Math.cos(radians);
                    SinValue = Math.round(SinValue * 1000) / 1000.0;
                    CosValue = Math.round(CosValue * 1000) / 1000.0;
                    System.out.println("sin(" + Degrees + "°) = " + SinValue);
                    System.out.println("cos(" + Degrees + ") = " + CosValue);
                    choice2 = "Sin" + SinValue + "Cos" + CosValue;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        char randomcharca = (char) (Math.random() * 26 + 65);
        int min = 3;
        int max = 9;
        int num1 = (int) (Math.random() * (max - min + 1)) + min;
        int num2 = (int) (Math.random() * (max - min + 1)) + min;
        int num3 = (int) (Math.random() * (max - min + 1)) + min;
        int num4 = (int) (Math.random() * (max - min + 1)) + min;
        String Scode = randomcharca + "" + num1 + num2 + num3 + num4;
        System.out.println(Scode);
        if (Scode.length() != 5) {
            System.out.println("Invalid length");

        } else if (!Character.isLetter(Scode.charAt(0))) {
            System.out.println("Invalid: first char must be a letter");

        } else if (!(Character.isDigit(Scode.charAt(1)) &&
                Character.isDigit(Scode.charAt(2)) &&
                Character.isDigit(Scode.charAt(3)) &&
                Character.isDigit(Scode.charAt(4)))) {
            System.out.println("Invalid: last 4 must be digits");
        }
        System.out.println("your name");
        input.nextLine();
        String Name = input.nextLine().toUpperCase();
        char Name1stCharca = Name.charAt(0);
        char ShiftCharca = (char) ('A' + (Name1stCharca - 'A' + 2) % 26);
        String last2 = Scode.substring(Scode.length() - 2);
        System.out.println("last two" + last2);
        String code = "" + ShiftCharca + last2 + "-" + choice2;
        System.out.println("your code is " + code);

        String serviceName;
        switch (choice) {
            case "P":
                serviceName = "PHARMACY";
                break;
            case "L":
                serviceName = "LAB";
                break;
            case "T":
                serviceName = "TRIAGE";
                break;
            case "C":
                serviceName = "COUNSELING";
                break;
            default:
                serviceName = "UNKNOWN";


        }
        System.out.print("Summary: " + serviceName + "| ID=" + Scode);
        if (choice == "T" && Healthmetric == 1) {
            System.out.print("| BMI=");

        }
        System.out.println("| code=" + code);

    }
}

