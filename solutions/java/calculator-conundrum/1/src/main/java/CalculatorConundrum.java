class CalculatorConundrum {
    public String calculate(int operand1, int operand2, String operation) throws IllegalArgumentException {
           int result = 0;
        
            if(operation == null){
                throw new IllegalArgumentException("Operation cannot be null");
            }
            if(operation.equals("")){
                throw new IllegalArgumentException("Operation cannot be empty"); 
            }
            if(!operation.equals("+") && !operation.equals("*") && !operation.equals("/")){
                throw new IllegalOperationException("Operation '"+operation+"' does not exist");
            }
    
            else {

                try{
                 switch(operation){
                    case "+":
                        result = operand1 + operand2;
                        break;
                    case "-":
                        result = operand1 - operand2;
                        break;
                    case "/":
                        result = operand1 / operand2;
                        break;
                    case "*":
                        result = operand1 * operand2;
                        break;
                    default:
                        return "No operation";
                } 
                }catch(ArithmeticException ae){
                    throw new IllegalOperationException("Division by zero is not allowed",ae);
                }
            }
        
        return operand1 +" "+ operation +" "+ operand2 +" "+"= "+result;
    }
}
class IllegalArgumentException extends RuntimeException {
    IllegalArgumentException(String message){
        super(message);
    }
    IllegalArgumentException(String message, Throwable cause){
        super(message, cause);
    }
}
