import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("-------------------------");
        System.out.println("Choose Your Own Adventure");
        System.out.println("      Castle Run");
        System.out.println("-------------------------");
        System.out.println();

        String castle = "                                  |>>>\n" +
                "                                  |\n" +
                "                    |>>>      _  _|_  _         |>>>\n" +
                "                    |        |;| |;| |;|        |\n" +
                "                _  _|_  _    \\\\.    .  /    _  _|_  _\n" +
                "               |;|_|;|_|;|    \\\\:. ,  /    |;|_|;|_|;|\n" +
                "               \\\\..      /    ||;   . |    \\\\.    .  /\n" +
                "                \\\\.  ,  /     ||:  .  |     \\\\:  .  /\n" +
                "                 ||:   |_   _ ||_ . _ | _   _||:   |\n" +
                "                 ||:  .|||_|;|_|;|_|;|_|;|_|;||:.  |\n" +
                "                 ||:   ||.    .     .      . ||:  .|\n" +
                "                 ||: . || .     . .   .  ,   ||:   |       \\,/\n" +
                "                 ||:   ||:  ,  _______   .   ||: , |            /`\\\n" +
                "                 ||:   || .   /+++++++\\    . ||:   |\n" +
                "                 ||:   ||.    |+++++++| .    ||: . |\n" +
                "              __ ||: . ||: ,  |+++++++|.  . _||_   |\n" +
                "     ____--`~    '--~~__|.    |+++++__|----~    ~`---,              ___\n" +
                "-~--~                   ~---__|,--~'                  ~~----_____-~'   `~----~~";

        System.out.println(castle);

        // Read user input to navigate the story
        Scanner scanner = new Scanner(System.in);

        System.out.println("What would you like to do?");
        System.out.println("1. Enter Castle");
        System.out.println("2. Go Home");

        int answer = scanner.nextInt();
        System.out.println("answer from user is: " + answer);

        // Start the story, enter castle
        if(answer == 1) {
            // Describe/show the Big Room
            String bigRoomDescription =
                    "You stand in a large, quiet room with high stone walls that seem to\n" +
                            "absorb the faint sound of your breathing. A single narrow window set\n" +
                            "into the north wall lets in a thin beam of pale light, illuminating\n" +
                            "drifting dust in the air. To the east stands a heavy wooden door,\n" +
                            "its surface scarred with age and deep scratches, as though something\n" +
                            "once tried to force its way through. The rest of the room is empty,\n" +
                            "save for the cold floor beneath your feet and the uneasy feeling\n" +
                            "that this place has been waiting for someone to enter.";
            System.out.println(bigRoomDescription);

            System.out.println("What would you like to do?");
            System.out.println("1. Go through window");
            System.out.println("2. Go through wooden door");

            answer = scanner.nextInt();
            System.out.println("answer from user is: " + answer);

            // Going through window
            if(answer == 1) {
                // through the window is outside
                String tree = "          .     .  .      ^     .      .          .\n" +
                        "     .       .      .     #       .           .\n" +
                        "        .      .         ###            .      .      .\n" +
                        "      .      .   \"#:. .:##\"##:. .:#\"  .      .\n" +
                        "          .      . \"####\"###\"####\"  .\n" +
                        "       .     \"#:.    .:#\"###\"#:.    .:#\"  .        .       .\n" +
                        "  .             \"#########\"#########\"        .        .\n" +
                        "        .    \"#:.  \"####\"###\"####\"  .:#\"   .       .\n" +
                        "     .     .  \"#######\"\"##\"##\"\"#######\"                  .\n" +
                        "                .\"##\"#####\"#####\"##\"           .      .\n" +
                        "    .   \"#:. ...  .:##\"###\"###\"##:.  ... .:#\"     .\n" +
                        "      .     \"#######\"##\"#####\"##\"#######\"      .     .\n" +
                        "    .    .     \"#####\"\"#######\"\"#####\"    .      .\n" +
                        "            .     \"      000      \"    .     .\n" +
                        "       .         .   .   000     .        .       .\n" +
                        ".. .. ..................O000O..(,,,)=(^.^)=(,,,)";

                String outdoorDescription = "You head outside and see a grand tree with a cat sleeping below.\n" +
                        "You also see a path beyond the tree.";

                System.out.println(tree);
                System.out.println(outdoorDescription);

                System.out.println("What would you like to do?");
                System.out.println("1. Pet the cat");
                System.out.println("2. Follow the path");

                answer = scanner.nextInt();
                System.out.println("answer from user is: " + answer);

                // pet the cat
                if(answer == 1) {
                    String catDeathStory = "The cat turns out to be rabid and attacks you, you die!";
                    System.out.println(catDeathStory);
                    System.exit(-1);
                } else if(answer == 2) {
                    // take the path
                    String walkingThePathDescription = "You walk a long and winding path that leads to Home!\n" +
                            "Congratulations you've made it back home!";
                    System.out.println(walkingThePathDescription);
                    System.exit(0);
                } else {
                    // Error handling
                    System.out.println("User error invalid input");
                }

            } else if(answer == 2) {
                // Going through wood door
                // leads to Ball Room
                String ballRoomDescription = "You see a grand ball room with with people dancing and\n" +
                        "a glass door off in the distance";

                System.out.println("What would you like to do?");
                System.out.println("1. Dance");
                System.out.println("2. Go through Glass Door");

                answer = scanner.nextInt();
                System.out.println("answer from user is: " + answer);

                // Dancing
                if(answer == 1) {
                    String dancingDescription = "";

                } else {
                    // Go through glass door into Atrium

                }
            } else {
                // Error handling
                System.out.println("User error not a valid direction");
            }

        } else {
            // Go Home
            System.out.println("Congratulations you made it home!!");
        }
    }
}