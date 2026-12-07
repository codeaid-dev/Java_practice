public class Ex25 {
  public static void main(String[] args) {
    IO.print("体重(kg) >>");
    double weight = new java.util.Scanner(System.in).nextDouble();
    IO.print("身長(cm) >>");
    double tall = new java.util.Scanner(System.in).nextDouble();
    double bmi = weight/((tall/100)*(tall/100));
    double jst = ((tall/100)*(tall/100))*22;
    IO.printf("体重は%.2fkgで身長が%.2fcmのBMIは%.2fです。\n",weight,tall,bmi);
    IO.printf("身長が%.2fcmの適正体重は%.2fkgです。\n",tall,jst);
  }
}
