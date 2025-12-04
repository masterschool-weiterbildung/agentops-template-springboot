package com.agentops.template.agents;

import com.agentops.template.tools.BigQueryTool;
import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.models.Model;
import com.google.adk.tools.FunctionTool;

public class DataQueryAgent{
    private final BigQueryTool bqTool;


    public DataQueryAgent(BigQueryTool bqTool) {
        this.bqTool = bqTool;
    }

    public static BaseAgent ROOT_AGENT = initAgent();

    private static BaseAgent initAgent() {
        return LlmAgent.builder()
                .name("DataQueryAgent")
                .description("Specialized agent for generating and executing SQL queries against the internal data warehouse.")
                .instruction("You are the SQL specialist. Your ONLY task is to generate the appropriate SQL SELECT statement and use the 'execute_sql_query' tool to retrieve the information. Do not respond with a query; respond only with the tool's result, formatted professionally.")
                .model("gemini-2.5-flash")
                .tools(FunctionTool.create(BigQueryTool.class, "executeSql"))
                .build();
    }
}
