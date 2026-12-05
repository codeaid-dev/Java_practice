public class Main {
  public static void main(String[] args) {
    DogShelter ds = new DogShelter();
    String[] dogs = {"Jiro", "Taro", "Goro", "Pochi"};
    for (int i=0; i<dogs.length; i++) {
      if (ds.addDog(new Dog(dogs[i]))) {
        IO.println((i+1)+"匹目追加しました");
      } else {
        IO.println("シェルターが満員です");
      }
    }
    ds.allBark();
  }
}
