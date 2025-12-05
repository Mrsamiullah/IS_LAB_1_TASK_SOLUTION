import java.util.Random;
public class Main { 
     double Initial_Learning = 0.1;
     int Max_Loops = 100;    
   
    double weight1;
    double weight2; 
    double bias;
    private final Random random = new Random();

   
    public Main() { 
        this.weight1 = random.nextDouble() ;
        this.weight2 = random.nextDouble() ;
        this.bias = random.nextDouble();
        
        System.out.printf("--- Initial Parameters ---%n");
        System.out.printf("W1: %.4f, W2: %.4f, Bias: %.4f%n", weight1, weight2, bias);
        System.out.println("--------------------------");
    }

    
    public int predict(double x1, double x2) {
        double y = x1 * weight1 + x2 * weight2 + bias;
        
        return y > 0 ? 1 : -1;
    }

 
    public void train(double[][] inputs, int[] desiredOutputs) {
        int numExamples = inputs.length;
        int lastLoop = Max_Loops;
        
        for (int iteration = 1; iteration <= Max_Loops; iteration++) {
            boolean allCorrect = true;
            int totalErrors = 0;

            for (int i = 0; i < numExamples; i++) {
                double x1 = inputs[i][0];
                double x2 = inputs[i][1];
                int desired = desiredOutputs[i]; 

                int actual = predict(x1, x2);
        
                int error = desired - actual; 
                
                if (error != 0) {
                    allCorrect = false;
                    totalErrors++;

                   
                    weight1 = weight1 + Initial_Learning * error * x1;
                    weight2 = weight2 + Initial_Learning * error * x2;
                    
                    bias = bias + Initial_Learning * error;
                }
            }

            System.out.printf("loop %4d: TOTALErrors = %2d | W1=%.4f, W2=%.4f, B=%.4f%n", 
                              iteration, totalErrors, weight1, weight2, bias);

    
            if (allCorrect) {
                lastLoop = iteration;
                System.out.printf("%n--- PREDICTION REACHED ---%n");
                System.out.printf("Training finished successfully in %d loops.%n", iteration);
                break; 
            }
            lastLoop = iteration;
        }
        
       
       
    }
    
   
    private boolean isFullyCorrect(double[][] inputs, int[] desiredOutputs) {
        for (int i = 0; i < inputs.length; i++) {
            if (predict(inputs[i][0], inputs[i][1]) != desiredOutputs[i]) {
                return false;
            }
        }
        return true;
    }

   
    public static void main(String[] args) {
        
        double[][] trainingInputs = {
        
            {0.21835, 0.81884}, {0.14115, 0.83535}, {0.37022, 0.81110}, {0.31565, 0.83101}, 
            {0.36484, 0.85180}, {0.46111, 0.82518}, {0.55223, 0.83449}, {0.16975, 0.84049}, 
            {0.49187, 0.80889},{0.14913, 0.77104}, {0.18474, 0.62790}, {0.08838, 0.62068}, {0.098166, 0.79092}
        };

     
        int[] trainingOutputs = {
            1, 1, 1, 1, 1, 1, 1, 1, 1, -1, -1, -1, -1             
        };
        Main perceptron = new Main();
           perceptron.train(trainingInputs, trainingOutputs);
        System.out.printf("%n--- Classifier on Training Data ---%n");
        for (int i = 0; i < trainingInputs.length; i++) {
            double x1 = trainingInputs[i][0];
            double x2 = trainingInputs[i][1];
            int desired = trainingOutputs[i];
            int predicted = perceptron.predict(x1, x2);
            String status = (predicted == desired) ? "CORRECT" : "INCORRECT";

            System.out.printf("Input (%.5f, %.5f) | Desired: %2d | Predicted: %2d | Status: %s%n",
                              x1, x2, desired, predicted, status);
        }
    }
}