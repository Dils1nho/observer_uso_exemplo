package observer_uso_exemplo;

public class Clientes implements Assinantes {

    private String nome;

    public Clientes(String nome) {
        this.nome = nome;
    }

    @Override
    public void update(Produto publisher) {
        if (publisher.getPromocao()) {
            System.out.println(nome + ": O produto '" + publisher.getNome() + 
                               "' está em promoção! Preço atual: R$ " + publisher.getPreco());
        } else {
            System.out.println(nome + ": O produto '" + publisher.getNome() + 
                               "' está com preço normal: R$ " + publisher.getPreco());
        }
    }
}

