import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.rmi.RemoteException;

public class EditorImpl extends UnicastRemoteObject implements EditorRemote {

    Alertas alerta;
    ArrayList<Acao> listaAcoes = new ArrayList<>();

    protected EditorImpl() throws RemoteException{
        super();
    }

    public String list_acoes() throws RemoteException{
        if (listaAcoes.isEmpty()) return "Nenhuma acao foi cadastrada.";
        StringBuilder sb = new StringBuilder();
        for(Acao a : listaAcoes)
            sb.append("Lista de acoes: ").append(a.getNome()).append(", ").append(a.getValor()).append("\n");
        return sb.toString().trim();
    }

    public String list_valor(String nome) throws RemoteException {
        for(Acao a : listaAcoes){
            if (nome.equals(a.getNome())) {
                return "A acao "+nome+" esta com o preco atual de "+a.getValor();
            }
        }
        return "A acao ("+nome+") nao foi encontrada.";
    }

    public String update_preco(String nome, double preco) throws RemoteException {
        for(Acao a : listaAcoes){
            if (nome.equals(a.getNome())) {
                String antes = "Atualizando...\nA acao "+nome+", com preco anterior de "+a.getValor()+", foi alterado para "+preco;
                a.update_preco(preco);
                alerta.update_preco(nome);
                return "\nAtualizado com sucesso!" + antes;
            }
        }
        return "A acao ("+nome+") nao foi encontrada.";
    }

    public void add_list(String nome, double preco) throws RemoteException{
        Acao nova_acao = new Acao(nome, preco);
        listaAcoes.add(nova_acao);
        alerta.alert_nova_acao(nome);
    }

    public void add_cliente(ClienteRemote cliente) throws RemoteException{
        alerta.add_cliente(cliente);
    }

    public void set_alerta(Alertas alerta){
        this.alerta = alerta;
    }

}
