package ImcTela;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author Pichau
 */
class BotaoCalcular implements ActionListener {
    
    private JTextField campoNome;
    private JTextField campoPeso;
    private JTextField campoAltura;
    
    public BotaoCalcular(JTextField campoNome, JTextField campoPeso, JTextField campoAltura) {
        this.campoNome = campoNome;
        this.campoPeso = campoPeso;
        this.campoAltura = campoAltura;
    }
        
    @Override
    public void actionPerformed(ActionEvent e) {
        String nome = campoNome.getText();
        double peso = Double.parseDouble(campoPeso.getText());
        double altura = Double.parseDouble(campoAltura.getText());
        String mensagem;
        
        // Cálculo
        double imc = peso / (altura * altura);
        if (imc < 18.5) {
            mensagem = nome + ", você está abaixo do peso.\nPrecisa de uma dieta para ganhar massa.";
        } else if (imc < 25.0) {
            mensagem = nome + ", você está com o peso normal!\nContinue mantendo hábitos saudáveis.";
        } else if (imc < 30.0) {
            mensagem = nome + ", você está com sobrepeso.\nPrecisa de uma dieta para emagrecer.";
        } else {
            mensagem = nome + ", você está com obesidade.\nPrecisa procurar um médico e praticar exercícios.";
        }
        
        JOptionPane.showMessageDialog(null, mensagem);
    }
     
}
