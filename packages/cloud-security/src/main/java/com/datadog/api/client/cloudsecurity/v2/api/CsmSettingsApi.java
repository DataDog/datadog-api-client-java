package com.datadog.api.client.cloudsecurity.v2.api;

import com.datadog.api.client.cloudsecurity.v2.model.CsmAgentlessHostFacetsResponse;
import com.datadog.api.client.cloudsecurity.v2.model.CsmAgentlessHostsResponse;
import com.datadog.api.client.cloudsecurity.v2.model.CsmHostFacetInfoResponse;
import com.datadog.api.client.cloudsecurity.v2.model.CsmUnifiedHostFacetsResponse;
import com.datadog.api.client.cloudsecurity.v2.model.CsmUnifiedHostsResponse;
import com.datadog.api.client.cloudsecurity.v2.model.GetResourceEvaluationFiltersResponse;
import com.datadog.api.client.cloudsecurity.v2.model.UpdateResourceEvaluationFiltersRequest;
import com.datadog.api.client.cloudsecurity.v2.model.UpdateResourceEvaluationFiltersResponse;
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
public class CsmSettingsApi {
  private ApiClient apiClient;

  public CsmSettingsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public CsmSettingsApi(ApiClient apiClient) {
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

  /** Manage optional parameters to getCSMAgentlessHostFacetInfo. */
  public static class GetCSMAgentlessHostFacetInfoOptionalParameters {
    private String search;
    private String query;

    /**
     * Set search.
     *
     * @param search A search string to filter the facet values. (optional)
     * @return GetCSMAgentlessHostFacetInfoOptionalParameters
     */
    public GetCSMAgentlessHostFacetInfoOptionalParameters search(String search) {
      this.search = search;
      return this;
    }

    /**
     * Set query.
     *
     * @param query A filter query to scope the facet value counts. (optional)
     * @return GetCSMAgentlessHostFacetInfoOptionalParameters
     */
    public GetCSMAgentlessHostFacetInfoOptionalParameters query(String query) {
      this.query = query;
      return this;
    }
  }

  /**
   * Get agentless host facet info.
   *
   * <p>See {@link #getCSMAgentlessHostFacetInfoWithHttpInfo}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values are <code>
   *     resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>has_vulnerability_scanning</code>, and <code>
   *     has_posture_management</code>. (required)
   * @return CsmHostFacetInfoResponse
   * @throws ApiException if fails to make API call
   */
  public CsmHostFacetInfoResponse getCSMAgentlessHostFacetInfo(String facet) throws ApiException {
    return getCSMAgentlessHostFacetInfoWithHttpInfo(
            facet, new GetCSMAgentlessHostFacetInfoOptionalParameters())
        .getData();
  }

  /**
   * Get agentless host facet info.
   *
   * <p>See {@link #getCSMAgentlessHostFacetInfoWithHttpInfoAsync}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values are <code>
   *     resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>has_vulnerability_scanning</code>, and <code>
   *     has_posture_management</code>. (required)
   * @return CompletableFuture&lt;CsmHostFacetInfoResponse&gt;
   */
  public CompletableFuture<CsmHostFacetInfoResponse> getCSMAgentlessHostFacetInfoAsync(
      String facet) {
    return getCSMAgentlessHostFacetInfoWithHttpInfoAsync(
            facet, new GetCSMAgentlessHostFacetInfoOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get agentless host facet info.
   *
   * <p>See {@link #getCSMAgentlessHostFacetInfoWithHttpInfo}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values are <code>
   *     resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>has_vulnerability_scanning</code>, and <code>
   *     has_posture_management</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CsmHostFacetInfoResponse
   * @throws ApiException if fails to make API call
   */
  public CsmHostFacetInfoResponse getCSMAgentlessHostFacetInfo(
      String facet, GetCSMAgentlessHostFacetInfoOptionalParameters parameters) throws ApiException {
    return getCSMAgentlessHostFacetInfoWithHttpInfo(facet, parameters).getData();
  }

  /**
   * Get agentless host facet info.
   *
   * <p>See {@link #getCSMAgentlessHostFacetInfoWithHttpInfoAsync}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values are <code>
   *     resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>has_vulnerability_scanning</code>, and <code>
   *     has_posture_management</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CsmHostFacetInfoResponse&gt;
   */
  public CompletableFuture<CsmHostFacetInfoResponse> getCSMAgentlessHostFacetInfoAsync(
      String facet, GetCSMAgentlessHostFacetInfoOptionalParameters parameters) {
    return getCSMAgentlessHostFacetInfoWithHttpInfoAsync(facet, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the value distribution for a specific agentless host facet, with optional search and
   * filtering.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values are <code>
   *     resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>has_vulnerability_scanning</code>, and <code>
   *     has_posture_management</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CsmHostFacetInfoResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CsmHostFacetInfoResponse> getCSMAgentlessHostFacetInfoWithHttpInfo(
      String facet, GetCSMAgentlessHostFacetInfoOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getCSMAgentlessHostFacetInfo";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'facet' is set
    if (facet == null) {
      throw new ApiException(
          400, "Missing the required parameter 'facet' when calling getCSMAgentlessHostFacetInfo");
    }
    String search = parameters.search;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/agentless_hosts/facet_info";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "facet", facet));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search", search));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.CsmSettingsApi.getCSMAgentlessHostFacetInfo",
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
        new GenericType<CsmHostFacetInfoResponse>() {});
  }

  /**
   * Get agentless host facet info.
   *
   * <p>See {@link #getCSMAgentlessHostFacetInfoWithHttpInfo}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values are <code>
   *     resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>has_vulnerability_scanning</code>, and <code>
   *     has_posture_management</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CsmHostFacetInfoResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>>
      getCSMAgentlessHostFacetInfoWithHttpInfoAsync(
          String facet, GetCSMAgentlessHostFacetInfoOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getCSMAgentlessHostFacetInfo";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'facet' is set
    if (facet == null) {
      CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'facet' when calling getCSMAgentlessHostFacetInfo"));
      return result;
    }
    String search = parameters.search;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/agentless_hosts/facet_info";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "facet", facet));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search", search));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.CsmSettingsApi.getCSMAgentlessHostFacetInfo",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>> result = new CompletableFuture<>();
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
        new GenericType<CsmHostFacetInfoResponse>() {});
  }

  /** Manage optional parameters to getCSMUnifiedHostFacetInfo. */
  public static class GetCSMUnifiedHostFacetInfoOptionalParameters {
    private String search;
    private String query;

    /**
     * Set search.
     *
     * @param search A search string to filter the facet values. (optional)
     * @return GetCSMUnifiedHostFacetInfoOptionalParameters
     */
    public GetCSMUnifiedHostFacetInfoOptionalParameters search(String search) {
      this.search = search;
      return this;
    }

    /**
     * Set query.
     *
     * @param query A filter query to scope the facet value counts. (optional)
     * @return GetCSMUnifiedHostFacetInfoOptionalParameters
     */
    public GetCSMUnifiedHostFacetInfoOptionalParameters query(String query) {
      this.query = query;
      return this;
    }
  }

  /**
   * Get unified host facet info.
   *
   * <p>See {@link #getCSMUnifiedHostFacetInfoWithHttpInfo}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values include
   *     <code>resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>agentless_vulnerability_scanning</code>, <code>
   *     agentless_posture_management</code>, <code>hostname</code>, <code>agent_version</code>,
   *     <code>os</code>, <code>cluster_name</code>, <code>agent_posture_management</code>, <code>
   *     agent_cws_enabled</code>, <code>agent_csm_vm_hosts_enabled</code>, and <code>
   *     agent_csm_vm_containers_enabled</code>. (required)
   * @return CsmHostFacetInfoResponse
   * @throws ApiException if fails to make API call
   */
  public CsmHostFacetInfoResponse getCSMUnifiedHostFacetInfo(String facet) throws ApiException {
    return getCSMUnifiedHostFacetInfoWithHttpInfo(
            facet, new GetCSMUnifiedHostFacetInfoOptionalParameters())
        .getData();
  }

  /**
   * Get unified host facet info.
   *
   * <p>See {@link #getCSMUnifiedHostFacetInfoWithHttpInfoAsync}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values include
   *     <code>resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>agentless_vulnerability_scanning</code>, <code>
   *     agentless_posture_management</code>, <code>hostname</code>, <code>agent_version</code>,
   *     <code>os</code>, <code>cluster_name</code>, <code>agent_posture_management</code>, <code>
   *     agent_cws_enabled</code>, <code>agent_csm_vm_hosts_enabled</code>, and <code>
   *     agent_csm_vm_containers_enabled</code>. (required)
   * @return CompletableFuture&lt;CsmHostFacetInfoResponse&gt;
   */
  public CompletableFuture<CsmHostFacetInfoResponse> getCSMUnifiedHostFacetInfoAsync(String facet) {
    return getCSMUnifiedHostFacetInfoWithHttpInfoAsync(
            facet, new GetCSMUnifiedHostFacetInfoOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get unified host facet info.
   *
   * <p>See {@link #getCSMUnifiedHostFacetInfoWithHttpInfo}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values include
   *     <code>resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>agentless_vulnerability_scanning</code>, <code>
   *     agentless_posture_management</code>, <code>hostname</code>, <code>agent_version</code>,
   *     <code>os</code>, <code>cluster_name</code>, <code>agent_posture_management</code>, <code>
   *     agent_cws_enabled</code>, <code>agent_csm_vm_hosts_enabled</code>, and <code>
   *     agent_csm_vm_containers_enabled</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CsmHostFacetInfoResponse
   * @throws ApiException if fails to make API call
   */
  public CsmHostFacetInfoResponse getCSMUnifiedHostFacetInfo(
      String facet, GetCSMUnifiedHostFacetInfoOptionalParameters parameters) throws ApiException {
    return getCSMUnifiedHostFacetInfoWithHttpInfo(facet, parameters).getData();
  }

  /**
   * Get unified host facet info.
   *
   * <p>See {@link #getCSMUnifiedHostFacetInfoWithHttpInfoAsync}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values include
   *     <code>resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>agentless_vulnerability_scanning</code>, <code>
   *     agentless_posture_management</code>, <code>hostname</code>, <code>agent_version</code>,
   *     <code>os</code>, <code>cluster_name</code>, <code>agent_posture_management</code>, <code>
   *     agent_cws_enabled</code>, <code>agent_csm_vm_hosts_enabled</code>, and <code>
   *     agent_csm_vm_containers_enabled</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CsmHostFacetInfoResponse&gt;
   */
  public CompletableFuture<CsmHostFacetInfoResponse> getCSMUnifiedHostFacetInfoAsync(
      String facet, GetCSMUnifiedHostFacetInfoOptionalParameters parameters) {
    return getCSMUnifiedHostFacetInfoWithHttpInfoAsync(facet, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the value distribution for a specific unified host facet, with optional search and
   * filtering.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values include
   *     <code>resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>agentless_vulnerability_scanning</code>, <code>
   *     agentless_posture_management</code>, <code>hostname</code>, <code>agent_version</code>,
   *     <code>os</code>, <code>cluster_name</code>, <code>agent_posture_management</code>, <code>
   *     agent_cws_enabled</code>, <code>agent_csm_vm_hosts_enabled</code>, and <code>
   *     agent_csm_vm_containers_enabled</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CsmHostFacetInfoResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CsmHostFacetInfoResponse> getCSMUnifiedHostFacetInfoWithHttpInfo(
      String facet, GetCSMUnifiedHostFacetInfoOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getCSMUnifiedHostFacetInfo";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'facet' is set
    if (facet == null) {
      throw new ApiException(
          400, "Missing the required parameter 'facet' when calling getCSMUnifiedHostFacetInfo");
    }
    String search = parameters.search;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/hosts/facet_info";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "facet", facet));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search", search));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.CsmSettingsApi.getCSMUnifiedHostFacetInfo",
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
        new GenericType<CsmHostFacetInfoResponse>() {});
  }

  /**
   * Get unified host facet info.
   *
   * <p>See {@link #getCSMUnifiedHostFacetInfoWithHttpInfo}.
   *
   * @param facet The facet identifier to retrieve value distribution for. Valid values include
   *     <code>resource_name</code>, <code>account_id</code>, <code>resource_type</code>, <code>
   *     cloud_provider</code>, <code>agentless_vulnerability_scanning</code>, <code>
   *     agentless_posture_management</code>, <code>hostname</code>, <code>agent_version</code>,
   *     <code>os</code>, <code>cluster_name</code>, <code>agent_posture_management</code>, <code>
   *     agent_cws_enabled</code>, <code>agent_csm_vm_hosts_enabled</code>, and <code>
   *     agent_csm_vm_containers_enabled</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CsmHostFacetInfoResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>>
      getCSMUnifiedHostFacetInfoWithHttpInfoAsync(
          String facet, GetCSMUnifiedHostFacetInfoOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getCSMUnifiedHostFacetInfo";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'facet' is set
    if (facet == null) {
      CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'facet' when calling getCSMUnifiedHostFacetInfo"));
      return result;
    }
    String search = parameters.search;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/hosts/facet_info";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "facet", facet));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search", search));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.CsmSettingsApi.getCSMUnifiedHostFacetInfo",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CsmHostFacetInfoResponse>> result = new CompletableFuture<>();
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
        new GenericType<CsmHostFacetInfoResponse>() {});
  }

  /** Manage optional parameters to getResourceEvaluationFilters. */
  public static class GetResourceEvaluationFiltersOptionalParameters {
    private String cloudProvider;
    private String accountId;
    private Boolean skipCache;

    /**
     * Set cloudProvider.
     *
     * @param cloudProvider Filter resource filters by cloud provider (e.g. aws, gcp, azure).
     *     (optional)
     * @return GetResourceEvaluationFiltersOptionalParameters
     */
    public GetResourceEvaluationFiltersOptionalParameters cloudProvider(String cloudProvider) {
      this.cloudProvider = cloudProvider;
      return this;
    }

    /**
     * Set accountId.
     *
     * @param accountId Filter resource filters by cloud provider account ID. This parameter is only
     *     valid when provider is specified. (optional)
     * @return GetResourceEvaluationFiltersOptionalParameters
     */
    public GetResourceEvaluationFiltersOptionalParameters accountId(String accountId) {
      this.accountId = accountId;
      return this;
    }

    /**
     * Set skipCache.
     *
     * @param skipCache Skip cache for resource filters. (optional)
     * @return GetResourceEvaluationFiltersOptionalParameters
     */
    public GetResourceEvaluationFiltersOptionalParameters skipCache(Boolean skipCache) {
      this.skipCache = skipCache;
      return this;
    }
  }

  /**
   * List resource filters.
   *
   * <p>See {@link #getResourceEvaluationFiltersWithHttpInfo}.
   *
   * @return GetResourceEvaluationFiltersResponse
   * @throws ApiException if fails to make API call
   */
  public GetResourceEvaluationFiltersResponse getResourceEvaluationFilters() throws ApiException {
    return getResourceEvaluationFiltersWithHttpInfo(
            new GetResourceEvaluationFiltersOptionalParameters())
        .getData();
  }

  /**
   * List resource filters.
   *
   * <p>See {@link #getResourceEvaluationFiltersWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;GetResourceEvaluationFiltersResponse&gt;
   */
  public CompletableFuture<GetResourceEvaluationFiltersResponse>
      getResourceEvaluationFiltersAsync() {
    return getResourceEvaluationFiltersWithHttpInfoAsync(
            new GetResourceEvaluationFiltersOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List resource filters.
   *
   * <p>See {@link #getResourceEvaluationFiltersWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return GetResourceEvaluationFiltersResponse
   * @throws ApiException if fails to make API call
   */
  public GetResourceEvaluationFiltersResponse getResourceEvaluationFilters(
      GetResourceEvaluationFiltersOptionalParameters parameters) throws ApiException {
    return getResourceEvaluationFiltersWithHttpInfo(parameters).getData();
  }

  /**
   * List resource filters.
   *
   * <p>See {@link #getResourceEvaluationFiltersWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GetResourceEvaluationFiltersResponse&gt;
   */
  public CompletableFuture<GetResourceEvaluationFiltersResponse> getResourceEvaluationFiltersAsync(
      GetResourceEvaluationFiltersOptionalParameters parameters) {
    return getResourceEvaluationFiltersWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List resource filters.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GetResourceEvaluationFiltersResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GetResourceEvaluationFiltersResponse> getResourceEvaluationFiltersWithHttpInfo(
      GetResourceEvaluationFiltersOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String cloudProvider = parameters.cloudProvider;
    String accountId = parameters.accountId;
    Boolean skipCache = parameters.skipCache;
    // create path and map variables
    String localVarPath = "/api/v2/cloud_security_management/resource_filters";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "cloud_provider", cloudProvider));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "account_id", accountId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "skip_cache", skipCache));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.SecurityMonitoringApi.getResourceEvaluationFilters",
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
        new GenericType<GetResourceEvaluationFiltersResponse>() {});
  }

  /**
   * List resource filters.
   *
   * <p>See {@link #getResourceEvaluationFiltersWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GetResourceEvaluationFiltersResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetResourceEvaluationFiltersResponse>>
      getResourceEvaluationFiltersWithHttpInfoAsync(
          GetResourceEvaluationFiltersOptionalParameters parameters) {
    Object localVarPostBody = null;
    String cloudProvider = parameters.cloudProvider;
    String accountId = parameters.accountId;
    Boolean skipCache = parameters.skipCache;
    // create path and map variables
    String localVarPath = "/api/v2/cloud_security_management/resource_filters";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "cloud_provider", cloudProvider));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "account_id", accountId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "skip_cache", skipCache));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.SecurityMonitoringApi.getResourceEvaluationFilters",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetResourceEvaluationFiltersResponse>> result =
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
        new GenericType<GetResourceEvaluationFiltersResponse>() {});
  }

  /**
   * List agentless host facets.
   *
   * <p>See {@link #listCSMAgentlessHostFacetsWithHttpInfo}.
   *
   * @return CsmAgentlessHostFacetsResponse
   * @throws ApiException if fails to make API call
   */
  public CsmAgentlessHostFacetsResponse listCSMAgentlessHostFacets() throws ApiException {
    return listCSMAgentlessHostFacetsWithHttpInfo().getData();
  }

  /**
   * List agentless host facets.
   *
   * <p>See {@link #listCSMAgentlessHostFacetsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CsmAgentlessHostFacetsResponse&gt;
   */
  public CompletableFuture<CsmAgentlessHostFacetsResponse> listCSMAgentlessHostFacetsAsync() {
    return listCSMAgentlessHostFacetsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of available facets for filtering agentless hosts.
   *
   * @return ApiResponse&lt;CsmAgentlessHostFacetsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CsmAgentlessHostFacetsResponse> listCSMAgentlessHostFacetsWithHttpInfo()
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listCSMAgentlessHostFacets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/agentless_hosts/facets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.CsmSettingsApi.listCSMAgentlessHostFacets",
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
        new GenericType<CsmAgentlessHostFacetsResponse>() {});
  }

  /**
   * List agentless host facets.
   *
   * <p>See {@link #listCSMAgentlessHostFacetsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;CsmAgentlessHostFacetsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CsmAgentlessHostFacetsResponse>>
      listCSMAgentlessHostFacetsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listCSMAgentlessHostFacets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CsmAgentlessHostFacetsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/agentless_hosts/facets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.CsmSettingsApi.listCSMAgentlessHostFacets",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CsmAgentlessHostFacetsResponse>> result =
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
        new GenericType<CsmAgentlessHostFacetsResponse>() {});
  }

  /** Manage optional parameters to listCSMAgentlessHosts. */
  public static class ListCSMAgentlessHostsOptionalParameters {
    private Integer page;
    private Integer size;
    private String query;

    /**
     * Set page.
     *
     * @param page The page index for pagination (zero-based). (optional, default to 0)
     * @return ListCSMAgentlessHostsOptionalParameters
     */
    public ListCSMAgentlessHostsOptionalParameters page(Integer page) {
      this.page = page;
      return this;
    }

    /**
     * Set size.
     *
     * @param size The number of agentless hosts to return per page. (optional, default to 10)
     * @return ListCSMAgentlessHostsOptionalParameters
     */
    public ListCSMAgentlessHostsOptionalParameters size(Integer size) {
      this.size = size;
      return this;
    }

    /**
     * Set query.
     *
     * @param query A search query string to filter agentless hosts. (optional)
     * @return ListCSMAgentlessHostsOptionalParameters
     */
    public ListCSMAgentlessHostsOptionalParameters query(String query) {
      this.query = query;
      return this;
    }
  }

  /**
   * List agentless hosts.
   *
   * <p>See {@link #listCSMAgentlessHostsWithHttpInfo}.
   *
   * @return CsmAgentlessHostsResponse
   * @throws ApiException if fails to make API call
   */
  public CsmAgentlessHostsResponse listCSMAgentlessHosts() throws ApiException {
    return listCSMAgentlessHostsWithHttpInfo(new ListCSMAgentlessHostsOptionalParameters())
        .getData();
  }

  /**
   * List agentless hosts.
   *
   * <p>See {@link #listCSMAgentlessHostsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CsmAgentlessHostsResponse&gt;
   */
  public CompletableFuture<CsmAgentlessHostsResponse> listCSMAgentlessHostsAsync() {
    return listCSMAgentlessHostsWithHttpInfoAsync(new ListCSMAgentlessHostsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List agentless hosts.
   *
   * <p>See {@link #listCSMAgentlessHostsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CsmAgentlessHostsResponse
   * @throws ApiException if fails to make API call
   */
  public CsmAgentlessHostsResponse listCSMAgentlessHosts(
      ListCSMAgentlessHostsOptionalParameters parameters) throws ApiException {
    return listCSMAgentlessHostsWithHttpInfo(parameters).getData();
  }

  /**
   * List agentless hosts.
   *
   * <p>See {@link #listCSMAgentlessHostsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CsmAgentlessHostsResponse&gt;
   */
  public CompletableFuture<CsmAgentlessHostsResponse> listCSMAgentlessHostsAsync(
      ListCSMAgentlessHostsOptionalParameters parameters) {
    return listCSMAgentlessHostsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of agentless hosts for CSM, with optional pagination and filtering.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CsmAgentlessHostsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CsmAgentlessHostsResponse> listCSMAgentlessHostsWithHttpInfo(
      ListCSMAgentlessHostsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listCSMAgentlessHosts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Integer page = parameters.page;
    Integer size = parameters.size;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/agentless_hosts";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page", page));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "size", size));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.CsmSettingsApi.listCSMAgentlessHosts",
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
        new GenericType<CsmAgentlessHostsResponse>() {});
  }

  /**
   * List agentless hosts.
   *
   * <p>See {@link #listCSMAgentlessHostsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CsmAgentlessHostsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CsmAgentlessHostsResponse>>
      listCSMAgentlessHostsWithHttpInfoAsync(ListCSMAgentlessHostsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listCSMAgentlessHosts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CsmAgentlessHostsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Integer page = parameters.page;
    Integer size = parameters.size;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/agentless_hosts";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page", page));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "size", size));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.CsmSettingsApi.listCSMAgentlessHosts",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CsmAgentlessHostsResponse>> result = new CompletableFuture<>();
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
        new GenericType<CsmAgentlessHostsResponse>() {});
  }

  /**
   * List unified host facets.
   *
   * <p>See {@link #listCSMUnifiedHostFacetsWithHttpInfo}.
   *
   * @return CsmUnifiedHostFacetsResponse
   * @throws ApiException if fails to make API call
   */
  public CsmUnifiedHostFacetsResponse listCSMUnifiedHostFacets() throws ApiException {
    return listCSMUnifiedHostFacetsWithHttpInfo().getData();
  }

  /**
   * List unified host facets.
   *
   * <p>See {@link #listCSMUnifiedHostFacetsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CsmUnifiedHostFacetsResponse&gt;
   */
  public CompletableFuture<CsmUnifiedHostFacetsResponse> listCSMUnifiedHostFacetsAsync() {
    return listCSMUnifiedHostFacetsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of available facets for filtering unified hosts.
   *
   * @return ApiResponse&lt;CsmUnifiedHostFacetsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CsmUnifiedHostFacetsResponse> listCSMUnifiedHostFacetsWithHttpInfo()
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listCSMUnifiedHostFacets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/hosts/facets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.CsmSettingsApi.listCSMUnifiedHostFacets",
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
        new GenericType<CsmUnifiedHostFacetsResponse>() {});
  }

  /**
   * List unified host facets.
   *
   * <p>See {@link #listCSMUnifiedHostFacetsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;CsmUnifiedHostFacetsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CsmUnifiedHostFacetsResponse>>
      listCSMUnifiedHostFacetsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listCSMUnifiedHostFacets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CsmUnifiedHostFacetsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/hosts/facets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.CsmSettingsApi.listCSMUnifiedHostFacets",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CsmUnifiedHostFacetsResponse>> result =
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
        new GenericType<CsmUnifiedHostFacetsResponse>() {});
  }

  /** Manage optional parameters to listCSMUnifiedHosts. */
  public static class ListCSMUnifiedHostsOptionalParameters {
    private Integer page;
    private Integer size;
    private String query;

    /**
     * Set page.
     *
     * @param page The page index for pagination (zero-based). (optional, default to 0)
     * @return ListCSMUnifiedHostsOptionalParameters
     */
    public ListCSMUnifiedHostsOptionalParameters page(Integer page) {
      this.page = page;
      return this;
    }

    /**
     * Set size.
     *
     * @param size The number of hosts to return per page. (optional, default to 10)
     * @return ListCSMUnifiedHostsOptionalParameters
     */
    public ListCSMUnifiedHostsOptionalParameters size(Integer size) {
      this.size = size;
      return this;
    }

    /**
     * Set query.
     *
     * @param query A search query string to filter unified hosts. (optional)
     * @return ListCSMUnifiedHostsOptionalParameters
     */
    public ListCSMUnifiedHostsOptionalParameters query(String query) {
      this.query = query;
      return this;
    }
  }

  /**
   * List unified hosts.
   *
   * <p>See {@link #listCSMUnifiedHostsWithHttpInfo}.
   *
   * @return CsmUnifiedHostsResponse
   * @throws ApiException if fails to make API call
   */
  public CsmUnifiedHostsResponse listCSMUnifiedHosts() throws ApiException {
    return listCSMUnifiedHostsWithHttpInfo(new ListCSMUnifiedHostsOptionalParameters()).getData();
  }

  /**
   * List unified hosts.
   *
   * <p>See {@link #listCSMUnifiedHostsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CsmUnifiedHostsResponse&gt;
   */
  public CompletableFuture<CsmUnifiedHostsResponse> listCSMUnifiedHostsAsync() {
    return listCSMUnifiedHostsWithHttpInfoAsync(new ListCSMUnifiedHostsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List unified hosts.
   *
   * <p>See {@link #listCSMUnifiedHostsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CsmUnifiedHostsResponse
   * @throws ApiException if fails to make API call
   */
  public CsmUnifiedHostsResponse listCSMUnifiedHosts(
      ListCSMUnifiedHostsOptionalParameters parameters) throws ApiException {
    return listCSMUnifiedHostsWithHttpInfo(parameters).getData();
  }

  /**
   * List unified hosts.
   *
   * <p>See {@link #listCSMUnifiedHostsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CsmUnifiedHostsResponse&gt;
   */
  public CompletableFuture<CsmUnifiedHostsResponse> listCSMUnifiedHostsAsync(
      ListCSMUnifiedHostsOptionalParameters parameters) {
    return listCSMUnifiedHostsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of unified hosts for CSM, combining agent and agentless host data, with optional
   * pagination and filtering.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CsmUnifiedHostsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CsmUnifiedHostsResponse> listCSMUnifiedHostsWithHttpInfo(
      ListCSMUnifiedHostsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listCSMUnifiedHosts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Integer page = parameters.page;
    Integer size = parameters.size;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/hosts";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page", page));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "size", size));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.CsmSettingsApi.listCSMUnifiedHosts",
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
        new GenericType<CsmUnifiedHostsResponse>() {});
  }

