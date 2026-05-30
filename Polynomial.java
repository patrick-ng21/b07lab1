import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Arrays;

public class Polynomial{
    double[] coefficients;
    int[] exponents;
    
    public Polynomial() {
    	coefficients = new double[] {0.0};
    	exponents = new int[] {0};
    }
    
    public Polynomial(double[] coefficients, int[] exponents) {
    	this.coefficients = coefficients;
    	this.exponents = exponents;
    }
    
    public Polynomial(File file) throws IOException {
    	BufferedReader buffer = new BufferedReader(new FileReader(file));
    	String line;
    	line = buffer.readLine();
    	String updated_line = line.replace("-", "+-");
    	String[] terms = updated_line.split("\\+");
    	double[] coefficients = new double[terms.length];
    	int[] exponents = new int[terms.length];
    	for (int i=0; i<terms.length; i++) {
    		if (terms[i].indexOf("x") == -1) {
    			coefficients[i] = Double.parseDouble(terms[i]);
    			exponents[i] = 0;
    		}
    		else {
    			String[] subterms = terms[i].split("x");
    			if (subterms[0].equals("")) {
    				coefficients[i] = 1;
    			}
    			else if (subterms[0].equals("-")) {
    				coefficients[i] = -1;
    			}
    			else {
    				double coefficient = Double.parseDouble(subterms[0]);
    				coefficients[i] = coefficient;
    			}
    			
    			if (subterms[1].equals("")) {
    				exponents[i] = 1;
    			}
    			else {
    				int exponent = Integer.parseInt(subterms[1]);
    				exponents[i] = exponent;
    			}
    		}
    	}
    	this.coefficients = coefficients;
    	this.exponents = exponents;
    }
    
    public Polynomial add(Polynomial poly) {
    	int[] sum_exponents = new int[this.exponents.length + poly.exponents.length];
    	double[] sum_coefficients = new double[this.coefficients.length + poly.coefficients.length];
    	int num_terms = 0;
    	for (int i=0; i<this.exponents.length; i++) {
    		sum_exponents[i] = this.exponents[i];
    		sum_coefficients[i] = this.coefficients[i];
    		num_terms++;
    	}
    	for (int i=0; i<poly.exponents.length; i++) {
    		int existed = 0;
    		int existed_index = -1;
    		for (int j=0; j<num_terms; j++) {
    			if (poly.exponents[i] == sum_exponents[j]) {
    				existed = 1;
    				existed_index = j;
    				break;
    			}
    		}
    		if (existed == 1) {
    			sum_coefficients[existed_index] += poly.coefficients[i];
    		}
    		else {
    			sum_exponents[num_terms] = poly.exponents[i];
    			sum_coefficients[num_terms] = poly.coefficients[i];
    			num_terms++;
    		}
    	}
    	Polynomial sum = new Polynomial(Arrays.copyOfRange(sum_coefficients, 0, num_terms), Arrays.copyOfRange(sum_exponents, 0, num_terms));
    	return sum;
    }
    
    public double evaluate(double x) {
    	double result = 0;
    	for (int i=0; i<coefficients.length; i++) {
    		result += coefficients[i] * Math.pow(x, exponents[i]);
    	}
    	return result;
    }
    
    public boolean hasRoot(double x) {
    	double result = this.evaluate(x);
    	return result == 0;
    }
    
    public int[] hasRedundance(int[] exponents) {
    	int[] redundant = new int[exponents.length];
    	int count_redundant = 0;
    	for (int i=0; i<exponents.length; i++) {
    		for (int j=i+1; j<exponents.length; j++) {
    			if (exponents[i] == exponents[j]) {
    				int existed = 0;
    				for (int k=0; k<redundant.length; k++) {
    					if (exponents[i] == redundant[k]) {
    						existed = 1;
    					}
    				}
    				if (existed == 1) {
    					break;
    				}
    				else {
    					redundant[count_redundant] = exponents[i];
    					count_redundant++;
    				}
    			}
    		}
    	}
    	return Arrays.copyOfRange(redundant, 0, count_redundant);
    }
    
