package com.agentops.template.tools;

import com.google.cloud.secretmanager.v1.AccessSecretVersionResponse;
import com.google.cloud.secretmanager.v1.SecretManagerServiceClient;
import com.google.cloud.secretmanager.v1.SecretVersionName;

import java.io.IOException;

public class SecretManagerUtility {

    public static String getSecret(String projectId, String bigqueryConnectionString) {
        if (bigqueryConnectionString == null || bigqueryConnectionString.isEmpty()) {
            return "Error: secretId cannot be empty.";
        }

        try (SecretManagerServiceClient client = SecretManagerServiceClient.create()) {

            SecretVersionName secretVersionName = SecretVersionName.of(projectId, bigqueryConnectionString, "latest");

            AccessSecretVersionResponse response = client.accessSecretVersion(secretVersionName);

            return response.getPayload().getData().toStringUtf8();

        } catch (IOException e) {
            return "ERROR_SECRET_RETRIEVAL_FAILED";
        } catch (Exception e){
            return "NOT_FOUND";
        }
    }
}
