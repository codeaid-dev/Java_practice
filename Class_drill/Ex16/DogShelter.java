public class DogShelter {
  private Dog[] dogs = new Dog[3];
  private int count = 0;

  public boolean addDog(Dog dog) {
    if (count < dogs.length) {
      dogs[count] = dog;
      count++;
      return true;
    }
    return false;
  }
  public void allBark() {
    for (int i = 0; i < count; i++) {
      dogs[i].bark();
    }
  }
}
