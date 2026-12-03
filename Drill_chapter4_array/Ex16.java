void main() {
  String[] eto = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥" };
  int year = Integer.parseInt(IO.readln("西暦>>"));
  System.out.println("西暦"+year+"年は、"+eto[(year+8)%eto.length]+"年です");
}
