//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);
    System.out.println("Podaj pierwszy wektor [x,y]:");
    String vector1 = input.nextLine();
    System.out.println("Podaj drugi wektor [x,y]:");
    String vector2 = input.nextLine();
    input.close();

    String[] vec1 = vector1.replace("[", "").replace("]", "").split(",");
    String[] vec2 = vector2.replace("[", "").replace("]", "").split(",");
    int x1 = Integer.parseInt(vec1[0].trim());
    int y1 = Integer.parseInt(vec1[1].trim());
    int x2 = Integer.parseInt(vec2[0].trim());
    int y2 = Integer.parseInt(vec2[1].trim());

    //Summa wektorów
    int sumX = x1 + x2;
    int sumY = y1 + y2;
    System.out.println("Suma wektorów: [" + sumX + "," + sumY + "]");


}
