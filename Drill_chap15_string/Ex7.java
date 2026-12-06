void main() {
  String sweets = "cake,ice cream,french toast,fruits,coffee";
  String[] items = sweets.split(",");
  IO.println("I like "+items[2]+" and "+items[4]);
}
