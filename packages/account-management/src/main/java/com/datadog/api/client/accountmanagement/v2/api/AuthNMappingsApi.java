package com.datadog.api.client.accountmanagement.v2.api;

import com.datadog.api.client.accountmanagement.v2.model.AuthNMappingCreateRequest;
import com.datadog.api.client.accountmanagement.v2.model.AuthNMappingResourceType;
import com.datadog.api.client.accountmanagement.v2.model.AuthNMappingResponse;
import com.datadog.api.client.accountmanagement.v2.model.AuthNMappingUpdateRequest;
import com.datadog.api.client.accountmanagement.v2.model.AuthNMappingsResponse;
import com.datadog.api.client.accountmanagement.v2.model.AuthNMappingsSort;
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
public class AuthNMappingsApi {
  private ApiClient apiClient;

  public AuthNMappingsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public AuthNMappingsApi(ApiClient apiClient) {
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
   * Create an AuthN Mapping.
   *
   * <p>See {@link #createAuthNMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return AuthNMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AuthNMappingResponse createAuthNMapping(AuthNMappingCreateRequest body)
      throws ApiException {
    return createAuthNMappingWithHttpInfo(body).getData();
  }

  /**
   * Create an AuthN Mapping.
   *
   * <p>See {@link #createAuthNMappingWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;AuthNMappingResponse&gt;
   */
  public CompletableFuture<AuthNMappingResponse> createAuthNMappingAsync(
      AuthNMappingCreateRequest body) {
    return createAuthNMappingWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create an AuthN Mapping.
   *
   * @param body (required)
   * @return ApiResponse&lt;AuthNMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication Error </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AuthNMappingResponse> createAuthNMappingWithHttpInfo(
      AuthNMappingCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createAuthNMapping");
    }
    // create path and map variables
    String localVarPath = "/api/v2/authn_mappings";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.AuthNMappingsApi.createAuthNMapping",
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
        new GenericType<AuthNMappingResponse>() {});
  }

  /**
   * Create an AuthN Mapping.
   *
   * <p>See {@link #createAuthNMappingWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AuthNMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AuthNMappingResponse>> createAuthNMappingWithHttpInfoAsync(
      AuthNMappingCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<AuthNMappingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createAuthNMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/authn_mappings";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.AuthNMappingsApi.createAuthNMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AuthNMappingResponse>> result = new CompletableFuture<>();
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
        new GenericType<AuthNMappingResponse>() {});
  }

  /**
   * Delete an AuthN Mapping.
   *
   * <p>See {@link #deleteAuthNMappingWithHttpInfo}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteAuthNMapping(String authnMappingId) throws ApiException {
    deleteAuthNMappingWithHttpInfo(authnMappingId);
  }

  /**
   * Delete an AuthN Mapping.
   *
   * <p>See {@link #deleteAuthNMappingWithHttpInfoAsync}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteAuthNMappingAsync(String authnMappingId) {
    return deleteAuthNMappingWithHttpInfoAsync(authnMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an AuthN Mapping specified by AuthN Mapping UUID.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication Error </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteAuthNMappingWithHttpInfo(String authnMappingId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'authnMappingId' is set
    if (authnMappingId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'authnMappingId' when calling deleteAuthNMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/authn_mappings/{authn_mapping_id}"
            .replaceAll(
                "\\{" + "authn_mapping_id" + "\\}",
                apiClient.escapeString(authnMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.AuthNMappingsApi.deleteAuthNMapping",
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
   * Delete an AuthN Mapping.
   *
   * <p>See {@link #deleteAuthNMappingWithHttpInfo}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteAuthNMappingWithHttpInfoAsync(
      String authnMappingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'authnMappingId' is set
    if (authnMappingId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'authnMappingId' when calling deleteAuthNMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/authn_mappings/{authn_mapping_id}"
            .replaceAll(
                "\\{" + "authn_mapping_id" + "\\}",
                apiClient.escapeString(authnMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.AuthNMappingsApi.deleteAuthNMapping",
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
   * Get an AuthN Mapping by UUID.
   *
   * <p>See {@link #getAuthNMappingWithHttpInfo}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @return AuthNMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AuthNMappingResponse getAuthNMapping(String authnMappingId) throws ApiException {
    return getAuthNMappingWithHttpInfo(authnMappingId).getData();
  }

  /**
   * Get an AuthN Mapping by UUID.
   *
   * <p>See {@link #getAuthNMappingWithHttpInfoAsync}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @return CompletableFuture&lt;AuthNMappingResponse&gt;
   */
  public CompletableFuture<AuthNMappingResponse> getAuthNMappingAsync(String authnMappingId) {
    return getAuthNMappingWithHttpInfoAsync(authnMappingId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an AuthN Mapping specified by the AuthN Mapping UUID.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @return ApiResponse&lt;AuthNMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication Error </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AuthNMappingResponse> getAuthNMappingWithHttpInfo(String authnMappingId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'authnMappingId' is set
    if (authnMappingId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'authnMappingId' when calling getAuthNMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/authn_mappings/{authn_mapping_id}"
            .replaceAll(
                "\\{" + "authn_mapping_id" + "\\}",
                apiClient.escapeString(authnMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.AuthNMappingsApi.getAuthNMapping",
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
        new GenericType<AuthNMappingResponse>() {});
  }

  /**
   * Get an AuthN Mapping by UUID.
   *
   * <p>See {@link #getAuthNMappingWithHttpInfo}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AuthNMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AuthNMappingResponse>> getAuthNMappingWithHttpInfoAsync(
      String authnMappingId) {
    Object localVarPostBody = null;

    // verify the required parameter 'authnMappingId' is set
    if (authnMappingId == null) {
      CompletableFuture<ApiResponse<AuthNMappingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'authnMappingId' when calling getAuthNMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/authn_mappings/{authn_mapping_id}"
            .replaceAll(
                "\\{" + "authn_mapping_id" + "\\}",
                apiClient.escapeString(authnMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.AuthNMappingsApi.getAuthNMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AuthNMappingResponse>> result = new CompletableFuture<>();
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
        new GenericType<AuthNMappingResponse>() {});
  }

  /** Manage optional parameters to listAuthNMappings. */
  public static class ListAuthNMappingsOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private AuthNMappingsSort sort;
    private String filter;
    private AuthNMappingResourceType resourceType;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return ListAuthNMappingsOptionalParameters
     */
    public ListAuthNMappingsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Specific page number to return. (optional, default to 0)
     * @return ListAuthNMappingsOptionalParameters
     */
    public ListAuthNMappingsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort AuthN Mappings depending on the given field. (optional)
     * @return ListAuthNMappingsOptionalParameters
     */
    public ListAuthNMappingsOptionalParameters sort(AuthNMappingsSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set filter.
     *
     * @param filter Filter all mappings by the given string. (optional)
     * @return ListAuthNMappingsOptionalParameters
     */
    public ListAuthNMappingsOptionalParameters filter(String filter) {
      this.filter = filter;
      return this;
    }

    /**
     * Set resourceType.
     *
     * @param resourceType Filter by mapping resource type. Defaults to "role" if not specified.
     *     (optional)
     * @return ListAuthNMappingsOptionalParameters
     */
    public ListAuthNMappingsOptionalParameters resourceType(AuthNMappingResourceType resourceType) {
      this.resourceType = resourceType;
      return this;
    }
  }

  /**
   * List all AuthN Mappings.
   *
   * <p>See {@link #listAuthNMappingsWithHttpInfo}.
   *
   * @return AuthNMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public AuthNMappingsResponse listAuthNMappings() throws ApiException {
    return listAuthNMappingsWithHttpInfo(new ListAuthNMappingsOptionalParameters()).getData();
  }

  /**
   * List all AuthN Mappings.
   *
   * <p>See {@link #listAuthNMappingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;AuthNMappingsResponse&gt;
   */
  public CompletableFuture<AuthNMappingsResponse> listAuthNMappingsAsync() {
    return listAuthNMappingsWithHttpInfoAsync(new ListAuthNMappingsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all AuthN Mappings.
   *
   * <p>See {@link #listAuthNMappingsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return AuthNMappingsResponse
   * @throws ApiException if fails to make API call
   */
  public AuthNMappingsResponse listAuthNMappings(ListAuthNMappingsOptionalParameters parameters)
      throws ApiException {
    return listAuthNMappingsWithHttpInfo(parameters).getData();
  }

  /**
   * List all AuthN Mappings.
   *
   * <p>See {@link #listAuthNMappingsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;AuthNMappingsResponse&gt;
   */
  public CompletableFuture<AuthNMappingsResponse> listAuthNMappingsAsync(
      ListAuthNMappingsOptionalParameters parameters) {
    return listAuthNMappingsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all AuthN Mappings in the organization.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;AuthNMappingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication Error </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AuthNMappingsResponse> listAuthNMappingsWithHttpInfo(
      ListAuthNMappingsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    AuthNMappingsSort sort = parameters.sort;
    String filter = parameters.filter;
    AuthNMappingResourceType resourceType = parameters.resourceType;
    // create path and map variables
    String localVarPath = "/api/v2/authn_mappings";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter", filter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "resource_type", resourceType));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.AuthNMappingsApi.listAuthNMappings",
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
        new GenericType<AuthNMappingsResponse>() {});
  }

  /**
   * List all AuthN Mappings.
   *
   * <p>See {@link #listAuthNMappingsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;AuthNMappingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AuthNMappingsResponse>> listAuthNMappingsWithHttpInfoAsync(
      ListAuthNMappingsOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    AuthNMappingsSort sort = parameters.sort;
    String filter = parameters.filter;
    AuthNMappingResourceType resourceType = parameters.resourceType;
    // create path and map variables
    String localVarPath = "/api/v2/authn_mappings";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter", filter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "resource_type", resourceType));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.AuthNMappingsApi.listAuthNMappings",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AuthNMappingsResponse>> result = new CompletableFuture<>();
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
        new GenericType<AuthNMappingsResponse>() {});
  }

  /**
   * Edit an AuthN Mapping.
   *
   * <p>See {@link #updateAuthNMappingWithHttpInfo}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @param body (required)
   * @return AuthNMappingResponse
   * @throws ApiException if fails to make API call
   */
  public AuthNMappingResponse updateAuthNMapping(
      String authnMappingId, AuthNMappingUpdateRequest body) throws ApiException {
    return updateAuthNMappingWithHttpInfo(authnMappingId, body).getData();
  }

  /**
   * Edit an AuthN Mapping.
   *
   * <p>See {@link #updateAuthNMappingWithHttpInfoAsync}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @param body (required)
   * @return CompletableFuture&lt;AuthNMappingResponse&gt;
   */
  public CompletableFuture<AuthNMappingResponse> updateAuthNMappingAsync(
      String authnMappingId, AuthNMappingUpdateRequest body) {
    return updateAuthNMappingWithHttpInfoAsync(authnMappingId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Edit an AuthN Mapping.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @param body (required)
   * @return ApiResponse&lt;AuthNMappingResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication Error </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<AuthNMappingResponse> updateAuthNMappingWithHttpInfo(
      String authnMappingId, AuthNMappingUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'authnMappingId' is set
    if (authnMappingId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'authnMappingId' when calling updateAuthNMapping");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateAuthNMapping");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/authn_mappings/{authn_mapping_id}"
            .replaceAll(
                "\\{" + "authn_mapping_id" + "\\}",
                apiClient.escapeString(authnMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v2.AuthNMappingsApi.updateAuthNMapping",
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
        new GenericType<AuthNMappingResponse>() {});
  }

  /**
   * Edit an AuthN Mapping.
   *
   * <p>See {@link #updateAuthNMappingWithHttpInfo}.
   *
   * @param authnMappingId The UUID of the AuthN Mapping. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;AuthNMappingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<AuthNMappingResponse>> updateAuthNMappingWithHttpInfoAsync(
      String authnMappingId, AuthNMappingUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'authnMappingId' is set
    if (authnMappingId == null) {
      CompletableFuture<ApiResponse<AuthNMappingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'authnMappingId' when calling updateAuthNMapping"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<AuthNMappingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateAuthNMapping"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/authn_mappings/{authn_mapping_id}"
            .replaceAll(
                "\\{" + "authn_mapping_id" + "\\}",
                apiClient.escapeString(authnMappingId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v2.AuthNMappingsApi.updateAuthNMapping",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<AuthNMappingResponse>> result = new CompletableFuture<>();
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
        new GenericType<AuthNMappingResponse>() {});
  }
}
