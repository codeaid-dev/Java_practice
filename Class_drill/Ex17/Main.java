public class Main {
  public static void main(String[] args) {
    DogShelter ds = new DogShelter();
    String[] dogs = {"Jiro", "Taro", "Goro"};
    for (int i=0; i<dogs.length; i++) {
      if (ds.addDog(new Dog(dogs[i]))) {
        IO.println((i+1)+"匹目追加しました");
      } else {
        IO.println("シェルターが満員です");
      }
    }
    String[] dogs2 = {"Jiro", "Pochi"};
    for (int i=0; i<dogs2.length; i++) {
      Dog dog = ds.findDogByName(dogs2[i]);
      if (dog != null) {
        dog.bark();
      } else {
        System.out.println(dogs2[i]+"は見つかりませんでした");
      }
    }
  }
}
