package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.FolderCreateRequest;
import com.datadog.api.client.v2.model.FolderDetailResponse;
import com.datadog.api.client.v2.model.FolderInclude;
import com.datadog.api.client.v2.model.FolderItemParentAddRequest;
import com.datadog.api.client.v2.model.FolderItemParentRequest;
import com.datadog.api.client.v2.model.FolderItemParentResponse;
import com.datadog.api.client.v2.model.FolderItemsRequest;
import com.datadog.api.client.v2.model.FolderItemsResponse;
import com.datadog.api.client.v2.model.FolderListResponse;
import com.datadog.api.client.v2.model.FolderResponse;
import com.datadog.api.client.v2.model.FolderUpdateRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class NotebooksFoldersApi {
  private ApiClient apiClient;

  public NotebooksFoldersApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public NotebooksFoldersApi(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  /**
   * Get the API client.
   *
   * @return API client
   */
  public ApiClient getApiClient() {
    return apiClient;
  }

  /**
   * Set the API client.
   *
   * @param apiClient an instance of API client
   */
  public void setApiClient(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  /**
   * Move an item into a notebook folder.
   *
   * <p>See {@link #addFolderItemParentWithHttpInfo}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return FolderItemParentResponse
   * @throws ApiException if fails to make API call
   */
  public FolderItemParentResponse addFolderItemParent(String item, FolderItemParentAddRequest body)
      throws ApiException {
    return addFolderItemParentWithHttpInfo(item, body).getData();
  }

  /**
   * Move an item into a notebook folder.
   *
   * <p>See {@link #addFolderItemParentWithHttpInfoAsync}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return CompletableFuture&lt;FolderItemParentResponse&gt;
   */
  public CompletableFuture<FolderItemParentResponse> addFolderItemParentAsync(
      String item, FolderItemParentAddRequest body) {
    return addFolderItemParentWithHttpInfoAsync(item, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Move one notebook or folder into a destination folder by adding its parent relationship. The
   * item URL uses the item's existing ID, remains stable across moves, and has no source-folder
   * precondition.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return ApiResponse&lt;FolderItemParentResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderItemParentResponse> addFolderItemParentWithHttpInfo(
      String item, FolderItemParentAddRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "addFolderItemParent";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'item' is set
    if (item == null) {
      throw new ApiException(
          400, "Missing the required parameter 'item' when calling addFolderItemParent");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling addFolderItemParent");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/items/{item}/relationships/parent"
            .replaceAll("\\{" + "item" + "\\}", apiClient.escapeString(item.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.addFolderItemParent",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemParentResponse>() {});
  }

  /**
   * Move an item into a notebook folder.
   *
   * <p>See {@link #addFolderItemParentWithHttpInfo}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderItemParentResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderItemParentResponse>>
      addFolderItemParentWithHttpInfoAsync(String item, FolderItemParentAddRequest body) {
    // Check if unstable operation is enabled
    String operationId = "addFolderItemParent";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'item' is set
    if (item == null) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'item' when calling addFolderItemParent"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling addFolderItemParent"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/items/{item}/relationships/parent"
            .replaceAll("\\{" + "item" + "\\}", apiClient.escapeString(item.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.addFolderItemParent",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemParentResponse>() {});
  }

  /**
   * Add items to a notebook folder.
   *
   * <p>See {@link #addFolderItemsWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return FolderDetailResponse
   * @throws ApiException if fails to make API call
   */
  public FolderDetailResponse addFolderItems(UUID folderId, FolderItemsRequest body)
      throws ApiException {
    return addFolderItemsWithHttpInfo(folderId, body).getData();
  }

  /**
   * Add items to a notebook folder.
   *
   * <p>See {@link #addFolderItemsWithHttpInfoAsync}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;FolderDetailResponse&gt;
   */
  public CompletableFuture<FolderDetailResponse> addFolderItemsAsync(
      UUID folderId, FolderItemsRequest body) {
    return addFolderItemsWithHttpInfoAsync(folderId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Add notebooks or nested folders to a notebook folder. Items already filed in another folder
   * return <code>409</code>, and the API validates hierarchy constraints before writing. Existing
   * memberships remain unchanged, and an empty request is accepted as a no-op.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return ApiResponse&lt;FolderDetailResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderDetailResponse> addFolderItemsWithHttpInfo(
      UUID folderId, FolderItemsRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "addFolderItems";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'folderId' when calling addFolderItems");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling addFolderItems");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}/relationships/items"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.addFolderItems",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderDetailResponse>() {});
  }

  /**
   * Add items to a notebook folder.
   *
   * <p>See {@link #addFolderItemsWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderDetailResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderDetailResponse>> addFolderItemsWithHttpInfoAsync(
      UUID folderId, FolderItemsRequest body) {
    // Check if unstable operation is enabled
    String operationId = "addFolderItems";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'folderId' when calling addFolderItems"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling addFolderItems"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}/relationships/items"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.addFolderItems",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderDetailResponse>() {});
  }

  /**
   * Create a notebook folder.
   *
   * <p>See {@link #createFolderWithHttpInfo}.
   *
   * @param body (required)
   * @return FolderResponse
   * @throws ApiException if fails to make API call
   */
  public FolderResponse createFolder(FolderCreateRequest body) throws ApiException {
    return createFolderWithHttpInfo(body).getData();
  }

  /**
   * Create a notebook folder.
   *
   * <p>See {@link #createFolderWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;FolderResponse&gt;
   */
  public CompletableFuture<FolderResponse> createFolderAsync(FolderCreateRequest body) {
    return createFolderWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a notebook folder, optionally adding existing notebooks and nesting existing folders.
   *
   * @param body (required)
   * @return ApiResponse&lt;FolderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderResponse> createFolderWithHttpInfo(FolderCreateRequest body)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createFolder");
    }
    // create path and map variables
    String localVarPath = "/api/v2/folders";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.createFolder",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderResponse>() {});
  }

  /**
   * Create a notebook folder.
   *
   * <p>See {@link #createFolderWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderResponse>> createFolderWithHttpInfoAsync(
      FolderCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FolderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling createFolder"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/folders";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.createFolder",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderResponse>() {});
  }

  /**
   * Delete a notebook folder.
   *
   * <p>See {@link #deleteFolderWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteFolder(UUID folderId) throws ApiException {
    deleteFolderWithHttpInfo(folderId);
  }

  /**
   * Delete a notebook folder.
   *
   * <p>See {@link #deleteFolderWithHttpInfoAsync}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteFolderAsync(UUID folderId) {
    return deleteFolderWithHttpInfoAsync(folderId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an empty notebook folder. A non-empty folder returns <code>409 folder_not_empty</code>.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteFolderWithHttpInfo(UUID folderId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'folderId' when calling deleteFolder");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.deleteFolder",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete a notebook folder.
   *
   * <p>See {@link #deleteFolderWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteFolderWithHttpInfoAsync(UUID folderId) {
    // Check if unstable operation is enabled
    String operationId = "deleteFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'folderId' when calling deleteFolder"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.deleteFolder",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /** Manage optional parameters to getFolder. */
  public static class GetFolderOptionalParameters {
    private FolderInclude include;

    /**
     * Set include.
     *
     * @param include Include the visible direct contents in the top-level <code>included</code>
     *     array. (optional)
     * @return GetFolderOptionalParameters
     */
    public GetFolderOptionalParameters include(FolderInclude include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Get a notebook folder.
   *
   * <p>See {@link #getFolderWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return FolderDetailResponse
   * @throws ApiException if fails to make API call
   */
  public FolderDetailResponse getFolder(UUID folderId) throws ApiException {
    return getFolderWithHttpInfo(folderId, new GetFolderOptionalParameters()).getData();
  }

  /**
   * Get a notebook folder.
   *
   * <p>See {@link #getFolderWithHttpInfoAsync}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return CompletableFuture&lt;FolderDetailResponse&gt;
   */
  public CompletableFuture<FolderDetailResponse> getFolderAsync(UUID folderId) {
    return getFolderWithHttpInfoAsync(folderId, new GetFolderOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a notebook folder.
   *
   * <p>See {@link #getFolderWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param parameters Optional parameters for the request.
   * @return FolderDetailResponse
   * @throws ApiException if fails to make API call
   */
  public FolderDetailResponse getFolder(UUID folderId, GetFolderOptionalParameters parameters)
      throws ApiException {
    return getFolderWithHttpInfo(folderId, parameters).getData();
  }

  /**
   * Get a notebook folder.
   *
   * <p>See {@link #getFolderWithHttpInfoAsync}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;FolderDetailResponse&gt;
   */
  public CompletableFuture<FolderDetailResponse> getFolderAsync(
      UUID folderId, GetFolderOptionalParameters parameters) {
    return getFolderWithHttpInfoAsync(folderId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get notebook folder metadata and direct-content relationship linkage. Set <code>include=items
   * </code> to include the visible direct contents as JSON:API included resources. Expanded folder
   * trees are not supported.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;FolderDetailResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderDetailResponse> getFolderWithHttpInfo(
      UUID folderId, GetFolderOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'folderId' when calling getFolder");
    }
    FolderInclude include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.getFolder",
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderDetailResponse>() {});
  }

  /**
   * Get a notebook folder.
   *
   * <p>See {@link #getFolderWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;FolderDetailResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderDetailResponse>> getFolderWithHttpInfoAsync(
      UUID folderId, GetFolderOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'folderId' when calling getFolder"));
      return result;
    }
    FolderInclude include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.getFolder",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderDetailResponse>() {});
  }

  /**
   * List items in a notebook folder.
   *
   * <p>See {@link #listFolderItemsWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return FolderItemsResponse
   * @throws ApiException if fails to make API call
   */
  public FolderItemsResponse listFolderItems(UUID folderId) throws ApiException {
    return listFolderItemsWithHttpInfo(folderId).getData();
  }

  /**
   * List items in a notebook folder.
   *
   * <p>See {@link #listFolderItemsWithHttpInfoAsync}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return CompletableFuture&lt;FolderItemsResponse&gt;
   */
  public CompletableFuture<FolderItemsResponse> listFolderItemsAsync(UUID folderId) {
    return listFolderItemsWithHttpInfoAsync(folderId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the visible notebooks and nested folders directly contained in a notebook folder. Expanded
   * folder trees are not supported.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return ApiResponse&lt;FolderItemsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderItemsResponse> listFolderItemsWithHttpInfo(UUID folderId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listFolderItems";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'folderId' when calling listFolderItems");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}/items"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.listFolderItems",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemsResponse>() {});
  }

  /**
   * List items in a notebook folder.
   *
   * <p>See {@link #listFolderItemsWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderItemsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderItemsResponse>> listFolderItemsWithHttpInfoAsync(
      UUID folderId) {
    // Check if unstable operation is enabled
    String operationId = "listFolderItems";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderItemsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      CompletableFuture<ApiResponse<FolderItemsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'folderId' when calling listFolderItems"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}/items"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.listFolderItems",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderItemsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemsResponse>() {});
  }

  /** Manage optional parameters to listFolders. */
  public static class ListFoldersOptionalParameters {
    private Boolean filterFavorited;
    private String filterQ;
    private String filterAuthorId;
    private String filterTeamId;
    private Boolean filterRootOnly;
    private String filterResourceId;
    private Long pageNumber;
    private Long pageSize;
    private String sort;

    /**
     * Set filterFavorited.
     *
     * @param filterFavorited Return only notebook folders favorited by the requesting user when
     *     true. (optional, default to false)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters filterFavorited(Boolean filterFavorited) {
      this.filterFavorited = filterFavorited;
      return this;
    }

    /**
     * Set filterQ.
     *
     * @param filterQ Case-insensitive literal substring search on the notebook folder name.
     *     (optional)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters filterQ(String filterQ) {
      this.filterQ = filterQ;
      return this;
    }

    /**
     * Set filterAuthorId.
     *
     * @param filterAuthorId Comma-separated author UUIDs. A notebook folder matches any supplied
     *     author and must also match the team filter when both are set. (optional)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters filterAuthorId(String filterAuthorId) {
      this.filterAuthorId = filterAuthorId;
      return this;
    }

    /**
     * Set filterTeamId.
     *
     * @param filterTeamId Comma-separated list of up to 20 team UUIDs. A notebook folder matches if
     *     its author belongs to at least one of the specified teams. Using this filter requires
     *     both <code>teams_read</code> and <code>notebooks_read</code> permissions. (optional)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters filterTeamId(String filterTeamId) {
      this.filterTeamId = filterTeamId;
      return this;
    }

    /**
     * Set filterRootOnly.
     *
     * @param filterRootOnly Exclude notebook folders nested in another active folder when true.
     *     (optional, default to false)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters filterRootOnly(Boolean filterRootOnly) {
      this.filterRootOnly = filterRootOnly;
      return this;
    }

    /**
     * Set filterResourceId.
     *
     * @param filterResourceId Return only notebook folders directly containing this visible
     *     notebook ID. (optional)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters filterResourceId(String filterResourceId) {
      this.filterResourceId = filterResourceId;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Page number, starting at 1. (optional, default to 1)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum notebook folders per page. (optional, default to 25)
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Comma-separated fields from name, modified_at, created_at, and is_favorited.
     *     Prefix a field with <code>-</code> for descending order. (optional, default to
     *     "-is_favorited,-modified_at")
     * @return ListFoldersOptionalParameters
     */
    public ListFoldersOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * List notebook folders.
   *
   * <p>See {@link #listFoldersWithHttpInfo}.
   *
   * @return FolderListResponse
   * @throws ApiException if fails to make API call
   */
  public FolderListResponse listFolders() throws ApiException {
    return listFoldersWithHttpInfo(new ListFoldersOptionalParameters()).getData();
  }

  /**
   * List notebook folders.
   *
   * <p>See {@link #listFoldersWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;FolderListResponse&gt;
   */
  public CompletableFuture<FolderListResponse> listFoldersAsync() {
    return listFoldersWithHttpInfoAsync(new ListFoldersOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List notebook folders.
   *
   * <p>See {@link #listFoldersWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return FolderListResponse
   * @throws ApiException if fails to make API call
   */
  public FolderListResponse listFolders(ListFoldersOptionalParameters parameters)
      throws ApiException {
    return listFoldersWithHttpInfo(parameters).getData();
  }

  /**
   * List notebook folders.
   *
   * <p>See {@link #listFoldersWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;FolderListResponse&gt;
   */
  public CompletableFuture<FolderListResponse> listFoldersAsync(
      ListFoldersOptionalParameters parameters) {
    return listFoldersWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List notebook folders visible in the current organization, with filtering, sorting, and
   * pagination. Favorite metadata and filtering are read-only; this API does not include favorite
   * mutations.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;FolderListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderListResponse> listFoldersWithHttpInfo(
      ListFoldersOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listFolders";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Boolean filterFavorited = parameters.filterFavorited;
    String filterQ = parameters.filterQ;
    String filterAuthorId = parameters.filterAuthorId;
    String filterTeamId = parameters.filterTeamId;
    Boolean filterRootOnly = parameters.filterRootOnly;
    String filterResourceId = parameters.filterResourceId;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    String sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/folders";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[favorited]", filterFavorited));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[q]", filterQ));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[author_id]", filterAuthorId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[team_id]", filterTeamId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[root_only]", filterRootOnly));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[resource_id]", filterResourceId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.listFolders",
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderListResponse>() {});
  }

  /**
   * List notebook folders.
   *
   * <p>See {@link #listFoldersWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;FolderListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderListResponse>> listFoldersWithHttpInfoAsync(
      ListFoldersOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listFolders";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Boolean filterFavorited = parameters.filterFavorited;
    String filterQ = parameters.filterQ;
    String filterAuthorId = parameters.filterAuthorId;
    String filterTeamId = parameters.filterTeamId;
    Boolean filterRootOnly = parameters.filterRootOnly;
    String filterResourceId = parameters.filterResourceId;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    String sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/folders";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[favorited]", filterFavorited));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[q]", filterQ));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[author_id]", filterAuthorId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[team_id]", filterTeamId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[root_only]", filterRootOnly));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[resource_id]", filterResourceId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.listFolders",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderListResponse>() {});
  }

  /**
   * Detach an item from its parent folder.
   *
   * <p>See {@link #removeFolderItemParentWithHttpInfo}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @return FolderItemParentResponse
   * @throws ApiException if fails to make API call
   */
  public FolderItemParentResponse removeFolderItemParent(String item) throws ApiException {
    return removeFolderItemParentWithHttpInfo(item).getData();
  }

  /**
   * Detach an item from its parent folder.
   *
   * <p>See {@link #removeFolderItemParentWithHttpInfoAsync}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @return CompletableFuture&lt;FolderItemParentResponse&gt;
   */
  public CompletableFuture<FolderItemParentResponse> removeFolderItemParentAsync(String item) {
    return removeFolderItemParentWithHttpInfoAsync(item)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Detach one notebook or folder from its parent folder without deleting the item. The detached
   * item becomes a top-level item. The API ignores an item that has no parent.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @return ApiResponse&lt;FolderItemParentResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderItemParentResponse> removeFolderItemParentWithHttpInfo(String item)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "removeFolderItemParent";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'item' is set
    if (item == null) {
      throw new ApiException(
          400, "Missing the required parameter 'item' when calling removeFolderItemParent");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/items/{item}/relationships/parent"
            .replaceAll("\\{" + "item" + "\\}", apiClient.escapeString(item.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.removeFolderItemParent",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemParentResponse>() {});
  }

  /**
   * Detach an item from its parent folder.
   *
   * <p>See {@link #removeFolderItemParentWithHttpInfo}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderItemParentResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderItemParentResponse>>
      removeFolderItemParentWithHttpInfoAsync(String item) {
    // Check if unstable operation is enabled
    String operationId = "removeFolderItemParent";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'item' is set
    if (item == null) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'item' when calling removeFolderItemParent"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/items/{item}/relationships/parent"
            .replaceAll("\\{" + "item" + "\\}", apiClient.escapeString(item.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.removeFolderItemParent",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemParentResponse>() {});
  }

  /**
   * Remove items from a notebook folder.
   *
   * <p>See {@link #removeFolderItemsWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return FolderDetailResponse
   * @throws ApiException if fails to make API call
   */
  public FolderDetailResponse removeFolderItems(UUID folderId, FolderItemsRequest body)
      throws ApiException {
    return removeFolderItemsWithHttpInfo(folderId, body).getData();
  }

  /**
   * Remove items from a notebook folder.
   *
   * <p>See {@link #removeFolderItemsWithHttpInfoAsync}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;FolderDetailResponse&gt;
   */
  public CompletableFuture<FolderDetailResponse> removeFolderItemsAsync(
      UUID folderId, FolderItemsRequest body) {
    return removeFolderItemsWithHttpInfoAsync(folderId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Remove memberships from a notebook folder without deleting the underlying notebooks or nested
   * folders. The API ignores IDs that are not direct members and accepts an empty request as a
   * no-op.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return ApiResponse&lt;FolderDetailResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderDetailResponse> removeFolderItemsWithHttpInfo(
      UUID folderId, FolderItemsRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "removeFolderItems";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'folderId' when calling removeFolderItems");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling removeFolderItems");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}/relationships/items"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.removeFolderItems",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderDetailResponse>() {});
  }

  /**
   * Remove items from a notebook folder.
   *
   * <p>See {@link #removeFolderItemsWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderDetailResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderDetailResponse>> removeFolderItemsWithHttpInfoAsync(
      UUID folderId, FolderItemsRequest body) {
    // Check if unstable operation is enabled
    String operationId = "removeFolderItems";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'folderId' when calling removeFolderItems"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling removeFolderItems"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}/relationships/items"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.removeFolderItems",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderDetailResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderDetailResponse>() {});
  }

  /**
   * Update a notebook folder.
   *
   * <p>See {@link #updateFolderWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return FolderResponse
   * @throws ApiException if fails to make API call
   */
  public FolderResponse updateFolder(UUID folderId, FolderUpdateRequest body) throws ApiException {
    return updateFolderWithHttpInfo(folderId, body).getData();
  }

  /**
   * Update a notebook folder.
   *
   * <p>See {@link #updateFolderWithHttpInfoAsync}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;FolderResponse&gt;
   */
  public CompletableFuture<FolderResponse> updateFolderAsync(
      UUID folderId, FolderUpdateRequest body) {
    return updateFolderWithHttpInfoAsync(folderId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Rename a notebook folder or update its description. Omit a property to leave it unchanged, or
   * set <code>description</code> to null to clear the description.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return ApiResponse&lt;FolderResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderResponse> updateFolderWithHttpInfo(
      UUID folderId, FolderUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'folderId' when calling updateFolder");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateFolder");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.updateFolder",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderResponse>() {});
  }

  /**
   * Update a notebook folder.
   *
   * <p>See {@link #updateFolderWithHttpInfo}.
   *
   * @param folderId The notebook folder UUID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderResponse>> updateFolderWithHttpInfoAsync(
      UUID folderId, FolderUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateFolder";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      CompletableFuture<ApiResponse<FolderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'folderId' when calling updateFolder"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FolderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling updateFolder"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/{folder_id}"
            .replaceAll("\\{" + "folder_id" + "\\}", apiClient.escapeString(folderId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.updateFolder",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderResponse>() {});
  }

  /**
   * Update an item&#39;s parent folder.
   *
   * <p>See {@link #updateFolderItemParentWithHttpInfo}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return FolderItemParentResponse
   * @throws ApiException if fails to make API call
   */
  public FolderItemParentResponse updateFolderItemParent(String item, FolderItemParentRequest body)
      throws ApiException {
    return updateFolderItemParentWithHttpInfo(item, body).getData();
  }

  /**
   * Update an item&#39;s parent folder.
   *
   * <p>See {@link #updateFolderItemParentWithHttpInfoAsync}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return CompletableFuture&lt;FolderItemParentResponse&gt;
   */
  public CompletableFuture<FolderItemParentResponse> updateFolderItemParentAsync(
      String item, FolderItemParentRequest body) {
    return updateFolderItemParentWithHttpInfoAsync(item, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Move or file one notebook or folder by updating its parent relationship. Set <code>data</code>
   * to null to detach the item from its folder. The item URL is stable across moves and has no
   * source-folder precondition.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return ApiResponse&lt;FolderItemParentResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<FolderItemParentResponse> updateFolderItemParentWithHttpInfo(
      String item, FolderItemParentRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateFolderItemParent";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'item' is set
    if (item == null) {
      throw new ApiException(
          400, "Missing the required parameter 'item' when calling updateFolderItemParent");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateFolderItemParent");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/items/{item}/relationships/parent"
            .replaceAll("\\{" + "item" + "\\}", apiClient.escapeString(item.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.NotebooksFoldersApi.updateFolderItemParent",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemParentResponse>() {});
  }

  /**
   * Update an item&#39;s parent folder.
   *
   * <p>See {@link #updateFolderItemParentWithHttpInfo}.
   *
   * @param item The item type and ID. Use <code>notebook:</code> followed by a positive notebook
   *     ID, such as <code>notebook:1234</code>, or <code>folder:</code> followed by a folder UUID.
   *     The API validates the folder UUID and returns <code>400</code> if it is invalid. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;FolderItemParentResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<FolderItemParentResponse>>
      updateFolderItemParentWithHttpInfoAsync(String item, FolderItemParentRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateFolderItemParent";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'item' is set
    if (item == null) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'item' when calling updateFolderItemParent"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateFolderItemParent"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/folders/items/{item}/relationships/parent"
            .replaceAll("\\{" + "item" + "\\}", apiClient.escapeString(item.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.NotebooksFoldersApi.updateFolderItemParent",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<FolderItemParentResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<FolderItemParentResponse>() {});
  }
}
