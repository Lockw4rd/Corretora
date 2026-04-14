import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Servidor {
    public static void main(String[] args) {
        try {
            EditorImpl obj = new EditorImpl();     // CRUD LOCAL
            Alertas alerta = new Alertas();            
            obj.set_alerta(alerta);

            Registry registry = LocateRegistry.createRegistry(2323);
            registry.rebind("EditorImpl", obj);

            System.out.println("Servidor RMI da Corretora iniciado! Digite 'help' para acessar comandos.");

            obj.add_list("BTC", 544.23);
            obj.add_list("ETH", 824.70);
            obj.add_list("SOL", 1490.92);
            obj.add_list("IBOV", 196.41);

            Scanner scanner = new Scanner(System.in);
            String user_actions;

            while(true){

                user_actions = scanner.nextLine();

                if (user_actions.equals("help")) {
                    System.out.println("Lista de comandos:");
                    System.out.println("'add'..........cadastrar nova acao");
                    System.out.println("'list'.........listar acoes cadastradas");
                    System.out.println("'value'........mostrar preco de uma acao");
                    System.out.println("'update'.......atualizar preco de uma acao");
                    System.out.println("'close'........fechar o servidor");

                } else if (user_actions.equals("add")) {
                    System.out.println("Digite o nome da acao: ");
                    String nome = scanner.nextLine();
                    System.out.println("Digite o novo valor da acao: ");
                    double valor = scanner.nextDouble();
                    obj.add_list(nome, valor);

                } else if (user_actions.equals("list")) {
                    System.out.println(obj.list_acoes());
                
                } else if (user_actions.equals("value")) {
                    System.out.println("Digite o nome da acao: ");
                    String nome = scanner.nextLine();
                    System.out.println(obj.list_valor(nome));

                } else if (user_actions.equals("update")) {
                    System.out.println("Digite o nome da acao: ");
                    String nome = scanner.nextLine();
                    System.out.println("Digite o novo valor da acao: ");
                    double valor = scanner.nextDouble();
                    System.out.println(obj.update_preco(nome, valor));
                
                } else if (user_actions.equals("close")) {
                    scanner.close();
                    System.exit(0);
                
                } else if (!user_actions.equals("help") && !user_actions.equals("add") && !user_actions.equals("list") && !user_actions.equals("value") && !user_actions.equals("update") && !user_actions.equals("close")) { 
                    System.out.println("Comando desconhecido.\nDigite novamente um comando presente na lista de comandos!");     
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
