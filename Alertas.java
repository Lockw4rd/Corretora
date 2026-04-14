import java.rmi.RemoteException;
import java.util.ArrayList;

public class Alertas {
    
    ArrayList<ClienteRemote> clientes = new ArrayList<>();
    
    public void add_cliente(ClienteRemote cliente){
        clientes.add(cliente);
        System.out.println("Novo cliente conectado: "+cliente+". Bem vindo a corretora!");
    }

    public void update_preco(String acao) throws RemoteException{
        if(clientes == null) return;
        ArrayList<ClienteRemote> offline = new ArrayList<>();

        for (ClienteRemote c : clientes){
            try {
                c.notification("O preco da acao "+acao+" foi atualizado!");
            } 
            catch (Exception e) {
                System.out.println("Cliente "+c+" foi desconectado.");
                offline.add(c);
            }
        }
        clientes.removeAll(offline);
    }
    
    public void alert_nova_acao(String acao) throws RemoteException{
        if(clientes == null) return;
        ArrayList<ClienteRemote> offline = new ArrayList<>();
        
        for (ClienteRemote c : clientes){
            try {
                c.notification("Nova acao "+acao+" adicionada!");
            } 
            catch (Exception e) {
                System.out.println("Cliente "+c+" foi desconectado.");
                offline.add(c);
            }
        }
        clientes.removeAll(offline);
    }
    
}
