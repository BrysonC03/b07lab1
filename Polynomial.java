class Polynomial {
	double[] coefficients; 
	
	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		for (int i=0; i<coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
		}
	}
	
	public Polynomial() {
		this.coefficients = new double[1];
		this.coefficients[0] = 0;
	}
	
	public Polynomial add(Polynomial p) {
		int length = 0;
		if (this.coefficients.length > p.coefficients.length)
		{
			length = this.coefficients.length;
		} else {
			length = p.coefficients.length;
		}
		
		Polynomial result = new Polynomial(new double [length]);
		for(int i=0; i<length; i++) {
			if (i < this.coefficients.length) {
				result.coefficients[i] += this.coefficients[i];
			}
			if (i < p.coefficients.length) {
				result.coefficients[i] += p.coefficients[i];
			}
		}
		return result;
	}
	
	public double evaluate(double x) {
		double result = 0;
		for(int i=0; i<this.coefficients.length; i++) {
			result += this.coefficients[i] * Math.pow(x, i);
		}
		return result;
	}
	
	public boolean hasRoot(double x) {
		
		double value = this.evaluate(x);
		if (value == 0) {
			return true;
		} else {
			return false;
		}
	}

}