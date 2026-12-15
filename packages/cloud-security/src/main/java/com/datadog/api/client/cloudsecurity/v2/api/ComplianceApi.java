package com.datadog.api.client.cloudsecurity.v2.api;

import com.datadog.api.client.cloudsecurity.v2.model.CreateCustomFrameworkRequest;
import com.datadog.api.client.cloudsecurity.v2.model.CreateCustomFrameworkResponse;
import com.datadog.api.client.cloudsecurity.v2.model.DeleteCustomFrameworkResponse;
import com.datadog.api.client.cloudsecurity.v2.model.GetCustomFrameworkResponse;
import com.datadog.api.client.cloudsecurity.v2.model.RuleBasedViewResponse;
import com.datadog.api.client.cloudsecurity.v2.model.UpdateCustomFrameworkRequest;
import com.datadog.api.client.cloudsecurity.v2.model.UpdateCustomFrameworkResponse;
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
public class ComplianceApi {
  private ApiClient apiClient;

  public ComplianceApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ComplianceApi(ApiClient apiClient) {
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
   * Create a custom framework.
   *
   * <p>See {@link #createCustomFrameworkWithHttpInfo}.
   *
   * @param body (required)
   * @return CreateCustomFrameworkResponse
   * @throws ApiException if fails to make API call
   */
  public CreateCustomFrameworkResponse createCustomFramework(CreateCustomFrameworkRequest body)
      throws ApiException {
    return createCustomFrameworkWithHttpInfo(body).getData();
  }

  /**
   * Create a custom framework.
   *
   * <p>See {@link #createCustomFrameworkWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;CreateCustomFrameworkResponse&gt;
   */
  public CompletableFuture<CreateCustomFrameworkResponse> createCustomFrameworkAsync(
      CreateCustomFrameworkRequest body) {
    return createCustomFrameworkWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a custom framework.
   *
   * @param body (required)
   * @return ApiResponse&lt;CreateCustomFrameworkResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Bad Request </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CreateCustomFrameworkResponse> createCustomFrameworkWithHttpInfo(
      CreateCustomFrameworkRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createCustomFramework");
    }
    // create path and map variables
    String localVarPath = "/api/v2/cloud_security_management/custom_frameworks";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.SecurityMonitoringApi.createCustomFramework",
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
        new GenericType<CreateCustomFrameworkResponse>() {});
  }

  /**
   * Create a custom framework.
   *
   * <p>See {@link #createCustomFrameworkWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CreateCustomFrameworkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CreateCustomFrameworkResponse>>
      createCustomFrameworkWithHttpInfoAsync(CreateCustomFrameworkRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CreateCustomFrameworkResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createCustomFramework"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/cloud_security_management/custom_frameworks";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.SecurityMonitoringApi.createCustomFramework",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CreateCustomFrameworkResponse>> result =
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
        new GenericType<CreateCustomFrameworkResponse>() {});
  }

  /**
   * Delete a custom framework.
   *
   * <p>See {@link #deleteCustomFrameworkWithHttpInfo}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return DeleteCustomFrameworkResponse
   * @throws ApiException if fails to make API call
   */
  public DeleteCustomFrameworkResponse deleteCustomFramework(String handle, String version)
      throws ApiException {
    return deleteCustomFrameworkWithHttpInfo(handle, version).getData();
  }

  /**
   * Delete a custom framework.
   *
   * <p>See {@link #deleteCustomFrameworkWithHttpInfoAsync}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return CompletableFuture&lt;DeleteCustomFrameworkResponse&gt;
   */
  public CompletableFuture<DeleteCustomFrameworkResponse> deleteCustomFrameworkAsync(
      String handle, String version) {
    return deleteCustomFrameworkWithHttpInfoAsync(handle, version)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a custom framework.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return ApiResponse&lt;DeleteCustomFrameworkResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Bad Request </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DeleteCustomFrameworkResponse> deleteCustomFrameworkWithHttpInfo(
      String handle, String version) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'handle' is set
    if (handle == null) {
      throw new ApiException(
          400, "Missing the required parameter 'handle' when calling deleteCustomFramework");
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      throw new ApiException(
          400, "Missing the required parameter 'version' when calling deleteCustomFramework");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud_security_management/custom_frameworks/{handle}/{version}"
            .replaceAll("\\{" + "handle" + "\\}", apiClient.escapeString(handle.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.SecurityMonitoringApi.deleteCustomFramework",
            null,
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
        new GenericType<DeleteCustomFrameworkResponse>() {});
  }

  /**
   * Delete a custom framework.
   *
   * <p>See {@link #deleteCustomFrameworkWithHttpInfo}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DeleteCustomFrameworkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DeleteCustomFrameworkResponse>>
      deleteCustomFrameworkWithHttpInfoAsync(String handle, String version) {
    Object localVarPostBody = null;

    // verify the required parameter 'handle' is set
    if (handle == null) {
      CompletableFuture<ApiResponse<DeleteCustomFrameworkResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'handle' when calling deleteCustomFramework"));
      return result;
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      CompletableFuture<ApiResponse<DeleteCustomFrameworkResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'version' when calling deleteCustomFramework"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud_security_management/custom_frameworks/{handle}/{version}"
            .replaceAll("\\{" + "handle" + "\\}", apiClient.escapeString(handle.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.SecurityMonitoringApi.deleteCustomFramework",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DeleteCustomFrameworkResponse>> result =
          new CompletableFuture<>();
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
        new GenericType<DeleteCustomFrameworkResponse>() {});
  }

  /**
   * Get a custom framework.
   *
   * <p>See {@link #getCustomFrameworkWithHttpInfo}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return GetCustomFrameworkResponse
   * @throws ApiException if fails to make API call
   */
  public GetCustomFrameworkResponse getCustomFramework(String handle, String version)
      throws ApiException {
    return getCustomFrameworkWithHttpInfo(handle, version).getData();
  }

  /**
   * Get a custom framework.
   *
   * <p>See {@link #getCustomFrameworkWithHttpInfoAsync}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return CompletableFuture&lt;GetCustomFrameworkResponse&gt;
   */
  public CompletableFuture<GetCustomFrameworkResponse> getCustomFrameworkAsync(
      String handle, String version) {
    return getCustomFrameworkWithHttpInfoAsync(handle, version)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a custom framework.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return ApiResponse&lt;GetCustomFrameworkResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Bad Request </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GetCustomFrameworkResponse> getCustomFrameworkWithHttpInfo(
      String handle, String version) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'handle' is set
    if (handle == null) {
      throw new ApiException(
          400, "Missing the required parameter 'handle' when calling getCustomFramework");
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      throw new ApiException(
          400, "Missing the required parameter 'version' when calling getCustomFramework");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud_security_management/custom_frameworks/{handle}/{version}"
            .replaceAll("\\{" + "handle" + "\\}", apiClient.escapeString(handle.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.SecurityMonitoringApi.getCustomFramework",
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
        new GenericType<GetCustomFrameworkResponse>() {});
  }

  /**
   * Get a custom framework.
   *
   * <p>See {@link #getCustomFrameworkWithHttpInfo}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GetCustomFrameworkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetCustomFrameworkResponse>>
      getCustomFrameworkWithHttpInfoAsync(String handle, String version) {
    Object localVarPostBody = null;

    // verify the required parameter 'handle' is set
    if (handle == null) {
      CompletableFuture<ApiResponse<GetCustomFrameworkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'handle' when calling getCustomFramework"));
      return result;
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      CompletableFuture<ApiResponse<GetCustomFrameworkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'version' when calling getCustomFramework"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud_security_management/custom_frameworks/{handle}/{version}"
            .replaceAll("\\{" + "handle" + "\\}", apiClient.escapeString(handle.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.SecurityMonitoringApi.getCustomFramework",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetCustomFrameworkResponse>> result = new CompletableFuture<>();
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
        new GenericType<GetCustomFrameworkResponse>() {});
  }

  /** Manage optional parameters to getRuleBasedView. */
  public static class GetRuleBasedViewOptionalParameters {
    private String framework;
    private String version;
    private Boolean queryFindingsWithoutFrameworkVersion;
    private Boolean includeRulesWithoutFindings;
    private Boolean isCustom;
    private String query;

    /**
     * Set framework.
     *
     * @param framework Compliance framework handle to filter rules and findings by. (optional,
     *     default to "")
     * @return GetRuleBasedViewOptionalParameters
     */
    public GetRuleBasedViewOptionalParameters framework(String framework) {
      this.framework = framework;
      return this;
    }

    /**
     * Set version.
     *
     * @param version Version of the compliance framework to filter rules and findings by.
     *     (optional)
     * @return GetRuleBasedViewOptionalParameters
     */
    public GetRuleBasedViewOptionalParameters version(String version) {
      this.version = version;
      return this;
    }

    /**
     * Set queryFindingsWithoutFrameworkVersion.
     *
     * @param queryFindingsWithoutFrameworkVersion When <code>true</code>, returns findings without
     *     a <code>framework_version</code> tag. Used for findings from custom frameworks or those
     *     created before framework versioning was introduced. (optional, default to false)
     * @return GetRuleBasedViewOptionalParameters
     */
    public GetRuleBasedViewOptionalParameters queryFindingsWithoutFrameworkVersion(
        Boolean queryFindingsWithoutFrameworkVersion) {
      this.queryFindingsWithoutFrameworkVersion = queryFindingsWithoutFrameworkVersion;
      return this;
    }

    /**
     * Set includeRulesWithoutFindings.
     *
     * @param includeRulesWithoutFindings When <code>true</code>, includes rules in the response
     *     that have no associated findings. (optional, default to false)
     * @return GetRuleBasedViewOptionalParameters
     */
    public GetRuleBasedViewOptionalParameters includeRulesWithoutFindings(
        Boolean includeRulesWithoutFindings) {
      this.includeRulesWithoutFindings = includeRulesWithoutFindings;
      return this;
    }

    /**
     * Set isCustom.
     *
     * @param isCustom Set to <code>true</code> when the requested <code>framework</code> is a
     *     custom framework. (optional)
     * @return GetRuleBasedViewOptionalParameters
     */
    public GetRuleBasedViewOptionalParameters isCustom(Boolean isCustom) {
      this.isCustom = isCustom;
      return this;
    }

    /**
     * Set query.
     *
     * @param query Additional event-platform filters applied to the underlying findings query. For
     *     example, <code>scored:true project_id:datadog-prod-us5</code>. (optional, default to "")
     * @return GetRuleBasedViewOptionalParameters
     */
    public GetRuleBasedViewOptionalParameters query(String query) {
      this.query = query;
      return this;
    }
  }

  /**
   * Get the rule-based view of compliance findings.
   *
   * <p>See {@link #getRuleBasedViewWithHttpInfo}.
   *
   * @param to Timestamp of the query end, in milliseconds since the Unix epoch. (required)
   * @return RuleBasedViewResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public RuleBasedViewResponse getRuleBasedView(Long to) throws ApiException {
    return getRuleBasedViewWithHttpInfo(to, new GetRuleBasedViewOptionalParameters()).getData();
  }

  /**
   * Get the rule-based view of compliance findings.
   *
   * <p>See {@link #getRuleBasedViewWithHttpInfoAsync}.
   *
   * @param to Timestamp of the query end, in milliseconds since the Unix epoch. (required)
   * @return CompletableFuture&lt;RuleBasedViewResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<RuleBasedViewResponse> getRuleBasedViewAsync(Long to) {
    return getRuleBasedViewWithHttpInfoAsync(to, new GetRuleBasedViewOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the rule-based view of compliance findings.
   *
   * <p>See {@link #getRuleBasedViewWithHttpInfo}.
   *
   * @param to Timestamp of the query end, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return RuleBasedViewResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public RuleBasedViewResponse getRuleBasedView(
      Long to, GetRuleBasedViewOptionalParameters parameters) throws ApiException {
    return getRuleBasedViewWithHttpInfo(to, parameters).getData();
  }

  /**
   * Get the rule-based view of compliance findings.
   *
   * <p>See {@link #getRuleBasedViewWithHttpInfoAsync}.
   *
   * @param to Timestamp of the query end, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;RuleBasedViewResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<RuleBasedViewResponse> getRuleBasedViewAsync(
      Long to, GetRuleBasedViewOptionalParameters parameters) {
    return getRuleBasedViewWithHttpInfoAsync(to, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * <strong>This endpoint is deprecated.</strong> Use the <a
   * href="https://docs.datadoghq.com/api/latest/security-monitoring/search-security-findings/">Security
   * Monitoring - Search Security Findings</a> endpoint instead.
   *
   * <p>Get an aggregated view of compliance rules with their pass, fail, and muted finding counts.
   * Supports filtering by compliance framework, framework version, and additional query filters.
   *
   * @param to Timestamp of the query end, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;RuleBasedViewResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 503 </td><td> Service Unavailable </td><td>  -  </td></tr>
   *     </table>
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<RuleBasedViewResponse> getRuleBasedViewWithHttpInfo(
      Long to, GetRuleBasedViewOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getRuleBasedView";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'to' is set
    if (to == null) {
      throw new ApiException(
          400, "Missing the required parameter 'to' when calling getRuleBasedView");
    }
    String framework = parameters.framework;
    String version = parameters.version;
    Boolean queryFindingsWithoutFrameworkVersion = parameters.queryFindingsWithoutFrameworkVersion;
    Boolean includeRulesWithoutFindings = parameters.includeRulesWithoutFindings;
    Boolean isCustom = parameters.isCustom;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/compliance_findings/rule_based_view";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "framework", framework));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "version", version));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "query_findings_without_framework_version", queryFindingsWithoutFrameworkVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "include_rules_without_findings", includeRulesWithoutFindings));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "is_custom", isCustom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.ComplianceApi.getRuleBasedView",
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
        new GenericType<RuleBasedViewResponse>() {});
  }

  /**
   * Get the rule-based view of compliance findings.
   *
   * <p>See {@link #getRuleBasedViewWithHttpInfo}.
   *
   * @param to Timestamp of the query end, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;RuleBasedViewResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<RuleBasedViewResponse>> getRuleBasedViewWithHttpInfoAsync(
      Long to, GetRuleBasedViewOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getRuleBasedView";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<RuleBasedViewResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'to' is set
    if (to == null) {
      CompletableFuture<ApiResponse<RuleBasedViewResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'to' when calling getRuleBasedView"));
      return result;
    }
    String framework = parameters.framework;
    String version = parameters.version;
    Boolean queryFindingsWithoutFrameworkVersion = parameters.queryFindingsWithoutFrameworkVersion;
    Boolean includeRulesWithoutFindings = parameters.includeRulesWithoutFindings;
    Boolean isCustom = parameters.isCustom;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/compliance_findings/rule_based_view";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "framework", framework));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "version", version));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "query_findings_without_framework_version", queryFindingsWithoutFrameworkVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "include_rules_without_findings", includeRulesWithoutFindings));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "is_custom", isCustom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.ComplianceApi.getRuleBasedView",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RuleBasedViewResponse>> result = new CompletableFuture<>();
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
        new GenericType<RuleBasedViewResponse>() {});
  }

  /**
   * Update a custom framework.
   *
   * <p>See {@link #updateCustomFrameworkWithHttpInfo}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @param body (required)
   * @return UpdateCustomFrameworkResponse
   * @throws ApiException if fails to make API call
   */
  public UpdateCustomFrameworkResponse updateCustomFramework(
      String handle, String version, UpdateCustomFrameworkRequest body) throws ApiException {
    return updateCustomFrameworkWithHttpInfo(handle, version, body).getData();
  }

  /**
   * Update a custom framework.
   *
   * <p>See {@link #updateCustomFrameworkWithHttpInfoAsync}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @param body (required)
   * @return CompletableFuture&lt;UpdateCustomFrameworkResponse&gt;
   */
  public CompletableFuture<UpdateCustomFrameworkResponse> updateCustomFrameworkAsync(
      String handle, String version, UpdateCustomFrameworkRequest body) {
    return updateCustomFrameworkWithHttpInfoAsync(handle, version, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a custom framework.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @param body (required)
   * @return ApiResponse&lt;UpdateCustomFrameworkResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Bad Request </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UpdateCustomFrameworkResponse> updateCustomFrameworkWithHttpInfo(
      String handle, String version, UpdateCustomFrameworkRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'handle' is set
    if (handle == null) {
      throw new ApiException(
          400, "Missing the required parameter 'handle' when calling updateCustomFramework");
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      throw new ApiException(
          400, "Missing the required parameter 'version' when calling updateCustomFramework");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateCustomFramework");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud_security_management/custom_frameworks/{handle}/{version}"
            .replaceAll("\\{" + "handle" + "\\}", apiClient.escapeString(handle.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "cloud-security",
            com.datadog.api.client.cloudsecurity.Version.VERSION,
            "v2.SecurityMonitoringApi.updateCustomFramework",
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
        new GenericType<UpdateCustomFrameworkResponse>() {});
  }

  /**
   * Update a custom framework.
   *
   * <p>See {@link #updateCustomFrameworkWithHttpInfo}.
   *
   * @param handle The framework handle (required)
   * @param version The framework version (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UpdateCustomFrameworkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UpdateCustomFrameworkResponse>>
      updateCustomFrameworkWithHttpInfoAsync(
          String handle, String version, UpdateCustomFrameworkRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'handle' is set
    if (handle == null) {
      CompletableFuture<ApiResponse<UpdateCustomFrameworkResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'handle' when calling updateCustomFramework"));
      return result;
    }

    // verify the required parameter 'version' is set
    if (version == null) {
      CompletableFuture<ApiResponse<UpdateCustomFrameworkResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'version' when calling updateCustomFramework"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UpdateCustomFrameworkResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateCustomFramework"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/cloud_security_management/custom_frameworks/{handle}/{version}"
            .replaceAll("\\{" + "handle" + "\\}", apiClient.escapeString(handle.toString()))
            .replaceAll("\\{" + "version" + "\\}", apiClient.escapeString(version.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "cloud-security",
              com.datadog.api.client.cloudsecurity.Version.VERSION,
              "v2.SecurityMonitoringApi.updateCustomFramework",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UpdateCustomFrameworkResponse>> result =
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
        new GenericType<UpdateCustomFrameworkResponse>() {});
  }
}
