package com.datadog.api.client.integrations.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.integrations.v2.model.CloudflareAccountCreateRequest;
import com.datadog.api.client.integrations.v2.model.CloudflareAccountResponse;
import com.datadog.api.client.integrations.v2.model.CloudflareAccountUpdateRequest;
import com.datadog.api.client.integrations.v2.model.CloudflareAccountsResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CloudflareIntegrationApi {
  private ApiClient apiClient;

  public CloudflareIntegrationApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public CloudflareIntegrationApi(ApiClient apiClient) {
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
   * Add Cloudflare account.
   *
   * <p>See {@link #createCloudflareAccountWithHttpInfo}.
   *
   * @param body (required)
   * @return CloudflareAccountResponse
   * @throws ApiException if fails to make API call
   */
  public CloudflareAccountResponse createCloudflareAccount(CloudflareAccountCreateRequest body)
      throws ApiException {
    return createCloudflareAccountWithHttpInfo(body).getData();
  }

  /**
   * Add Cloudflare account.
   *
   * <p>See {@link #createCloudflareAccountWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;CloudflareAccountResponse&gt;
   */
  public CompletableFuture<CloudflareAccountResponse> createCloudflareAccountAsync(
      CloudflareAccountCreateRequest body) {
    return createCloudflareAccountWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a Cloudflare account.
   *
   * @param body (required)
   * @return ApiResponse&lt;CloudflareAccountResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> CREATED </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudflareAccountResponse> createCloudflareAccountWithHttpInfo(
      CloudflareAccountCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createCloudflareAccount");
    }
    // create path and map variables
    String localVarPath = "/api/v2/integrations/cloudflare/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.CloudflareIntegrationApi.createCloudflareAccount",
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
        new GenericType<CloudflareAccountResponse>() {});
  }

  /**
   * Add Cloudflare account.
   *
   * <p>See {@link #createCloudflareAccountWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudflareAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudflareAccountResponse>>
      createCloudflareAccountWithHttpInfoAsync(CloudflareAccountCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudflareAccountResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createCloudflareAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/integrations/cloudflare/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.CloudflareIntegrationApi.createCloudflareAccount",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudflareAccountResponse>> result = new CompletableFuture<>();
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
        new GenericType<CloudflareAccountResponse>() {});
  }

  /**
   * Delete Cloudflare account.
   *
   * <p>See {@link #deleteCloudflareAccountWithHttpInfo}.
   *
   * @param accountId None (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteCloudflareAccount(String accountId) throws ApiException {
    deleteCloudflareAccountWithHttpInfo(accountId);
  }

  /**
   * Delete Cloudflare account.
   *
   * <p>See {@link #deleteCloudflareAccountWithHttpInfoAsync}.
   *
   * @param accountId None (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCloudflareAccountAsync(String accountId) {
    return deleteCloudflareAccountWithHttpInfoAsync(accountId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a Cloudflare account.
   *
   * @param accountId None (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteCloudflareAccountWithHttpInfo(String accountId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'accountId' when calling deleteCloudflareAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integrations/cloudflare/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.CloudflareIntegrationApi.deleteCloudflareAccount",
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
   * Delete Cloudflare account.
   *
   * <p>See {@link #deleteCloudflareAccountWithHttpInfo}.
   *
   * @param accountId None (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteCloudflareAccountWithHttpInfoAsync(
      String accountId) {
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling deleteCloudflareAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integrations/cloudflare/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.CloudflareIntegrationApi.deleteCloudflareAccount",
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
   * Get Cloudflare account.
   *
   * <p>See {@link #getCloudflareAccountWithHttpInfo}.
   *
   * @param accountId None (required)
   * @return CloudflareAccountResponse
   * @throws ApiException if fails to make API call
   */
  public CloudflareAccountResponse getCloudflareAccount(String accountId) throws ApiException {
    return getCloudflareAccountWithHttpInfo(accountId).getData();
  }

  /**
   * Get Cloudflare account.
   *
   * <p>See {@link #getCloudflareAccountWithHttpInfoAsync}.
   *
   * @param accountId None (required)
   * @return CompletableFuture&lt;CloudflareAccountResponse&gt;
   */
  public CompletableFuture<CloudflareAccountResponse> getCloudflareAccountAsync(String accountId) {
    return getCloudflareAccountWithHttpInfoAsync(accountId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Cloudflare account.
   *
   * @param accountId None (required)
   * @return ApiResponse&lt;CloudflareAccountResponse&gt;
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
  public ApiResponse<CloudflareAccountResponse> getCloudflareAccountWithHttpInfo(String accountId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'accountId' when calling getCloudflareAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integrations/cloudflare/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.CloudflareIntegrationApi.getCloudflareAccount",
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
        new GenericType<CloudflareAccountResponse>() {});
  }

  /**
   * Get Cloudflare account.
   *
   * <p>See {@link #getCloudflareAccountWithHttpInfo}.
   *
   * @param accountId None (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudflareAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudflareAccountResponse>>
      getCloudflareAccountWithHttpInfoAsync(String accountId) {
    Object localVarPostBody = null;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<CloudflareAccountResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'accountId' when calling getCloudflareAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integrations/cloudflare/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.CloudflareIntegrationApi.getCloudflareAccount",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudflareAccountResponse>> result = new CompletableFuture<>();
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
        new GenericType<CloudflareAccountResponse>() {});
  }

  /**
   * List Cloudflare accounts.
   *
   * <p>See {@link #listCloudflareAccountsWithHttpInfo}.
   *
   * @return CloudflareAccountsResponse
   * @throws ApiException if fails to make API call
   */
  public CloudflareAccountsResponse listCloudflareAccounts() throws ApiException {
    return listCloudflareAccountsWithHttpInfo().getData();
  }

  /**
   * List Cloudflare accounts.
   *
   * <p>See {@link #listCloudflareAccountsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CloudflareAccountsResponse&gt;
   */
  public CompletableFuture<CloudflareAccountsResponse> listCloudflareAccountsAsync() {
    return listCloudflareAccountsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Cloudflare accounts.
   *
   * @return ApiResponse&lt;CloudflareAccountsResponse&gt;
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
  public ApiResponse<CloudflareAccountsResponse> listCloudflareAccountsWithHttpInfo()
      throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/integrations/cloudflare/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.CloudflareIntegrationApi.listCloudflareAccounts",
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
        new GenericType<CloudflareAccountsResponse>() {});
  }

  /**
   * List Cloudflare accounts.
   *
   * <p>See {@link #listCloudflareAccountsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;CloudflareAccountsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudflareAccountsResponse>>
      listCloudflareAccountsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/integrations/cloudflare/accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.CloudflareIntegrationApi.listCloudflareAccounts",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudflareAccountsResponse>> result = new CompletableFuture<>();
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
        new GenericType<CloudflareAccountsResponse>() {});
  }

  /**
   * Update Cloudflare account.
   *
   * <p>See {@link #updateCloudflareAccountWithHttpInfo}.
   *
   * @param accountId None (required)
   * @param body (required)
   * @return CloudflareAccountResponse
   * @throws ApiException if fails to make API call
   */
  public CloudflareAccountResponse updateCloudflareAccount(
      String accountId, CloudflareAccountUpdateRequest body) throws ApiException {
    return updateCloudflareAccountWithHttpInfo(accountId, body).getData();
  }

  /**
   * Update Cloudflare account.
   *
   * <p>See {@link #updateCloudflareAccountWithHttpInfoAsync}.
   *
   * @param accountId None (required)
   * @param body (required)
   * @return CompletableFuture&lt;CloudflareAccountResponse&gt;
   */
  public CompletableFuture<CloudflareAccountResponse> updateCloudflareAccountAsync(
      String accountId, CloudflareAccountUpdateRequest body) {
    return updateCloudflareAccountWithHttpInfoAsync(accountId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a Cloudflare account.
   *
   * @param accountId None (required)
   * @param body (required)
   * @return ApiResponse&lt;CloudflareAccountResponse&gt;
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
  public ApiResponse<CloudflareAccountResponse> updateCloudflareAccountWithHttpInfo(
      String accountId, CloudflareAccountUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'accountId' when calling updateCloudflareAccount");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateCloudflareAccount");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integrations/cloudflare/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "integrations",
            com.datadog.api.client.integrations.Version.VERSION,
            "v2.CloudflareIntegrationApi.updateCloudflareAccount",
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
        new GenericType<CloudflareAccountResponse>() {});
  }

  /**
   * Update Cloudflare account.
   *
   * <p>See {@link #updateCloudflareAccountWithHttpInfo}.
   *
   * @param accountId None (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudflareAccountResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudflareAccountResponse>>
      updateCloudflareAccountWithHttpInfoAsync(
          String accountId, CloudflareAccountUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'accountId' is set
    if (accountId == null) {
      CompletableFuture<ApiResponse<CloudflareAccountResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'accountId' when calling updateCloudflareAccount"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudflareAccountResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateCloudflareAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/integrations/cloudflare/accounts/{account_id}"
            .replaceAll("\\{" + "account_id" + "\\}", apiClient.escapeString(accountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "integrations",
              com.datadog.api.client.integrations.Version.VERSION,
              "v2.CloudflareIntegrationApi.updateCloudflareAccount",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudflareAccountResponse>> result = new CompletableFuture<>();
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
        new GenericType<CloudflareAccountResponse>() {});
  }
}
