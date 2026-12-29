package ma.formations.batch;

import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;
import java.nio.file.*;
import java.util.Locale;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ImportTest {
    @Autowired JdbcTemplate sql;

    @Test
    void importsEveryRowOnceAndReportsTheCount() throws Exception {
        var expected = Files.readAllLines(Path.of("src/main/resources/clients.csv")).stream().map(line -> {
            var fields = line.split(",");
            return fields[0].toUpperCase(Locale.ROOT) + "," + fields[1].toUpperCase(Locale.ROOT) + "," + fields[2];
        }).toList();
        assertThat(expected).hasSize(3);
        assertThat(sql.queryForList("select nom || ',' || prenom || ',' || email from clients order by id",
                String.class)).containsExactlyElementsOf(expected);
        assertThat(sql.queryForList("select step_name from batch_step_execution where status='COMPLETED' order by step_execution_id",
                String.class)).containsExactly("importStep", "statisticsStep", "pdfReportStep");
        PdfReader pdf = new PdfReader("rapport-clients.pdf");
        try {
            assertThat(PdfTextExtractor.getTextFromPage(pdf, 1)).contains("Nombre total de clients : 3");
        } finally {
            pdf.close();
        }
    }
}
