package unitins.br;

public class No<T extends Comparable<T>> {

    T chave;
    PerfilEleitor[] registros;
    int qtdRegistros; 
    int capacidade;
    
    No<T> esquerda;
    No<T> direita;
    int altura;

    public No(T chave, int capacidadeInicial) {
        this.chave = chave;
        this.capacidade = capacidadeInicial;
        this.registros = new PerfilEleitor[capacidade];
        this.qtdRegistros = 0;
        this.esquerda = null;
        this.direita = null;
        this.altura = 0;
    }

    public void adicionarRegistro(PerfilEleitor registro) {
        if (qtdRegistros >= capacidade) {
            int novaCapacidade = capacidade * 2;
            PerfilEleitor[] novoArray = new PerfilEleitor[novaCapacidade];
            
            System.arraycopy(registros, 0, novoArray, 0, qtdRegistros);
            
            registros = novoArray;
            capacidade = novaCapacidade;
        }
        
        registros[qtdRegistros++] = registro;
    }
}