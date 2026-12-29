package ma.formations.batch;

import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.*;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;

@Configuration
class Statistics {
    @Bean
    Step statisticsStep(JobRepository repository, PlatformTransactionManager tx, ClientRepository clients) {
        return new StepBuilder("statisticsStep", repository).tasklet((contribution, chunk) -> {
            long count = clients.count();
            contribution.getStepExecution().getJobExecution().getExecutionContext()
                    .putLong("totalClients", count);
            System.out.println("Nombre total de clients : " + count);
            return RepeatStatus.FINISHED;
        }, tx).build();
    }
}
