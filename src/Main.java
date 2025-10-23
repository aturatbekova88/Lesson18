//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Rose rose = new Rose("красная",5,"чайная",12);
        System.out.println(rose.getFlowers());
        System.out.println(rose);
        System.out.println();

        Peony peony = new Peony("розово-белый",3,42,"май-июнь");
        System.out.println(peony.getFlowers());
        System.out.println(peony);
    }
}