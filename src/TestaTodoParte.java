import java.util.Date;

public class TestaTodoParte {
    public static void main(String[] arg){
        // Cliente é independente do pedido
        Cliente cl1 = new Cliente(100,"Rafael","123","Rua 10");

        Pedido ped1 = new Pedido(1, new Date(), cl1);

        System.out.println(ped1.toString());

        Produto prod1 = new Produto(1, "Teclado", "Teclado Gamer", 200);
        Produto prod2 = new Produto(2, "Monitor", "Monitor Gamer", 800);

        ped1.adicionaItemPedido(1, 3, prod1);
        ped1.adicionaItemPedido(2, 2, prod2);

        System.out.println(ped1.toString());
    }
}
