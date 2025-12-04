package com.agentops.template.config;

import com.agentops.template.tools.BigQueryTool;
import com.agentops.template.tools.SecretManagerUtility;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class AgentConfig {

    @Value("${gcp.project.id}")
    private String projectId;

    @Bean
    public BigQueryTool bigQueryTool() {
        // Securely fetch DB connection string at startup
        String dbUrl = SecretManagerUtility.getSecret(projectId, "BIGQUERY_CONNECTION_STRING");
        return new BigQueryTool(dbUrl);
    }

}
