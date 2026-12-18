package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryListResponse;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryType;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleCreateRequest;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleListResponse;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleReplaceRequest;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleResponse;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleUpdateRequest;
import com.datadog.api.client.v2.model.MetricFilteringEntrySort;
import com.datadog.api.client.v2.model.MetricFilteringRuleListResponse;
import com.datadog.api.client.v2.model.MetricFilteringRuleSort;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryListResponse;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryType;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleCreateRequest;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleListResponse;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleReplaceRequest;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleResponse;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleUpdateRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricsFilteringApi {
  private ApiClient apiClient;

  public MetricsFilteringApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public MetricsFilteringApi(ApiClient apiClient) {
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
   * Create an Agent filtering rule.
   *
   * <p>See {@link #createAgentFilteringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return MetricAgentFilteringRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringRuleMutationResponse createAgentFilteringRule(
      MetricAgentFilteringRuleCreateRequest body) throws ApiException {
    return createAgentFilteringRuleWithHttpInfo(body).getData();
  }

  /**
   * Create an Agent filtering rule.
   *
   * <p>See {@link #createAgentFilteringRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;MetricAgentFilteringRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringRuleMutationResponse> createAgentFilteringRuleAsync(
      MetricAgentFilteringRuleCreateRequest body) {
    return createAgentFilteringRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create one Agent filtering rule. Prefix (<code>metric_agent_filtering_prefixes</code>) and
   * except-prefix (<code>metric_agent_filtering_except_prefixes</code>) entries must be literal
   * metric-name prefixes ending in <code>.</code> (for example, <code>myapp.</code> or <code>a.b.
   * </code>), starting with a letter and containing only letters, digits, periods, and underscores;
   * wildcard <code>*</code> (including match-all <code>*</code> and <code>myapp.*</code>) and
   * partial prefixes without a trailing dot (such as <code>s</code> or <code>myapp</code>) are not
   * allowed. Exact metric name entries (<code>metric_agent_filtering_metric_names</code>, <code>
   * metric_agent_filtering_except_metric_names</code>) remain exact metric names with no trailing
   * dot required.
   *
   * @param body (required)
   * @return ApiResponse&lt;MetricAgentFilteringRuleMutationResponse&gt;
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
  public ApiResponse<MetricAgentFilteringRuleMutationResponse> createAgentFilteringRuleWithHttpInfo(
      MetricAgentFilteringRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createAgentFilteringRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/agent-filtering-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.createAgentFilteringRule",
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
        new GenericType<MetricAgentFilteringRuleMutationResponse>() {});
  }

  /**
   * Create an Agent filtering rule.
   *
   * <p>See {@link #createAgentFilteringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAgentFilteringRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>>
      createAgentFilteringRuleWithHttpInfoAsync(MetricAgentFilteringRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createAgentFilteringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/agent-filtering-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.createAgentFilteringRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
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
        new GenericType<MetricAgentFilteringRuleMutationResponse>() {});
  }

  /**
   * Create a Server filtering rule.
   *
   * <p>See {@link #createServerFilteringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return MetricServerFilteringRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringRuleMutationResponse createServerFilteringRule(
      MetricServerFilteringRuleCreateRequest body) throws ApiException {
    return createServerFilteringRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a Server filtering rule.
   *
   * <p>See {@link #createServerFilteringRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;MetricServerFilteringRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringRuleMutationResponse>
      createServerFilteringRuleAsync(MetricServerFilteringRuleCreateRequest body) {
    return createServerFilteringRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create one Server filtering rule. Prefix (<code>metric_server_filtering_prefixes</code>) and
   * except-prefix (<code>metric_server_filtering_except_prefixes</code>) entries must be literal
   * metric-name prefixes ending in <code>.</code> (for example, <code>myapp.</code> or <code>a.b.
   * </code>), starting with a letter and containing only letters, digits, periods, and underscores;
   * wildcard <code>*</code> (including match-all <code>*</code> and <code>myapp.*</code>) and
   * partial prefixes without a trailing dot (such as <code>s</code> or <code>myapp</code>) are not
   * allowed. Exact metric name entries (<code>metric_server_filtering_metric_names</code>, <code>
   * metric_server_filtering_except_metric_names</code>) remain exact metric names with no trailing
   * dot required.
   *
   * @param body (required)
   * @return ApiResponse&lt;MetricServerFilteringRuleMutationResponse&gt;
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
  public ApiResponse<MetricServerFilteringRuleMutationResponse>
      createServerFilteringRuleWithHttpInfo(MetricServerFilteringRuleCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createServerFilteringRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/server-filtering-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.createServerFilteringRule",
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
        new GenericType<MetricServerFilteringRuleMutationResponse>() {});
  }

  /**
   * Create a Server filtering rule.
   *
   * <p>See {@link #createServerFilteringRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricServerFilteringRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>>
      createServerFilteringRuleWithHttpInfoAsync(MetricServerFilteringRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createServerFilteringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/server-filtering-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.createServerFilteringRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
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
        new GenericType<MetricServerFilteringRuleMutationResponse>() {});
  }

  /**
   * Delete an Agent filtering rule.
   *
   * <p>See {@link #deleteAgentFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteAgentFilteringRule(String id) throws ApiException {
    deleteAgentFilteringRuleWithHttpInfo(id);
  }

  /**
   * Delete an Agent filtering rule.
   *
   * <p>See {@link #deleteAgentFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteAgentFilteringRuleAsync(String id) {
    return deleteAgentFilteringRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete one Agent filtering rule.
   *
   * @param id Filtering rule ID. (required)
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
  public ApiResponse<Void> deleteAgentFilteringRuleWithHttpInfo(String id) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling deleteAgentFilteringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.deleteAgentFilteringRule",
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
   * Delete an Agent filtering rule.
   *
   * <p>See {@link #deleteAgentFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteAgentFilteringRuleWithHttpInfoAsync(String id) {
    // Check if unstable operation is enabled
    String operationId = "deleteAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling deleteAgentFilteringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.deleteAgentFilteringRule",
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
   * Delete a Server filtering rule.
   *
   * <p>See {@link #deleteServerFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteServerFilteringRule(String id) throws ApiException {
    deleteServerFilteringRuleWithHttpInfo(id);
  }

  /**
   * Delete a Server filtering rule.
   *
   * <p>See {@link #deleteServerFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteServerFilteringRuleAsync(String id) {
    return deleteServerFilteringRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete one Server filtering rule.
   *
   * @param id Filtering rule ID. (required)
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
  public ApiResponse<Void> deleteServerFilteringRuleWithHttpInfo(String id) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling deleteServerFilteringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.deleteServerFilteringRule",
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
   * Delete a Server filtering rule.
   *
   * <p>See {@link #deleteServerFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteServerFilteringRuleWithHttpInfoAsync(
      String id) {
    // Check if unstable operation is enabled
    String operationId = "deleteServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling deleteServerFilteringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.deleteServerFilteringRule",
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

  /** Manage optional parameters to getAgentFilteringRule. */
  public static class GetAgentFilteringRuleOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private String filterSearch;
    private MetricAgentFilteringEntryType filterType;
    private MetricFilteringEntrySort sort;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first entry to return. (optional, default to 0)
     * @return GetAgentFilteringRuleOptionalParameters
     */
    public GetAgentFilteringRuleOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of entries to return. (optional, default to 100)
     * @return GetAgentFilteringRuleOptionalParameters
     */
    public GetAgentFilteringRuleOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterSearch.
     *
     * @param filterSearch Search on the entry value. A trailing <code>*</code> matches values
     *     starting with the rest; a leading <code>*</code> matches values ending with the rest; any
     *     other value matches values containing it. (optional)
     * @return GetAgentFilteringRuleOptionalParameters
     */
    public GetAgentFilteringRuleOptionalParameters filterSearch(String filterSearch) {
      this.filterSearch = filterSearch;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Only return entries of this type. (optional)
     * @return GetAgentFilteringRuleOptionalParameters
     */
    public GetAgentFilteringRuleOptionalParameters filterType(
        MetricAgentFilteringEntryType filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Order of the entries, applied after the filters and before pagination: by <code>
     *     value</code> or <code>updated_timestamp</code>, ascending, or descending with a leading
     *     <code>-</code>. An entry without <code>updated_timestamp</code> sorts as 0. Ties are
     *     broken by value ascending (when sorting by <code>updated_timestamp</code>), then by entry
     *     type. Without <code>sort</code>, entries keep their stored order: grouped by entry type
     *     (metric names, prefixes, except prefixes, except metric names), each in the order the
     *     rules store them. (optional)
     * @return GetAgentFilteringRuleOptionalParameters
     */
    public GetAgentFilteringRuleOptionalParameters sort(MetricFilteringEntrySort sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * Get an Agent filtering rule.
   *
   * <p>See {@link #getAgentFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @return MetricAgentFilteringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringRuleResponse getAgentFilteringRule(String id) throws ApiException {
    return getAgentFilteringRuleWithHttpInfo(id, new GetAgentFilteringRuleOptionalParameters())
        .getData();
  }

  /**
   * Get an Agent filtering rule.
   *
   * <p>See {@link #getAgentFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @return CompletableFuture&lt;MetricAgentFilteringRuleResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringRuleResponse> getAgentFilteringRuleAsync(String id) {
    return getAgentFilteringRuleWithHttpInfoAsync(id, new GetAgentFilteringRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an Agent filtering rule.
   *
   * <p>See {@link #getAgentFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return MetricAgentFilteringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringRuleResponse getAgentFilteringRule(
      String id, GetAgentFilteringRuleOptionalParameters parameters) throws ApiException {
    return getAgentFilteringRuleWithHttpInfo(id, parameters).getData();
  }

  /**
   * Get an Agent filtering rule.
   *
   * <p>See {@link #getAgentFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricAgentFilteringRuleResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringRuleResponse> getAgentFilteringRuleAsync(
      String id, GetAgentFilteringRuleOptionalParameters parameters) {
    return getAgentFilteringRuleWithHttpInfoAsync(id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get one Agent filtering rule: a page of its entries, with the rule in meta.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricAgentFilteringRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: invalid &#x60;sort&#x60;, &#x60;page[offset]&#x60;, &#x60;page[limit]&#x60;, or &#x60;filter[type]&#x60; value. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricAgentFilteringRuleResponse> getAgentFilteringRuleWithHttpInfo(
      String id, GetAgentFilteringRuleOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getAgentFilteringRule");
    }
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricAgentFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.getAgentFilteringRule",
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
        new GenericType<MetricAgentFilteringRuleResponse>() {});
  }

  /**
   * Get an Agent filtering rule.
   *
   * <p>See {@link #getAgentFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAgentFilteringRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAgentFilteringRuleResponse>>
      getAgentFilteringRuleWithHttpInfoAsync(
          String id, GetAgentFilteringRuleOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling getAgentFilteringRule"));
      return result;
    }
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricAgentFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.getAgentFilteringRule",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleResponse>> result =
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
        new GenericType<MetricAgentFilteringRuleResponse>() {});
  }

  /** Manage optional parameters to getServerFilteringRule. */
  public static class GetServerFilteringRuleOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private String filterSearch;
    private MetricServerFilteringEntryType filterType;
    private MetricFilteringEntrySort sort;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first entry to return. (optional, default to 0)
     * @return GetServerFilteringRuleOptionalParameters
     */
    public GetServerFilteringRuleOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of entries to return. (optional, default to 100)
     * @return GetServerFilteringRuleOptionalParameters
     */
    public GetServerFilteringRuleOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterSearch.
     *
     * @param filterSearch Search on the entry value. A trailing <code>*</code> matches values
     *     starting with the rest; a leading <code>*</code> matches values ending with the rest; any
     *     other value matches values containing it. (optional)
     * @return GetServerFilteringRuleOptionalParameters
     */
    public GetServerFilteringRuleOptionalParameters filterSearch(String filterSearch) {
      this.filterSearch = filterSearch;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Only return entries of this type. (optional)
     * @return GetServerFilteringRuleOptionalParameters
     */
    public GetServerFilteringRuleOptionalParameters filterType(
        MetricServerFilteringEntryType filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Order of the entries, applied after the filters and before pagination: by <code>
     *     value</code> or <code>updated_timestamp</code>, ascending, or descending with a leading
     *     <code>-</code>. An entry without <code>updated_timestamp</code> sorts as 0. Ties are
     *     broken by value ascending (when sorting by <code>updated_timestamp</code>), then by entry
     *     type. Without <code>sort</code>, entries keep their stored order: grouped by entry type
     *     (metric names, prefixes, except prefixes, except metric names), each in the order the
     *     rules store them. (optional)
     * @return GetServerFilteringRuleOptionalParameters
     */
    public GetServerFilteringRuleOptionalParameters sort(MetricFilteringEntrySort sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * Get a Server filtering rule.
   *
   * <p>See {@link #getServerFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @return MetricServerFilteringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringRuleResponse getServerFilteringRule(String id) throws ApiException {
    return getServerFilteringRuleWithHttpInfo(id, new GetServerFilteringRuleOptionalParameters())
        .getData();
  }

  /**
   * Get a Server filtering rule.
   *
   * <p>See {@link #getServerFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @return CompletableFuture&lt;MetricServerFilteringRuleResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringRuleResponse> getServerFilteringRuleAsync(
      String id) {
    return getServerFilteringRuleWithHttpInfoAsync(
            id, new GetServerFilteringRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Server filtering rule.
   *
   * <p>See {@link #getServerFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return MetricServerFilteringRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringRuleResponse getServerFilteringRule(
      String id, GetServerFilteringRuleOptionalParameters parameters) throws ApiException {
    return getServerFilteringRuleWithHttpInfo(id, parameters).getData();
  }

  /**
   * Get a Server filtering rule.
   *
   * <p>See {@link #getServerFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricServerFilteringRuleResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringRuleResponse> getServerFilteringRuleAsync(
      String id, GetServerFilteringRuleOptionalParameters parameters) {
    return getServerFilteringRuleWithHttpInfoAsync(id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get one Server filtering rule: a page of its entries, with the rule in meta.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricServerFilteringRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: invalid &#x60;sort&#x60;, &#x60;page[offset]&#x60;, &#x60;page[limit]&#x60;, or &#x60;filter[type]&#x60; value. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricServerFilteringRuleResponse> getServerFilteringRuleWithHttpInfo(
      String id, GetServerFilteringRuleOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getServerFilteringRule");
    }
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricServerFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.getServerFilteringRule",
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
        new GenericType<MetricServerFilteringRuleResponse>() {});
  }

  /**
   * Get a Server filtering rule.
   *
   * <p>See {@link #getServerFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricServerFilteringRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricServerFilteringRuleResponse>>
      getServerFilteringRuleWithHttpInfoAsync(
          String id, GetServerFilteringRuleOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling getServerFilteringRule"));
      return result;
    }
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricServerFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.getServerFilteringRule",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleResponse>> result =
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
        new GenericType<MetricServerFilteringRuleResponse>() {});
  }

  /** Manage optional parameters to listAgentFilteringEntries. */
  public static class ListAgentFilteringEntriesOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private String filterSearch;
    private MetricAgentFilteringEntryType filterType;
    private MetricFilteringEntrySort sort;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first entry to return. (optional, default to 0)
     * @return ListAgentFilteringEntriesOptionalParameters
     */
    public ListAgentFilteringEntriesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of entries to return. (optional, default to 100)
     * @return ListAgentFilteringEntriesOptionalParameters
     */
    public ListAgentFilteringEntriesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterSearch.
     *
     * @param filterSearch Search on the entry value. A trailing <code>*</code> matches values
     *     starting with the rest; a leading <code>*</code> matches values ending with the rest; any
     *     other value matches values containing it. (optional)
     * @return ListAgentFilteringEntriesOptionalParameters
     */
    public ListAgentFilteringEntriesOptionalParameters filterSearch(String filterSearch) {
      this.filterSearch = filterSearch;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Only return entries of this type. (optional)
     * @return ListAgentFilteringEntriesOptionalParameters
     */
    public ListAgentFilteringEntriesOptionalParameters filterType(
        MetricAgentFilteringEntryType filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Order of the entries, applied after the filters and before pagination: by <code>
     *     value</code> or <code>updated_timestamp</code>, ascending, or descending with a leading
     *     <code>-</code>. An entry without <code>updated_timestamp</code> sorts as 0. Ties are
     *     broken by value ascending (when sorting by <code>updated_timestamp</code>), then by entry
     *     type. Without <code>sort</code>, entries keep their stored order: grouped by entry type
     *     (metric names, prefixes, except prefixes, except metric names), each in the order the
     *     rules store them. (optional)
     * @return ListAgentFilteringEntriesOptionalParameters
     */
    public ListAgentFilteringEntriesOptionalParameters sort(MetricFilteringEntrySort sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * List Agent filtering entries.
   *
   * <p>See {@link #listAgentFilteringEntriesWithHttpInfo}.
   *
   * @return MetricAgentFilteringEntryListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringEntryListResponse listAgentFilteringEntries() throws ApiException {
    return listAgentFilteringEntriesWithHttpInfo(new ListAgentFilteringEntriesOptionalParameters())
        .getData();
  }

  /**
   * List Agent filtering entries.
   *
   * <p>See {@link #listAgentFilteringEntriesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MetricAgentFilteringEntryListResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringEntryListResponse> listAgentFilteringEntriesAsync() {
    return listAgentFilteringEntriesWithHttpInfoAsync(
            new ListAgentFilteringEntriesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Agent filtering entries.
   *
   * <p>See {@link #listAgentFilteringEntriesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return MetricAgentFilteringEntryListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringEntryListResponse listAgentFilteringEntries(
      ListAgentFilteringEntriesOptionalParameters parameters) throws ApiException {
    return listAgentFilteringEntriesWithHttpInfo(parameters).getData();
  }

  /**
   * List Agent filtering entries.
   *
   * <p>See {@link #listAgentFilteringEntriesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricAgentFilteringEntryListResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringEntryListResponse> listAgentFilteringEntriesAsync(
      ListAgentFilteringEntriesOptionalParameters parameters) {
    return listAgentFilteringEntriesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the entries of every Agent rule, with the rules attached to each.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricAgentFilteringEntryListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: invalid &#x60;sort&#x60;, &#x60;page[offset]&#x60;, &#x60;page[limit]&#x60;, or &#x60;filter[type]&#x60; value. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricAgentFilteringEntryListResponse> listAgentFilteringEntriesWithHttpInfo(
      ListAgentFilteringEntriesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listAgentFilteringEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricAgentFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/agent-filtering-entries";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.listAgentFilteringEntries",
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
        new GenericType<MetricAgentFilteringEntryListResponse>() {});
  }

  /**
   * List Agent filtering entries.
   *
   * <p>See {@link #listAgentFilteringEntriesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAgentFilteringEntryListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAgentFilteringEntryListResponse>>
      listAgentFilteringEntriesWithHttpInfoAsync(
          ListAgentFilteringEntriesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listAgentFilteringEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricAgentFilteringEntryListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricAgentFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/agent-filtering-entries";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.listAgentFilteringEntries",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAgentFilteringEntryListResponse>> result =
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
        new GenericType<MetricAgentFilteringEntryListResponse>() {});
  }

  /** Manage optional parameters to listAgentFilteringRules. */
  public static class ListAgentFilteringRulesOptionalParameters {
    private MetricFilteringRuleSort sort;
    private Long pageOffset;
    private Long pageLimit;

    /**
     * Set sort.
     *
     * @param sort Sort by <code>modified_at</code> or <code>name</code>. Prefix with <code>-</code>
     *     for descending order. Defaults to <code>-modified_at</code>, with the most recently
     *     modified rules first. Ties are ordered by name (by most recent <code>modified_at</code>
     *     when sorting by name), then by rule ID and type. (optional, default to "-modified_at")
     * @return ListAgentFilteringRulesOptionalParameters
     */
    public ListAgentFilteringRulesOptionalParameters sort(MetricFilteringRuleSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first rule to return, in sort order. (optional, default to 0)
     * @return ListAgentFilteringRulesOptionalParameters
     */
    public ListAgentFilteringRulesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of rules to return. The default holds every rule of an
     *     organization. (optional, default to 2000)
     * @return ListAgentFilteringRulesOptionalParameters
     */
    public ListAgentFilteringRulesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * List Agent filtering rules.
   *
   * <p>See {@link #listAgentFilteringRulesWithHttpInfo}.
   *
   * @return MetricAgentFilteringRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringRuleListResponse listAgentFilteringRules() throws ApiException {
    return listAgentFilteringRulesWithHttpInfo(new ListAgentFilteringRulesOptionalParameters())
        .getData();
  }

  /**
   * List Agent filtering rules.
   *
   * <p>See {@link #listAgentFilteringRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MetricAgentFilteringRuleListResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringRuleListResponse> listAgentFilteringRulesAsync() {
    return listAgentFilteringRulesWithHttpInfoAsync(new ListAgentFilteringRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Agent filtering rules.
   *
   * <p>See {@link #listAgentFilteringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return MetricAgentFilteringRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringRuleListResponse listAgentFilteringRules(
      ListAgentFilteringRulesOptionalParameters parameters) throws ApiException {
    return listAgentFilteringRulesWithHttpInfo(parameters).getData();
  }

  /**
   * List Agent filtering rules.
   *
   * <p>See {@link #listAgentFilteringRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricAgentFilteringRuleListResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringRuleListResponse> listAgentFilteringRulesAsync(
      ListAgentFilteringRulesOptionalParameters parameters) {
    return listAgentFilteringRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Agent filtering rule summaries, sorted then paginated.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricAgentFilteringRuleListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: invalid &#x60;sort&#x60;, &#x60;page[offset]&#x60;, or &#x60;page[limit]&#x60; value. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricAgentFilteringRuleListResponse> listAgentFilteringRulesWithHttpInfo(
      ListAgentFilteringRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listAgentFilteringRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    MetricFilteringRuleSort sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/agent-filtering-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.listAgentFilteringRules",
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
        new GenericType<MetricAgentFilteringRuleListResponse>() {});
  }

  /**
   * List Agent filtering rules.
   *
   * <p>See {@link #listAgentFilteringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAgentFilteringRuleListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAgentFilteringRuleListResponse>>
      listAgentFilteringRulesWithHttpInfoAsync(
          ListAgentFilteringRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listAgentFilteringRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    MetricFilteringRuleSort sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/agent-filtering-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.listAgentFilteringRules",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleListResponse>> result =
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
        new GenericType<MetricAgentFilteringRuleListResponse>() {});
  }

  /** Manage optional parameters to listFilteringRules. */
  public static class ListFilteringRulesOptionalParameters {
    private MetricFilteringRuleSort sort;
    private Long pageOffset;
    private Long pageLimit;

    /**
     * Set sort.
     *
     * @param sort Sort by <code>modified_at</code> or <code>name</code>. Prefix with <code>-</code>
     *     for descending order. Defaults to <code>-modified_at</code>, with the most recently
     *     modified rules first. Ties are ordered by name (by most recent <code>modified_at</code>
     *     when sorting by name), then by rule ID and type. (optional, default to "-modified_at")
     * @return ListFilteringRulesOptionalParameters
     */
    public ListFilteringRulesOptionalParameters sort(MetricFilteringRuleSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first rule to return, in sort order. (optional, default to 0)
     * @return ListFilteringRulesOptionalParameters
     */
    public ListFilteringRulesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of rules to return. The default holds every rule of an
     *     organization. (optional, default to 2000)
     * @return ListFilteringRulesOptionalParameters
     */
    public ListFilteringRulesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * List filtering rules.
   *
   * <p>See {@link #listFilteringRulesWithHttpInfo}.
   *
   * @return MetricFilteringRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricFilteringRuleListResponse listFilteringRules() throws ApiException {
    return listFilteringRulesWithHttpInfo(new ListFilteringRulesOptionalParameters()).getData();
  }

  /**
   * List filtering rules.
   *
   * <p>See {@link #listFilteringRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MetricFilteringRuleListResponse&gt;
   */
  public CompletableFuture<MetricFilteringRuleListResponse> listFilteringRulesAsync() {
    return listFilteringRulesWithHttpInfoAsync(new ListFilteringRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List filtering rules.
   *
   * <p>See {@link #listFilteringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return MetricFilteringRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricFilteringRuleListResponse listFilteringRules(
      ListFilteringRulesOptionalParameters parameters) throws ApiException {
    return listFilteringRulesWithHttpInfo(parameters).getData();
  }

  /**
   * List filtering rules.
   *
   * <p>See {@link #listFilteringRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricFilteringRuleListResponse&gt;
   */
  public CompletableFuture<MetricFilteringRuleListResponse> listFilteringRulesAsync(
      ListFilteringRulesOptionalParameters parameters) {
    return listFilteringRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Agent and Server filtering rule summaries together, as one list sorted then paginated as a
   * whole. Agent and Server rules are not grouped by kind.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricFilteringRuleListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: invalid &#x60;sort&#x60;, &#x60;page[offset]&#x60;, or &#x60;page[limit]&#x60; value. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricFilteringRuleListResponse> listFilteringRulesWithHttpInfo(
      ListFilteringRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listFilteringRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    MetricFilteringRuleSort sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/filtering-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.listFilteringRules",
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
        new GenericType<MetricFilteringRuleListResponse>() {});
  }

  /**
   * List filtering rules.
   *
   * <p>See {@link #listFilteringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricFilteringRuleListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricFilteringRuleListResponse>>
      listFilteringRulesWithHttpInfoAsync(ListFilteringRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listFilteringRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricFilteringRuleListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    MetricFilteringRuleSort sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/filtering-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.listFilteringRules",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricFilteringRuleListResponse>> result =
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
        new GenericType<MetricFilteringRuleListResponse>() {});
  }

  /** Manage optional parameters to listServerFilteringEntries. */
  public static class ListServerFilteringEntriesOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private String filterSearch;
    private MetricServerFilteringEntryType filterType;
    private MetricFilteringEntrySort sort;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first entry to return. (optional, default to 0)
     * @return ListServerFilteringEntriesOptionalParameters
     */
    public ListServerFilteringEntriesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of entries to return. (optional, default to 100)
     * @return ListServerFilteringEntriesOptionalParameters
     */
    public ListServerFilteringEntriesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterSearch.
     *
     * @param filterSearch Search on the entry value. A trailing <code>*</code> matches values
     *     starting with the rest; a leading <code>*</code> matches values ending with the rest; any
     *     other value matches values containing it. (optional)
     * @return ListServerFilteringEntriesOptionalParameters
     */
    public ListServerFilteringEntriesOptionalParameters filterSearch(String filterSearch) {
      this.filterSearch = filterSearch;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Only return entries of this type. (optional)
     * @return ListServerFilteringEntriesOptionalParameters
     */
    public ListServerFilteringEntriesOptionalParameters filterType(
        MetricServerFilteringEntryType filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Order of the entries, applied after the filters and before pagination: by <code>
     *     value</code> or <code>updated_timestamp</code>, ascending, or descending with a leading
     *     <code>-</code>. An entry without <code>updated_timestamp</code> sorts as 0. Ties are
     *     broken by value ascending (when sorting by <code>updated_timestamp</code>), then by entry
     *     type. Without <code>sort</code>, entries keep their stored order: grouped by entry type
     *     (metric names, prefixes, except prefixes, except metric names), each in the order the
     *     rules store them. (optional)
     * @return ListServerFilteringEntriesOptionalParameters
     */
    public ListServerFilteringEntriesOptionalParameters sort(MetricFilteringEntrySort sort) {
      this.sort = sort;
      return this;
    }
  }

  /**
   * List Server filtering entries.
   *
   * <p>See {@link #listServerFilteringEntriesWithHttpInfo}.
   *
   * @return MetricServerFilteringEntryListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringEntryListResponse listServerFilteringEntries() throws ApiException {
    return listServerFilteringEntriesWithHttpInfo(
            new ListServerFilteringEntriesOptionalParameters())
        .getData();
  }

  /**
   * List Server filtering entries.
   *
   * <p>See {@link #listServerFilteringEntriesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MetricServerFilteringEntryListResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringEntryListResponse>
      listServerFilteringEntriesAsync() {
    return listServerFilteringEntriesWithHttpInfoAsync(
            new ListServerFilteringEntriesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Server filtering entries.
   *
   * <p>See {@link #listServerFilteringEntriesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return MetricServerFilteringEntryListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringEntryListResponse listServerFilteringEntries(
      ListServerFilteringEntriesOptionalParameters parameters) throws ApiException {
    return listServerFilteringEntriesWithHttpInfo(parameters).getData();
  }

  /**
   * List Server filtering entries.
   *
   * <p>See {@link #listServerFilteringEntriesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricServerFilteringEntryListResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringEntryListResponse> listServerFilteringEntriesAsync(
      ListServerFilteringEntriesOptionalParameters parameters) {
    return listServerFilteringEntriesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the entries of every Server rule, with the rules attached to each.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricServerFilteringEntryListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: invalid &#x60;sort&#x60;, &#x60;page[offset]&#x60;, &#x60;page[limit]&#x60;, or &#x60;filter[type]&#x60; value. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricServerFilteringEntryListResponse> listServerFilteringEntriesWithHttpInfo(
      ListServerFilteringEntriesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listServerFilteringEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricServerFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/server-filtering-entries";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.listServerFilteringEntries",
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
        new GenericType<MetricServerFilteringEntryListResponse>() {});
  }

  /**
   * List Server filtering entries.
   *
   * <p>See {@link #listServerFilteringEntriesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricServerFilteringEntryListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricServerFilteringEntryListResponse>>
      listServerFilteringEntriesWithHttpInfoAsync(
          ListServerFilteringEntriesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listServerFilteringEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricServerFilteringEntryListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    MetricServerFilteringEntryType filterType = parameters.filterType;
    MetricFilteringEntrySort sort = parameters.sort;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/server-filtering-entries";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.listServerFilteringEntries",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricServerFilteringEntryListResponse>> result =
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
        new GenericType<MetricServerFilteringEntryListResponse>() {});
  }

  /** Manage optional parameters to listServerFilteringRules. */
  public static class ListServerFilteringRulesOptionalParameters {
    private MetricFilteringRuleSort sort;
    private Long pageOffset;
    private Long pageLimit;

    /**
     * Set sort.
     *
     * @param sort Sort by <code>modified_at</code> or <code>name</code>. Prefix with <code>-</code>
     *     for descending order. Defaults to <code>-modified_at</code>, with the most recently
     *     modified rules first. Ties are ordered by name (by most recent <code>modified_at</code>
     *     when sorting by name), then by rule ID and type. (optional, default to "-modified_at")
     * @return ListServerFilteringRulesOptionalParameters
     */
    public ListServerFilteringRulesOptionalParameters sort(MetricFilteringRuleSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first rule to return, in sort order. (optional, default to 0)
     * @return ListServerFilteringRulesOptionalParameters
     */
    public ListServerFilteringRulesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of rules to return. The default holds every rule of an
     *     organization. (optional, default to 2000)
     * @return ListServerFilteringRulesOptionalParameters
     */
    public ListServerFilteringRulesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * List Server filtering rules.
   *
   * <p>See {@link #listServerFilteringRulesWithHttpInfo}.
   *
   * @return MetricServerFilteringRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringRuleListResponse listServerFilteringRules() throws ApiException {
    return listServerFilteringRulesWithHttpInfo(new ListServerFilteringRulesOptionalParameters())
        .getData();
  }

  /**
   * List Server filtering rules.
   *
   * <p>See {@link #listServerFilteringRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MetricServerFilteringRuleListResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringRuleListResponse> listServerFilteringRulesAsync() {
    return listServerFilteringRulesWithHttpInfoAsync(
            new ListServerFilteringRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Server filtering rules.
   *
   * <p>See {@link #listServerFilteringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return MetricServerFilteringRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringRuleListResponse listServerFilteringRules(
      ListServerFilteringRulesOptionalParameters parameters) throws ApiException {
    return listServerFilteringRulesWithHttpInfo(parameters).getData();
  }

  /**
   * List Server filtering rules.
   *
   * <p>See {@link #listServerFilteringRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricServerFilteringRuleListResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringRuleListResponse> listServerFilteringRulesAsync(
      ListServerFilteringRulesOptionalParameters parameters) {
    return listServerFilteringRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Server filtering rule summaries, sorted then paginated.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricServerFilteringRuleListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request: invalid &#x60;sort&#x60;, &#x60;page[offset]&#x60;, or &#x60;page[limit]&#x60; value. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricServerFilteringRuleListResponse> listServerFilteringRulesWithHttpInfo(
      ListServerFilteringRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listServerFilteringRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    MetricFilteringRuleSort sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/server-filtering-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.listServerFilteringRules",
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
        new GenericType<MetricServerFilteringRuleListResponse>() {});
  }

  /**
   * List Server filtering rules.
   *
   * <p>See {@link #listServerFilteringRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricServerFilteringRuleListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricServerFilteringRuleListResponse>>
      listServerFilteringRulesWithHttpInfoAsync(
          ListServerFilteringRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listServerFilteringRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    MetricFilteringRuleSort sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/server-filtering-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.listServerFilteringRules",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleListResponse>> result =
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
        new GenericType<MetricServerFilteringRuleListResponse>() {});
  }

  /**
   * Update an Agent filtering rule.
   *
   * <p>See {@link #updateAgentFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return MetricAgentFilteringRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringRuleMutationResponse updateAgentFilteringRule(
      String id, MetricAgentFilteringRuleUpdateRequest body) throws ApiException {
    return updateAgentFilteringRuleWithHttpInfo(id, body).getData();
  }

  /**
   * Update an Agent filtering rule.
   *
   * <p>See {@link #updateAgentFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricAgentFilteringRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringRuleMutationResponse> updateAgentFilteringRuleAsync(
      String id, MetricAgentFilteringRuleUpdateRequest body) {
    return updateAgentFilteringRuleWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Rename one Agent filtering rule, add or remove entries. Prefix (<code>
   * metric_agent_filtering_prefixes</code>) and except-prefix (<code>
   * metric_agent_filtering_except_prefixes</code>) entries must be literal metric-name prefixes
   * ending in <code>.</code> (for example, <code>myapp.</code> or <code>a.b.</code>), starting with
   * a letter and containing only letters, digits, periods, and underscores; wildcard <code>*</code>
   * (including match-all <code>*</code> and <code>myapp.*</code>) and partial prefixes without a
   * trailing dot (such as <code>s</code> or <code>myapp</code>) are not allowed on writes. Exact
   * metric name entries (<code>metric_agent_filtering_metric_names</code>, <code>
   * metric_agent_filtering_except_metric_names</code>) remain exact metric names with no trailing
   * dot required.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricAgentFilteringRuleMutationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict: the request body &#x60;data.id&#x60; does not match the &#x60;id&#x60; path parameter, or the rule was modified concurrently. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricAgentFilteringRuleMutationResponse> updateAgentFilteringRuleWithHttpInfo(
      String id, MetricAgentFilteringRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateAgentFilteringRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateAgentFilteringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.updateAgentFilteringRule",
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
        new GenericType<MetricAgentFilteringRuleMutationResponse>() {});
  }

  /**
   * Update an Agent filtering rule.
   *
   * <p>See {@link #updateAgentFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAgentFilteringRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>>
      updateAgentFilteringRuleWithHttpInfoAsync(
          String id, MetricAgentFilteringRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateAgentFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling updateAgentFilteringRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateAgentFilteringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.updateAgentFilteringRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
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
        new GenericType<MetricAgentFilteringRuleMutationResponse>() {});
  }

  /**
   * Replace an Agent filtering rule.
   *
   * <p>See {@link #updateAgentFilteringRuleEntriesWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return MetricAgentFilteringRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAgentFilteringRuleMutationResponse updateAgentFilteringRuleEntries(
      String id, MetricAgentFilteringRuleReplaceRequest body) throws ApiException {
    return updateAgentFilteringRuleEntriesWithHttpInfo(id, body).getData();
  }

  /**
   * Replace an Agent filtering rule.
   *
   * <p>See {@link #updateAgentFilteringRuleEntriesWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricAgentFilteringRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricAgentFilteringRuleMutationResponse>
      updateAgentFilteringRuleEntriesAsync(String id, MetricAgentFilteringRuleReplaceRequest body) {
    return updateAgentFilteringRuleEntriesWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Replace the whole entry set of one Agent filtering rule. The name is kept when omitted. Prefix
   * (<code>metric_agent_filtering_prefixes</code>) and except-prefix (<code>
   * metric_agent_filtering_except_prefixes</code>) entries must be literal metric-name prefixes
   * ending in <code>.</code> (for example, <code>myapp.</code> or <code>a.b.</code>), starting with
   * a letter and containing only letters, digits, periods, and underscores; wildcard <code>*</code>
   * (including match-all <code>*</code> and <code>myapp.*</code>) and partial prefixes without a
   * trailing dot (such as <code>s</code> or <code>myapp</code>) are not allowed. Exact metric name
   * entries (<code>metric_agent_filtering_metric_names</code>, <code>
   * metric_agent_filtering_except_metric_names</code>) remain exact metric names with no trailing
   * dot required.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricAgentFilteringRuleMutationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict: the request body &#x60;data.id&#x60; does not match the &#x60;id&#x60; path parameter, or the rule was modified concurrently. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricAgentFilteringRuleMutationResponse>
      updateAgentFilteringRuleEntriesWithHttpInfo(
          String id, MetricAgentFilteringRuleReplaceRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateAgentFilteringRuleEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateAgentFilteringRuleEntries");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateAgentFilteringRuleEntries");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.updateAgentFilteringRuleEntries",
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
        new GenericType<MetricAgentFilteringRuleMutationResponse>() {});
  }

  /**
   * Replace an Agent filtering rule.
   *
   * <p>See {@link #updateAgentFilteringRuleEntriesWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAgentFilteringRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>>
      updateAgentFilteringRuleEntriesWithHttpInfoAsync(
          String id, MetricAgentFilteringRuleReplaceRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateAgentFilteringRuleEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'id' when calling updateAgentFilteringRuleEntries"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateAgentFilteringRuleEntries"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/agent-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.updateAgentFilteringRuleEntries",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAgentFilteringRuleMutationResponse>> result =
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
        new GenericType<MetricAgentFilteringRuleMutationResponse>() {});
  }

  /**
   * Update a Server filtering rule.
   *
   * <p>See {@link #updateServerFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return MetricServerFilteringRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringRuleMutationResponse updateServerFilteringRule(
      String id, MetricServerFilteringRuleUpdateRequest body) throws ApiException {
    return updateServerFilteringRuleWithHttpInfo(id, body).getData();
  }

  /**
   * Update a Server filtering rule.
   *
   * <p>See {@link #updateServerFilteringRuleWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricServerFilteringRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringRuleMutationResponse>
      updateServerFilteringRuleAsync(String id, MetricServerFilteringRuleUpdateRequest body) {
    return updateServerFilteringRuleWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Rename one Server filtering rule, add or remove entries. Prefix (<code>
   * metric_server_filtering_prefixes</code>) and except-prefix (<code>
   * metric_server_filtering_except_prefixes</code>) entries must be literal metric-name prefixes
   * ending in <code>.</code> (for example, <code>myapp.</code> or <code>a.b.</code>), starting with
   * a letter and containing only letters, digits, periods, and underscores; wildcard <code>*</code>
   * (including match-all <code>*</code> and <code>myapp.*</code>) and partial prefixes without a
   * trailing dot (such as <code>s</code> or <code>myapp</code>) are not allowed on writes. Exact
   * metric name entries (<code>metric_server_filtering_metric_names</code>, <code>
   * metric_server_filtering_except_metric_names</code>) remain exact metric names with no trailing
   * dot required.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricServerFilteringRuleMutationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict: the request body &#x60;data.id&#x60; does not match the &#x60;id&#x60; path parameter, or the rule was modified concurrently. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricServerFilteringRuleMutationResponse>
      updateServerFilteringRuleWithHttpInfo(String id, MetricServerFilteringRuleUpdateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateServerFilteringRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateServerFilteringRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.updateServerFilteringRule",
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
        new GenericType<MetricServerFilteringRuleMutationResponse>() {});
  }

  /**
   * Update a Server filtering rule.
   *
   * <p>See {@link #updateServerFilteringRuleWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricServerFilteringRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>>
      updateServerFilteringRuleWithHttpInfoAsync(
          String id, MetricServerFilteringRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateServerFilteringRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling updateServerFilteringRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateServerFilteringRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.updateServerFilteringRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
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
        new GenericType<MetricServerFilteringRuleMutationResponse>() {});
  }

  /**
   * Replace a Server filtering rule.
   *
   * <p>See {@link #updateServerFilteringRuleEntriesWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return MetricServerFilteringRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricServerFilteringRuleMutationResponse updateServerFilteringRuleEntries(
      String id, MetricServerFilteringRuleReplaceRequest body) throws ApiException {
    return updateServerFilteringRuleEntriesWithHttpInfo(id, body).getData();
  }

  /**
   * Replace a Server filtering rule.
   *
   * <p>See {@link #updateServerFilteringRuleEntriesWithHttpInfoAsync}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricServerFilteringRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricServerFilteringRuleMutationResponse>
      updateServerFilteringRuleEntriesAsync(
          String id, MetricServerFilteringRuleReplaceRequest body) {
    return updateServerFilteringRuleEntriesWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Replace the whole entry set of one Server filtering rule. The name is kept when omitted. Prefix
   * (<code>metric_server_filtering_prefixes</code>) and except-prefix (<code>
   * metric_server_filtering_except_prefixes</code>) entries must be literal metric-name prefixes
   * ending in <code>.</code> (for example, <code>myapp.</code> or <code>a.b.</code>), starting with
   * a letter and containing only letters, digits, periods, and underscores; wildcard <code>*</code>
   * (including match-all <code>*</code> and <code>myapp.*</code>) and partial prefixes without a
   * trailing dot (such as <code>s</code> or <code>myapp</code>) are not allowed. Exact metric name
   * entries (<code>metric_server_filtering_metric_names</code>, <code>
   * metric_server_filtering_except_metric_names</code>) remain exact metric names with no trailing
   * dot required.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricServerFilteringRuleMutationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict: the request body &#x60;data.id&#x60; does not match the &#x60;id&#x60; path parameter, or the rule was modified concurrently. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricServerFilteringRuleMutationResponse>
      updateServerFilteringRuleEntriesWithHttpInfo(
          String id, MetricServerFilteringRuleReplaceRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateServerFilteringRuleEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateServerFilteringRuleEntries");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateServerFilteringRuleEntries");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsFilteringApi.updateServerFilteringRuleEntries",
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
        new GenericType<MetricServerFilteringRuleMutationResponse>() {});
  }

  /**
   * Replace a Server filtering rule.
   *
   * <p>See {@link #updateServerFilteringRuleEntriesWithHttpInfo}.
   *
   * @param id Filtering rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricServerFilteringRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>>
      updateServerFilteringRuleEntriesWithHttpInfoAsync(
          String id, MetricServerFilteringRuleReplaceRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateServerFilteringRuleEntries";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'id' when calling updateServerFilteringRuleEntries"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateServerFilteringRuleEntries"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/server-filtering-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsFilteringApi.updateServerFilteringRuleEntries",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricServerFilteringRuleMutationResponse>> result =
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
        new GenericType<MetricServerFilteringRuleMutationResponse>() {});
  }
}
