package janelajava;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
public class JanelaJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        JFrame janela = new JFrame();
        janela.setSize(300,200);
        janela.setTitle("Minha primeira janela!");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new FlowLayout());
        
        // Criar label
        JLabel rotulo = new JLabel();
        rotulo.setText("Digite seu nome: ");
        janela.add(rotulo);
        
        // Criando campo de entrada
        JTextField campo = new JTextField(10);
        janela.add(campo);
        
        // Criar um botão
        JButton botao = new JButton();
        botao.setText("Clique aqui!");
        janela.add(botao);
        
        botao.addActionListener(new AcaoBotao(campo));
        
        janela.setVisible(true);
    }
    
}
