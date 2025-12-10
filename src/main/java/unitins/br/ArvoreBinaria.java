package unitins.br;

public class ArvoreBinaria implements ArvoreBinariaADT<Integer> {

    private No<Integer> raiz;
    private int tamanho;
    private int totalRegistros; 

    public ArvoreBinaria() {
        this.raiz = null;
        this.tamanho = 0;
        this.totalRegistros = 0;
    }

    @Override
    public void inserir(Integer chave, PerfilEleitor registro) {
        raiz = inserirRecursivo(raiz, chave, registro);
    }

    @Override
    public PerfilEleitor[] buscar(Integer chave) {
        No<Integer> no = buscarNo(raiz, chave);
        if (no == null) {
            return new PerfilEleitor[0];
        }
        
        PerfilEleitor[] resultado = new PerfilEleitor[no.qtdRegistros];
        System.arraycopy(no.registros, 0, resultado, 0, no.qtdRegistros);
        return resultado;
    }

    @Override
    public boolean contem(Integer chave) {
        return buscarNo(raiz, chave) != null;
    }

    @Override
    public int tamanho() {
        return tamanho;
    }

    @Override
    public int totalRegistros() {
        return totalRegistros;
    }

    @Override
    public boolean estaVazia() {
        return raiz == null;
    }

    @Override
    public int altura() {
        return altura(raiz);
    }

    @Override
    public Integer[] emOrdem() {
        return new Integer[0];
    }

    @Override
    public void limpar() {
        raiz = null;
        tamanho = 0;
        totalRegistros = 0;
    }


    private No<Integer> inserirRecursivo(No<Integer> no, Integer chave, PerfilEleitor registro) {
        if (no == null) {
            tamanho++;
            totalRegistros++;
            No<Integer> novo = new No<>(chave, 10);
            novo.adicionarRegistro(registro);
            return novo;
        }

        int comparacao = chave.compareTo(no.chave);

        if (comparacao < 0) {
            no.esquerda = inserirRecursivo(no.esquerda, chave, registro);
        } else if (comparacao > 0) {
            no.direita = inserirRecursivo(no.direita, chave, registro);
        } else {
            no.adicionarRegistro(registro);
            totalRegistros++;
            return no;
        }

        atualizarAltura(no);

        return balancear(no);
    }

    private No<Integer> buscarNo(No<Integer> no, Integer chave) {
        if (no == null) return null;

        int comparacao = chave.compareTo(no.chave);
        
        if (comparacao == 0) return no;
        if (comparacao < 0)  return buscarNo(no.esquerda, chave);
        else                 return buscarNo(no.direita, chave);
    }

    private int altura(No<Integer> no) {
        return (no == null) ? -1 : no.altura;
    }

    private void atualizarAltura(No<Integer> no) {
        no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));
    }

    private int fatorBalanco(No<Integer> no) {
        if (no == null) return 0;
        return altura(no.direita) - altura(no.esquerda);
    }

    private No<Integer> balancear(No<Integer> no) {
        int fb = fatorBalanco(no);

        if (fb < -1) {
            if (fatorBalanco(no.esquerda) > 0) {
                no.esquerda = rotacaoEsquerda(no.esquerda);
            }
            return rotacaoDireita(no);
        }

        // Desbalanceado para a direita
        if (fb > 1) {
            if (fatorBalanco(no.direita) < 0) {
                no.direita = rotacaoDireita(no.direita);
            }
            return rotacaoEsquerda(no);
        }

        return no;
    }

    private No<Integer> rotacaoDireita(No<Integer> y) {
        No<Integer> x = y.esquerda;
        No<Integer> T2 = x.direita;

        x.direita = y;
        y.esquerda = T2;

        atualizarAltura(y);
        atualizarAltura(x);

        return x;
    }

    private No<Integer> rotacaoEsquerda(No<Integer> x) {
        No<Integer> y = x.direita;
        No<Integer> T2 = y.esquerda;

        y.esquerda = x;
        x.direita = T2;

        atualizarAltura(x);
        atualizarAltura(y);

        return y;
    }
}