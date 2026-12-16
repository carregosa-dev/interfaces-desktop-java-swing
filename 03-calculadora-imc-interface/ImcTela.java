package ImcTela;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author Pichau
 */
public class ImcTela {
    
    public static void main(String[] args) {
        
        JFrame janela = new JFrame();
        janela.setSize(320,250);
        janela.setTitle("Calculadore IMC!");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new FlowLayout());
        
        JOptionPane.showMessageDialog(null, "Olá\nVamos calcular a melhor dieta para você!!");
        
        // Criar label
        JLabel rotuloNome = new JLabel();
        JLabel rotuloPeso = new JLabel();
        JLabel rotuloAltura = new JLabel();
        
         // Criando campo de entrada
        rotuloNome.setText("Digite seu nome: ");
        janela.add(rotuloNome);
        JTextField campoNome = new JTextField(10);
        janela.add(campoNome);
        
        rotuloPeso.setText("Informe seu peso em Kg: ");
        janela.add(rotuloPeso);
        JTextField campoPeso = new JTextField(10);
        janela.add(campoPeso);
        
        rotuloAltura.setText("Informe sua altura em cm: ");
        janela.add(rotuloAltura);
        JTextField campoAltura = new JTextField(10);
        janela.add(campoAltura); 
        
        JButton botao = new JButton();
        botao.setText("Calcular");
        janela.add(botao);
        
        botao.addActionListener(new BotaoCalcular(campoNome, campoPeso, campoAltura));
        
        janela.setVisible(true);
        
    }
    
}
