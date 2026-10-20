package ro.my.note.mynote.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
public class NotesDatSourceConfig {

    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.note")
    public DataSourceProperties notesDataSourceProperties(){
        return new DataSourceProperties();
    }

    @Bean
    @Primary//dacă există mai multe bean-uri de același tip și nu se specifică unul explicit, preferă-l pe acesta
    @ConfigurationProperties(prefix = "spring.datasource.note.hikari")
    public DataSource notesDataSource(){
        return notesDataSourceProperties()
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }
}
