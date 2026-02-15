public class IntroAnimation {

    public static void showIntro() throws Exception {
        FX.clear();

        FX.slow(Theme.CYAN + "[ SYSTEM BOOTING... ]" + Theme.RESET);
        FX.loadingBar();

        Thread.sleep(500);

        FX.slow(Theme.BLUE + "[ INITIATING MODULES ]" + Theme.RESET);
        FX.loadingBar();

        Thread.sleep(500);

        FX.slow(Theme.GREEN + "[ CONNECTION STABLE ]" + Theme.RESET);
        Thread.sleep(500);

        FX.clear();

       // Move logo to 1/3 screen height
// Display at 1/3 height
int height = TerminalHelper.getTerminalHeight();
int titleRow = height / 3;
System.out.print("\033[" + titleRow + ";1H");


System.out.print("\033[" + titleRow + ";1H");

// BLOCK MEGA ASCII ART LOGO (Style A)
String[] logo = {
"██╗  ██╗ █████╗ ███╗   ██╗██╗█╗  ██╗███████╗    ",
"██║ ██╔╝██╔══██╗████╗  ██║██║██║ ██╔╝██╔════╝    ",
"█████╔╝ ███████║██╔██╗ ██║██║█████╔╝ █████╗      ",
"██╔═██╗ ██╔══██║██║╚██╗██║██║██╔═██╗ ██╔══╝      ",
"██║  ██╗██║  ██║██║ ╚████║██║██║  ██╗███████╗    ",
"╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═══╝╚═╝╚═╝  ╚═╝╚══════╝     ",
"",
"███████╗ ██████╗██╗  ██╗ ██████╗  ██████╗ ██╗     ",
"██╔════╝██╔════╝██║  ██╔██╔═══██╗██╔═══██╗██║     ",
"███████╗██║     ██ █ ██╔██║   ██║██║   ██║██║     ",
"╚════██║██║     ██╔═ ██╗██║   ██║██║   ██║██║     ",
"███████║╚██████╗██║  ██╗╚██████╔╝╚██████╔╝███████╗",
"╚══════╝ ╚═════╝╚═╝  ╚═╝ ╚═════╝  ╚═════╝ ╚══════╝ "
};

// neon fade-in
for (String line : logo) {
    ConsoleUI.center(line, Theme.PURPLE); // neon purple
    Thread.sleep(200); // smooth animation
}

ConsoleUI.gap(1);
ConsoleUI.center("“A Vision to Success”", Theme.CYAN);
Thread.sleep(800);


// Fade-in effect line by line
// SECOND hover: Normal welcome text (NO ASCII)
ConsoleUI.gap(1);

String[] welcomeText = {
    "WELCOME",
    "TO",
    "OUR",
    "SCHOOL"
};

for (String line : welcomeText) {
    ConsoleUI.center(line, Theme.CYAN);   // color of your choice
    Thread.sleep(300);                    // hover effect
}


ConsoleUI.gap(1);



        FX.slow(Theme.GREEN + "[ LAUNCHING INTERFACE... ]" + Theme.RESET);
        Thread.sleep(1500);

        FX.clear();
    }
}
