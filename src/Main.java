//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

int test2 = 5;
System.out.println(test2);

//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
        // for লুপ উপযুক্ত কারণ iteration সংখ্যা (১০ বার) জানা আছে
        for (int i = 1; i <= 10; i++) {
            System.out.println("Iteration:" + i);
        }

// অ্যারে traverse করার জন্য for-each লুপ
        String[] fruits = {"আপেল", "কলা", "পেঁপে"};
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}