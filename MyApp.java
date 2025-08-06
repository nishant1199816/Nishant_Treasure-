import com.example.car.*;

public class MyApp {
    public static void main(String [] args){
        Car mycar= new Car("tesla", "2025");
        Engine myEngine= new Engine(2000);

        mycar.DisplayInfo();
        myEngine.start();
    }
}