  /**
   * List unified hosts.
   *
   * <p>See {@link #listCSMUnifiedHostsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CsmUnifiedHostsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CsmUnifiedHostsResponse>>
      listCSMUnifiedHostsWithHttpInfoAsync(ListCSMUnifiedHostsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listCSMUnifiedHosts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<CsmUnifiedHostsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Integer page = parameters.page;
    Integer size = parameters.size;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/csm/settings/hosts";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page", page));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "size", size));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.CsmSettingsApi.listCSMUnifiedHosts",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CsmUnifiedHostsResponse>> result = new CompletableFuture<>();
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
        new GenericType<CsmUnifiedHostsResponse>() {});
  }

  /**
   * Update resource filters.
   *
   * <p>See {@link #updateResourceEvaluationFiltersWithHttpInfo}.
   *
   * @param body (required)
   * @return UpdateResourceEvaluationFiltersResponse
   * @throws ApiException if fails to make API call
   */
  public UpdateResourceEvaluationFiltersResponse updateResourceEvaluationFilters(
      UpdateResourceEvaluationFiltersRequest body) throws ApiException {
    return updateResourceEvaluationFiltersWithHttpInfo(body).getData();
  }

  /**
   * Update resource filters.
   *
   * <p>See {@link #updateResourceEvaluationFiltersWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;UpdateResourceEvaluationFiltersResponse&gt;
   */
  public CompletableFuture<UpdateResourceEvaluationFiltersResponse>
      updateResourceEvaluationFiltersAsync(UpdateResourceEvaluationFiltersRequest body) {
    return updateResourceEvaluationFiltersWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update resource filters.
   *
   * @param body (required)
   * @return ApiResponse&lt;UpdateResourceEvaluationFiltersResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UpdateResourceEvaluationFiltersResponse>
      updateResourceEvaluationFiltersWithHttpInfo(UpdateResourceEvaluationFiltersRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateResourceEvaluationFilters");
    }
    // create path and map variables
    String localVarPath = "/api/v2/cloud_security_management/resource_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.SecurityMonitoringApi.updateResourceEvaluationFilters",
            null,
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<UpdateResourceEvaluationFiltersResponse>() {});
  }

  /**
   * Update resource filters.
   *
   * <p>See {@link #updateResourceEvaluationFiltersWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UpdateResourceEvaluationFiltersResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UpdateResourceEvaluationFiltersResponse>>
      updateResourceEvaluationFiltersWithHttpInfoAsync(
          UpdateResourceEvaluationFiltersRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UpdateResourceEvaluationFiltersResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateResourceEvaluationFilters"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/cloud_security_management/resource_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.SecurityMonitoringApi.updateResourceEvaluationFilters",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UpdateResourceEvaluationFiltersResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<UpdateResourceEvaluationFiltersResponse>() {});
  }
}
