package streampractice;

import java.util.Arrays;

public class DoubletoCelsius {

	public static void main(String[] args) {
		// From double values find distinct >30.0,skip 1st one, limit 3,
//		convert to strings with 0 degree C suffix and collect to array
		
		double[] temps= {28.5,31.2,35.0,33.8,31.2,36.5,38.0,40.1};
		String[] result=Arrays.stream(temps)
			  .distinct()
			  .filter(t->t>30.0)
			  .skip(1)
			  .limit(3)
			  .mapToObj(t->t+"°C")
			  .toArray(String[]::new);
		
		System.out.println(Arrays.toString(result));
	}

}
