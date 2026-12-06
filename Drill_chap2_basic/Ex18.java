void main() {
  double weight = Double.parseDouble(IO.readln("体重(kg) >>"));
  double tall = Double.parseDouble(IO.readln("身長(cm) >>"));
  double bmi = weight/((tall/100)*(tall/100));
  double jst = ((tall/100)*(tall/100))*22;
  IO.println("体重は"+weight+"kgで身長が"+tall+"cmのBMIは"+(double)((int)(bmi*100))/100+"です。");
  IO.println("身長が"+tall+"cmの適正体重は"+(double)((int)(jst*100))/100+"kgです。");
}
