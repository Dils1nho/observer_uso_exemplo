package observer_uso_exemplo;

public class Main {
    public static void main(String[] args) {
        Produto p = new Produto("Sorvete de Coco Queimado", 20.0f);

        Clientes c1 = new Clientes("Joao");
        Clientes c2 = new Clientes("Maria");

        p.subscribe(c1);
        p.subscribe(c2);

        p.unsubscribe(c2);

        p.mainBusinessLogic(true);

        
        p.mainBusinessLogic(false);
    }
}

