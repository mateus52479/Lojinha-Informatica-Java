// https://github.com/mateus52479/Lojinha-Informatica-Java

import java.util.Scanner;

// ==================== CLASSE CLIENTE ====================
class Cliente {
    public int codigo;
    public String nome;
    public String telefone;
    public String cidade;

    public Cliente(int _codigo, String _nome, String _telefone, String _cidade) {
        codigo = _codigo;
        nome = _nome;
        telefone = _telefone;
        cidade = _cidade;
    }

    public void mostrarDados() {
        System.out.println("Codigo: " + codigo + " | Nome: " + nome + " | Telefone: " + telefone + " | Cidade: " + cidade);
    }
}

// ==================== CLASSE PRODUTO (SUPERCLASSE) ====================
class Produto {
    public int codigo;
    public String nome;
    public String marca;
    public int qtdeEstoque;
    public double preco;

    public Produto(int _codigo, String _nome, String _marca, int _qtdeEstoque, double _preco) {
        codigo = _codigo;
        nome = _nome;
        marca = _marca;
        qtdeEstoque = _qtdeEstoque;
        preco = _preco;
    }

    public void mostrarDados() {
        System.out.println("Codigo: " + codigo + " | Nome: " + nome + " | Marca: " + marca + " | Estoque: " + qtdeEstoque + " | Preco: R$" + preco);
    }

    public void reduzirEstoque(int qtde) {
        qtdeEstoque -= qtde;
    }
}

// ==================== CLASSE PRODUTO INFORMATICA (HERANCA) ====================
class ProdutoInformatica extends Produto {
    public String categoria;
    public String garantiaMeses;

    public ProdutoInformatica(int _codigo, String _nome, String _marca, int _qtdeEstoque,
                              double _preco, String _categoria, String _garantiaMeses) {
        super(_codigo, _nome, _marca, _qtdeEstoque, _preco);
        categoria = _categoria;
        garantiaMeses = _garantiaMeses;
    }

    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Categoria: " + categoria + " | Garantia: " + garantiaMeses + " meses");
    }
}

// ==================== CLASSE VENDA ====================
class Venda {
    public int codigo;
    public String data;
    public int codigoCliente;
    public String nomeCliente;
    public int codigoProduto;
    public String nomeProduto;
    public int qtdeVenda;
    public double totalVenda;

    public Venda(int _codigo, int _codigoCliente, String _nomeCliente,
                 int _codigoProduto, String _nomeProduto, int _qtdeVenda, double _totalVenda) {
        codigo = _codigo;
        codigoCliente = _codigoCliente;
        nomeCliente = _nomeCliente;
        codigoProduto = _codigoProduto;
        nomeProduto = _nomeProduto;
        qtdeVenda = _qtdeVenda;
        totalVenda = _totalVenda;
        data = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public void mostrarDados() {
        System.out.println("Codigo: " + codigo + " | Data: " + data + " | Cliente: " + nomeCliente + " | Produto: " + nomeProduto + " | Qtde: " + qtdeVenda + " | Total: R$" + totalVenda);
    }
}

// ==================== PROGRAMA PRINCIPAL ====================
public class LojaInformatica {
    static Scanner entrada = new Scanner(System.in);

    // usando ARRAY (vetor) com tamanho fixo
    static Cliente[] clientes = new Cliente[100];
    static Produto[] produtos = new Produto[100];
    static Venda[] vendas = new Venda[100];

    static int totalClientes = 0;
    static int totalProdutos = 0;
    static int totalVendas = 0;

    static int proxCodCli = 1;
    static int proxCodProd = 1;
    static int proxCodVenda = 1;

