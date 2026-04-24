/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exemplo.pkgenum;

/**
 *
 * @author Admin
 */
public class EXEMPLOENUM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        enum StatusPedido {
    PREPARANDO, 
    SAIU_PARA_ENTREGA, 
    ENTREGUE
}

// 2. A classe que contém a lógica
class Restaurante {
    
    // Método que usa o switch case com o Enum
    public void verificarProgresso(StatusPedido status) {
        System.out.print("Status atual: ");
        
        switch (status) {
            case PREPARANDO -> System.out.println("O chef está cozinhando seu pedido.");
            case SAIU_PARA_ENTREGA -> System.out.println("O entregador já está a caminho!");
            case ENTREGUE -> System.out.println("Bom apetite! O pedido chegou.");
        }
    }
}

// 3. A classe Main para rodar o programa

        Restaurante meuApp = new Restaurante();

        // Criamos uma variável do tipo do Enum
        StatusPedido meuPedido = StatusPedido.SAIU_PARA_ENTREGA;

        // Passamos essa variável para o método
        meuApp.verificarProgresso(meuPedido);
        
        // Exemplo de como mudar o status
        meuPedido = StatusPedido.ENTREGUE;
        meuApp.verificarProgresso(meuPedido);
    }
}
    
    
}
