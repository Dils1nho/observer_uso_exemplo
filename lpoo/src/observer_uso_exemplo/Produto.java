package observer_uso_exemplo;

import java.util.ArrayList;
import java.util.List;

public class Produto {

    private List<Assinantes> subscribers;
    private float precoOriginal;
    private float precoAtual;
    private boolean promocao;
    private String nome;

    public Produto(String nome, float precoOriginal) {
        this.nome = nome;
        this.precoOriginal = precoOriginal;
        this.precoAtual = precoOriginal;
        this.promocao = false;
        this.subscribers = new ArrayList<>();
    }

    public void subscribe(Assinantes s) {
        subscribers.add(s);
    }

    public void unsubscribe(Assinantes s) {
        subscribers.remove(s);
    }
    public void notifySubscribers() {
    	for(int i = 0; i < subscribers.size(); i++) {
    		subscribers.get(i).update(this);
    	}
    }

    public void mainBusinessLogic(boolean isBlackFriday) {
        if (isBlackFriday) {
            this.precoAtual = this.precoOriginal * 0.5f;
            this.promocao = true;
        } else {
            this.precoAtual = this.precoOriginal;
            this.promocao = false;
        }
        notifySubscribers();
    }

    public float getPreco() {
        return this.precoAtual;
    }

    public boolean getPromocao() {
        return this.promocao;
    }

    public String getNome() {
        return this.nome;
    }
}
