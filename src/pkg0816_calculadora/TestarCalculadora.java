package pkg0816_calculadora;

import javax.swing.JOptionPane;

public class TestarCalculadora {

    public static void main(String[] args) {
        String[] Opcoes={"Somar","Subtrair","Multiplicar","Dividir","Sair"};
        float N1, N2;
        int Escolha=0;

            do{
   
                Escolha=JOptionPane.showOptionDialog
                (null, "Selecione a sua opção", 
                "CALCULADORA", JOptionPane.YES_NO_OPTION, 
                JOptionPane.PLAIN_MESSAGE, null, Opcoes, null);

                if(Escolha==4) break;
                
                N1=(Float.parseFloat(JOptionPane.showInputDialog(null, "Digite o primeiro número")));
                N2=(Float.parseFloat(JOptionPane.showInputDialog(null, "Digite o segundo número")));
                
                // criar o objeto
                var C=new Calculadora(N1, N2);
                
                if (Escolha==0){
                JOptionPane.showMessageDialog(null, N1+" + "+N2+" = "+C.Somar(),"CALCULADORA",JOptionPane.INFORMATION_MESSAGE);
                }
                if (Escolha==1){
                JOptionPane.showMessageDialog(null, N1+" - "+N2+" = "+C.Subtrair(),"CALCULADORA",JOptionPane.INFORMATION_MESSAGE);
                }
                if (Escolha==2){
                JOptionPane.showMessageDialog(null, N1+" * "+N2+" = "+C.Multiplicar(),"CALCULADORA",JOptionPane.INFORMATION_MESSAGE);
                }
                if (Escolha==3){
                JOptionPane.showMessageDialog(null, N1+" / "+N2+" = "+C.Dividir(),"CALCULADORA",JOptionPane.INFORMATION_MESSAGE);
                }
            }while(Escolha!=4);
    }    
}