// Detach initial folder contents returns empty linkage

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.NotebooksFoldersApi;
import com.datadog.api.client.v2.model.FolderDetailResponse;
import com.datadog.api.client.v2.model.FolderItemResourceIdentifier;
import com.datadog.api.client.v2.model.FolderItemsRequest;
import com.datadog.api.client.v2.model.FolderNotebookResourceIdentifier;
import com.datadog.api.client.v2.model.FolderNotebookType;
import com.datadog.api.client.v2.model.FolderResourceIdentifier;
import com.datadog.api.client.v2.model.FolderType;
import java.util.Arrays;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.deleteFolder", true);
    defaultClient.setUnstableOperationEnabled("v2.removeFolderItems", true);
    NotebooksFoldersApi apiInstance = new NotebooksFoldersApi(defaultClient);

    // there is a valid "folder_with_initial_contents" in the system
    UUID FOLDER_WITH_INITIAL_CONTENTS_DATA_ID = null;
    try {
      FOLDER_WITH_INITIAL_CONTENTS_DATA_ID =
          UUID.fromString(System.getenv("FOLDER_WITH_INITIAL_CONTENTS_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    // there is a valid "destination_folder" in the system
    UUID DESTINATION_FOLDER_DATA_ID = null;
    try {
      DESTINATION_FOLDER_DATA_ID = UUID.fromString(System.getenv("DESTINATION_FOLDER_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    // there is a valid "notebook" in the system
    Long NOTEBOOK_DATA_ID = Long.parseLong(System.getenv("NOTEBOOK_DATA_ID"));

    FolderItemsRequest body =
        new FolderItemsRequest()
            .data(
                Arrays.asList(
                    new FolderItemResourceIdentifier(
                        new FolderResourceIdentifier()
                            .type(FolderType.FOLDERS)
                            .id(DESTINATION_FOLDER_DATA_ID)),
                    new FolderItemResourceIdentifier(
                        new FolderNotebookResourceIdentifier()
                            .type(FolderNotebookType.NOTEBOOKS)
                            .id("123456"))));

    try {
      FolderDetailResponse result =
          apiInstance.removeFolderItems(FOLDER_WITH_INITIAL_CONTENTS_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling NotebooksFoldersApi#removeFolderItems");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
