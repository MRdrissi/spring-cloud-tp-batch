package ma.formations.batch;

import java.util.Locale;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
class ClientProcessor implements ItemProcessor<Client, Client> {
    public Client process(Client client) {
        client.setNom(client.getNom().toUpperCase(Locale.ROOT));
        client.setPrenom(client.getPrenom().toUpperCase(Locale.ROOT));
        return client;
    }
}
