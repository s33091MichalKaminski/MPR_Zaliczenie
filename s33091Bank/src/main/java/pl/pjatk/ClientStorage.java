package pl.pjatk;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ClientStorage {

    private final List<Client> clients = new ArrayList<>();

    private int nextId = 1;
    public int register(double startBalance){

        int id = nextId;
        nextId++;

        Client client = new Client(id, startBalance);
        clients.add(client);
        return id;
    }

    public Client findById(int id){
        for (Client client : clients){
            if (client.getId() == id){
                return client;
            }
        }
        return null;
    }

    public void save(Client client){

        for(int i=0; i < clients.size(); i++){

            if(clients.get(i).getId() == client.getId()){
                clients.set(i, client);
                return;
            }
        }
        clients.add(client);
    }

    public List<Client> getAll(){
        return clients;
    }
}