    // ==================== BUSCAS ====================
    static Cliente buscarCliente(int codigo) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i] != null && clientes[i].codigo == codigo) {
                return clientes[i];
            }
        }
        return null;
    }

    static Produto buscarProduto(int codigo) {
        for (int i = 0; i < totalProdutos; i++) {
            if (produtos[i] != null && produtos[i].codigo == codigo) {
                return produtos[i];
            }
        }
        return null;
    }

    // ==================== CLIENTE ====================
    static void cadastrarCliente() {
        System.out.println("\n----- CADASTRO DE CLIENTE -----");
        System.out.print("Nome: ");
        String nome = entrada.nextLine();
        System.out.print("Telefone: ");
        String telefone = entrada.nextLine();
        System.out.print("Cidade: ");
        String cidade = entrada.nextLine();

        clientes[totalClientes] = new Cliente(proxCodCli++, nome, telefone, cidade);
        System.out.println("Cliente cadastrado com codigo " + clientes[totalClientes].codigo);
        totalClientes++;
    }

    static void listarClientes() {
        System.out.println("\n----- LISTA DE CLIENTES -----");
        if (totalClientes == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (int i = 0; i < totalClientes; i++) {
            clientes[i].mostrarDados();
        }
        System.out.println("Total: " + totalClientes + " cliente(s)");
    }

    // ==================== PRODUTO ====================
    static void cadastrarProduto() {
        System.out.println("\n----- CADASTRO DE PRODUTO -----");
        System.out.print("Nome: ");
        String nome = entrada.nextLine();
        System.out.print("Marca: ");
        String marca = entrada.nextLine();
        System.out.print("Categoria (ex: Periferico, Componente, Rede): ");
        String categoria = entrada.nextLine();
        System.out.print("Garantia (em meses): ");
        String garantia = entrada.nextLine();
        System.out.print("Quantidade em Estoque: ");
        int qtde = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Preco (R$): ");
        double preco = entrada.nextDouble();
        entrada.nextLine();

        produtos[totalProdutos] = new ProdutoInformatica(proxCodProd++, nome, marca, qtde, preco, categoria, garantia);
        System.out.println("Produto cadastrado com codigo " + produtos[totalProdutos].codigo);
        totalProdutos++;
    }

    static void listarProdutos() {
        System.out.println("\n----- LISTA DE PRODUTOS -----");
        if (totalProdutos == 0) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (int i = 0; i < totalProdutos; i++) {
            produtos[i].mostrarDados();
        }
        System.out.println("Total: " + totalProdutos + " produto(s)");
    }

    // ==================== VENDA ====================
    static void cadastrarVenda() {
        System.out.println("\n----- CADASTRO DE VENDA -----");
        if (totalClientes == 0) { System.out.println("Nenhum cliente cadastrado."); return; }
        if (totalProdutos == 0) { System.out.println("Nenhum produto cadastrado."); return; }

        System.out.print("Codigo do Cliente: ");
        int codCli = entrada.nextInt();
        entrada.nextLine();
        Cliente cli = buscarCliente(codCli);
        if (cli == null) { System.out.println("Cliente nao encontrado."); return; }
        System.out.println("Cliente: " + cli.nome);

        System.out.print("Codigo do Produto: ");
        int codProd = entrada.nextInt();
        entrada.nextLine();
        Produto prod = buscarProduto(codProd);
        if (prod == null) { System.out.println("Produto nao encontrado."); return; }
        System.out.println("Produto: " + prod.nome + " | Estoque: " + prod.qtdeEstoque);

        if (prod.qtdeEstoque <= 0) { System.out.println("Produto sem estoque."); return; }

        System.out.print("Quantidade: ");
        int qtde = entrada.nextInt();
        entrada.nextLine();

        if (qtde > prod.qtdeEstoque) { System.out.println("Estoque insuficiente."); return; }

        double total = qtde * prod.preco;
        System.out.printf("Total: R$ %.2f%n", total);
        System.out.print("Confirmar venda? (S/N): ");
        String conf = entrada.nextLine();

        if (!conf.equalsIgnoreCase("S")) { System.out.println("Venda cancelada."); return; }

        prod.reduzirEstoque(qtde);
        vendas[totalVendas] = new Venda(proxCodVenda++, cli.codigo, cli.nome, prod.codigo, prod.nome, qtde, total);
        System.out.println("Venda registrada com codigo " + vendas[totalVendas].codigo);
        totalVendas++;
    }

    static void listarVendas() {
        System.out.println("\n----- LISTA DE VENDAS -----");
        if (totalVendas == 0) {
            System.out.println("Nenhuma venda registrada.");
            return;
        }
        double totalGeral = 0;
        for (int i = 0; i < totalVendas; i++) {
            vendas[i].mostrarDados();
            totalGeral += vendas[i].totalVenda;
        }
        System.out.printf("Total: %d venda(s) | Faturamento: R$ %.2f%n", totalVendas, totalGeral);
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n========== LOJA DE INFORMATICA ==========");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao == 1) {
                int sub;
                do {
                    System.out.println("\n----- CADASTRAR -----");
                    System.out.println("1 - Cliente");
                    System.out.println("2 - Produto");
                    System.out.println("3 - Venda");
                    System.out.println("0 - Voltar");
                    System.out.print("Opcao: ");
                    sub = entrada.nextInt();
                    entrada.nextLine();

                    if (sub == 1) { cadastrarCliente(); }
                    else if (sub == 2) { cadastrarProduto(); }
                    else if (sub == 3) { cadastrarVenda(); }
                } while (sub != 0);

            } else if (opcao == 2) {
                int sub;
                do {
                    System.out.println("\n----- LISTAR -----");
                    System.out.println("1 - Clientes");
                    System.out.println("2 - Produtos");
                    System.out.println("3 - Vendas");
                    System.out.println("0 - Voltar");
                    System.out.print("Opcao: ");
                    sub = entrada.nextInt();
                    entrada.nextLine();

                    if (sub == 1) { listarClientes(); }
                    else if (sub == 2) { listarProdutos(); }
                    else if (sub == 3) { listarVendas(); }
                } while (sub != 0);

            } else if (opcao == 0) {
                System.out.println("Encerrando o sistema. Ate logo!");

            } else {
                System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        entrada.close();
    }
}
