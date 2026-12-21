// Update a notebook folder returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.NotebooksFoldersApi;
import com.datadog.api.client.v2.model.FolderResponse;
import com.datadog.api.client.v2.model.FolderType;
import com.datadog.api.client.v2.model.FolderUpdateAttributes;
import com.datadog.api.client.v2.model.FolderUpdateData;
import com.datadog.api.client.v2.model.FolderUpdateRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.deleteFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.updateFolder", true);
    NotebooksFoldersApi apiInstance = new NotebooksFoldersApi(defaultClient);

    // there is a valid "folder" in the system
    UUID FOLDER_DATA_ID = null;
    try {
      FOLDER_DATA_ID = UUID.fromString(System.getenv("FOLDER_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    FolderUpdateRequest body =
        new FolderUpdateRequest()
            .data(
                new FolderUpdateData()
                    .type(FolderType.FOLDERS)
                    .id(FOLDER_DATA_ID)
                    .attributes(
                        new FolderUpdateAttributes()
                            .name("nbk-876-bdd-updated-Example-Notebooks-Folder")
                            .description("Updated by the API BDD suite")));

    try {
      FolderResponse result = apiInstance.updateFolder(FOLDER_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NotebooksFoldersApi#updateFolder");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