    public Polynomial multiply(Polynomial poly) {
    	int[] product_exponents = new int[this.exponents.length * poly.exponents.length];
    	double[] product_coefficients = new double[this.coefficients.length * poly.coefficients.length];
    	int num_terms = 0;
    	for (int i=0; i<this.exponents.length; i++) {
    		for (int j=0; j<poly.exponents.length; j++) {
    			product_exponents[num_terms] = this.exponents[i] + poly.exponents[j];
    			product_coefficients[num_terms] = this.coefficients[i] * poly.coefficients[j];
    			num_terms++;
    		}
    	}
    	product_exponents = Arrays.copyOfRange(product_exponents, 0, num_terms);
    	product_coefficients = Arrays.copyOfRange(product_coefficients, 0, num_terms);
    	int[] redundant = hasRedundance(product_exponents);
    	if (redundant.length == 0) {
    		Polynomial product = new Polynomial(product_coefficients, product_exponents);
    		return product;
    	}
    	else {
    		int[] visited = new int[num_terms];
    		int[] exponents = new int[num_terms];
    		double[] coefficients = new double[num_terms];
    		int final_num_terms = 0;
    		for (int i=0; i<num_terms; i++) {
    			if (visited[i] != 1) {
    				int has_redundance = 0;
    				for (int j=0; j<redundant.length; j++) {
    					if (product_exponents[i] == redundant[j]) {
    						has_redundance = 1;
    						int redundant_index = -1;
    						for (int m=0; m<exponents.length; m++) {
    							if (exponents[m] == redundant[j]) {
    								redundant_index = m;
    							}
    						}
    						if (redundant_index != -1) {
    							coefficients[redundant_index] += product_coefficients[i];
    							visited[i] = 1;
    						}
    						else {
    							exponents[final_num_terms] = product_exponents[i];
    							coefficients[final_num_terms] = product_coefficients[i];
    							visited[i] = 1;
    							final_num_terms++;
    						}
    					}
    				}
    				if (has_redundance == 0){
    					exponents[final_num_terms] = product_exponents[i];
    					coefficients[final_num_terms] = product_coefficients[i];
    					visited[i] = 1;
    					final_num_terms++;
    				}
    			}
    		}
    		Polynomial product = new Polynomial(Arrays.copyOfRange(coefficients, 0, final_num_terms), Arrays.copyOfRange(exponents, 0, final_num_terms));
    		return product;
    	}
    }
    
    public void saveToFile(String file_name) throws IOException {
    	BufferedWriter buffer = new BufferedWriter(new FileWriter(file_name));
    	String poly = "";
    	for (int i=0; i<coefficients.length; i++) {
    		if ((coefficients[i] != 1 && coefficients[i] != -1) && exponents[i] != 0) {
    			if (coefficients[i] < 0) {
    			    poly += Double.toString(coefficients[i]) + "x" + Integer.toString(exponents[i]);
    			}
    			else {
    				poly += "+" + Double.toString(coefficients[i]) + "x" + Integer.toString(exponents[i]);
    			}
    		}
    		else if (coefficients[i] != 1 && coefficients[i] != -1) {
    			if (coefficients[i] < 0) {
    				poly += Double.toString(coefficients[i]);
    			}
    			else {
    				poly += "+" + Double.toString(coefficients[i]);
    			}
    		}
    		else if (exponents[i] != 0) {
    			if (coefficients[i] == 1) {
    				poly += "+" + "x" + Integer.toString(exponents[i]);
    			}
    			else {
    				poly += "-" + "x" + Integer.toString(exponents[i]);
    			}
    		}
    		else {
    			poly += "+1";
    		}
    	}
    	buffer.write(poly, 0, poly.length());
    	buffer.close();
    }
}