// Create a notebook folder returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.NotebooksFoldersApi;
import com.datadog.api.client.v2.model.FolderCreateAttributes;
import com.datadog.api.client.v2.model.FolderCreateData;
import com.datadog.api.client.v2.model.FolderCreateRequest;
import com.datadog.api.client.v2.model.FolderResponse;
import com.datadog.api.client.v2.model.FolderType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.deleteFolder", true);
    NotebooksFoldersApi apiInstance = new NotebooksFoldersApi(defaultClient);

    FolderCreateRequest body =
        new FolderCreateRequest()
            .data(
                new FolderCreateData()
                    .type(FolderType.FOLDERS)
                    .attributes(
                        new FolderCreateAttributes()
                            .name("nbk-876-bdd-create-Example-Notebooks-Folder")
                            .description("Created by the API BDD suite")));

    try {
      FolderResponse result = apiInstance.createFolder(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NotebooksFoldersApi#createFolder");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
