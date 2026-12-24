package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.ActionPlatformCatalogBundleResponse;
import com.datadog.api.client.v2.model.ActionPlatformCatalogResponse;
import com.datadog.api.client.v2.model.ActionPlatformConnection;
import com.datadog.api.client.v2.model.ActionPlatformConnectionsResponse;
import com.datadog.api.client.v2.model.ActionPlatformCreateSavedActionRequest;
import com.datadog.api.client.v2.model.ActionPlatformSavedAction;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionResponse;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionsResponse;
import com.datadog.api.client.v2.model.ActionPlatformUpdateSavedActionRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformApi {
  private ApiClient apiClient;

  public ActionPlatformApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ActionPlatformApi(ApiClient apiClient) {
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
   * Create a saved action.
   *
   * <p>See {@link #createActionPlatformSavedActionWithHttpInfo}.
   *
   * @param body Request document. (required)
   * @return ActionPlatformSavedActionResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformSavedActionResponse createActionPlatformSavedAction(
      ActionPlatformCreateSavedActionRequest body) throws ApiException {
    return createActionPlatformSavedActionWithHttpInfo(body).getData();
  }

  /**
   * Create a saved action.
   *
   * <p>See {@link #createActionPlatformSavedActionWithHttpInfoAsync}.
   *
   * @param body Request document. (required)
   * @return CompletableFuture&lt;ActionPlatformSavedActionResponse&gt;
   */
  public CompletableFuture<ActionPlatformSavedActionResponse> createActionPlatformSavedActionAsync(
      ActionPlatformCreateSavedActionRequest body) {
    return createActionPlatformSavedActionWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a saved action. This API requires a registered application key with Actions API access
   * enabled.
   *
   * @param body Request document. (required)
   * @return ApiResponse&lt;ActionPlatformSavedActionResponse&gt;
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
  public ApiResponse<ActionPlatformSavedActionResponse> createActionPlatformSavedActionWithHttpInfo(
      ActionPlatformCreateSavedActionRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createActionPlatformSavedAction");
    }
    // create path and map variables
    String localVarPath = "/api/v2/saved_action";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ActionPlatformApi.createActionPlatformSavedAction",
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
        new GenericType<ActionPlatformSavedActionResponse>() {});
  }

  /**
   * Create a saved action.
   *
   * <p>See {@link #createActionPlatformSavedActionWithHttpInfo}.
   *
   * @param body Request document. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ActionPlatformSavedActionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ActionPlatformSavedActionResponse>>
      createActionPlatformSavedActionWithHttpInfoAsync(
          ActionPlatformCreateSavedActionRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ActionPlatformSavedActionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createActionPlatformSavedAction"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/saved_action";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ActionPlatformApi.createActionPlatformSavedAction",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ActionPlatformSavedActionResponse>> result =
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
        new GenericType<ActionPlatformSavedActionResponse>() {});
  }

  /**
   * Delete a saved action.
   *
   * <p>See {@link #deleteActionPlatformSavedActionWithHttpInfo}.
   *
   * @param savedActionId Resource identifier. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteActionPlatformSavedAction(String savedActionId) throws ApiException {
    deleteActionPlatformSavedActionWithHttpInfo(savedActionId);
  }

  /**
   * Delete a saved action.
   *
   * <p>See {@link #deleteActionPlatformSavedActionWithHttpInfoAsync}.
   *
   * @param savedActionId Resource identifier. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteActionPlatformSavedActionAsync(String savedActionId) {
    return deleteActionPlatformSavedActionWithHttpInfoAsync(savedActionId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a saved action. This API requires a registered application key with Actions API access
   * enabled.
   *
   * @param savedActionId Resource identifier. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteActionPlatformSavedActionWithHttpInfo(String savedActionId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'savedActionId' is set
    if (savedActionId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'savedActionId' when calling"
              + " deleteActionPlatformSavedAction");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/saved_action/{saved_action_id}"
            .replaceAll(
                "\\{" + "saved_action_id" + "\\}",
                apiClient.escapeString(savedActionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ActionPlatformApi.deleteActionPlatformSavedAction",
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
   * Delete a saved action.
   *
   * <p>See {@link #deleteActionPlatformSavedActionWithHttpInfo}.
   *
   * @param savedActionId Resource identifier. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteActionPlatformSavedActionWithHttpInfoAsync(
      String savedActionId) {
    Object localVarPostBody = null;

    // verify the required parameter 'savedActionId' is set
    if (savedActionId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'savedActionId' when calling"
                  + " deleteActionPlatformSavedAction"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/saved_action/{saved_action_id}"
            .replaceAll(
                "\\{" + "saved_action_id" + "\\}",
                apiClient.escapeString(savedActionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ActionPlatformApi.deleteActionPlatformSavedAction",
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

  /** Manage optional parameters to getActionPlatformBundle. */
  public static class GetActionPlatformBundleOptionalParameters {
    private String client;

    /**
     * Set client.
     *
     * @param client Legacy client selector. The API accepts this unwrapped query parameter.
     *     (optional)
     * @return GetActionPlatformBundleOptionalParameters
     */
    public GetActionPlatformBundleOptionalParameters client(String client) {
      this.client = client;
      return this;
    }
  }

  /**
   * Get an action bundle manifest.
   *
   * <p>See {@link #getActionPlatformBundleWithHttpInfo}.
   *
   * @param bundleName Resource identifier. (required)
   * @return ActionPlatformCatalogBundleResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformCatalogBundleResponse getActionPlatformBundle(String bundleName)
      throws ApiException {
    return getActionPlatformBundleWithHttpInfo(
            bundleName, new GetActionPlatformBundleOptionalParameters())
        .getData();
  }

  /**
   * Get an action bundle manifest.
   *
   * <p>See {@link #getActionPlatformBundleWithHttpInfoAsync}.
   *
   * @param bundleName Resource identifier. (required)
   * @return CompletableFuture&lt;ActionPlatformCatalogBundleResponse&gt;
   */
  public CompletableFuture<ActionPlatformCatalogBundleResponse> getActionPlatformBundleAsync(
      String bundleName) {
    return getActionPlatformBundleWithHttpInfoAsync(
            bundleName, new GetActionPlatformBundleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an action bundle manifest.
   *
   * <p>See {@link #getActionPlatformBundleWithHttpInfo}.
   *
   * @param bundleName Resource identifier. (required)
   * @param parameters Optional parameters for the request.
   * @return ActionPlatformCatalogBundleResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformCatalogBundleResponse getActionPlatformBundle(
      String bundleName, GetActionPlatformBundleOptionalParameters parameters) throws ApiException {
    return getActionPlatformBundleWithHttpInfo(bundleName, parameters).getData();
  }

  /**
   * Get an action bundle manifest.
   *
   * <p>See {@link #getActionPlatformBundleWithHttpInfoAsync}.
   *
   * @param bundleName Resource identifier. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ActionPlatformCatalogBundleResponse&gt;
   */
  public CompletableFuture<ActionPlatformCatalogBundleResponse> getActionPlatformBundleAsync(
      String bundleName, GetActionPlatformBundleOptionalParameters parameters) {
    return getActionPlatformBundleWithHttpInfoAsync(bundleName, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an action bundle manifest. This API requires a registered application key with Actions API
   * access enabled. OAuth bearer tokens are not supported by this endpoint.
   *
   * @param bundleName Resource identifier. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ActionPlatformCatalogBundleResponse&gt;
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
  public ApiResponse<ActionPlatformCatalogBundleResponse> getActionPlatformBundleWithHttpInfo(
      String bundleName, GetActionPlatformBundleOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'bundleName' is set
    if (bundleName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'bundleName' when calling getActionPlatformBundle");
    }
    String client = parameters.client;
    // create path and map variables
    String localVarPath =
        "/api/v2/workflow_actions/{bundle_name}"
            .replaceAll(
                "\\{" + "bundle_name" + "\\}", apiClient.escapeString(bundleName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "client", client));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ActionPlatformApi.getActionPlatformBundle",
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<ActionPlatformCatalogBundleResponse>() {});
  }

  /**
   * Get an action bundle manifest.
   *
   * <p>See {@link #getActionPlatformBundleWithHttpInfo}.
   *
   * @param bundleName Resource identifier. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ActionPlatformCatalogBundleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ActionPlatformCatalogBundleResponse>>
      getActionPlatformBundleWithHttpInfoAsync(
          String bundleName, GetActionPlatformBundleOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'bundleName' is set
    if (bundleName == null) {
      CompletableFuture<ApiResponse<ActionPlatformCatalogBundleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'bundleName' when calling getActionPlatformBundle"));
      return result;
    }
    String client = parameters.client;
    // create path and map variables
    String localVarPath =
        "/api/v2/workflow_actions/{bundle_name}"
            .replaceAll(
                "\\{" + "bundle_name" + "\\}", apiClient.escapeString(bundleName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "client", client));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ActionPlatformApi.getActionPlatformBundle",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ActionPlatformCatalogBundleResponse>> result =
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
        new GenericType<ActionPlatformCatalogBundleResponse>() {});
  }

  /** Manage optional parameters to listActionConnections. */
  public static class ListActionConnectionsOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private List<String> filterIntegration;
    private String filterSearch;
    private List<String> filterTags;
    private String filterEnvironment;
    private List<String> filterConnectionIds;
    private List<String> filterCreatorIds;
    private List<String> sort;
    private String include;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of resources per page. Defaults to 50. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-based page number. Defaults to 0. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterIntegration.
     *
     * @param filterIntegration Integration types to include, such as AWS, HTTP, or RemoteAction.
     *     (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters filterIntegration(
        List<String> filterIntegration) {
      this.filterIntegration = filterIntegration;
      return this;
    }

    /**
     * Set filterSearch.
     *
     * @param filterSearch Comma-separated search terms to match against connections. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters filterSearch(String filterSearch) {
      this.filterSearch = filterSearch;
      return this;
    }

    /**
     * Set filterTags.
     *
     * @param filterTags Connection tags to filter by. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters filterTags(List<String> filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set filterEnvironment.
     *
     * @param filterEnvironment Connection environment to filter by. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters filterEnvironment(String filterEnvironment) {
      this.filterEnvironment = filterEnvironment;
      return this;
    }

    /**
     * Set filterConnectionIds.
     *
     * @param filterConnectionIds Connection identifiers to include. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters filterConnectionIds(
        List<String> filterConnectionIds) {
      this.filterConnectionIds = filterConnectionIds;
      return this;
    }

    /**
     * Set filterCreatorIds.
     *
     * @param filterCreatorIds Creator identifiers to include. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters filterCreatorIds(List<String> filterCreatorIds) {
      this.filterCreatorIds = filterCreatorIds;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort fields, such as connection_name or created_at. Prefix a field with <code>-
     *     </code> for descending order. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters sort(List<String> sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Related resources to include in the response. (optional)
     * @return ListActionConnectionsOptionalParameters
     */
    public ListActionConnectionsOptionalParameters include(String include) {
      this.include = include;
      return this;
    }
  }

  /**
   * List action connections.
   *
   * <p>See {@link #listActionConnectionsWithHttpInfo}.
   *
   * @return ActionPlatformConnectionsResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformConnectionsResponse listActionConnections() throws ApiException {
    return listActionConnectionsWithHttpInfo(new ListActionConnectionsOptionalParameters())
        .getData();
  }

  /**
   * List action connections.
   *
   * <p>See {@link #listActionConnectionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ActionPlatformConnectionsResponse&gt;
   */
  public CompletableFuture<ActionPlatformConnectionsResponse> listActionConnectionsAsync() {
    return listActionConnectionsWithHttpInfoAsync(new ListActionConnectionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List action connections.
   *
   * <p>See {@link #listActionConnectionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ActionPlatformConnectionsResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformConnectionsResponse listActionConnections(
      ListActionConnectionsOptionalParameters parameters) throws ApiException {
    return listActionConnectionsWithHttpInfo(parameters).getData();
  }

  /**
   * List action connections.
   *
   * <p>See {@link #listActionConnectionsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ActionPlatformConnectionsResponse&gt;
   */
  public CompletableFuture<ActionPlatformConnectionsResponse> listActionConnectionsAsync(
      ListActionConnectionsOptionalParameters parameters) {
    return listActionConnectionsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List action connections.
   *
   * <p>See {@link #listActionConnectionsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;ActionPlatformConnection&gt;
   */
  public PaginationIterable<ActionPlatformConnection> listActionConnectionsWithPagination() {
    ListActionConnectionsOptionalParameters parameters =
        new ListActionConnectionsOptionalParameters();
    return listActionConnectionsWithPagination(parameters);
  }

  /**
   * List action connections.
   *
   * <p>See {@link #listActionConnectionsWithHttpInfo}.
   *
   * @return ActionPlatformConnectionsResponse
   */
  public PaginationIterable<ActionPlatformConnection> listActionConnectionsWithPagination(
      ListActionConnectionsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageNumber";
    Boolean valueSetterParamOptional = true;
    parameters.pageNumber(0l);
    Long limit;

    if (parameters.pageSize == null) {
      limit = null;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listActionConnections",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            false,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * List action connections. This API requires a registered application key with Actions API access
   * enabled.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ActionPlatformConnectionsResponse&gt;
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
  public ApiResponse<ActionPlatformConnectionsResponse> listActionConnectionsWithHttpInfo(
      ListActionConnectionsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    List<String> filterIntegration = parameters.filterIntegration;
    String filterSearch = parameters.filterSearch;
    List<String> filterTags = parameters.filterTags;
    String filterEnvironment = parameters.filterEnvironment;
    List<String> filterConnectionIds = parameters.filterConnectionIds;
    List<String> filterCreatorIds = parameters.filterCreatorIds;
    List<String> sort = parameters.sort;
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/actions/connections";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[integration]", filterIntegration));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[tags]", filterTags));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[environment]", filterEnvironment));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[connection_ids]", filterConnectionIds));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[creator_ids]", filterCreatorIds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ActionPlatformApi.listActionConnections",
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
        new GenericType<ActionPlatformConnectionsResponse>() {});
  }

  /**
   * List action connections.
   *
   * <p>See {@link #listActionConnectionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ActionPlatformConnectionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ActionPlatformConnectionsResponse>>
      listActionConnectionsWithHttpInfoAsync(ListActionConnectionsOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    List<String> filterIntegration = parameters.filterIntegration;
    String filterSearch = parameters.filterSearch;
    List<String> filterTags = parameters.filterTags;
    String filterEnvironment = parameters.filterEnvironment;
    List<String> filterConnectionIds = parameters.filterConnectionIds;
    List<String> filterCreatorIds = parameters.filterCreatorIds;
    List<String> sort = parameters.sort;
    String include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/actions/connections";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[integration]", filterIntegration));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[tags]", filterTags));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[environment]", filterEnvironment));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[connection_ids]", filterConnectionIds));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[creator_ids]", filterCreatorIds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ActionPlatformApi.listActionConnections",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ActionPlatformConnectionsResponse>> result =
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
        new GenericType<ActionPlatformConnectionsResponse>() {});
  }

  /** Manage optional parameters to listActionPlatformBundles. */
  public static class ListActionPlatformBundlesOptionalParameters {
    private String client;
    private String filterIntegrations;
    private String filterEnvironments;

    /**
     * Set client.
     *
     * @param client Legacy client selector. The API accepts this unwrapped query parameter.
     *     (optional)
     * @return ListActionPlatformBundlesOptionalParameters
     */
    public ListActionPlatformBundlesOptionalParameters client(String client) {
      this.client = client;
      return this;
    }

    /**
     * Set filterIntegrations.
     *
     * @param filterIntegrations Comma-separated integration enum names to include, such as
     *     INTEGRATION_AWS. (optional)
     * @return ListActionPlatformBundlesOptionalParameters
     */
    public ListActionPlatformBundlesOptionalParameters filterIntegrations(
        String filterIntegrations) {
      this.filterIntegrations = filterIntegrations;
      return this;
    }

    /**
     * Set filterEnvironments.
     *
     * @param filterEnvironments Comma-separated action environments to include, such as aws or
     *     azure. (optional)
     * @return ListActionPlatformBundlesOptionalParameters
     */
    public ListActionPlatformBundlesOptionalParameters filterEnvironments(
        String filterEnvironments) {
      this.filterEnvironments = filterEnvironments;
      return this;
    }
  }

  /**
   * List action bundles.
   *
   * <p>See {@link #listActionPlatformBundlesWithHttpInfo}.
   *
   * @return ActionPlatformCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformCatalogResponse listActionPlatformBundles() throws ApiException {
    return listActionPlatformBundlesWithHttpInfo(new ListActionPlatformBundlesOptionalParameters())
        .getData();
  }

  /**
   * List action bundles.
   *
   * <p>See {@link #listActionPlatformBundlesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ActionPlatformCatalogResponse&gt;
   */
  public CompletableFuture<ActionPlatformCatalogResponse> listActionPlatformBundlesAsync() {
    return listActionPlatformBundlesWithHttpInfoAsync(
            new ListActionPlatformBundlesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List action bundles.
   *
   * <p>See {@link #listActionPlatformBundlesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ActionPlatformCatalogResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformCatalogResponse listActionPlatformBundles(
      ListActionPlatformBundlesOptionalParameters parameters) throws ApiException {
    return listActionPlatformBundlesWithHttpInfo(parameters).getData();
  }

  /**
   * List action bundles.
   *
   * <p>See {@link #listActionPlatformBundlesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ActionPlatformCatalogResponse&gt;
   */
  public CompletableFuture<ActionPlatformCatalogResponse> listActionPlatformBundlesAsync(
      ListActionPlatformBundlesOptionalParameters parameters) {
    return listActionPlatformBundlesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List action bundles. This API requires a registered application key with Actions API access
   * enabled. OAuth bearer tokens are not supported by this endpoint.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ActionPlatformCatalogResponse&gt;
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
  public ApiResponse<ActionPlatformCatalogResponse> listActionPlatformBundlesWithHttpInfo(
      ListActionPlatformBundlesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String client = parameters.client;
    String filterIntegrations = parameters.filterIntegrations;
    String filterEnvironments = parameters.filterEnvironments;
    // create path and map variables
    String localVarPath = "/api/v2/workflow_actions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "client", client));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[integrations]", filterIntegrations));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[environments]", filterEnvironments));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ActionPlatformApi.listActionPlatformBundles",
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<ActionPlatformCatalogResponse>() {});
  }

  /**
   * List action bundles.
   *
   * <p>See {@link #listActionPlatformBundlesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ActionPlatformCatalogResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ActionPlatformCatalogResponse>>
      listActionPlatformBundlesWithHttpInfoAsync(
          ListActionPlatformBundlesOptionalParameters parameters) {
    Object localVarPostBody = null;
    String client = parameters.client;
    String filterIntegrations = parameters.filterIntegrations;
    String filterEnvironments = parameters.filterEnvironments;
    // create path and map variables
    String localVarPath = "/api/v2/workflow_actions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "client", client));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[integrations]", filterIntegrations));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[environments]", filterEnvironments));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ActionPlatformApi.listActionPlatformBundles",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ActionPlatformCatalogResponse>> result =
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
        new GenericType<ActionPlatformCatalogResponse>() {});
  }

  /** Manage optional parameters to listActionPlatformSavedActions. */
  public static class ListActionPlatformSavedActionsOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private String filterSearchTextLike;
    private String client;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of resources per page. Defaults to 50. (optional)
     * @return ListActionPlatformSavedActionsOptionalParameters
     */
    public ListActionPlatformSavedActionsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-based page number. Defaults to 0. (optional)
     * @return ListActionPlatformSavedActionsOptionalParameters
     */
    public ListActionPlatformSavedActionsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterSearchTextLike.
     *
     * @param filterSearchTextLike Text to match against saved actions. (optional)
     * @return ListActionPlatformSavedActionsOptionalParameters
     */
    public ListActionPlatformSavedActionsOptionalParameters filterSearchTextLike(
        String filterSearchTextLike) {
      this.filterSearchTextLike = filterSearchTextLike;
      return this;
    }

    /**
     * Set client.
     *
     * @param client Legacy client selector. The API accepts this unwrapped query parameter.
     *     (optional)
     * @return ListActionPlatformSavedActionsOptionalParameters
     */
    public ListActionPlatformSavedActionsOptionalParameters client(String client) {
      this.client = client;
      return this;
    }
  }

  /**
   * List saved actions.
   *
   * <p>See {@link #listActionPlatformSavedActionsWithHttpInfo}.
   *
   * @return ActionPlatformSavedActionsResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformSavedActionsResponse listActionPlatformSavedActions() throws ApiException {
    return listActionPlatformSavedActionsWithHttpInfo(
            new ListActionPlatformSavedActionsOptionalParameters())
        .getData();
  }

  /**
   * List saved actions.
   *
   * <p>See {@link #listActionPlatformSavedActionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ActionPlatformSavedActionsResponse&gt;
   */
  public CompletableFuture<ActionPlatformSavedActionsResponse>
      listActionPlatformSavedActionsAsync() {
    return listActionPlatformSavedActionsWithHttpInfoAsync(
            new ListActionPlatformSavedActionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List saved actions.
   *
   * <p>See {@link #listActionPlatformSavedActionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ActionPlatformSavedActionsResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformSavedActionsResponse listActionPlatformSavedActions(
      ListActionPlatformSavedActionsOptionalParameters parameters) throws ApiException {
    return listActionPlatformSavedActionsWithHttpInfo(parameters).getData();
  }

  /**
   * List saved actions.
   *
   * <p>See {@link #listActionPlatformSavedActionsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ActionPlatformSavedActionsResponse&gt;
   */
  public CompletableFuture<ActionPlatformSavedActionsResponse> listActionPlatformSavedActionsAsync(
      ListActionPlatformSavedActionsOptionalParameters parameters) {
    return listActionPlatformSavedActionsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List saved actions.
   *
   * <p>See {@link #listActionPlatformSavedActionsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;ActionPlatformSavedAction&gt;
   */
  public PaginationIterable<ActionPlatformSavedAction>
      listActionPlatformSavedActionsWithPagination() {
    ListActionPlatformSavedActionsOptionalParameters parameters =
        new ListActionPlatformSavedActionsOptionalParameters();
    return listActionPlatformSavedActionsWithPagination(parameters);
  }

  /**
   * List saved actions.
   *
   * <p>See {@link #listActionPlatformSavedActionsWithHttpInfo}.
   *
   * @return ActionPlatformSavedActionsResponse
   */
  public PaginationIterable<ActionPlatformSavedAction> listActionPlatformSavedActionsWithPagination(
      ListActionPlatformSavedActionsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageNumber";
    Boolean valueSetterParamOptional = true;
    parameters.pageNumber(0l);
    Long limit;

    if (parameters.pageSize == null) {
      limit = null;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listActionPlatformSavedActions",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            false,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * List saved actions. This API requires a registered application key with Actions API access
   * enabled.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ActionPlatformSavedActionsResponse&gt;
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
  public ApiResponse<ActionPlatformSavedActionsResponse> listActionPlatformSavedActionsWithHttpInfo(
      ListActionPlatformSavedActionsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterSearchTextLike = parameters.filterSearchTextLike;
    String client = parameters.client;
    // create path and map variables
    String localVarPath = "/api/v2/saved_action";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[search_text_like]", filterSearchTextLike));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "client", client));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ActionPlatformApi.listActionPlatformSavedActions",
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
        new GenericType<ActionPlatformSavedActionsResponse>() {});
  }

  /**
   * List saved actions.
   *
   * <p>See {@link #listActionPlatformSavedActionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ActionPlatformSavedActionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ActionPlatformSavedActionsResponse>>
      listActionPlatformSavedActionsWithHttpInfoAsync(
          ListActionPlatformSavedActionsOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String filterSearchTextLike = parameters.filterSearchTextLike;
    String client = parameters.client;
    // create path and map variables
    String localVarPath = "/api/v2/saved_action";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[search_text_like]", filterSearchTextLike));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "client", client));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ActionPlatformApi.listActionPlatformSavedActions",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ActionPlatformSavedActionsResponse>> result =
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
        new GenericType<ActionPlatformSavedActionsResponse>() {});
  }

  /**
   * Update a saved action.
   *
   * <p>See {@link #updateActionPlatformSavedActionWithHttpInfo}.
   *
   * @param savedActionId Resource identifier. (required)
   * @param body Request document. (required)
   * @return ActionPlatformSavedActionResponse
   * @throws ApiException if fails to make API call
   */
  public ActionPlatformSavedActionResponse updateActionPlatformSavedAction(
      String savedActionId, ActionPlatformUpdateSavedActionRequest body) throws ApiException {
    return updateActionPlatformSavedActionWithHttpInfo(savedActionId, body).getData();
  }

  /**
   * Update a saved action.
   *
   * <p>See {@link #updateActionPlatformSavedActionWithHttpInfoAsync}.
   *
   * @param savedActionId Resource identifier. (required)
   * @param body Request document. (required)
   * @return CompletableFuture&lt;ActionPlatformSavedActionResponse&gt;
   */
  public CompletableFuture<ActionPlatformSavedActionResponse> updateActionPlatformSavedActionAsync(
      String savedActionId, ActionPlatformUpdateSavedActionRequest body) {
    return updateActionPlatformSavedActionWithHttpInfoAsync(savedActionId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a saved action. This API requires a registered application key with Actions API access
   * enabled.
   *
   * @param savedActionId Resource identifier. (required)
   * @param body Request document. (required)
   * @return ApiResponse&lt;ActionPlatformSavedActionResponse&gt;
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
  public ApiResponse<ActionPlatformSavedActionResponse> updateActionPlatformSavedActionWithHttpInfo(
      String savedActionId, ActionPlatformUpdateSavedActionRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'savedActionId' is set
    if (savedActionId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'savedActionId' when calling"
              + " updateActionPlatformSavedAction");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateActionPlatformSavedAction");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/saved_action/{saved_action_id}"
            .replaceAll(
                "\\{" + "saved_action_id" + "\\}",
                apiClient.escapeString(savedActionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ActionPlatformApi.updateActionPlatformSavedAction",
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
        new GenericType<ActionPlatformSavedActionResponse>() {});
  }

  /**
   * Update a saved action.
   *
   * <p>See {@link #updateActionPlatformSavedActionWithHttpInfo}.
   *
   * @param savedActionId Resource identifier. (required)
   * @param body Request document. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ActionPlatformSavedActionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ActionPlatformSavedActionResponse>>
      updateActionPlatformSavedActionWithHttpInfoAsync(
          String savedActionId, ActionPlatformUpdateSavedActionRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'savedActionId' is set
    if (savedActionId == null) {
      CompletableFuture<ApiResponse<ActionPlatformSavedActionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'savedActionId' when calling"
                  + " updateActionPlatformSavedAction"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ActionPlatformSavedActionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateActionPlatformSavedAction"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/saved_action/{saved_action_id}"
            .replaceAll(
                "\\{" + "saved_action_id" + "\\}",
                apiClient.escapeString(savedActionId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ActionPlatformApi.updateActionPlatformSavedAction",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ActionPlatformSavedActionResponse>> result =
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
        new GenericType<ActionPlatformSavedActionResponse>() {});
  }
}
