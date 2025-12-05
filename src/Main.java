import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Classe principal com menu de texto para manipular
 * um grafo de rotas entre cidades.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Grafo NÃO-DIRECIONADO:
        // rotas entre cidades geralmente são de ida e volta.
        Graph grafo = new Graph(false);

        boolean running = true;
        while (running) {
            System.out.println("===== MENU GRAFO DE ROTAS ENTRE CIDADES =====");
            System.out.println("1 - Adicionar cidade (vértice)");
            System.out.println("2 - Adicionar rota (aresta com distância)");
            System.out.println("3 - Remover cidade (vértice)");
            System.out.println("4 - Remover rota (aresta)");
            System.out.println("5 - Exibir grafo");
            System.out.println("6 - Carregar grafo de exemplo (cidades A–E)");
            System.out.println("7 - BFS (níveis a partir de uma cidade)");
            System.out.println("8 - Menor caminho (Dijkstra)");
            System.out.println("9 - Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = sc.nextLine().trim();

            switch (opcao) {
                case "1": {
                    System.out.print("Nome da cidade (vértice): ");
                    String cidade = sc.nextLine().trim();
                    grafo.addVertex(cidade);
                    System.out.println("Cidade '" + cidade + "' adicionada.\n");
                    break;
                }

                case "2": {
                    System.out.print("Cidade de origem: ");
                    String u = sc.nextLine().trim();
                    System.out.print("Cidade de destino: ");
                    String v = sc.nextLine().trim();
                    System.out.print("Distância (peso): ");
                    try {
                        double peso = Double.parseDouble(sc.nextLine().trim());
                        grafo.addEdge(u, v, peso);
                        System.out.println("Rota '" + u + "' <-> '" + v +
                                "' adicionada com distância " + peso + ".\n");
                    } catch (NumberFormatException e) {
                        System.out.println("Distância inválida.\n");
                    }
                    break;
                }

                case "3": {
                    System.out.print("Cidade a ser removida: ");
                    String cidade = sc.nextLine().trim();
                    grafo.removeVertex(cidade);
                    System.out.println("Cidade '" + cidade + "' removida (se existia).\n");
                    break;
                }

                case "4": {
                    System.out.print("Cidade de origem: ");
                    String u = sc.nextLine().trim();
                    System.out.print("Cidade de destino: ");
                    String v = sc.nextLine().trim();
                    grafo.removeEdge(u, v);
                    System.out.println("Rota '" + u + "' - '" + v + "' removida (se existia).\n");
                    break;
                }

                case "5": {
                    grafo.show();
                    break;
                }

                case "6": {
                    grafo = carregarGrafoExemplo();
                    System.out.println("Grafo de exemplo carregado!\n");
                    break;
                }

                case "7": {
                    System.out.print("Cidade inicial para BFS: ");
                    String inicio = sc.nextLine().trim();

                    try {
                        Graph.BFSResult res = grafo.bfs(inicio);

                        System.out.println("Ordem de visita (BFS):");
                        System.out.println(res.order);

                        System.out.println("Níveis (distância em número de arestas):");
                        for (Map.Entry<String, Integer> e : res.level.entrySet()) {
                            System.out.println("  " + e.getKey() + ": nível " + e.getValue());
                        }
                        System.out.println();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage() + "\n");
                    }
                    break;
                }

                case "8": {
                    System.out.print("Cidade de origem: ");
                    String origem = sc.nextLine().trim();
                    System.out.print("Cidade de destino: ");
                    String destino = sc.nextLine().trim();

                    try {
                        List<String> caminho = grafo.shortestPath(origem, destino);
                        if (caminho == null) {
                            System.out.println("Não existe caminho entre essas cidades.\n");
                        } else {
                            double distTotal = grafo.distanceOfPath(origem, destino);
                            System.out.println("Menor caminho encontrado (Dijkstra): ");
                            System.out.println(String.join(" -> ", caminho));
                            System.out.println("Distância total: " + distTotal + "\n");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage() + "\n");
                    }
                    break;
                }

                case "9": {
                    System.out.println("Saindo...");
                    running = false;
                    break;
                }

                default: {
                    System.out.println("Opção inválida.\n");
                    break;
                }
            }
        }

        sc.close();
    }

    /**
     * Cria um grafo de exemplo com cidades A–E e algumas rotas.
     * Isso ajuda a demonstrar o funcionamento no vídeo.
     */
    private static Graph carregarGrafoExemplo() {
        Graph g = new Graph(false); // não-direcionado

        // ------- CIDADES REAIS DO PIAUÍ / NORDESTE -------
        g.addVertex("Teresina");
        g.addVertex("Altos");
        g.addVertex("Campo Maior");
        g.addVertex("Timon");
        g.addVertex("Uniao");   // sem acento para evitar erro de encoding

        // ------- ROTAS COM DISTÂNCIAS REAIS (GOOGLE MAPS) -------

        // Teresina <-> Altos (BR-343)
        g.addEdge("Teresina", "Altos", 40);

        // Altos <-> Campo Maior (BR-343)
        g.addEdge("Altos", "Campo Maior", 37);

        // Teresina <-> Timon (MA-040)
        g.addEdge("Teresina", "Timon", 7);

        // Teresina <-> Uniao (PI-112)
        g.addEdge("Teresina", "Uniao", 56);

        // Altos <-> Uniao (via BR-343 + PI-112)
        g.addEdge("Altos", "Uniao", 45);

        // Campo Maior <-> Uniao (rodovia estadual)
        g.addEdge("Campo Maior", "Uniao", 76);

        return g;
    }

}