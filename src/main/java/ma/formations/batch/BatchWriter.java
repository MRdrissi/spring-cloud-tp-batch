package ma.formations.batch;

import javax.sql.DataSource;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.*;

@Configuration
class BatchWriter {
    @Bean
    JdbcBatchItemWriter<Client> writer(DataSource source) {
        return new JdbcBatchItemWriterBuilder<Client>().dataSource(source)
                .sql("insert into clients(nom, prenom, email) values (:nom, :prenom, :email)")
                .beanMapped().build();
    }
}
