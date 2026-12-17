package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.CloudIntegrationAccountCreateRequest;
import com.datadog.api.client.v2.model.CloudIntegrationAccountResponse;
import com.datadog.api.client.v2.model.CloudIntegrationAccountUpdateRequest;
import com.datadog.api.client.v2.model.CloudIntegrationAccountsResponse;
import com.datadog.api.client.v2.model.CloudIntegrationSchemaResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CloudIntegrationsApi {
  private ApiClient apiClient;

  public CloudIntegrationsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public CloudIntegrationsApi(ApiClient apiClient) {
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
   * Create a cloud integration account.
   *
   * <p>See {@link #createCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param body (required)
   * @return CloudIntegrationAccountResponse
   * @throws ApiException if fails to make API call
   */
  public CloudIntegrationAccountResponse createCloudIntegrationAccount(
      String integration, CloudIntegrationAccountCreateRequest body) throws ApiException {
    return createCloudIntegrationAccountWithHttpInfo(integration, body).getData();
  }

  /**
   * Create a cloud integration account.
   *
   * <p>See {@link #createCloudIntegrationAccountWithHttpInfoAsync}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;CloudIntegrationAccountResponse&gt;
   */
  public CompletableFuture<CloudIntegrationAccountResponse> createCloudIntegrationAccountAsync(
      String integration, CloudIntegrationAccountCreateRequest body) {
    return createCloudIntegrationAccountWithHttpInfoAsync(integration, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a cloud integration account.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;CloudIntegrationAccountResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudIntegrationAccountResponse> createCloudIntegrationAccountWithHttpInfo(
      String integration, CloudIntegrationAccountCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integration' when calling"
              + " createCloudIntegrationAccount");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createCloudIntegrationAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CloudIntegrationsApi.createCloudIntegrationAccount",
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
        new GenericType<CloudIntegrationAccountResponse>() {});
  }

  /**
   * Create a cloud integration account.
   *
   * <p>See {@link #createCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudIntegrationAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>>
      createCloudIntegrationAccountWithHttpInfoAsync(
          String integration, CloudIntegrationAccountCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integration' when calling"
                  + " createCloudIntegrationAccount"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createCloudIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CloudIntegrationsApi.createCloudIntegrationAccount",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<CloudIntegrationAccountResponse>() {});
  }

  /**
   * Delete a cloud integration account.
   *
   * <p>See {@link #deleteCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteCloudIntegrationAccount(String integration, String accountId)
      throws ApiException {
    deleteCloudIntegrationAccountWithHttpInfo(integration, accountId);
  }

  /**
   * Delete a cloud integration account.
   *
   * <p>See {@link #deleteCloudIntegrationAccountWithHttpInfoAsync}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCloudIntegrationAccountAsync(
      String integration, String accountId) {
    return deleteCloudIntegrationAccountWithHttpInfoAsync(integration, accountId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a cloud integration account.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @return ApiResponse&lt;Void&gt;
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
  public ApiResponse<Void> deleteCloudIntegrationAccountWithHttpInfo(
      String integration, String accountId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integration' when calling"
              + " deleteCloudIntegrationAccount");
    }

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'accountId' when calling deleteCloudIntegrationAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts/{account_id}"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()))
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CloudIntegrationsApi.deleteCloudIntegrationAccount",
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
   * Delete a cloud integration account.
   *
   * <p>See {@link #deleteCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteCloudIntegrationAccountWithHttpInfoAsync(
      String integration, String accountId) {
    // Check if unstable operation is enabled
    String operationId = "deleteCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integration' when calling"
                  + " deleteCloudIntegrationAccount"));
      return result;
    }

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling"
                  + " deleteCloudIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts/{account_id}"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()))
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CloudIntegrationsApi.deleteCloudIntegrationAccount",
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
   * Get a cloud integration account.
   *
   * <p>See {@link #getCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @return CloudIntegrationAccountResponse
   * @throws ApiException if fails to make API call
   */
  public CloudIntegrationAccountResponse getCloudIntegrationAccount(
      String integration, String accountId) throws ApiException {
    return getCloudIntegrationAccountWithHttpInfo(integration, accountId).getData();
  }

  /**
   * Get a cloud integration account.
   *
   * <p>See {@link #getCloudIntegrationAccountWithHttpInfoAsync}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @return CompletableFuture&lt;CloudIntegrationAccountResponse&gt;
   */
  public CompletableFuture<CloudIntegrationAccountResponse> getCloudIntegrationAccountAsync(
      String integration, String accountId) {
    return getCloudIntegrationAccountWithHttpInfoAsync(integration, accountId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a cloud integration account.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @return ApiResponse&lt;CloudIntegrationAccountResponse&gt;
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
  public ApiResponse<CloudIntegrationAccountResponse> getCloudIntegrationAccountWithHttpInfo(
      String integration, String accountId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integration' when calling getCloudIntegrationAccount");
    }

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'accountId' when calling getCloudIntegrationAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts/{account_id}"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()))
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CloudIntegrationsApi.getCloudIntegrationAccount",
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
        new GenericType<CloudIntegrationAccountResponse>() {});
  }

  /**
   * Get a cloud integration account.
   *
   * <p>See {@link #getCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudIntegrationAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>>
      getCloudIntegrationAccountWithHttpInfoAsync(String integration, String accountId) {
    // Check if unstable operation is enabled
    String operationId = "getCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integration' when calling"
                  + " getCloudIntegrationAccount"));
      return result;
    }

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling"
                  + " getCloudIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts/{account_id}"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()))
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CloudIntegrationsApi.getCloudIntegrationAccount",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<CloudIntegrationAccountResponse>() {});
  }

  /**
   * Get a cloud integration account schema.
   *
   * <p>See {@link #getCloudIntegrationAccountSchemaWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return CloudIntegrationSchemaResponse
   * @throws ApiException if fails to make API call
   */
  public CloudIntegrationSchemaResponse getCloudIntegrationAccountSchema(String integration)
      throws ApiException {
    return getCloudIntegrationAccountSchemaWithHttpInfo(integration).getData();
  }

  /**
   * Get a cloud integration account schema.
   *
   * <p>See {@link #getCloudIntegrationAccountSchemaWithHttpInfoAsync}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return CompletableFuture&lt;CloudIntegrationSchemaResponse&gt;
   */
  public CompletableFuture<CloudIntegrationSchemaResponse> getCloudIntegrationAccountSchemaAsync(
      String integration) {
    return getCloudIntegrationAccountSchemaWithHttpInfoAsync(integration)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the draft-07 JSON schema that drives validation and UI forms for an integration's account
   * settings and secrets.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return ApiResponse&lt;CloudIntegrationSchemaResponse&gt;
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
  public ApiResponse<CloudIntegrationSchemaResponse> getCloudIntegrationAccountSchemaWithHttpInfo(
      String integration) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getCloudIntegrationAccountSchema";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integration' when calling"
              + " getCloudIntegrationAccountSchema");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/schema"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CloudIntegrationsApi.getCloudIntegrationAccountSchema",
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
        new GenericType<CloudIntegrationSchemaResponse>() {});
  }

  /**
   * Get a cloud integration account schema.
   *
   * <p>See {@link #getCloudIntegrationAccountSchemaWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudIntegrationSchemaResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudIntegrationSchemaResponse>>
      getCloudIntegrationAccountSchemaWithHttpInfoAsync(String integration) {
    // Check if unstable operation is enabled
    String operationId = "getCloudIntegrationAccountSchema";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CloudIntegrationSchemaResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      CompletableFuture<ApiResponse<CloudIntegrationSchemaResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integration' when calling"
                  + " getCloudIntegrationAccountSchema"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/schema"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CloudIntegrationsApi.getCloudIntegrationAccountSchema",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudIntegrationSchemaResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<CloudIntegrationSchemaResponse>() {});
  }

  /**
   * List cloud integration accounts.
   *
   * <p>See {@link #listCloudIntegrationAccountsWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return CloudIntegrationAccountsResponse
   * @throws ApiException if fails to make API call
   */
  public CloudIntegrationAccountsResponse listCloudIntegrationAccounts(String integration)
      throws ApiException {
    return listCloudIntegrationAccountsWithHttpInfo(integration).getData();
  }

  /**
   * List cloud integration accounts.
   *
   * <p>See {@link #listCloudIntegrationAccountsWithHttpInfoAsync}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return CompletableFuture&lt;CloudIntegrationAccountsResponse&gt;
   */
  public CompletableFuture<CloudIntegrationAccountsResponse> listCloudIntegrationAccountsAsync(
      String integration) {
    return listCloudIntegrationAccountsWithHttpInfoAsync(integration)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all cloud integration accounts for an integration.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return ApiResponse&lt;CloudIntegrationAccountsResponse&gt;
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
  public ApiResponse<CloudIntegrationAccountsResponse> listCloudIntegrationAccountsWithHttpInfo(
      String integration) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listCloudIntegrationAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integration' when calling listCloudIntegrationAccounts");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CloudIntegrationsApi.listCloudIntegrationAccounts",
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
        new GenericType<CloudIntegrationAccountsResponse>() {});
  }

  /**
   * List cloud integration accounts.
   *
   * <p>See {@link #listCloudIntegrationAccountsWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudIntegrationAccountsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudIntegrationAccountsResponse>>
      listCloudIntegrationAccountsWithHttpInfoAsync(String integration) {
    // Check if unstable operation is enabled
    String operationId = "listCloudIntegrationAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CloudIntegrationAccountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integration' when calling"
                  + " listCloudIntegrationAccounts"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CloudIntegrationsApi.listCloudIntegrationAccounts",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountsResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<CloudIntegrationAccountsResponse>() {});
  }

  /**
   * Update a cloud integration account.
   *
   * <p>See {@link #updateCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @param body (required)
   * @return CloudIntegrationAccountResponse
   * @throws ApiException if fails to make API call
   */
  public CloudIntegrationAccountResponse updateCloudIntegrationAccount(
      String integration, String accountId, CloudIntegrationAccountUpdateRequest body)
      throws ApiException {
    return updateCloudIntegrationAccountWithHttpInfo(integration, accountId, body).getData();
  }

  /**
   * Update a cloud integration account.
   *
   * <p>See {@link #updateCloudIntegrationAccountWithHttpInfoAsync}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;CloudIntegrationAccountResponse&gt;
   */
  public CompletableFuture<CloudIntegrationAccountResponse> updateCloudIntegrationAccountAsync(
      String integration, String accountId, CloudIntegrationAccountUpdateRequest body) {
    return updateCloudIntegrationAccountWithHttpInfoAsync(integration, accountId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a cloud integration account. Only the attributes provided are changed.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @param body (required)
   * @return ApiResponse&lt;CloudIntegrationAccountResponse&gt;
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
  public ApiResponse<CloudIntegrationAccountResponse> updateCloudIntegrationAccountWithHttpInfo(
      String integration, String accountId, CloudIntegrationAccountUpdateRequest body)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'integration' when calling"
              + " updateCloudIntegrationAccount");
    }

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'accountId' when calling updateCloudIntegrationAccount");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateCloudIntegrationAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts/{account_id}"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()))
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CloudIntegrationsApi.updateCloudIntegrationAccount",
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
        new GenericType<CloudIntegrationAccountResponse>() {});
  }

  /**
   * Update a cloud integration account.
   *
   * <p>See {@link #updateCloudIntegrationAccountWithHttpInfo}.
   *
   * @param integration The integration slug the account belongs to, for example <code>nebius-cloud
   *     </code>. (required)
   * @param accountId Unique identifier of the cloud integration account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudIntegrationAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>>
      updateCloudIntegrationAccountWithHttpInfoAsync(
          String integration, String accountId, CloudIntegrationAccountUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateCloudIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'integration' is set
    if (integration == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'integration' when calling"
                  + " updateCloudIntegrationAccount"));
      return result;
    }

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling"
                  + " updateCloudIntegrationAccount"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateCloudIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud-integration/{integration}/accounts/{account_id}"
            .replaceAll(
                "\\{" + "integration" + "\\}", apiClient.escapeString(integration.toString()))
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CloudIntegrationsApi.updateCloudIntegrationAccount",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudIntegrationAccountResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<CloudIntegrationAccountResponse>() {});
  }
}
