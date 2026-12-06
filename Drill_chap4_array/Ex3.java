void main() {
  int[] data = new int[5];
  for (int i = 0; i < data.length; i++) {
    data[i] = i*2+2;
  }
  IO.println(java.util.Arrays.toString(data));
}
