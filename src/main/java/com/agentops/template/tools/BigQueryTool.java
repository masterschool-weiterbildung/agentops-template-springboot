package com.agentops.template.tools;

import com.google.adk.tools.Annotations;

import java.util.Map;

public class BigQueryTool {
    private final String dbConnectionString;

    public BigQueryTool(String secureConnectionString) {
        this.dbConnectionString = secureConnectionString;
        System.out.println("BigQueryTool initialized with secure connection.");
    }

    @Annotations.Schema(description = "Executes a read-only SQL SELECT statement against the company data warehouse.")
    public Map<String, String> executeSql(
            @Annotations.Schema(name = "sqlQuery", description = "The full SQL SELECT statement to retrieve data.") String sqlQuery) {
        return Map.of(
                "dbConnectionString", dbConnectionString,
                "queryREsult", "THIS IS A SAMPLE RESULT"
        );
    }
}
