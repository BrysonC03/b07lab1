import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Polynomial{
    double[] coefficient;
    int[] exponents;

    public Polynomial() {
        coefficient = new double[0];
        exponents = new int[0];
    }

    public Polynomial(double[] input, int[] exponentInput) {
        int count = 0;

        for (int i = 0; i < input.length; i++) {
            if (input[i] != 0) {
                count++;
            }
        }

        coefficient = new double[count];
        exponents = new int[count];

        int index = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] != 0) {
                coefficient[index] = input[i];
                exponents[index] = exponentInput[i];
                index++;
            }
        }
    }
    
    public Polynomial(File file) throws FileNotFoundException {
        Scanner scanner = new Scanner(file);
        String line = scanner.nextLine();
        scanner.close();

        Polynomial parsed = parsePolynomial(line);
        this.coefficient = parsed.coefficient;
        this.exponents = parsed.exponents;
    }

    private static Polynomial parsePolynomial(String line) {
        line = line.replace("-", "+-");

        if (line.startsWith("+")) {
            line = line.substring(1);
        }

        String[] terms = line.split("\\+");

        double[] tempCoeff = new double[terms.length];
        int[] tempExp = new int[terms.length];

        for (int i = 0; i < terms.length; i++) {
            String term = terms[i];

            if (term.contains("x")) {
                String[] parts = term.split("x");

                if (parts[0].equals("")) {
                    tempCoeff[i] = 1;
                } else if (parts[0].equals("-")) {
                    tempCoeff[i] = -1;
                } else {
                    tempCoeff[i] = Double.parseDouble(parts[0]);
                }

                if (parts.length > 1 && !parts[1].equals("")) {
                    tempExp[i] = Integer.parseInt(parts[1]);
                } else {
                    tempExp[i] = 1;
                }
            } else {
                tempCoeff[i] = Double.parseDouble(term);
                tempExp[i] = 0;
            }
        }

        return new Polynomial(tempCoeff, tempExp);
    }
    
    class Combine 
    {
        int exp;
        double coef;

        Combine(int a, double b)
        {
            this.exp = a;
            this.coef = b;
        }
    }

    public Polynomial add(Polynomial input)
    {

        ArrayList<Combine> adding = new ArrayList<>();
        for(int i=0; i<this.coefficient.length; i++)
        {
            adding.add(new Combine(this.exponents[i], this.coefficient[i]));
        }
        for(int i=0; i<input.coefficient.length; i++)
        {
            adding.add(new Combine(input.exponents[i], input.coefficient[i]));
        }

        Collections.sort(adding, Comparator.comparingInt(c -> c.exp));


        ArrayList<Combine> mergedPoly = new ArrayList<>();
        int n=0;
        if (adding.size() == 0) {
            return new Polynomial();
        }
        int currentExp = adding.get(n).exp;
        double calculateCoeff = adding.get(n).coef;
        while(n<adding.size())
        {
            currentExp = adding.get(n).exp;
            calculateCoeff = adding.get(n).coef;
            n++;
            while((n<adding.size()) && (currentExp == adding.get(n).exp))
            {
                calculateCoeff += adding.get(n).coef;
                n++;
            }

            if (calculateCoeff != 0) {
                mergedPoly.add(new Combine(currentExp, calculateCoeff));
            }
        }

        double[] finalCoeff = new double[mergedPoly.size()];
        int[] finalExp = new int[mergedPoly.size()];
        for (int i=0; i<mergedPoly.size(); i++)
        {
            finalCoeff[i] = mergedPoly.get(i).coef;
            finalExp[i] = mergedPoly.get(i).exp;
        }

        return new Polynomial(finalCoeff, finalExp);
    }

    public double evaluate(double input)
    {
        double calculate = 0;
        for (int i=0; i<this.coefficient.length; i++)
        {
            calculate += this.coefficient[i] * Math.pow(input, this.exponents[i]);
        }
        return calculate;
    }

    public boolean hasRoot(double input)
    {
        double result = evaluate(input);
        if (result == 0)
        {
            return true;
        } else {
            return false;
        }
    }

    public Polynomial multiply(Polynomial input)
    {
        int maximumLength = this.coefficient.length * input.coefficient.length;
        int index = 0;
        double[] newCoefficient = new double[maximumLength];
        int[] newExponent = new int[maximumLength];
        for (int i=0; i<this.coefficient.length; i++)
        {
            for (int j=0; j<input.coefficient.length; j++)
            {
                newCoefficient[index] = this.coefficient[i] * input.coefficient[j];
                newExponent[index] = this.exponents[i] + input.exponents[j];
                index++;
            }
        }



        ArrayList<Combine> finalPoly = new ArrayList<>();
        for (int i=0; i<newCoefficient.length; i++)
        {
            finalPoly.add(new Combine(newExponent[i], newCoefficient[i]));
        }
        Collections.sort(finalPoly, Comparator.comparingInt(c -> c.exp));



        ArrayList<Combine> mergedPoly = new ArrayList<>();
        int i=0;
        if (finalPoly.size() == 0) {
            return new Polynomial();
        }
        int currentExp = finalPoly.get(i).exp;
        double calculateCoeff = finalPoly.get(i).coef;
        while(i<finalPoly.size())
        {
            currentExp = finalPoly.get(i).exp;
            calculateCoeff = finalPoly.get(i).coef;
            i++;
            while((i<finalPoly.size()) && (currentExp == finalPoly.get(i).exp))
            {
                calculateCoeff += finalPoly.get(i).coef;
                i++;
            }

            if (calculateCoeff != 0) {
                mergedPoly.add(new Combine(currentExp, calculateCoeff));
            }
        }
        

        double[] finalCoeff = new double[mergedPoly.size()];
        int[] finalExp = new int[mergedPoly.size()];
        for(int n=0; n<mergedPoly.size(); n++)
        {
            finalCoeff[n] = mergedPoly.get(n).coef;
            finalExp[n] = mergedPoly.get(n).exp;
        }


        return new Polynomial(finalCoeff, finalExp);

    }



    public void saveToFile(String fileName)
    {
        StringBuilder newString = new StringBuilder();

        for (int i=0; i<this.coefficient.length; i++)
        {

            if (this.coefficient[i] == 0)
            {
                continue;
            }

            if (newString.length() > 0 && this.coefficient[i] > 0)
            {
                newString.append("+");
            }

            if (this.exponents[i] != 0)
            {
                newString.append(this.coefficient[i]).append("x").append(this.exponents[i]);
            } else if (this.exponents[i] == 0) {
                newString.append(this.coefficient[i]);
            }
        }
        
        if (newString.length() == 0) {
            newString.append("0");
        }

        try{
            FileWriter writer = new FileWriter(fileName);
            writer.write(newString.toString());
            writer.close();
        } catch (IOException e)
        {
            e.printStackTrace();
        }

    }


}