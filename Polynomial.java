public class Polynomial{
    double[] coefficients;
    
    public Polynomial() {
    	coefficients = new double[] {0.0};
    }
    
    public Polynomial(double[] coefficients) {
    	this.coefficients = coefficients;
    }
    
    public Polynomial add(Polynomial poly) {
    	for (int i=0; i<this.coefficients.length; i++) {
    		poly.coefficients[i] += this.coefficients[i];
    	}
    	return poly;
    }
    
    public double evaluate(double x) {
    	double result = 0;
    	for (int i=0; i<coefficients.length; i++) {
    		result += coefficients[i] * Math.pow(x, i);
    	}
    	return result;
    }
    
    public boolean hasRoot(double x) {
    	double result = this.evaluate(x);
    	return result == 0;
    }
}