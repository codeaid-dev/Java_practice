void main() {
  int[][] scores = {
      {70, 125, 5},
      {214, 7, 85}
  };
  String result = "";
  for (int i = 0; i < scores.length; i++) {
    for (int j = 0; j < scores[i].length; j++) {
      result += scores[i][j] + "\t";
      // IO.print(scores[i][j] + "\t");
    }
    result += "\n";
    // IO.println();
  }
  IO.println(result.trim());
}
