class Dog extends Pet implements Animal {
  @Override
  public void move() {
    IO.println("犬は走っている");
  }
}
