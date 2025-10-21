public class CatalogoProdutos {

    static class Produto {
        int codigo;
        String nome;

        public Produto(int codigo, String nome) {
            this.codigo = codigo;
            this.nome = nome;
        }

        @Override
        public String toString() {
            return "Código: " + codigo + ", Nome: " + nome;
        }
    }

    static class No {
        Produto produto;
        No esquerda;
        No direita;

        public No(Produto produto) {
            this.produto = produto;
            this.esquerda = null;
            this.direita = null;
        }
    }

    static class ArvoreProdutos {
        private No raiz;

        public void inserir(Produto produto) {
            raiz = inserirRecursivo(raiz, produto);
        }

        private No inserirRecursivo(No atual, Produto produto) {
            if (atual == null) {
                return new No(produto);
            }

            if (produto.codigo < atual.produto.codigo) {
                atual.esquerda = inserirRecursivo(atual.esquerda, produto);
            } else if (produto.codigo > atual.produto.codigo) {
                atual.direita = inserirRecursivo(atual.direita, produto);
            } else {
                System.out.println("Produto com código já existente: " + produto.codigo);
            }

            return atual;
        }

        public Produto buscar(int codigo) {
            return buscarRecursivo(raiz, codigo);
        }

        private Produto buscarRecursivo(No atual, int codigo) {
            if (atual == null) return null;

            if (codigo == atual.produto.codigo) {
                return atual.produto;
            } else if (codigo < atual.produto.codigo) {
                return buscarRecursivo(atual.esquerda, codigo);
            } else {
                return buscarRecursivo(atual.direita, codigo);
            }
        }

        public void listarEmOrdem() {
            listarEmOrdemRecursivo(raiz);
        }

        private void listarEmOrdemRecursivo(No atual) {
            if (atual != null) {
                listarEmOrdemRecursivo(atual.esquerda);
                System.out.println(atual.produto);
                listarEmOrdemRecursivo(atual.direita);
            }
        }

        public Produto menorProduto() {
            if (raiz == null) return null;

            No atual = raiz;
            while (atual.esquerda != null) {
                atual = atual.esquerda;
            }
            return atual.produto;
        }

        public Produto maiorProduto() {
            if (raiz == null) return null;

            No atual = raiz;
            while (atual.direita != null) {
                atual = atual.direita;
            }
            return atual.produto;
        }
    }

    public static void main(String[] args) {
        ArvoreProdutos catalogo = new ArvoreProdutos();

        catalogo.inserir(new Produto(10, "Teclado"));
        catalogo.inserir(new Produto(5, "Mouse"));
        catalogo.inserir(new Produto(15, "Monitor"));
        catalogo.inserir(new Produto(2, "Cabo HDMI"));
        catalogo.inserir(new Produto(12, "Webcam"));

        System.out.println("Produtos em ordem crescente:");
        catalogo.listarEmOrdem();

        System.out.println("\nBusca pelo código 5:");
        Produto encontrado = catalogo.buscar(5);
        System.out.println(encontrado != null ? encontrado : "Produto não encontrado");

        System.out.println("\nProduto com menor código:");
        System.out.println(catalogo.menorProduto());

        System.out.println("\nProduto com maior código:");
        System.out.println(catalogo.maiorProduto());
    }
}



// Não consegui testar o codigo, pois o vscode não esta compilando o código na linguagem java
// Obs: Até o momento não consegui terminar a segunda questão.