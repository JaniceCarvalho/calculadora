package pkg0816_calculadora;

public class Calculadora {
    // variaveis membro
    private float N1,N2;
 
    
    
    // método construtor
    public Calculadora(float v1, float v2){
        this.N1=v1;
        this.N2=v2;
    }
    
    // setters e getters
    /**
     * @return the N1
     */
    public float getN1() {
        return N1;
    }

    /**
     * @param N1 the N1 to set
     */
    public void setN1(float N1) {
        this.N1 = N1;
    }

    /**
     * @return the N2
     */
    public float getN2() {
        return N2;
    }

    /**
     * @param N2 the N2 to set
     */
    public void setN2(float N2) {
        this.N2 = N2;
    }
    
    // metodos: soma, substração, multiplicação, divisão
    public float Somar(){
        return(N1+N2);
    }
    public float Subtrair(){
        return(N1-N2);
    }
    public float Multiplicar(){
        return(N1*N2);
    }
    public float Dividir(){
        return(N1/N2);
    }
    
    
    
    
}
