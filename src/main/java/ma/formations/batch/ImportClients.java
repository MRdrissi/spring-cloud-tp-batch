package ma.formations.batch;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.*;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;

@Configuration
class ImportClients {
    @Bean
    Step importStep(JobRepository repository, PlatformTransactionManager tx,
                    FlatFileItemReader<Client> reader, ClientProcessor processor,
                    JdbcBatchItemWriter<Client> writer) {
        return new StepBuilder("importStep", repository)
                .<Client, Client>chunk(5, tx)
                .reader(reader).processor(processor).writer(writer).build();
    }

    @Bean
    Job clientJob(JobRepository repository, Step importStep, Step statisticsStep, Step pdfReportStep) {
        return new JobBuilder("clientJob", repository).start(importStep)
                .next(statisticsStep).next(pdfReportStep).build();
    }
}
