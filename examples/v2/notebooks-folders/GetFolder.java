// Get a notebook folder returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.NotebooksFoldersApi;
import com.datadog.api.client.v2.api.NotebooksFoldersApi.GetFolderOptionalParameters;
import com.datadog.api.client.v2.model.FolderDetailResponse;
import com.datadog.api.client.v2.model.FolderInclude;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.addFolderItems", true);
    defaultClient.setUnstableOperationEnabled("v2.createFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.deleteFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.getFolder", true);
    NotebooksFoldersApi apiInstance = new NotebooksFoldersApi(defaultClient);

    // there is a valid "folder" in the system
    UUID FOLDER_DATA_ID = null;
    try {
      FOLDER_DATA_ID = UUID.fromString(System.getenv("FOLDER_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    try {
      FolderDetailResponse result =
          apiInstance.getFolder(
              FOLDER_DATA_ID, new GetFolderOptionalParameters().include(FolderInclude.ITEMS));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NotebooksFoldersApi#getFolder");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
