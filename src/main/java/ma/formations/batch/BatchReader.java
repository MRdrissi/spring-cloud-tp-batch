package ma.formations.batch;

import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.*;
import org.springframework.core.io.ClassPathResource;

@Configuration
class BatchReader {
    @Bean
    FlatFileItemReader<Client> reader() {
        return new FlatFileItemReaderBuilder<Client>()
                .name("clientsCsv").resource(new ClassPathResource("clients.csv"))
                .delimited().names("nom", "prenom", "email")
                .targetType(Client.class).build();
    }
}
