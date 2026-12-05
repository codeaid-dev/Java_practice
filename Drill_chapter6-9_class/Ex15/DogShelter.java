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

  public Dog findDogByName(String name) {
    for (int i = 0; i < count; i++) {
      if (dogs[i].name.equals(name)) {
        return dogs[i];
      }
    }
    return null;
  }

  public void allBark() {
    for (int i = 0; i < count; i++) {
      IO.println(dogs[i].name + "が吠えている");
      dogs[i].bark();
    }
  }
}
