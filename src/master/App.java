package master;

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        Library lb = new Library();
        SampleData(lb);

        int cc = -1;
        while (cc != 0) {
            ClearScreen();
            System.out.println("Shape Library");
            System.out.println("===============");
            System.out.println("1. View Library");
            System.out.println("2. Insert Shape");
            System.out.println("3. Remove Shape");
            System.out.println("0. Exit");
            System.out.print(">> ");
            cc = input.nextInt();
            input.nextLine();
            System.out.println("");

            switch (cc) {
                case 1:
                    ViewMenu(input, lb);
                    break;
                case 2:
                    InsertMenu(input, lb);
                    break;
                case 3:
                    RemoveMenu(input, lb);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    ClearScreen();
                    Exit();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    Enter(input);
            }
        }

        input.close();
    }

    // View Menu
    public static void ViewMenu(Scanner input, Library lb) {
        int cc = -1;
        while (cc != 0) {
            ClearScreen();
            System.out.println("View Library");
            System.out.println("====================");
            System.out.println("1. Circle Library");
            System.out.println("2. Rectangle Library");
            System.out.println("0. Back to Main Menu");
            System.out.print(">> ");
            cc = input.nextInt();
            input.nextLine();
            System.out.println("");

            switch (cc) {
                case 1:
                    ClearScreen();
                    lb.viewCircles();
                    break;
                case 2:
                    ClearScreen();
                    lb.viewRectangles();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (cc != 0) {
                Enter(input);
            }
        }
    }

    // Insert Menu
    public static void InsertMenu(Scanner input, Library lb) {
        int cc = -1;
        while (cc != 0) {
            ClearScreen();
            System.out.println("Insert Library");
            System.out.println("====================");
            System.out.println("1. Insert Circle");
            System.out.println("2. Insert Rectangle");
            System.out.println("0. Back to Main Menu");
            System.out.print(">> ");
            cc = input.nextInt();
            input.nextLine();
            System.out.println("");

            ClearScreen();
            switch (cc) {
                case 1:
                    InsertShape(input, lb, 0);
                    break;
                case 2:
                    InsertShape(input, lb, 1);                    
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (cc != 0) {
                Enter(input);
            }
        }
    }

    public static void InsertShape (Scanner input, Library lb, int s) {
        System.out.println("Insert Shape");
        System.out.println("====================");
        System.out.println("(!) Type 'exit' to cancel.");
        if (s == 0) {
            // Circle
            if (lb.circleCount() >= 25) {
                System.out.println("(!) Circle library is full. Please remove some circles before adding new ones.");
                return;
            }

            String name;
            double radius;

            while (true) {
                System.out.print("Enter Circle name: ");
                name = input.nextLine();
                if (name.equals("exit")) {
                    return;
                } else if (lb.findCircle(name) != null) {
                    System.out.println("(!) Circle with this name already exists. Please choose a different name.");
                } else if (name.length() >= 3 && name.length() <= 25) {
                    break;
                } else {
                    System.out.println("(!) Name must be between 3 and 25 characters.");
                }
            }

            while (true) {
                System.out.print("Enter radius: ");
                radius = input.nextDouble();
                input.nextLine();
                if (radius > 0 && radius <= 100) {
                    break;
                } else {
                    System.out.println("(!) Radius must be greater than 0 and less than or equal to 100.");
                }
            }

            lb.addCircle(new Circle(name, radius));
            System.out.printf("Circle %s added successfully!\n\n", name);

        } else {
            // Rectangle
            if (lb.rectangleCount() >= 25) {
                System.out.println("(!) Rectangle library is full. Please remove some rectangles before adding new ones.");
                return;
            }

            String name;
            double width;
            double height;

            while (true) {
                System.out.print("Enter Rectangle name: ");
                name = input.nextLine();
                if (name.equals("exit")) {
                    return;
                } else if (lb.findRectangle(name) != null) {
                    System.out.println("(!) Rectangle with this name already exists. Please choose a different name.");
                } else if (name.length() >= 3 && name.length() <= 25) {
                    break;
                } else {
                    System.out.println("(!) Name must be between 3 and 25 characters.");
                }
            }

            while (true) {
                System.out.print("Enter size [Width]x[Height]: ");
                String size = input.nextLine();

                // pastikan ada huruf 'x'
                if (!size.contains("x")) {
                    System.out.println("(!) Invalid format. Use [Width]x[Height]. Example: 10x5");
                    continue;
                }

                String[] parts = size.split("x");
                if (parts.length != 2) {
                    System.out.println("(!) Invalid format. Use [Width]x[Height]. Example: 10x5");
                    continue;
                }

                try {
                    width = Double.parseDouble(parts[0]);
                    height = Double.parseDouble(parts[1]);

                    if (width > 0 && height > 0 && width <= 100 && height <= 100) {
                        break; // valid → keluar loop
                    } else {
                        System.out.println("(!) Width and Height must be > 0 and ≤ 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("(!) Invalid number format. Use [Width]x[Height]. Example: 10x5");
                }
            }

            lb.addRectangle(new Rectangle(name, width, height));
            System.out.printf("Rectangle %s added successfully!\n\n", name);
        }
    }

    // Remove Menu
    public static void RemoveMenu(Scanner input, Library lb) {
        int cc = -1;
        while (cc != 0) {
            ClearScreen();
            System.out.println("Remove Shape");
            System.out.println("====================");
            System.out.println("1. Remove Circle");
            System.out.println("2. Remove Rectangle");
            System.out.println("0. Back to Main Menu");
            System.out.print(">> ");
            cc = input.nextInt();
            input.nextLine();
            System.out.println("");

            switch (cc) {
                case 1:
                    RemoveShape(input, lb, 0);
                    break;
                case 2:
                    RemoveShape(input, lb, 1);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (cc != 0) {
                Enter(input);
            }
        }
    }

    public static void RemoveShape(Scanner input, Library lb, int s) {
        if (s == 0) {
            // Circle
            if (lb.circleCount() == 0) {
                System.out.println("(!) No circles in the library.");
                return;
            }

            ClearScreen();
            lb.viewCircles();
            System.out.print("Enter Circle name to remove: ");
            String name = input.nextLine();
            if (lb.removeCircle(name)){
                System.out.printf("Circle %s removed successfully!\n\n", name);
            } else {
                System.out.printf("(!) Circle %s not found in the library.\n\n", name);
            }
        } else {
            // Rectangle
            if (lb.rectangleCount() == 0) {
                System.out.println("(!) No rectangles in the library.");
                return;
            }

            ClearScreen();
            lb.viewRectangles();
            System.out.print("Enter Rectangle name to remove: ");
            String name = input.nextLine();
            if (lb.removeRectangle(name)){
                System.out.printf("Rectangle %s removed successfully!\n\n", name);
            } else {
                System.out.printf("(!) Rectangle %s not found in the library.\n\n", name);
            }
        }
    }

    // Exit View
    public static void Exit() {
        System.out.println("Thank you for using the Shape Library App!");
        System.out.println("Goodbye!");
        System.out.println("");
        System.out.println("This app was developed by Michael Ahlovely Stevenson (Mycticount-X).");
        System.out.println("Github  : https://github.com/Mycticount-X");
        System.out.println("YouTube : Mycticount-X");
        System.out.println("HSR     : 825019617");
    }

    // Sample Data
    public static void SampleData(Library lb) {
        lb.addCircle(new Circle("Circle", 10));
        lb.addCircle(new Circle("Gasing", 20));
        lb.addCircle(new Circle("Umbrella", 30));
        lb.addRectangle(new Rectangle("Vehicle Plate", 10, 5));
        lb.addRectangle(new Rectangle("Wooden Box", 20, 10));
        lb.addRectangle(new Rectangle("Nutrition Block", 30, 15));
    }

    // Other Tools
    public static void ClearScreen() {
        System.out.printf("\n\n\n\n\n");
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void Enter(Scanner input) {
        System.out.print("Press Enter to continue...");
        input.nextLine();
    }
}
