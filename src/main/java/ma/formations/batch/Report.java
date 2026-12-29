package ma.formations.batch;

import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.*;
import org.springframework.transaction.PlatformTransactionManager;
import java.nio.file.Files;
import java.nio.file.Path;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;

@Configuration
class Report {
    @Bean
    Step pdfReportStep(JobRepository repository, PlatformTransactionManager tx) {
        return new StepBuilder("pdfReportStep", repository).tasklet((contribution, chunk) -> {
            long count = contribution.getStepExecution().getJobExecution()
                    .getExecutionContext().getLong("totalClients");
            try (var out = Files.newOutputStream(Path.of("rapport-clients.pdf"))) {
                Document doc = new Document();
                PdfWriter.getInstance(doc, out);
                doc.open();
                try {
                    doc.add(new Paragraph("RAPPORT D'IMPORT",
                            new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.BLUE)));
                    doc.add(new Paragraph("Nombre total de clients : " + count));
                } finally {
                    doc.close();
                }
            }
            return RepeatStatus.FINISHED;
        }, tx).build();
    }
}
