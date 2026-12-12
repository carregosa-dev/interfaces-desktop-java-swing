import javax.swing.JOptionPane;

public class Main {
    
    public static void main(String[] args){
        
        double peso;
        double altura;
        double imc;
        String nome;
        String mensagem;
        
        // janelas iniciais
        JOptionPane.showMessageDialog(null, "Olá\nVamos calcular a melhor dieta para você!!");
        
        nome   = JOptionPane.showInputDialog("Digite seu nome: ");
        peso   = Double.parseDouble(JOptionPane.showInputDialog("Informe seu peso em Kg:"));
        altura = Double.parseDouble(JOptionPane.showInputDialog("Informe sua altura em cm:"));
        
        // Cálculo
        imc    = peso / (altura/100 * altura/100);
        if (imc < 18.5) {
            mensagem = nome + ", você está abaixo do peso.\nPrecisa de uma dieta para ganhar massa.";
        } else if (imc < 25.0) {
            mensagem = nome + ", você está com o peso normal!\nContinue mantendo hábitos saudáveis.";
        } else if (imc < 30.0) {
            mensagem = nome + ", você está com sobrepeso.\nPrecisa de uma dieta para emagrecer.";
        } else {
            mensagem = nome + ", você está com obesidade.\nPrecisa procurar um médico e praticar exercícios.";
        }

        
        // Mensagem final
        JOptionPane.showMessageDialog(null, mensagem);
        
    }
    
}
