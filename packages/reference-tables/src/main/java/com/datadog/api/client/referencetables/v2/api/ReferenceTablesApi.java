package com.datadog.api.client.referencetables.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.referencetables.v2.model.BatchDeleteRowsRequestArray;
import com.datadog.api.client.referencetables.v2.model.BatchRowsQueryRequest;
import com.datadog.api.client.referencetables.v2.model.BatchRowsQueryResponse;
import com.datadog.api.client.referencetables.v2.model.BatchUpsertRowsRequestArray;
import com.datadog.api.client.referencetables.v2.model.CreateTableRequest;
import com.datadog.api.client.referencetables.v2.model.CreateUploadRequest;
import com.datadog.api.client.referencetables.v2.model.CreateUploadResponse;
import com.datadog.api.client.referencetables.v2.model.ListRowsResponse;
import com.datadog.api.client.referencetables.v2.model.PatchTableRequest;
import com.datadog.api.client.referencetables.v2.model.ReferenceTableSortType;
import com.datadog.api.client.referencetables.v2.model.TableResultV2;
import com.datadog.api.client.referencetables.v2.model.TableResultV2Array;
import com.datadog.api.client.referencetables.v2.model.TableRowResourceArray;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ReferenceTablesApi {
  private ApiClient apiClient;

  public ReferenceTablesApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ReferenceTablesApi(ApiClient apiClient) {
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
   * Batch rows query.
   *
   * <p>See {@link #batchRowsQueryWithHttpInfo}.
   *
   * @param body (required)
   * @return BatchRowsQueryResponse
   * @throws ApiException if fails to make API call
   */
  public BatchRowsQueryResponse batchRowsQuery(BatchRowsQueryRequest body) throws ApiException {
    return batchRowsQueryWithHttpInfo(body).getData();
  }

  /**
   * Batch rows query.
   *
   * <p>See {@link #batchRowsQueryWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;BatchRowsQueryResponse&gt;
   */
  public CompletableFuture<BatchRowsQueryResponse> batchRowsQueryAsync(BatchRowsQueryRequest body) {
    return batchRowsQueryWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Batch query reference table rows by their primary key values. Returns only found rows in the
   * included array.
   *
   * @param body (required)
   * @return ApiResponse&lt;BatchRowsQueryResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successfully retrieved rows. Some or all requested rows were found. Response includes found rows in the included section. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<BatchRowsQueryResponse> batchRowsQueryWithHttpInfo(BatchRowsQueryRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling batchRowsQuery");
    }
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/queries/batch-rows";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.batchRowsQuery",
            null,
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
        new GenericType<BatchRowsQueryResponse>() {});
  }

  /**
   * Batch rows query.
   *
   * <p>See {@link #batchRowsQueryWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;BatchRowsQueryResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<BatchRowsQueryResponse>> batchRowsQueryWithHttpInfoAsync(
      BatchRowsQueryRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<BatchRowsQueryResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling batchRowsQuery"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/queries/batch-rows";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.batchRowsQuery",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<BatchRowsQueryResponse>> result = new CompletableFuture<>();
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
        new GenericType<BatchRowsQueryResponse>() {});
  }

  /**
   * Create reference table.
   *
   * <p>See {@link #createReferenceTableWithHttpInfo}.
   *
   * @param body (required)
   * @return TableResultV2
   * @throws ApiException if fails to make API call
   */
  public TableResultV2 createReferenceTable(CreateTableRequest body) throws ApiException {
    return createReferenceTableWithHttpInfo(body).getData();
  }

  /**
   * Create reference table.
   *
   * <p>See {@link #createReferenceTableWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;TableResultV2&gt;
   */
  public CompletableFuture<TableResultV2> createReferenceTableAsync(CreateTableRequest body) {
    return createReferenceTableWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Creates a reference table. You can provide data in two ways: 1. Call POST
   * /api/v2/reference-tables/upload to get an upload ID. Then, PUT the CSV data (not the file
   * itself) in chunks to each URL in the request body. Finally, call this POST endpoint with <code>
   * upload_id</code> in <code>file_metadata</code>. 2. Provide <code>access_details</code> in
   * <code>file_metadata</code> pointing to a CSV file in cloud storage.
   *
   * @param body (required)
   * @return ApiResponse&lt;TableResultV2&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TableResultV2> createReferenceTableWithHttpInfo(CreateTableRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createReferenceTable");
    }
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/tables";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.createReferenceTable",
            null,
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
        new GenericType<TableResultV2>() {});
  }

  /**
   * Create reference table.
   *
   * <p>See {@link #createReferenceTableWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TableResultV2&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TableResultV2>> createReferenceTableWithHttpInfoAsync(
      CreateTableRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TableResultV2>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createReferenceTable"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/tables";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.createReferenceTable",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TableResultV2>> result = new CompletableFuture<>();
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
        new GenericType<TableResultV2>() {});
  }

  /**
   * Create reference table upload.
   *
   * <p>See {@link #createReferenceTableUploadWithHttpInfo}.
   *
   * @param body (required)
   * @return CreateUploadResponse
   * @throws ApiException if fails to make API call
   */
  public CreateUploadResponse createReferenceTableUpload(CreateUploadRequest body)
      throws ApiException {
    return createReferenceTableUploadWithHttpInfo(body).getData();
  }

  /**
   * Create reference table upload.
   *
   * <p>See {@link #createReferenceTableUploadWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;CreateUploadResponse&gt;
   */
  public CompletableFuture<CreateUploadResponse> createReferenceTableUploadAsync(
      CreateUploadRequest body) {
    return createReferenceTableUploadWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a reference table upload for bulk data ingestion
   *
   * @param body (required)
   * @return ApiResponse&lt;CreateUploadResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CreateUploadResponse> createReferenceTableUploadWithHttpInfo(
      CreateUploadRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createReferenceTableUpload");
    }
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/uploads";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.createReferenceTableUpload",
            null,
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
        new GenericType<CreateUploadResponse>() {});
  }

  /**
   * Create reference table upload.
   *
   * <p>See {@link #createReferenceTableUploadWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CreateUploadResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CreateUploadResponse>>
      createReferenceTableUploadWithHttpInfoAsync(CreateUploadRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CreateUploadResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createReferenceTableUpload"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/uploads";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.createReferenceTableUpload",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CreateUploadResponse>> result = new CompletableFuture<>();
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
        new GenericType<CreateUploadResponse>() {});
  }

  /**
   * Delete rows.
   *
   * <p>See {@link #deleteRowsWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to delete rows from (required)
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteRows(String id, BatchDeleteRowsRequestArray body) throws ApiException {
    deleteRowsWithHttpInfo(id, body);
  }

  /**
   * Delete rows.
   *
   * <p>See {@link #deleteRowsWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to delete rows from (required)
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteRowsAsync(String id, BatchDeleteRowsRequestArray body) {
    return deleteRowsWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete multiple rows from a Reference Table by their primary key values.
   *
   * @param id Unique identifier of the reference table to delete rows from (required)
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Rows deleted successfully </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 412 </td><td> Precondition Failed </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteRowsWithHttpInfo(String id, BatchDeleteRowsRequestArray body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling deleteRows");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling deleteRows");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.deleteRows",
            null,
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
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete rows.
   *
   * <p>See {@link #deleteRowsWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to delete rows from (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteRowsWithHttpInfoAsync(
      String id, BatchDeleteRowsRequestArray body) {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling deleteRows"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling deleteRows"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.deleteRows",
              null,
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
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Delete table.
   *
   * <p>See {@link #deleteTableWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to delete (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTable(String id) throws ApiException {
    deleteTableWithHttpInfo(id);
  }

  /**
   * Delete table.
   *
   * <p>See {@link #deleteTableWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to delete (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteTableAsync(String id) {
    return deleteTableWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a reference table by ID
   *
   * @param id Unique identifier of the reference table to delete (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteTableWithHttpInfo(String id) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling deleteTable");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.deleteTable",
            null,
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
   * Delete table.
   *
   * <p>See {@link #deleteTableWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to delete (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteTableWithHttpInfoAsync(String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling deleteTable"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.deleteTable",
              null,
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

  /**
   * Get rows by id.
   *
   * <p>See {@link #getRowsByIDWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to get rows from (required)
   * @param rowId List of row IDs (primary key values) to retrieve from the reference table.
   *     (required)
   * @return TableRowResourceArray
   * @throws ApiException if fails to make API call
   */
  public TableRowResourceArray getRowsByID(String id, List<String> rowId) throws ApiException {
    return getRowsByIDWithHttpInfo(id, rowId).getData();
  }

  /**
   * Get rows by id.
   *
   * <p>See {@link #getRowsByIDWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to get rows from (required)
   * @param rowId List of row IDs (primary key values) to retrieve from the reference table.
   *     (required)
   * @return CompletableFuture&lt;TableRowResourceArray&gt;
   */
  public CompletableFuture<TableRowResourceArray> getRowsByIDAsync(String id, List<String> rowId) {
    return getRowsByIDWithHttpInfoAsync(id, rowId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get reference table rows by their primary key values.
   *
   * @param id Unique identifier of the reference table to get rows from (required)
   * @param rowId List of row IDs (primary key values) to retrieve from the reference table.
   *     (required)
   * @return ApiResponse&lt;TableRowResourceArray&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Some or all requested rows were found. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TableRowResourceArray> getRowsByIDWithHttpInfo(String id, List<String> rowId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getRowsByID");
    }

    // verify the required parameter 'rowId' is set
    if (rowId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'rowId' when calling getRowsByID");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "row_id", rowId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.getRowsByID",
            null,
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
        new GenericType<TableRowResourceArray>() {});
  }

  /**
   * Get rows by id.
   *
   * <p>See {@link #getRowsByIDWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to get rows from (required)
   * @param rowId List of row IDs (primary key values) to retrieve from the reference table.
   *     (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TableRowResourceArray&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TableRowResourceArray>> getRowsByIDWithHttpInfoAsync(
      String id, List<String> rowId) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<TableRowResourceArray>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling getRowsByID"));
      return result;
    }

    // verify the required parameter 'rowId' is set
    if (rowId == null) {
      CompletableFuture<ApiResponse<TableRowResourceArray>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'rowId' when calling getRowsByID"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "row_id", rowId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.getRowsByID",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TableRowResourceArray>> result = new CompletableFuture<>();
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
        new GenericType<TableRowResourceArray>() {});
  }

  /**
   * Get table.
   *
   * <p>See {@link #getTableWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to retrieve (required)
   * @return TableResultV2
   * @throws ApiException if fails to make API call
   */
  public TableResultV2 getTable(String id) throws ApiException {
    return getTableWithHttpInfo(id).getData();
  }

  /**
   * Get table.
   *
   * <p>See {@link #getTableWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to retrieve (required)
   * @return CompletableFuture&lt;TableResultV2&gt;
   */
  public CompletableFuture<TableResultV2> getTableAsync(String id) {
    return getTableWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a reference table by ID
   *
   * @param id Unique identifier of the reference table to retrieve (required)
   * @return ApiResponse&lt;TableResultV2&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TableResultV2> getTableWithHttpInfo(String id) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getTable");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.getTable",
            null,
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
        new GenericType<TableResultV2>() {});
  }

  /**
   * Get table.
   *
   * <p>See {@link #getTableWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to retrieve (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TableResultV2&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TableResultV2>> getTableWithHttpInfoAsync(String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<TableResultV2>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling getTable"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.getTable",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TableResultV2>> result = new CompletableFuture<>();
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
        new GenericType<TableResultV2>() {});
  }

  /** Manage optional parameters to listReferenceTableRows. */
  public static class ListReferenceTableRowsOptionalParameters {
    private Long pageLimit;
    private String pageContinuationToken;

    /**
     * Set pageLimit.
     *
     * @param pageLimit Number of rows to return per page. Defaults to 100, maximum is 1000.
     *     (optional, default to 100)
     * @return ListReferenceTableRowsOptionalParameters
     */
    public ListReferenceTableRowsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageContinuationToken.
     *
     * @param pageContinuationToken Opaque cursor from the previous response's next link. Pass this
     *     to retrieve the next page on the same consistent snapshot. (optional)
     * @return ListReferenceTableRowsOptionalParameters
     */
    public ListReferenceTableRowsOptionalParameters pageContinuationToken(
        String pageContinuationToken) {
      this.pageContinuationToken = pageContinuationToken;
      return this;
    }
  }

  /**
   * List rows.
   *
   * <p>See {@link #listReferenceTableRowsWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to list rows from. (required)
   * @return ListRowsResponse
   * @throws ApiException if fails to make API call
   */
  public ListRowsResponse listReferenceTableRows(String id) throws ApiException {
    return listReferenceTableRowsWithHttpInfo(id, new ListReferenceTableRowsOptionalParameters())
        .getData();
  }

  /**
   * List rows.
   *
   * <p>See {@link #listReferenceTableRowsWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to list rows from. (required)
   * @return CompletableFuture&lt;ListRowsResponse&gt;
   */
  public CompletableFuture<ListRowsResponse> listReferenceTableRowsAsync(String id) {
    return listReferenceTableRowsWithHttpInfoAsync(
            id, new ListReferenceTableRowsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List rows.
   *
   * <p>See {@link #listReferenceTableRowsWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to list rows from. (required)
   * @param parameters Optional parameters for the request.
   * @return ListRowsResponse
   * @throws ApiException if fails to make API call
   */
  public ListRowsResponse listReferenceTableRows(
      String id, ListReferenceTableRowsOptionalParameters parameters) throws ApiException {
    return listReferenceTableRowsWithHttpInfo(id, parameters).getData();
  }

  /**
   * List rows.
   *
   * <p>See {@link #listReferenceTableRowsWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to list rows from. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListRowsResponse&gt;
   */
  public CompletableFuture<ListRowsResponse> listReferenceTableRowsAsync(
      String id, ListReferenceTableRowsOptionalParameters parameters) {
    return listReferenceTableRowsWithHttpInfoAsync(id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all rows in a reference table using cursor-based pagination. Pass the <code>
   * page[continuation_token]</code> from the previous response to fetch the next page on the same
   * consistent snapshot. Returns 400 for tables with more than 10,000,000 rows.
   *
   * @param id Unique identifier of the reference table to list rows from. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListRowsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ListRowsResponse> listReferenceTableRowsWithHttpInfo(
      String id, ListReferenceTableRowsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling listReferenceTableRows");
    }
    Long pageLimit = parameters.pageLimit;
    String pageContinuationToken = parameters.pageContinuationToken;
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows/list"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "page[continuation_token]", pageContinuationToken));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.listReferenceTableRows",
            null,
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
        new GenericType<ListRowsResponse>() {});
  }

  /**
   * List rows.
   *
   * <p>See {@link #listReferenceTableRowsWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to list rows from. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListRowsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListRowsResponse>> listReferenceTableRowsWithHttpInfoAsync(
      String id, ListReferenceTableRowsOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<ListRowsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling listReferenceTableRows"));
      return result;
    }
    Long pageLimit = parameters.pageLimit;
    String pageContinuationToken = parameters.pageContinuationToken;
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows/list"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "page[continuation_token]", pageContinuationToken));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.listReferenceTableRows",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListRowsResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListRowsResponse>() {});
  }

  /** Manage optional parameters to listTables. */
  public static class ListTablesOptionalParameters {
    private Long pageLimit;
    private Long pageOffset;
    private ReferenceTableSortType sort;
    private String filterStatus;
    private String filterTableNameExact;
    private String filterTableNameContains;

    /**
     * Set pageLimit.
     *
     * @param pageLimit Number of tables to return. (optional, default to 15)
     * @return ListTablesOptionalParameters
     */
    public ListTablesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Number of tables to skip for pagination. (optional, default to 0)
     * @return ListTablesOptionalParameters
     */
    public ListTablesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort field and direction for the list of reference tables. Use field name for
     *     ascending, prefix with "-" for descending. (optional, default to "-updated_at")
     * @return ListTablesOptionalParameters
     */
    public ListTablesOptionalParameters sort(ReferenceTableSortType sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set filterStatus.
     *
     * @param filterStatus Filter by table status. (optional)
     * @return ListTablesOptionalParameters
     */
    public ListTablesOptionalParameters filterStatus(String filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set filterTableNameExact.
     *
     * @param filterTableNameExact Filter by exact table name match. (optional)
     * @return ListTablesOptionalParameters
     */
    public ListTablesOptionalParameters filterTableNameExact(String filterTableNameExact) {
      this.filterTableNameExact = filterTableNameExact;
      return this;
    }

    /**
     * Set filterTableNameContains.
     *
     * @param filterTableNameContains Filter by table name containing substring. (optional)
     * @return ListTablesOptionalParameters
     */
    public ListTablesOptionalParameters filterTableNameContains(String filterTableNameContains) {
      this.filterTableNameContains = filterTableNameContains;
      return this;
    }
  }

  /**
   * List tables.
   *
   * <p>See {@link #listTablesWithHttpInfo}.
   *
   * @return TableResultV2Array
   * @throws ApiException if fails to make API call
   */
  public TableResultV2Array listTables() throws ApiException {
    return listTablesWithHttpInfo(new ListTablesOptionalParameters()).getData();
  }

  /**
   * List tables.
   *
   * <p>See {@link #listTablesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;TableResultV2Array&gt;
   */
  public CompletableFuture<TableResultV2Array> listTablesAsync() {
    return listTablesWithHttpInfoAsync(new ListTablesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tables.
   *
   * <p>See {@link #listTablesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return TableResultV2Array
   * @throws ApiException if fails to make API call
   */
  public TableResultV2Array listTables(ListTablesOptionalParameters parameters)
      throws ApiException {
    return listTablesWithHttpInfo(parameters).getData();
  }

  /**
   * List tables.
   *
   * <p>See {@link #listTablesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TableResultV2Array&gt;
   */
  public CompletableFuture<TableResultV2Array> listTablesAsync(
      ListTablesOptionalParameters parameters) {
    return listTablesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all reference tables in this organization.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TableResultV2Array&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TableResultV2Array> listTablesWithHttpInfo(
      ListTablesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    ReferenceTableSortType sort = parameters.sort;
    String filterStatus = parameters.filterStatus;
    String filterTableNameExact = parameters.filterTableNameExact;
    String filterTableNameContains = parameters.filterTableNameContains;
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/tables";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[table_name][exact]", filterTableNameExact));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[table_name][contains]", filterTableNameContains));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.listTables",
            null,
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
        new GenericType<TableResultV2Array>() {});
  }

  /**
   * List tables.
   *
   * <p>See {@link #listTablesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TableResultV2Array&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TableResultV2Array>> listTablesWithHttpInfoAsync(
      ListTablesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    ReferenceTableSortType sort = parameters.sort;
    String filterStatus = parameters.filterStatus;
    String filterTableNameExact = parameters.filterTableNameExact;
    String filterTableNameContains = parameters.filterTableNameContains;
    // create path and map variables
    String localVarPath = "/api/v2/reference-tables/tables";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[table_name][exact]", filterTableNameExact));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[table_name][contains]", filterTableNameContains));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.listTables",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TableResultV2Array>> result = new CompletableFuture<>();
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
        new GenericType<TableResultV2Array>() {});
  }

  /**
   * Update reference table.
   *
   * <p>See {@link #updateReferenceTableWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to update (required)
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void updateReferenceTable(String id, PatchTableRequest body) throws ApiException {
    updateReferenceTableWithHttpInfo(id, body);
  }

  /**
   * Update reference table.
   *
   * <p>See {@link #updateReferenceTableWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to update (required)
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> updateReferenceTableAsync(String id, PatchTableRequest body) {
    return updateReferenceTableWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a reference table by ID. You can update the table's data, description, and tags. Note:
   * The source type cannot be changed after table creation. For data updates: For existing tables
   * of type <code>source:LOCAL_FILE</code>, call POST api/v2/reference-tables/uploads first to get
   * an upload ID, then PUT chunks of CSV data to each provided URL, and finally call this PATCH
   * endpoint with the upload_id in file_metadata. For existing tables with <code>source:</code>
   * types of <code>S3</code>, <code>GCS</code>, or <code>AZURE</code>, provide updated
   * access_details in file_metadata pointing to a CSV file in the same type of cloud storage.
   *
   * @param id Unique identifier of the reference table to update (required)
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> updateReferenceTableWithHttpInfo(String id, PatchTableRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateReferenceTable");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateReferenceTable");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.updateReferenceTable",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Update reference table.
   *
   * <p>See {@link #updateReferenceTableWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to update (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> updateReferenceTableWithHttpInfoAsync(
      String id, PatchTableRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling updateReferenceTable"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateReferenceTable"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.updateReferenceTable",
              null,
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
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Upsert rows.
   *
   * <p>See {@link #upsertRowsWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to upsert rows into (required)
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void upsertRows(String id, BatchUpsertRowsRequestArray body) throws ApiException {
    upsertRowsWithHttpInfo(id, body);
  }

  /**
   * Upsert rows.
   *
   * <p>See {@link #upsertRowsWithHttpInfoAsync}.
   *
   * @param id Unique identifier of the reference table to upsert rows into (required)
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> upsertRowsAsync(String id, BatchUpsertRowsRequestArray body) {
    return upsertRowsWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create or update rows in a Reference Table by their primary key values. If a row with the
   * specified primary key exists, it is updated; otherwise, a new row is created.
   *
   * @param id Unique identifier of the reference table to upsert rows into (required)
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Rows created or updated successfully </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 412 </td><td> Precondition Failed </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> upsertRowsWithHttpInfo(String id, BatchUpsertRowsRequestArray body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling upsertRows");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling upsertRows");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "reference-tables",
            com.datadog.api.client.referencetables.Version.VERSION,
            "v2.ReferenceTablesApi.upsertRows",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Upsert rows.
   *
   * <p>See {@link #upsertRowsWithHttpInfo}.
   *
   * @param id Unique identifier of the reference table to upsert rows into (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> upsertRowsWithHttpInfoAsync(
      String id, BatchUpsertRowsRequestArray body) {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'id' when calling upsertRows"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling upsertRows"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/reference-tables/tables/{id}/rows"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "reference-tables",
              com.datadog.api.client.referencetables.Version.VERSION,
              "v2.ReferenceTablesApi.upsertRows",
              null,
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
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }
}
