package pedido_de_compra.service; // deixa igual ao teu pacote!

import java.util.List;
import pedido_de_compra.model.PedidoCompra;
import pedido_de_compra.repository.PedidoCompraRepository;

public class PedidoCompraService {


    private pedido_de_compraRepository repository = new PedidoCompraRepository();

    public void salvarPedido(PedidoCompra pedido) {
        repository.salvar(pedido);
    }

    public List<PedidoCompra> listarPedidos() {
        return repository.listarTodos();
    }

    public PedidoCompra buscarPorId(int id) {
        return repository.buscarPorId(id);
    }


    public void atualizarPedido(PedidoCompra pedidoAtualizado) {
        repository.atualizar(pedidoAtualizado);
    }
}

