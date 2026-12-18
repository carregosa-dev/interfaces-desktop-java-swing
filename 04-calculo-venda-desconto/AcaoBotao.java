import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

class AcaoBotao implements ActionListener {
    
    private JTextField campoValor;
    
    public AcaoBotao(JTextField campoValor) {
        this.campoValor = campoValor;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        double valorVenda = Double.parseDouble(campoValor.getText());
        double valorTotal = valorVenda;
       
        if (valorVenda > 500) {
            String textoDesconto = JOptionPane.showInputDialog("Informe o percentual de desconto:");
            double percentual = Double.parseDouble(textoDesconto);
            
            double desconto = valorVenda * (percentual / 100.0);
            valorTotal = valorVenda - desconto;
        }

        JOptionPane.showMessageDialog(null, String.format("Valor total: R$ %.2f", valorTotal));
        
    }
}
