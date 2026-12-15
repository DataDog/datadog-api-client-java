package com.datadog.api.client.integrations.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.integrations.v2.model.OpenAIAuditLogsIntegrationAccountCreateRequest;
import com.datadog.api.client.integrations.v2.model.OpenAIAuditLogsIntegrationAccountResponse;
import com.datadog.api.client.integrations.v2.model.OpenAIAuditLogsIntegrationAccountUpdateRequest;
import com.datadog.api.client.integrations.v2.model.OpenAIAuditLogsIntegrationAccountsResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAiAuditLogsIntegrationApi {
  private ApiClient apiClient;

  public OpenAiAuditLogsIntegrationApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public OpenAiAuditLogsIntegrationApi(ApiClient apiClient) {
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
   * Create an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #createOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param body (required)
   * @return OpenAIAuditLogsIntegrationAccountResponse
   * @throws ApiException if fails to make API call
   */
  public OpenAIAuditLogsIntegrationAccountResponse createOpenAIAuditLogsIntegrationAccount(
      OpenAIAuditLogsIntegrationAccountCreateRequest body) throws ApiException {
    return createOpenAIAuditLogsIntegrationAccountWithHttpInfo(body).getData();
  }

  /**
   * Create an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #createOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;
   */
  public CompletableFuture<OpenAIAuditLogsIntegrationAccountResponse>
      createOpenAIAuditLogsIntegrationAccountAsync(
          OpenAIAuditLogsIntegrationAccountCreateRequest body) {
    return createOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an OpenAI Audit Logs integration account.
   *
   * @param body (required)
   * @return ApiResponse&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> The server cannot process the request because it contains invalid data. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>
      createOpenAIAuditLogsIntegrationAccountWithHttpInfo(
          OpenAIAuditLogsIntegrationAccountCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createOpenAIAuditLogsIntegrationAccount");
    }
    // create path and map variables
    String localVarPath = "/api/v2/integration-interfaces/openai-audit-logs/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.OpenAiAuditLogsIntegrationApi.createOpenAIAuditLogsIntegrationAccount",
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
        new GenericType<OpenAIAuditLogsIntegrationAccountResponse>() {});
  }

  /**
   * Create an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #createOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>>
      createOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(
          OpenAIAuditLogsIntegrationAccountCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createOpenAIAuditLogsIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/integration-interfaces/openai-audit-logs/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.OpenAiAuditLogsIntegrationApi.createOpenAIAuditLogsIntegrationAccount",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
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
        new GenericType<OpenAIAuditLogsIntegrationAccountResponse>() {});
  }

  /**
   * Delete an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #deleteOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteOpenAIAuditLogsIntegrationAccount(String accountId) throws ApiException {
    deleteOpenAIAuditLogsIntegrationAccountWithHttpInfo(accountId);
  }

  /**
   * Delete an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #deleteOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteOpenAIAuditLogsIntegrationAccountAsync(String accountId) {
    return deleteOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(accountId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an OpenAI Audit Logs integration account.
   *
   * @param accountId Unique identifier of the integration account. (required)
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
  public ApiResponse<Void> deleteOpenAIAuditLogsIntegrationAccountWithHttpInfo(String accountId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'accountId' when calling"
              + " deleteOpenAIAuditLogsIntegrationAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration-interfaces/openai-audit-logs/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.OpenAiAuditLogsIntegrationApi.deleteOpenAIAuditLogsIntegrationAccount",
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
   * Delete an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #deleteOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(String accountId) {
    // Check if unstable operation is enabled
    String operationId = "deleteOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling"
                  + " deleteOpenAIAuditLogsIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration-interfaces/openai-audit-logs/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.OpenAiAuditLogsIntegrationApi.deleteOpenAIAuditLogsIntegrationAccount",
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
   * Get an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #getOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @return OpenAIAuditLogsIntegrationAccountResponse
   * @throws ApiException if fails to make API call
   */
  public OpenAIAuditLogsIntegrationAccountResponse getOpenAIAuditLogsIntegrationAccount(
      String accountId) throws ApiException {
    return getOpenAIAuditLogsIntegrationAccountWithHttpInfo(accountId).getData();
  }

  /**
   * Get an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #getOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @return CompletableFuture&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;
   */
  public CompletableFuture<OpenAIAuditLogsIntegrationAccountResponse>
      getOpenAIAuditLogsIntegrationAccountAsync(String accountId) {
    return getOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(accountId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an OpenAI Audit Logs integration account.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @return ApiResponse&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;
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
  public ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>
      getOpenAIAuditLogsIntegrationAccountWithHttpInfo(String accountId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'accountId' when calling"
              + " getOpenAIAuditLogsIntegrationAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration-interfaces/openai-audit-logs/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.OpenAiAuditLogsIntegrationApi.getOpenAIAuditLogsIntegrationAccount",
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
        new GenericType<OpenAIAuditLogsIntegrationAccountResponse>() {});
  }

  /**
   * Get an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #getOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>>
      getOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(String accountId) {
    // Check if unstable operation is enabled
    String operationId = "getOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling"
                  + " getOpenAIAuditLogsIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration-interfaces/openai-audit-logs/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.OpenAiAuditLogsIntegrationApi.getOpenAIAuditLogsIntegrationAccount",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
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
        new GenericType<OpenAIAuditLogsIntegrationAccountResponse>() {});
  }

  /**
   * List OpenAI Audit Logs integration accounts.
   *
   * <p>See {@link #listOpenAIAuditLogsIntegrationAccountsWithHttpInfo}.
   *
   * @return OpenAIAuditLogsIntegrationAccountsResponse
   * @throws ApiException if fails to make API call
   */
  public OpenAIAuditLogsIntegrationAccountsResponse listOpenAIAuditLogsIntegrationAccounts()
      throws ApiException {
    return listOpenAIAuditLogsIntegrationAccountsWithHttpInfo().getData();
  }

  /**
   * List OpenAI Audit Logs integration accounts.
   *
   * <p>See {@link #listOpenAIAuditLogsIntegrationAccountsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;OpenAIAuditLogsIntegrationAccountsResponse&gt;
   */
  public CompletableFuture<OpenAIAuditLogsIntegrationAccountsResponse>
      listOpenAIAuditLogsIntegrationAccountsAsync() {
    return listOpenAIAuditLogsIntegrationAccountsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List OpenAI Audit Logs integration accounts.
   *
   * @return ApiResponse&lt;OpenAIAuditLogsIntegrationAccountsResponse&gt;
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
  public ApiResponse<OpenAIAuditLogsIntegrationAccountsResponse>
      listOpenAIAuditLogsIntegrationAccountsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listOpenAIAuditLogsIntegrationAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/integration-interfaces/openai-audit-logs/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.OpenAiAuditLogsIntegrationApi.listOpenAIAuditLogsIntegrationAccounts",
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
        new GenericType<OpenAIAuditLogsIntegrationAccountsResponse>() {});
  }

  /**
   * List OpenAI Audit Logs integration accounts.
   *
   * <p>See {@link #listOpenAIAuditLogsIntegrationAccountsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;OpenAIAuditLogsIntegrationAccountsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountsResponse>>
      listOpenAIAuditLogsIntegrationAccountsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listOpenAIAuditLogsIntegrationAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/integration-interfaces/openai-audit-logs/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.OpenAiAuditLogsIntegrationApi.listOpenAIAuditLogsIntegrationAccounts",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountsResponse>> result =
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
        new GenericType<OpenAIAuditLogsIntegrationAccountsResponse>() {});
  }

  /**
   * Update an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #updateOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @param body (required)
   * @return OpenAIAuditLogsIntegrationAccountResponse
   * @throws ApiException if fails to make API call
   */
  public OpenAIAuditLogsIntegrationAccountResponse updateOpenAIAuditLogsIntegrationAccount(
      String accountId, OpenAIAuditLogsIntegrationAccountUpdateRequest body) throws ApiException {
    return updateOpenAIAuditLogsIntegrationAccountWithHttpInfo(accountId, body).getData();
  }

  /**
   * Update an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #updateOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;
   */
  public CompletableFuture<OpenAIAuditLogsIntegrationAccountResponse>
      updateOpenAIAuditLogsIntegrationAccountAsync(
          String accountId, OpenAIAuditLogsIntegrationAccountUpdateRequest body) {
    return updateOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(accountId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an OpenAI Audit Logs integration account. Only the fields provided are changed.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @param body (required)
   * @return ApiResponse&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> The server cannot process the request because it contains invalid data. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>
      updateOpenAIAuditLogsIntegrationAccountWithHttpInfo(
          String accountId, OpenAIAuditLogsIntegrationAccountUpdateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'accountId' when calling"
              + " updateOpenAIAuditLogsIntegrationAccount");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateOpenAIAuditLogsIntegrationAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration-interfaces/openai-audit-logs/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.OpenAiAuditLogsIntegrationApi.updateOpenAIAuditLogsIntegrationAccount",
            null,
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
        new GenericType<OpenAIAuditLogsIntegrationAccountResponse>() {});
  }

  /**
   * Update an OpenAI Audit Logs integration account.
   *
   * <p>See {@link #updateOpenAIAuditLogsIntegrationAccountWithHttpInfo}.
   *
   * @param accountId Unique identifier of the integration account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OpenAIAuditLogsIntegrationAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>>
      updateOpenAIAuditLogsIntegrationAccountWithHttpInfoAsync(
          String accountId, OpenAIAuditLogsIntegrationAccountUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateOpenAIAuditLogsIntegrationAccount";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling"
                  + " updateOpenAIAuditLogsIntegrationAccount"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateOpenAIAuditLogsIntegrationAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integration-interfaces/openai-audit-logs/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.OpenAiAuditLogsIntegrationApi.updateOpenAIAuditLogsIntegrationAccount",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OpenAIAuditLogsIntegrationAccountResponse>> result =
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
        new GenericType<OpenAIAuditLogsIntegrationAccountResponse>() {});
  }
}
