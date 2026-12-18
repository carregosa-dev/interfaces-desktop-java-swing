
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class LojaTela {
    
    public static void main(String[] args){
        JFrame janela = new JFrame();
        janela.setSize(300, 200);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new FlowLayout());
        
        JLabel rotulo = new JLabel();
        rotulo.setText("Valor da venda: ");
        janela.add(rotulo);
        
        JTextField campo = new JTextField(10);
        janela.add(campo);
        
        JButton botao = new JButton();
        botao.setText("Calcular");
        janela.add(botao);
        
        botao.addActionListener(new AcaoBotao(campo));
        
        janela.setVisible(true);
        
    }
    
}
