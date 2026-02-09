import fractal.Fractal;
import fractal.FractalView;
import koch.Koch;
import mountain.Point;
import mountain.triangleGenerator;

public class FractalApplication {
	public static void main(String[] args) {
		Fractal[] fractals = new Fractal[2];
		//fractals[0] = new Koch(300);
		fractals[0] = new Koch(300);
		fractals[1] = new triangleGenerator(new Point(100, 400), new Point(200, 100), new Point(500, 500));


	    new FractalView(fractals, "Fraktaler", 600, 600);
	}

}
