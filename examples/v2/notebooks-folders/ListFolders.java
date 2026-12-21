// List notebook folders returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.NotebooksFoldersApi;
import com.datadog.api.client.v2.api.NotebooksFoldersApi.ListFoldersOptionalParameters;
import com.datadog.api.client.v2.model.FolderListResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.deleteFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.listFolders", true);
    NotebooksFoldersApi apiInstance = new NotebooksFoldersApi(defaultClient);

    // there is a valid "folder" in the system
    String FOLDER_DATA_ATTRIBUTES_NAME = System.getenv("FOLDER_DATA_ATTRIBUTES_NAME");

    try {
      FolderListResponse result =
          apiInstance.listFolders(
              new ListFoldersOptionalParameters()
                  .filterQ(FOLDER_DATA_ATTRIBUTES_NAME)
                  .pageNumber(1L)
                  .pageSize(1L));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NotebooksFoldersApi#listFolders");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
