import java.rmi.Remote;
import java.rmi.RemoteException;

public interface EditorRemote extends Remote {
    public String list_acoes() throws RemoteException;
    public String list_valor(String nome) throws RemoteException;
    public String update_preco(String nome, double preco) throws RemoteException;
    public void add_cliente(ClienteRemote cliente) throws RemoteException;
}
