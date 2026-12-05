import java.text.SimpleDateFormat;
import java.util.Date;

void main() {
  SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
  String time = sdf.format(new Date());
  IO.println("現在時刻: " + time);
}
