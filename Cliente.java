import java.io.IOException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class Cliente extends UnicastRemoteObject implements ClienteRemote {

    private EditorRemote edit;

    public Cliente(EditorRemote edit) throws RemoteException {
        super(); 
        this.edit = edit;
    }
    
    @Override
    public void notification(String Message) throws RemoteException {
        System.out.println(Message);
    }

    public void user_interface(EditorRemote stub) throws RemoteException {
        
        Scanner scanner = new Scanner(System.in);
        String user_actions;
        
        while (true) {

            user_actions = scanner.nextLine();

            if (user_actions.equals("help")) {
                System.out.println("Lista de comandos:");
                System.out.println("'list'.........listar acoes cadastradas");
                System.out.println("'value'........mostrar preco de uma acao");
                System.out.println("'update'.......atualizar preco de uma acao");
                System.out.println("'close'........finalizar conexao");

            } else if (user_actions.equals("list")) {
                System.out.println(stub.list_acoes());

            } else if (user_actions.equals("value")) {
                System.out.println("Digite o nome da acao: ");
                String nome = scanner.nextLine();
                System.out.println(stub.list_valor(nome));

            } else if (user_actions.equals("update")) {
                System.out.println("Digite o nome da acao: ");
                String nome = scanner.nextLine();
                System.out.println("Digite o novo valor da acao: ");
                double valor = scanner.nextDouble();
                System.out.println(stub.update_preco(nome, valor));

            } else if (user_actions.equals("close")) {
                scanner.close();
                System.exit(0);
                
            } else if (!user_actions.equals("help") && !user_actions.equals("list") && !user_actions.equals("value") && !user_actions.equals("update") && !user_actions.equals("close")) { 
                System.out.println("Comando desconhecido.\nDigite novamente um comando presente na lista de comandos!");
            }

        }

    }

    public static void main(String[] args) throws InterruptedException {

        int time_wait = 4; // Tempo de espera para reconexão
        int try_recon = 1; // tentativas de reconexão

        while (true) {

            System.out.println("Buscando conexao com o servidor...");

            try {
                Registry registry = LocateRegistry.getRegistry("localhost", 2323);
                EditorRemote stub = (EditorRemote) registry.lookup("EditorImpl");
            
                Cliente self = new Cliente(stub);
                stub.add_cliente(self); // Registra para receber notificações

                try_recon = 1;   // Reset das falhas de conexão  
                System.out.println("Conectado ao servidor com sucesso!");

                self.user_interface(stub);

            } catch (Exception e) {
                
                System.out.println("Falha ao conectar com o servidor...");

                for (int i = time_wait * try_recon; i > 0; i--) {
                    System.out.println("Tentando reconectar em " + i);
                    Thread.sleep(1000);
                }

                if (try_recon == 3) {

                    try { // Questão estética
                        // Detecta o sistema operacional
                        String sistema = System.getProperty("os.name").toLowerCase();

                        if (sistema.contains("windows")) {
                            // Windows usa "cls"
                            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                        } else {
                            // Linux e Mac usam "clear"
                            new ProcessBuilder("clear").inheritIO().start().waitFor();
                        }

                    } catch (IOException | InterruptedException j) {

                    }

                    System.out.println("Servidor indisponível. Retorne mais tarde...");
                    System.exit(0);

                }

                try_recon++;

            }
        }
    }
}
