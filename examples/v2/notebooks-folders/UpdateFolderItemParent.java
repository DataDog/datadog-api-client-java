// Update an item's parent folder returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.NotebooksFoldersApi;
import com.datadog.api.client.v2.model.FolderItemParentRequest;
import com.datadog.api.client.v2.model.FolderItemParentResponse;
import com.datadog.api.client.v2.model.FolderNullableResourceIdentifier;
import com.datadog.api.client.v2.model.FolderType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.addFolderItems", true);
    defaultClient.setUnstableOperationEnabled("v2.createFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.deleteFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.updateFolderItemParent", true);
    NotebooksFoldersApi apiInstance = new NotebooksFoldersApi(defaultClient);

    // there is a valid "destination_folder" in the system
    UUID DESTINATION_FOLDER_DATA_ID = null;
    try {
      DESTINATION_FOLDER_DATA_ID = UUID.fromString(System.getenv("DESTINATION_FOLDER_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    // there is a valid "target_folder" in the system
    UUID TARGET_FOLDER_DATA_ID = null;
    try {
      TARGET_FOLDER_DATA_ID = UUID.fromString(System.getenv("TARGET_FOLDER_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    FolderItemParentRequest body =
        new FolderItemParentRequest()
            .data(
                new FolderNullableResourceIdentifier()
                    .type(FolderType.FOLDERS)
                    .id(TARGET_FOLDER_DATA_ID));

    try {
      FolderItemParentResponse result = apiInstance.updateFolderItemParent("folder:", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NotebooksFoldersApi#updateFolderItemParent");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
