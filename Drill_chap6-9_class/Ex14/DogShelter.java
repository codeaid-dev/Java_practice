public class DogShelter {
  Dog[] dogs = new Dog[3];
  int count = 0;

  public boolean addDog(Dog dog) {
    if (count < dogs.length) {
      dogs[count] = dog;
      count++;
      return true;
    }
    return false;
  }
}
