package com.datadog.api.client.accountmanagement.v2.api;

import com.datadog.api.client.accountmanagement.v2.model.ApplicationKeyCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.ApplicationKeyResponse;
import com.datadog.api.client.accountmanagement.v2.model.ApplicationKeyUpdateRequest;
import com.datadog.api.client.accountmanagement.v2.model.ApplicationKeysSort;
import com.datadog.api.client.accountmanagement.v2.model.ListApplicationKeysResponse;
import com.datadog.api.client.accountmanagement.v2.model.ListServiceAccessTokensResponse;
import com.datadog.api.client.accountmanagement.v2.model.PartialApplicationKeyResponse;
import com.datadog.api.client.accountmanagement.v2.model.PersonalAccessTokensIncludeQueryParameterItem;
import com.datadog.api.client.accountmanagement.v2.model.PersonalAccessTokensSort;
import com.datadog.api.client.accountmanagement.v2.model.ServiceAccessTokenCreateResponse;
import com.datadog.api.client.accountmanagement.v2.model.ServiceAccessTokenResponse;
import com.datadog.api.client.accountmanagement.v2.model.ServiceAccountAccessTokenCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.ServiceAccountAccessTokenUpdateRequest;
import com.datadog.api.client.accountmanagement.v2.model.ServiceAccountCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.UpdatedServiceAccessTokenResponse;
import com.datadog.api.client.accountmanagement.v2.model.UserResponse;
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ServiceAccountsApi {
  private ApiClient apiClient;

  public ServiceAccountsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ServiceAccountsApi(ApiClient apiClient) {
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
   * Create a service account.
   *
   * <p>See {@link #createServiceAccountWithHttpInfo}.
   *
   * @param body (required)
   * @return UserResponse
   * @throws ApiException if fails to make API call
   */
  public UserResponse createServiceAccount(ServiceAccountCreateRequest body) throws ApiException {
    return createServiceAccountWithHttpInfo(body).getData();
  }

  /**
   * Create a service account.
   *
   * <p>See {@link #createServiceAccountWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;UserResponse&gt;
   */
  public CompletableFuture<UserResponse> createServiceAccountAsync(
      ServiceAccountCreateRequest body) {
    return createServiceAccountWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a service account for your organization.
   *
   * @param body (required)
   * @return ApiResponse&lt;UserResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication error </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UserResponse> createServiceAccountWithHttpInfo(
      ServiceAccountCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createServiceAccount");
    }
    // create path and map variables
    String localVarPath = "/api/v2/service_accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.createServiceAccount",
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
        new GenericType<UserResponse>() {});
  }

  /**
   * Create a service account.
   *
   * <p>See {@link #createServiceAccountWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UserResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UserResponse>> createServiceAccountWithHttpInfoAsync(
      ServiceAccountCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UserResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createServiceAccount"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/service_accounts";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.createServiceAccount",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UserResponse>> result = new CompletableFuture<>();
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
        new GenericType<UserResponse>() {});
  }

  /**
   * Create an access token for a service account.
   *
   * <p>See {@link #createServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return ServiceAccessTokenCreateResponse
   * @throws ApiException if fails to make API call
   */
  public ServiceAccessTokenCreateResponse createServiceAccountAccessToken(
      String serviceAccountId, ServiceAccountAccessTokenCreateRequest body) throws ApiException {
    return createServiceAccountAccessTokenWithHttpInfo(serviceAccountId, body).getData();
  }

  /**
   * Create an access token for a service account.
   *
   * <p>See {@link #createServiceAccountAccessTokenWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ServiceAccessTokenCreateResponse&gt;
   */
  public CompletableFuture<ServiceAccessTokenCreateResponse> createServiceAccountAccessTokenAsync(
      String serviceAccountId, ServiceAccountAccessTokenCreateRequest body) {
    return createServiceAccountAccessTokenWithHttpInfoAsync(serviceAccountId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an access token for a service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return ApiResponse&lt;ServiceAccessTokenCreateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ServiceAccessTokenCreateResponse> createServiceAccountAccessTokenWithHttpInfo(
      String serviceAccountId, ServiceAccountAccessTokenCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " createServiceAccountAccessToken");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createServiceAccountAccessToken");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.createServiceAccountAccessToken",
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
        new GenericType<ServiceAccessTokenCreateResponse>() {});
  }

  /**
   * Create an access token for a service account.
   *
   * <p>See {@link #createServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ServiceAccessTokenCreateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ServiceAccessTokenCreateResponse>>
      createServiceAccountAccessTokenWithHttpInfoAsync(
          String serviceAccountId, ServiceAccountAccessTokenCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<ServiceAccessTokenCreateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " createServiceAccountAccessToken"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ServiceAccessTokenCreateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createServiceAccountAccessToken"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.createServiceAccountAccessToken",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ServiceAccessTokenCreateResponse>> result =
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
        new GenericType<ServiceAccessTokenCreateResponse>() {});
  }

  /**
   * Create an application key for this service account.
   *
   * <p>See {@link #createServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return ApplicationKeyResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationKeyResponse createServiceAccountApplicationKey(
      String serviceAccountId, ApplicationKeyCreateRequest body) throws ApiException {
    return createServiceAccountApplicationKeyWithHttpInfo(serviceAccountId, body).getData();
  }

  /**
   * Create an application key for this service account.
   *
   * <p>See {@link #createServiceAccountApplicationKeyWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApplicationKeyResponse&gt;
   */
  public CompletableFuture<ApplicationKeyResponse> createServiceAccountApplicationKeyAsync(
      String serviceAccountId, ApplicationKeyCreateRequest body) {
    return createServiceAccountApplicationKeyWithHttpInfoAsync(serviceAccountId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an application key for this service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return ApiResponse&lt;ApplicationKeyResponse&gt;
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
  public ApiResponse<ApplicationKeyResponse> createServiceAccountApplicationKeyWithHttpInfo(
      String serviceAccountId, ApplicationKeyCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " createServiceAccountApplicationKey");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createServiceAccountApplicationKey");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.createServiceAccountApplicationKey",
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
        new GenericType<ApplicationKeyResponse>() {});
  }

  /**
   * Create an application key for this service account.
   *
   * <p>See {@link #createServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationKeyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationKeyResponse>>
      createServiceAccountApplicationKeyWithHttpInfoAsync(
          String serviceAccountId, ApplicationKeyCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<ApplicationKeyResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " createServiceAccountApplicationKey"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationKeyResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createServiceAccountApplicationKey"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.createServiceAccountApplicationKey",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationKeyResponse>> result = new CompletableFuture<>();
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
        new GenericType<ApplicationKeyResponse>() {});
  }

  /**
   * Delete an application key for this service account.
   *
   * <p>See {@link #deleteServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteServiceAccountApplicationKey(String serviceAccountId, String appKeyId)
      throws ApiException {
    deleteServiceAccountApplicationKeyWithHttpInfo(serviceAccountId, appKeyId);
  }

  /**
   * Delete an application key for this service account.
   *
   * <p>See {@link #deleteServiceAccountApplicationKeyWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteServiceAccountApplicationKeyAsync(
      String serviceAccountId, String appKeyId) {
    return deleteServiceAccountApplicationKeyWithHttpInfoAsync(serviceAccountId, appKeyId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an application key owned by this service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteServiceAccountApplicationKeyWithHttpInfo(
      String serviceAccountId, String appKeyId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " deleteServiceAccountApplicationKey");
    }

    // verify the required parameter 'appKeyId' is set
    if (appKeyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'appKeyId' when calling"
              + " deleteServiceAccountApplicationKey");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys/{app_key_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "app_key_id" + "\\}", apiClient.escapeString(appKeyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.deleteServiceAccountApplicationKey",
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
   * Delete an application key for this service account.
   *
   * <p>See {@link #deleteServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteServiceAccountApplicationKeyWithHttpInfoAsync(
      String serviceAccountId, String appKeyId) {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " deleteServiceAccountApplicationKey"));
      return result;
    }

    // verify the required parameter 'appKeyId' is set
    if (appKeyId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'appKeyId' when calling"
                  + " deleteServiceAccountApplicationKey"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys/{app_key_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "app_key_id" + "\\}", apiClient.escapeString(appKeyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.deleteServiceAccountApplicationKey",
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

  /** Manage optional parameters to getServiceAccountAccessToken. */
  public static class GetServiceAccountAccessTokenOptionalParameters {
    private List<PersonalAccessTokensIncludeQueryParameterItem> include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of relationship objects that should be included in the
     *     response. (optional)
     * @return GetServiceAccountAccessTokenOptionalParameters
     */
    public GetServiceAccountAccessTokenOptionalParameters include(
        List<PersonalAccessTokensIncludeQueryParameterItem> include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Get an access token for a service account.
   *
   * <p>See {@link #getServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @return ServiceAccessTokenResponse
   * @throws ApiException if fails to make API call
   */
  public ServiceAccessTokenResponse getServiceAccountAccessToken(
      String serviceAccountId, String tokenId) throws ApiException {
    return getServiceAccountAccessTokenWithHttpInfo(
            serviceAccountId, tokenId, new GetServiceAccountAccessTokenOptionalParameters())
        .getData();
  }

  /**
   * Get an access token for a service account.
   *
   * <p>See {@link #getServiceAccountAccessTokenWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @return CompletableFuture&lt;ServiceAccessTokenResponse&gt;
   */
  public CompletableFuture<ServiceAccessTokenResponse> getServiceAccountAccessTokenAsync(
      String serviceAccountId, String tokenId) {
    return getServiceAccountAccessTokenWithHttpInfoAsync(
            serviceAccountId, tokenId, new GetServiceAccountAccessTokenOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an access token for a service account.
   *
   * <p>See {@link #getServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param parameters Optional parameters for the request.
   * @return ServiceAccessTokenResponse
   * @throws ApiException if fails to make API call
   */
  public ServiceAccessTokenResponse getServiceAccountAccessToken(
      String serviceAccountId,
      String tokenId,
      GetServiceAccountAccessTokenOptionalParameters parameters)
      throws ApiException {
    return getServiceAccountAccessTokenWithHttpInfo(serviceAccountId, tokenId, parameters)
        .getData();
  }

  /**
   * Get an access token for a service account.
   *
   * <p>See {@link #getServiceAccountAccessTokenWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ServiceAccessTokenResponse&gt;
   */
  public CompletableFuture<ServiceAccessTokenResponse> getServiceAccountAccessTokenAsync(
      String serviceAccountId,
      String tokenId,
      GetServiceAccountAccessTokenOptionalParameters parameters) {
    return getServiceAccountAccessTokenWithHttpInfoAsync(serviceAccountId, tokenId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a specific access token for a service account by its ID.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ServiceAccessTokenResponse&gt;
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
  public ApiResponse<ServiceAccessTokenResponse> getServiceAccountAccessTokenWithHttpInfo(
      String serviceAccountId,
      String tokenId,
      GetServiceAccountAccessTokenOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " getServiceAccountAccessToken");
    }

    // verify the required parameter 'tokenId' is set
    if (tokenId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'tokenId' when calling getServiceAccountAccessToken");
    }
    List<PersonalAccessTokensIncludeQueryParameterItem> include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens/{token_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "token_id" + "\\}", apiClient.escapeString(tokenId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.getServiceAccountAccessToken",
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
        new GenericType<ServiceAccessTokenResponse>() {});
  }

  /**
   * Get an access token for a service account.
   *
   * <p>See {@link #getServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ServiceAccessTokenResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ServiceAccessTokenResponse>>
      getServiceAccountAccessTokenWithHttpInfoAsync(
          String serviceAccountId,
          String tokenId,
          GetServiceAccountAccessTokenOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<ServiceAccessTokenResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " getServiceAccountAccessToken"));
      return result;
    }

    // verify the required parameter 'tokenId' is set
    if (tokenId == null) {
      CompletableFuture<ApiResponse<ServiceAccessTokenResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'tokenId' when calling"
                  + " getServiceAccountAccessToken"));
      return result;
    }
    List<PersonalAccessTokensIncludeQueryParameterItem> include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens/{token_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "token_id" + "\\}", apiClient.escapeString(tokenId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.getServiceAccountAccessToken",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ServiceAccessTokenResponse>> result = new CompletableFuture<>();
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
        new GenericType<ServiceAccessTokenResponse>() {});
  }

  /**
   * Get one application key for this service account.
   *
   * <p>See {@link #getServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @return PartialApplicationKeyResponse
   * @throws ApiException if fails to make API call
   */
  public PartialApplicationKeyResponse getServiceAccountApplicationKey(
      String serviceAccountId, String appKeyId) throws ApiException {
    return getServiceAccountApplicationKeyWithHttpInfo(serviceAccountId, appKeyId).getData();
  }

  /**
   * Get one application key for this service account.
   *
   * <p>See {@link #getServiceAccountApplicationKeyWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @return CompletableFuture&lt;PartialApplicationKeyResponse&gt;
   */
  public CompletableFuture<PartialApplicationKeyResponse> getServiceAccountApplicationKeyAsync(
      String serviceAccountId, String appKeyId) {
    return getServiceAccountApplicationKeyWithHttpInfoAsync(serviceAccountId, appKeyId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an application key owned by this service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @return ApiResponse&lt;PartialApplicationKeyResponse&gt;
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
  public ApiResponse<PartialApplicationKeyResponse> getServiceAccountApplicationKeyWithHttpInfo(
      String serviceAccountId, String appKeyId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " getServiceAccountApplicationKey");
    }

    // verify the required parameter 'appKeyId' is set
    if (appKeyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'appKeyId' when calling getServiceAccountApplicationKey");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys/{app_key_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "app_key_id" + "\\}", apiClient.escapeString(appKeyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.getServiceAccountApplicationKey",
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
        new GenericType<PartialApplicationKeyResponse>() {});
  }

  /**
   * Get one application key for this service account.
   *
   * <p>See {@link #getServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;PartialApplicationKeyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<PartialApplicationKeyResponse>>
      getServiceAccountApplicationKeyWithHttpInfoAsync(String serviceAccountId, String appKeyId) {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<PartialApplicationKeyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " getServiceAccountApplicationKey"));
      return result;
    }

    // verify the required parameter 'appKeyId' is set
    if (appKeyId == null) {
      CompletableFuture<ApiResponse<PartialApplicationKeyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'appKeyId' when calling"
                  + " getServiceAccountApplicationKey"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys/{app_key_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "app_key_id" + "\\}", apiClient.escapeString(appKeyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.getServiceAccountApplicationKey",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<PartialApplicationKeyResponse>> result =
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
        new GenericType<PartialApplicationKeyResponse>() {});
  }

  /** Manage optional parameters to listServiceAccountAccessTokens. */
  public static class ListServiceAccountAccessTokensOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private PersonalAccessTokensSort sort;
    private String filter;
    private Boolean filterLeaked;
    private List<PersonalAccessTokensIncludeQueryParameterItem> include;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return ListServiceAccountAccessTokensOptionalParameters
     */
    public ListServiceAccountAccessTokensOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListServiceAccountAccessTokensOptionalParameters
     */
    public ListServiceAccountAccessTokensOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Access token attribute used to sort results. Sort order is ascending by default.
     *     In order to specify a descending sort, prefix the attribute with a minus sign. (optional,
     *     default to "name")
     * @return ListServiceAccountAccessTokensOptionalParameters
     */
    public ListServiceAccountAccessTokensOptionalParameters sort(PersonalAccessTokensSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set filter.
     *
     * @param filter Filter access tokens by the specified string. (optional)
     * @return ListServiceAccountAccessTokensOptionalParameters
     */
    public ListServiceAccountAccessTokensOptionalParameters filter(String filter) {
      this.filter = filter;
      return this;
    }

    /**
     * Set filterLeaked.
     *
     * @param filterLeaked When true, only return access tokens that have been detected as leaked.
     *     Has no effect when false. (optional)
     * @return ListServiceAccountAccessTokensOptionalParameters
     */
    public ListServiceAccountAccessTokensOptionalParameters filterLeaked(Boolean filterLeaked) {
      this.filterLeaked = filterLeaked;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Comma-separated list of relationship objects that should be included in the
     *     response. (optional)
     * @return ListServiceAccountAccessTokensOptionalParameters
     */
    public ListServiceAccountAccessTokensOptionalParameters include(
        List<PersonalAccessTokensIncludeQueryParameterItem> include) {
      this.include = include;
      return this;
    }
  }

  /**
   * List access tokens for a service account.
   *
   * <p>See {@link #listServiceAccountAccessTokensWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @return ListServiceAccessTokensResponse
   * @throws ApiException if fails to make API call
   */
  public ListServiceAccessTokensResponse listServiceAccountAccessTokens(String serviceAccountId)
      throws ApiException {
    return listServiceAccountAccessTokensWithHttpInfo(
            serviceAccountId, new ListServiceAccountAccessTokensOptionalParameters())
        .getData();
  }

  /**
   * List access tokens for a service account.
   *
   * <p>See {@link #listServiceAccountAccessTokensWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @return CompletableFuture&lt;ListServiceAccessTokensResponse&gt;
   */
  public CompletableFuture<ListServiceAccessTokensResponse> listServiceAccountAccessTokensAsync(
      String serviceAccountId) {
    return listServiceAccountAccessTokensWithHttpInfoAsync(
            serviceAccountId, new ListServiceAccountAccessTokensOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List access tokens for a service account.
   *
   * <p>See {@link #listServiceAccountAccessTokensWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return ListServiceAccessTokensResponse
   * @throws ApiException if fails to make API call
   */
  public ListServiceAccessTokensResponse listServiceAccountAccessTokens(
      String serviceAccountId, ListServiceAccountAccessTokensOptionalParameters parameters)
      throws ApiException {
    return listServiceAccountAccessTokensWithHttpInfo(serviceAccountId, parameters).getData();
  }

  /**
   * List access tokens for a service account.
   *
   * <p>See {@link #listServiceAccountAccessTokensWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListServiceAccessTokensResponse&gt;
   */
  public CompletableFuture<ListServiceAccessTokensResponse> listServiceAccountAccessTokensAsync(
      String serviceAccountId, ListServiceAccountAccessTokensOptionalParameters parameters) {
    return listServiceAccountAccessTokensWithHttpInfoAsync(serviceAccountId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all access tokens for a specific service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListServiceAccessTokensResponse&gt;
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
  public ApiResponse<ListServiceAccessTokensResponse> listServiceAccountAccessTokensWithHttpInfo(
      String serviceAccountId, ListServiceAccountAccessTokensOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " listServiceAccountAccessTokens");
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    PersonalAccessTokensSort sort = parameters.sort;
    String filter = parameters.filter;
    Boolean filterLeaked = parameters.filterLeaked;
    List<PersonalAccessTokensIncludeQueryParameterItem> include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter", filter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[leaked]", filterLeaked));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.listServiceAccountAccessTokens",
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
        new GenericType<ListServiceAccessTokensResponse>() {});
  }

  /**
   * List access tokens for a service account.
   *
   * <p>See {@link #listServiceAccountAccessTokensWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListServiceAccessTokensResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListServiceAccessTokensResponse>>
      listServiceAccountAccessTokensWithHttpInfoAsync(
          String serviceAccountId, ListServiceAccountAccessTokensOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<ListServiceAccessTokensResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " listServiceAccountAccessTokens"));
      return result;
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    PersonalAccessTokensSort sort = parameters.sort;
    String filter = parameters.filter;
    Boolean filterLeaked = parameters.filterLeaked;
    List<PersonalAccessTokensIncludeQueryParameterItem> include = parameters.include;
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter", filter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[leaked]", filterLeaked));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.listServiceAccountAccessTokens",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListServiceAccessTokensResponse>> result =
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
        new GenericType<ListServiceAccessTokensResponse>() {});
  }

  /** Manage optional parameters to listServiceAccountApplicationKeys. */
  public static class ListServiceAccountApplicationKeysOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private ApplicationKeysSort sort;
    private String filter;
    private String filterCreatedAtStart;
    private String filterCreatedAtEnd;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return ListServiceAccountApplicationKeysOptionalParameters
     */
    public ListServiceAccountApplicationKeysOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListServiceAccountApplicationKeysOptionalParameters
     */
    public ListServiceAccountApplicationKeysOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Application key attribute used to sort results. Sort order is ascending by
     *     default. In order to specify a descending sort, prefix the attribute with a minus sign.
     *     (optional, default to "name")
     * @return ListServiceAccountApplicationKeysOptionalParameters
     */
    public ListServiceAccountApplicationKeysOptionalParameters sort(ApplicationKeysSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set filter.
     *
     * @param filter Filter application keys by the specified string. (optional)
     * @return ListServiceAccountApplicationKeysOptionalParameters
     */
    public ListServiceAccountApplicationKeysOptionalParameters filter(String filter) {
      this.filter = filter;
      return this;
    }

    /**
     * Set filterCreatedAtStart.
     *
     * @param filterCreatedAtStart Only include application keys created on or after the specified
     *     date. (optional)
     * @return ListServiceAccountApplicationKeysOptionalParameters
     */
    public ListServiceAccountApplicationKeysOptionalParameters filterCreatedAtStart(
        String filterCreatedAtStart) {
      this.filterCreatedAtStart = filterCreatedAtStart;
      return this;
    }

    /**
     * Set filterCreatedAtEnd.
     *
     * @param filterCreatedAtEnd Only include application keys created on or before the specified
     *     date. (optional)
     * @return ListServiceAccountApplicationKeysOptionalParameters
     */
    public ListServiceAccountApplicationKeysOptionalParameters filterCreatedAtEnd(
        String filterCreatedAtEnd) {
      this.filterCreatedAtEnd = filterCreatedAtEnd;
      return this;
    }
  }

  /**
   * List application keys for this service account.
   *
   * <p>See {@link #listServiceAccountApplicationKeysWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @return ListApplicationKeysResponse
   * @throws ApiException if fails to make API call
   */
  public ListApplicationKeysResponse listServiceAccountApplicationKeys(String serviceAccountId)
      throws ApiException {
    return listServiceAccountApplicationKeysWithHttpInfo(
            serviceAccountId, new ListServiceAccountApplicationKeysOptionalParameters())
        .getData();
  }

  /**
   * List application keys for this service account.
   *
   * <p>See {@link #listServiceAccountApplicationKeysWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @return CompletableFuture&lt;ListApplicationKeysResponse&gt;
   */
  public CompletableFuture<ListApplicationKeysResponse> listServiceAccountApplicationKeysAsync(
      String serviceAccountId) {
    return listServiceAccountApplicationKeysWithHttpInfoAsync(
            serviceAccountId, new ListServiceAccountApplicationKeysOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List application keys for this service account.
   *
   * <p>See {@link #listServiceAccountApplicationKeysWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return ListApplicationKeysResponse
   * @throws ApiException if fails to make API call
   */
  public ListApplicationKeysResponse listServiceAccountApplicationKeys(
      String serviceAccountId, ListServiceAccountApplicationKeysOptionalParameters parameters)
      throws ApiException {
    return listServiceAccountApplicationKeysWithHttpInfo(serviceAccountId, parameters).getData();
  }

  /**
   * List application keys for this service account.
   *
   * <p>See {@link #listServiceAccountApplicationKeysWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListApplicationKeysResponse&gt;
   */
  public CompletableFuture<ListApplicationKeysResponse> listServiceAccountApplicationKeysAsync(
      String serviceAccountId, ListServiceAccountApplicationKeysOptionalParameters parameters) {
    return listServiceAccountApplicationKeysWithHttpInfoAsync(serviceAccountId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all application keys available for this service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListApplicationKeysResponse&gt;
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
  public ApiResponse<ListApplicationKeysResponse> listServiceAccountApplicationKeysWithHttpInfo(
      String serviceAccountId, ListServiceAccountApplicationKeysOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " listServiceAccountApplicationKeys");
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    ApplicationKeysSort sort = parameters.sort;
    String filter = parameters.filter;
    String filterCreatedAtStart = parameters.filterCreatedAtStart;
    String filterCreatedAtEnd = parameters.filterCreatedAtEnd;
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter", filter));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[created_at][start]", filterCreatedAtStart));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[created_at][end]", filterCreatedAtEnd));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.listServiceAccountApplicationKeys",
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
        new GenericType<ListApplicationKeysResponse>() {});
  }

  /**
   * List application keys for this service account.
   *
   * <p>See {@link #listServiceAccountApplicationKeysWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListApplicationKeysResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListApplicationKeysResponse>>
      listServiceAccountApplicationKeysWithHttpInfoAsync(
          String serviceAccountId, ListServiceAccountApplicationKeysOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<ListApplicationKeysResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " listServiceAccountApplicationKeys"));
      return result;
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    ApplicationKeysSort sort = parameters.sort;
    String filter = parameters.filter;
    String filterCreatedAtStart = parameters.filterCreatedAtStart;
    String filterCreatedAtEnd = parameters.filterCreatedAtEnd;
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter", filter));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[created_at][start]", filterCreatedAtStart));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[created_at][end]", filterCreatedAtEnd));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.listServiceAccountApplicationKeys",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListApplicationKeysResponse>> result =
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
        new GenericType<ListApplicationKeysResponse>() {});
  }

  /**
   * Revoke an access token for a service account.
   *
   * <p>See {@link #revokeServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @throws ApiException if fails to make API call
   */
  public void revokeServiceAccountAccessToken(String serviceAccountId, String tokenId)
      throws ApiException {
    revokeServiceAccountAccessTokenWithHttpInfo(serviceAccountId, tokenId);
  }

  /**
   * Revoke an access token for a service account.
   *
   * <p>See {@link #revokeServiceAccountAccessTokenWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> revokeServiceAccountAccessTokenAsync(
      String serviceAccountId, String tokenId) {
    return revokeServiceAccountAccessTokenWithHttpInfoAsync(serviceAccountId, tokenId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Revoke a specific access token for a service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> revokeServiceAccountAccessTokenWithHttpInfo(
      String serviceAccountId, String tokenId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " revokeServiceAccountAccessToken");
    }

    // verify the required parameter 'tokenId' is set
    if (tokenId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'tokenId' when calling revokeServiceAccountAccessToken");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens/{token_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "token_id" + "\\}", apiClient.escapeString(tokenId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.revokeServiceAccountAccessToken",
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
   * Revoke an access token for a service account.
   *
   * <p>See {@link #revokeServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> revokeServiceAccountAccessTokenWithHttpInfoAsync(
      String serviceAccountId, String tokenId) {
    Object localVarPostBody = null;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " revokeServiceAccountAccessToken"));
      return result;
    }

    // verify the required parameter 'tokenId' is set
    if (tokenId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'tokenId' when calling"
                  + " revokeServiceAccountAccessToken"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens/{token_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "token_id" + "\\}", apiClient.escapeString(tokenId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.revokeServiceAccountAccessToken",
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
   * Update an access token for a service account.
   *
   * <p>See {@link #updateServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param body (required)
   * @return UpdatedServiceAccessTokenResponse
   * @throws ApiException if fails to make API call
   */
  public UpdatedServiceAccessTokenResponse updateServiceAccountAccessToken(
      String serviceAccountId, String tokenId, ServiceAccountAccessTokenUpdateRequest body)
      throws ApiException {
    return updateServiceAccountAccessTokenWithHttpInfo(serviceAccountId, tokenId, body).getData();
  }

  /**
   * Update an access token for a service account.
   *
   * <p>See {@link #updateServiceAccountAccessTokenWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param body (required)
   * @return CompletableFuture&lt;UpdatedServiceAccessTokenResponse&gt;
   */
  public CompletableFuture<UpdatedServiceAccessTokenResponse> updateServiceAccountAccessTokenAsync(
      String serviceAccountId, String tokenId, ServiceAccountAccessTokenUpdateRequest body) {
    return updateServiceAccountAccessTokenWithHttpInfoAsync(serviceAccountId, tokenId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific access token for a service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param body (required)
   * @return ApiResponse&lt;UpdatedServiceAccessTokenResponse&gt;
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
  public ApiResponse<UpdatedServiceAccessTokenResponse> updateServiceAccountAccessTokenWithHttpInfo(
      String serviceAccountId, String tokenId, ServiceAccountAccessTokenUpdateRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " updateServiceAccountAccessToken");
    }

    // verify the required parameter 'tokenId' is set
    if (tokenId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'tokenId' when calling updateServiceAccountAccessToken");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateServiceAccountAccessToken");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens/{token_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "token_id" + "\\}", apiClient.escapeString(tokenId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.updateServiceAccountAccessToken",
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
        new GenericType<UpdatedServiceAccessTokenResponse>() {});
  }

  /**
   * Update an access token for a service account.
   *
   * <p>See {@link #updateServiceAccountAccessTokenWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param tokenId The ID of the access token. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UpdatedServiceAccessTokenResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UpdatedServiceAccessTokenResponse>>
      updateServiceAccountAccessTokenWithHttpInfoAsync(
          String serviceAccountId, String tokenId, ServiceAccountAccessTokenUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<UpdatedServiceAccessTokenResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " updateServiceAccountAccessToken"));
      return result;
    }

    // verify the required parameter 'tokenId' is set
    if (tokenId == null) {
      CompletableFuture<ApiResponse<UpdatedServiceAccessTokenResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'tokenId' when calling"
                  + " updateServiceAccountAccessToken"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UpdatedServiceAccessTokenResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateServiceAccountAccessToken"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/access_tokens/{token_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "token_id" + "\\}", apiClient.escapeString(tokenId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.updateServiceAccountAccessToken",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UpdatedServiceAccessTokenResponse>> result =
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
        new GenericType<UpdatedServiceAccessTokenResponse>() {});
  }

  /**
   * Edit an application key for this service account.
   *
   * <p>See {@link #updateServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @param body (required)
   * @return PartialApplicationKeyResponse
   * @throws ApiException if fails to make API call
   */
  public PartialApplicationKeyResponse updateServiceAccountApplicationKey(
      String serviceAccountId, String appKeyId, ApplicationKeyUpdateRequest body)
      throws ApiException {
    return updateServiceAccountApplicationKeyWithHttpInfo(serviceAccountId, appKeyId, body)
        .getData();
  }

  /**
   * Edit an application key for this service account.
   *
   * <p>See {@link #updateServiceAccountApplicationKeyWithHttpInfoAsync}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @param body (required)
   * @return CompletableFuture&lt;PartialApplicationKeyResponse&gt;
   */
  public CompletableFuture<PartialApplicationKeyResponse> updateServiceAccountApplicationKeyAsync(
      String serviceAccountId, String appKeyId, ApplicationKeyUpdateRequest body) {
    return updateServiceAccountApplicationKeyWithHttpInfoAsync(serviceAccountId, appKeyId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Edit an application key owned by this service account.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @param body (required)
   * @return ApiResponse&lt;PartialApplicationKeyResponse&gt;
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
  public ApiResponse<PartialApplicationKeyResponse> updateServiceAccountApplicationKeyWithHttpInfo(
      String serviceAccountId, String appKeyId, ApplicationKeyUpdateRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'serviceAccountId' when calling"
              + " updateServiceAccountApplicationKey");
    }

    // verify the required parameter 'appKeyId' is set
    if (appKeyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'appKeyId' when calling"
              + " updateServiceAccountApplicationKey");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateServiceAccountApplicationKey");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys/{app_key_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "app_key_id" + "\\}", apiClient.escapeString(appKeyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.ServiceAccountsApi.updateServiceAccountApplicationKey",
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
        new GenericType<PartialApplicationKeyResponse>() {});
  }

  /**
   * Edit an application key for this service account.
   *
   * <p>See {@link #updateServiceAccountApplicationKeyWithHttpInfo}.
   *
   * @param serviceAccountId The ID of the service account. (required)
   * @param appKeyId The ID of the application key. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;PartialApplicationKeyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<PartialApplicationKeyResponse>>
      updateServiceAccountApplicationKeyWithHttpInfoAsync(
          String serviceAccountId, String appKeyId, ApplicationKeyUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'serviceAccountId' is set
    if (serviceAccountId == null) {
      CompletableFuture<ApiResponse<PartialApplicationKeyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceAccountId' when calling"
                  + " updateServiceAccountApplicationKey"));
      return result;
    }

    // verify the required parameter 'appKeyId' is set
    if (appKeyId == null) {
      CompletableFuture<ApiResponse<PartialApplicationKeyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'appKeyId' when calling"
                  + " updateServiceAccountApplicationKey"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<PartialApplicationKeyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateServiceAccountApplicationKey"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/service_accounts/{service_account_id}/application_keys/{app_key_id}"
            .replaceAll(
                "\\{" + "service_account_id" + "\\}",
                apiClient.escapeString(serviceAccountId.toString()))
            .replaceAll("\\{" + "app_key_id" + "\\}", apiClient.escapeString(appKeyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.ServiceAccountsApi.updateServiceAccountApplicationKey",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<PartialApplicationKeyResponse>> result =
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
        new GenericType<PartialApplicationKeyResponse>() {});
  }
}
