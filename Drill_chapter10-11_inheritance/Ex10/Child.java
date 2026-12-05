class Child extends Parent {
  @Override
  void showMessage() {
    IO.println("Override Message from Child");
  }

  void showMessage(String msg) {
    IO.println("Overload Message: " + msg);
  }
}
