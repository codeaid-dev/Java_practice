public class Ex25 {
  public static void main(String[] args) {
    double weight = Double.parseDouble(IO.readln("体重(kg) >>"));
    double tall = Double.parseDouble(IO.readln("身長(cm) >>"));
    double bmi = weight/((tall/100)*(tall/100));
    double jst = ((tall/100)*(tall/100))*22;
    IO.println(String.format("体重は%.2fkgで身長が%.2fcmのBMIは%.2fです。",weight,tall,bmi));
    IO.println(String.format("身長が%.2fcmの適正体重は%.2fkgです。",tall,jst));
  }
}
