package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeVersionsResponse;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceListResponse;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceResponse;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceVersionsResponse;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationCountField;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationCountsResponse;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationField;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationResponse;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationsListResponse;
import com.datadog.api.client.v2.model.SecurityAgentOutreachDomainAddRequest;
import com.datadog.api.client.v2.model.SecurityAgentOutreachModeResponse;
import com.datadog.api.client.v2.model.SecurityAgentOutreachModeUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentOutreachPolicyResponse;
import com.datadog.api.client.v2.model.SecurityAgentOutreachRulesUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeListResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeVersionsResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class BitsSecurityAnalystApi {
  private ApiClient apiClient;

  public BitsSecurityAnalystApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public BitsSecurityAnalystApi(ApiClient apiClient) {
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
   * Add an allowed outreach domain.
   *
   * <p>See {@link #addSecurityAgentOutreachPolicyDomainWithHttpInfo}.
   *
   * @param body The email domain to allow. (required)
   * @return SecurityAgentOutreachPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentOutreachPolicyResponse addSecurityAgentOutreachPolicyDomain(
      SecurityAgentOutreachDomainAddRequest body) throws ApiException {
    return addSecurityAgentOutreachPolicyDomainWithHttpInfo(body).getData();
  }

  /**
   * Add an allowed outreach domain.
   *
   * <p>See {@link #addSecurityAgentOutreachPolicyDomainWithHttpInfoAsync}.
   *
   * @param body The email domain to allow. (required)
   * @return CompletableFuture&lt;SecurityAgentOutreachPolicyResponse&gt;
   */
  public CompletableFuture<SecurityAgentOutreachPolicyResponse>
      addSecurityAgentOutreachPolicyDomainAsync(SecurityAgentOutreachDomainAddRequest body) {
    return addSecurityAgentOutreachPolicyDomainWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Add one allowed email domain. User outreach is only sent to users whose email domain is
   * allowed. The domain must be a fully qualified domain name, like <code>example.com</code>; it is
   * lowercased before being stored. An organization can allow at most 20 domains.
   *
   * @param body The email domain to allow. (required)
   * @return ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentOutreachPolicyResponse>
      addSecurityAgentOutreachPolicyDomainWithHttpInfo(SecurityAgentOutreachDomainAddRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "addSecurityAgentOutreachPolicyDomain";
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
              + " addSecurityAgentOutreachPolicyDomain");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/outreach_policy/allowed_domains";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.addSecurityAgentOutreachPolicyDomain",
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /**
   * Add an allowed outreach domain.
   *
   * <p>See {@link #addSecurityAgentOutreachPolicyDomainWithHttpInfo}.
   *
   * @param body The email domain to allow. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>>
      addSecurityAgentOutreachPolicyDomainWithHttpInfoAsync(
          SecurityAgentOutreachDomainAddRequest body) {
    // Check if unstable operation is enabled
    String operationId = "addSecurityAgentOutreachPolicyDomain";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " addSecurityAgentOutreachPolicyDomain"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/outreach_policy/allowed_domains";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.addSecurityAgentOutreachPolicyDomain",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /** Manage optional parameters to countSecurityAgentInvestigations. */
  public static class CountSecurityAgentInvestigationsOptionalParameters {
    private String filterTitle;
    private String filterFrom;
    private String filterTo;
    private String filterVerdict;
    private String filterRuleId;
    private String filterRuleType;
    private String filterSignalSeverity;
    private String filterSignalSource;
    private String filterTags;
    private String filterEntity;

    /**
     * Set filterTitle.
     *
     * @param filterTitle Only investigations whose signal title contains this text,
     *     case-insensitive. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterTitle(String filterTitle) {
      this.filterTitle = filterTitle;
      return this;
    }

    /**
     * Set filterFrom.
     *
     * @param filterFrom Only investigations last updated at or after this time, as RFC 3339 or
     *     milliseconds since the epoch. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterFrom(String filterFrom) {
      this.filterFrom = filterFrom;
      return this;
    }

    /**
     * Set filterTo.
     *
     * @param filterTo Only investigations last updated at or before this time, as RFC 3339 or
     *     milliseconds since the epoch. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterTo(String filterTo) {
      this.filterTo = filterTo;
      return this;
    }

    /**
     * Set filterVerdict.
     *
     * @param filterVerdict Only investigations with one of these verdicts: <code>benign</code>,
     *     <code>suspicious</code>, or <code>malicious</code>. Comma-separated values; an
     *     investigation matches any of them. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterVerdict(String filterVerdict) {
      this.filterVerdict = filterVerdict;
      return this;
    }

    /**
     * Set filterRuleId.
     *
     * @param filterRuleId Only investigations of signals from one of these detection rule IDs.
     *     Comma-separated values; an investigation matches any of them. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterRuleId(String filterRuleId) {
      this.filterRuleId = filterRuleId;
      return this;
    }

    /**
     * Set filterRuleType.
     *
     * @param filterRuleType Only investigations of signals from detection rules of one of these
     *     types, as returned by the count with <code>field=rule_type</code>. Comma-separated
     *     values; an investigation matches any of them. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterRuleType(
        String filterRuleType) {
      this.filterRuleType = filterRuleType;
      return this;
    }

    /**
     * Set filterSignalSeverity.
     *
     * @param filterSignalSeverity Only investigations of signals with one of these severities:
     *     <code>info</code>, <code>low</code>, <code>medium</code>, <code>high</code>, or <code>
     *     critical</code>. Comma-separated values; an investigation matches any of them. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterSignalSeverity(
        String filterSignalSeverity) {
      this.filterSignalSeverity = filterSignalSeverity;
      return this;
    }

    /**
     * Set filterSignalSource.
     *
     * @param filterSignalSource Only investigations of signals from one of these sources, as
     *     returned by the count with <code>field=signal_source</code>. Comma-separated values; an
     *     investigation matches any of them. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterSignalSource(
        String filterSignalSource) {
      this.filterSignalSource = filterSignalSource;
      return this;
    }

    /**
     * Set filterTags.
     *
     * @param filterTags Only investigations whose signal has all of these tags, written <code>
     *     key:value</code>. Comma-separated values; an investigation must have every one of them.
     *     (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterTags(String filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set filterEntity.
     *
     * @param filterEntity Only investigations whose signal has all of these entities. Write each
     *     entity as <code>attribute:value</code>, matching the values returned by the count
     *     endpoint with <code>field=entity</code>. Comma-separated values; an investigation must
     *     have every one of them. (optional)
     * @return CountSecurityAgentInvestigationsOptionalParameters
     */
    public CountSecurityAgentInvestigationsOptionalParameters filterEntity(String filterEntity) {
      this.filterEntity = filterEntity;
      return this;
    }
  }

  /**
   * Count Bits Security Analyst investigations.
   *
   * <p>See {@link #countSecurityAgentInvestigationsWithHttpInfo}.
   *
   * @param field Field to count completed investigations by. (required)
   * @return SecurityAgentInvestigationCountsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentInvestigationCountsResponse countSecurityAgentInvestigations(
      SecurityAgentInvestigationCountField field) throws ApiException {
    return countSecurityAgentInvestigationsWithHttpInfo(
            field, new CountSecurityAgentInvestigationsOptionalParameters())
        .getData();
  }

  /**
   * Count Bits Security Analyst investigations.
   *
   * <p>See {@link #countSecurityAgentInvestigationsWithHttpInfoAsync}.
   *
   * @param field Field to count completed investigations by. (required)
   * @return CompletableFuture&lt;SecurityAgentInvestigationCountsResponse&gt;
   */
  public CompletableFuture<SecurityAgentInvestigationCountsResponse>
      countSecurityAgentInvestigationsAsync(SecurityAgentInvestigationCountField field) {
    return countSecurityAgentInvestigationsWithHttpInfoAsync(
            field, new CountSecurityAgentInvestigationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Count Bits Security Analyst investigations.
   *
   * <p>See {@link #countSecurityAgentInvestigationsWithHttpInfo}.
   *
   * @param field Field to count completed investigations by. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentInvestigationCountsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentInvestigationCountsResponse countSecurityAgentInvestigations(
      SecurityAgentInvestigationCountField field,
      CountSecurityAgentInvestigationsOptionalParameters parameters)
      throws ApiException {
    return countSecurityAgentInvestigationsWithHttpInfo(field, parameters).getData();
  }

  /**
   * Count Bits Security Analyst investigations.
   *
   * <p>See {@link #countSecurityAgentInvestigationsWithHttpInfoAsync}.
   *
   * @param field Field to count completed investigations by. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentInvestigationCountsResponse&gt;
   */
  public CompletableFuture<SecurityAgentInvestigationCountsResponse>
      countSecurityAgentInvestigationsAsync(
          SecurityAgentInvestigationCountField field,
          CountSecurityAgentInvestigationsOptionalParameters parameters) {
    return countSecurityAgentInvestigationsWithHttpInfoAsync(field, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Count completed Bits Security Analyst investigations by the values of one field. Buckets are
   * sorted by ascending count. With <code>field=entity</code> or <code>field=signal_source</code>,
   * an investigation counts in the bucket of each of its entities or sources.
   *
   * @param field Field to count completed investigations by. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentInvestigationCountsResponse&gt;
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
  public ApiResponse<SecurityAgentInvestigationCountsResponse>
      countSecurityAgentInvestigationsWithHttpInfo(
          SecurityAgentInvestigationCountField field,
          CountSecurityAgentInvestigationsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "countSecurityAgentInvestigations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'field' is set
    if (field == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'field' when calling countSecurityAgentInvestigations");
    }
    String filterTitle = parameters.filterTitle;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    String filterVerdict = parameters.filterVerdict;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleType = parameters.filterRuleType;
    String filterSignalSeverity = parameters.filterSignalSeverity;
    String filterSignalSource = parameters.filterSignalSource;
    String filterTags = parameters.filterTags;
    String filterEntity = parameters.filterEntity;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/investigations/count";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "field", field));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[title]", filterTitle));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[verdict]", filterVerdict));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_id]", filterRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_type]", filterRuleType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_severity]", filterSignalSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_source]", filterSignalSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[entity]", filterEntity));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.countSecurityAgentInvestigations",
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
        new GenericType<SecurityAgentInvestigationCountsResponse>() {});
  }

  /**
   * Count Bits Security Analyst investigations.
   *
   * <p>See {@link #countSecurityAgentInvestigationsWithHttpInfo}.
   *
   * @param field Field to count completed investigations by. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentInvestigationCountsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentInvestigationCountsResponse>>
      countSecurityAgentInvestigationsWithHttpInfoAsync(
          SecurityAgentInvestigationCountField field,
          CountSecurityAgentInvestigationsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "countSecurityAgentInvestigations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationCountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'field' is set
    if (field == null) {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationCountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'field' when calling"
                  + " countSecurityAgentInvestigations"));
      return result;
    }
    String filterTitle = parameters.filterTitle;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    String filterVerdict = parameters.filterVerdict;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleType = parameters.filterRuleType;
    String filterSignalSeverity = parameters.filterSignalSeverity;
    String filterSignalSource = parameters.filterSignalSource;
    String filterTags = parameters.filterTags;
    String filterEntity = parameters.filterEntity;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/investigations/count";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "field", field));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[title]", filterTitle));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[verdict]", filterVerdict));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_id]", filterRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_type]", filterRuleType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_severity]", filterSignalSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_source]", filterSignalSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[entity]", filterEntity));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.countSecurityAgentInvestigations",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationCountsResponse>> result =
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
        new GenericType<SecurityAgentInvestigationCountsResponse>() {});
  }

  /**
   * Create guidance.
   *
   * <p>See {@link #createSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param body Guidance entry to create. (required)
   * @return SecurityAgentGuidanceResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGuidanceResponse createSecurityAgentGuidance(
      SecurityAgentGuidanceCreateRequest body) throws ApiException {
    return createSecurityAgentGuidanceWithHttpInfo(body).getData();
  }

  /**
   * Create guidance.
   *
   * <p>See {@link #createSecurityAgentGuidanceWithHttpInfoAsync}.
   *
   * @param body Guidance entry to create. (required)
   * @return CompletableFuture&lt;SecurityAgentGuidanceResponse&gt;
   */
  public CompletableFuture<SecurityAgentGuidanceResponse> createSecurityAgentGuidanceAsync(
      SecurityAgentGuidanceCreateRequest body) {
    return createSecurityAgentGuidanceWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a Bits Security Analyst guidance entry (playbook or standard operating procedure).
   * <code>content</code> is capped at 30,000 Unicode characters, <code>name</code> is capped at 200
   * bytes and must be unique within the organization, and <code>tags</code> accepts at most 20
   * <code>key:value</code> or <code>key:*</code> scopes (60 bytes each), stored in lowercase. An
   * organization can have at most 5 enabled unscoped (empty <code>tags</code>) guidance entries;
   * creating another returns <code>409 Conflict</code>.
   *
   * <p><strong>Note</strong>: Bits Security Analyst uses guidance entries during investigations
   * only when playbooks are enabled for your organization. To enable playbooks, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param body Guidance entry to create. (required)
   * @return ApiResponse&lt;SecurityAgentGuidanceResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentGuidanceResponse> createSecurityAgentGuidanceWithHttpInfo(
      SecurityAgentGuidanceCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createSecurityAgentGuidance");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/guidance";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.createSecurityAgentGuidance",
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
        new GenericType<SecurityAgentGuidanceResponse>() {});
  }

  /**
   * Create guidance.
   *
   * <p>See {@link #createSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param body Guidance entry to create. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGuidanceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>>
      createSecurityAgentGuidanceWithHttpInfoAsync(SecurityAgentGuidanceCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createSecurityAgentGuidance"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/guidance";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.createSecurityAgentGuidance",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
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
        new GenericType<SecurityAgentGuidanceResponse>() {});
  }

  /**
   * Create situational knowledge.
   *
   * <p>See {@link #createSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param body Situational knowledge entry to create. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse createSecurityAgentSituationalKnowledge(
      SecurityAgentSituationalKnowledgeCreateRequest body) throws ApiException {
    return createSecurityAgentSituationalKnowledgeWithHttpInfo(body).getData();
  }

  /**
   * Create situational knowledge.
   *
   * <p>See {@link #createSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param body Situational knowledge entry to create. (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeResponse>
      createSecurityAgentSituationalKnowledgeAsync(
          SecurityAgentSituationalKnowledgeCreateRequest body) {
    return createSecurityAgentSituationalKnowledgeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a situational knowledge entry for Bits Security Analyst. Length limits are measured in
   * <code>UTF-8</code> bytes: <code>content</code> up to 1,000 bytes, <code>title</code> up to 200
   * bytes, at most 20 tags (60 bytes each), and <code>applicable_datasource</code> up to 100 bytes.
   * Only <code>enabled</code> and <code>disabled</code> statuses are accepted on creation (defaults
   * to <code>enabled</code>).
   *
   * @param body Situational knowledge entry to create. (required)
   * @return ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentSituationalKnowledgeResponse>
      createSecurityAgentSituationalKnowledgeWithHttpInfo(
          SecurityAgentSituationalKnowledgeCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityAgentSituationalKnowledge";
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
              + " createSecurityAgentSituationalKnowledge");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/situational_knowledge";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.createSecurityAgentSituationalKnowledge",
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
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /**
   * Create situational knowledge.
   *
   * <p>See {@link #createSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param body Situational knowledge entry to create. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      createSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          SecurityAgentSituationalKnowledgeCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityAgentSituationalKnowledge"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/situational_knowledge";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.createSecurityAgentSituationalKnowledge",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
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
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /**
   * Delete guidance.
   *
   * <p>See {@link #deleteSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityAgentGuidance(String guidanceId) throws ApiException {
    deleteSecurityAgentGuidanceWithHttpInfo(guidanceId);
  }

  /**
   * Delete guidance.
   *
   * <p>See {@link #deleteSecurityAgentGuidanceWithHttpInfoAsync}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityAgentGuidanceAsync(String guidanceId) {
    return deleteSecurityAgentGuidanceWithHttpInfoAsync(guidanceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Soft-delete a Bits Security Analyst guidance entry by ID.
   *
   * <p><strong>Note</strong>: Bits Security Analyst uses guidance entries during investigations
   * only when playbooks are enabled for your organization. To enable playbooks, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param guidanceId UUID of the guidance entry. (required)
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
  public ApiResponse<Void> deleteSecurityAgentGuidanceWithHttpInfo(String guidanceId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'guidanceId' when calling deleteSecurityAgentGuidance");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.deleteSecurityAgentGuidance",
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
   * Delete guidance.
   *
   * <p>See {@link #deleteSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityAgentGuidanceWithHttpInfoAsync(
      String guidanceId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'guidanceId' when calling"
                  + " deleteSecurityAgentGuidance"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.deleteSecurityAgentGuidance",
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
   * Delete situational knowledge.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityAgentSituationalKnowledge(String knowledgeId) throws ApiException {
    deleteSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId);
  }

  /**
   * Delete situational knowledge.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityAgentSituationalKnowledgeAsync(String knowledgeId) {
    return deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync(knowledgeId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Soft-delete a situational knowledge entry by ID. Works on <code>enabled</code>, <code>disabled
   * </code>, and <code>pending_approval</code> entries (rejecting AI-suggested memories).
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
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
  public ApiResponse<Void> deleteSecurityAgentSituationalKnowledgeWithHttpInfo(String knowledgeId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'knowledgeId' when calling"
              + " deleteSecurityAgentSituationalKnowledge");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.deleteSecurityAgentSituationalKnowledge",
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
   * Delete situational knowledge.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync(String knowledgeId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'knowledgeId' when calling"
                  + " deleteSecurityAgentSituationalKnowledge"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.deleteSecurityAgentSituationalKnowledge",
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
   * Get global knowledge.
   *
   * <p>See {@link #getSecurityAgentGlobalKnowledgeWithHttpInfo}.
   *
   * @return SecurityAgentGlobalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGlobalKnowledgeResponse getSecurityAgentGlobalKnowledge()
      throws ApiException {
    return getSecurityAgentGlobalKnowledgeWithHttpInfo().getData();
  }

  /**
   * Get global knowledge.
   *
   * <p>See {@link #getSecurityAgentGlobalKnowledgeWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentGlobalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentGlobalKnowledgeResponse>
      getSecurityAgentGlobalKnowledgeAsync() {
    return getSecurityAgentGlobalKnowledgeWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the organization's global knowledge document for Bits Security Analyst. An organization
   * that has never saved global knowledge returns an empty <code>content</code> string with <code>
   * version</code> set to <code>0</code>.
   *
   * @return ApiResponse&lt;SecurityAgentGlobalKnowledgeResponse&gt;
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
  public ApiResponse<SecurityAgentGlobalKnowledgeResponse>
      getSecurityAgentGlobalKnowledgeWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentGlobalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/global_knowledge";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentGlobalKnowledge",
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
        new GenericType<SecurityAgentGlobalKnowledgeResponse>() {});
  }

  /**
   * Get global knowledge.
   *
   * <p>See {@link #getSecurityAgentGlobalKnowledgeWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGlobalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>>
      getSecurityAgentGlobalKnowledgeWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentGlobalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/global_knowledge";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentGlobalKnowledge",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>> result =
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
        new GenericType<SecurityAgentGlobalKnowledgeResponse>() {});
  }

  /**
   * Get guidance.
   *
   * <p>See {@link #getSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return SecurityAgentGuidanceResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGuidanceResponse getSecurityAgentGuidance(String guidanceId)
      throws ApiException {
    return getSecurityAgentGuidanceWithHttpInfo(guidanceId).getData();
  }

  /**
   * Get guidance.
   *
   * <p>See {@link #getSecurityAgentGuidanceWithHttpInfoAsync}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return CompletableFuture&lt;SecurityAgentGuidanceResponse&gt;
   */
  public CompletableFuture<SecurityAgentGuidanceResponse> getSecurityAgentGuidanceAsync(
      String guidanceId) {
    return getSecurityAgentGuidanceWithHttpInfoAsync(guidanceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a single Bits Security Analyst guidance entry by its ID.
   *
   * <p><strong>Note</strong>: Bits Security Analyst uses guidance entries during investigations
   * only when playbooks are enabled for your organization. To enable playbooks, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return ApiResponse&lt;SecurityAgentGuidanceResponse&gt;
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
  public ApiResponse<SecurityAgentGuidanceResponse> getSecurityAgentGuidanceWithHttpInfo(
      String guidanceId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'guidanceId' when calling getSecurityAgentGuidance");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentGuidance",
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
        new GenericType<SecurityAgentGuidanceResponse>() {});
  }

  /**
   * Get guidance.
   *
   * <p>See {@link #getSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGuidanceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>>
      getSecurityAgentGuidanceWithHttpInfoAsync(String guidanceId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'guidanceId' when calling getSecurityAgentGuidance"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentGuidance",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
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
        new GenericType<SecurityAgentGuidanceResponse>() {});
  }

  /** Manage optional parameters to getSecurityAgentInvestigation. */
  public static class GetSecurityAgentInvestigationOptionalParameters {
    private List<SecurityAgentInvestigationField> fieldsInvestigations;

    /**
     * Set fieldsInvestigations.
     *
     * @param fieldsInvestigations Attributes to return, comma-separated. Defaults to all
     *     attributes. (optional)
     * @return GetSecurityAgentInvestigationOptionalParameters
     */
    public GetSecurityAgentInvestigationOptionalParameters fieldsInvestigations(
        List<SecurityAgentInvestigationField> fieldsInvestigations) {
      this.fieldsInvestigations = fieldsInvestigations;
      return this;
    }
  }

  /**
   * Get a Bits Security Analyst investigation.
   *
   * <p>See {@link #getSecurityAgentInvestigationWithHttpInfo}.
   *
   * @param investigationId The ID of the investigation, as returned by the list. (required)
   * @return SecurityAgentInvestigationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentInvestigationResponse getSecurityAgentInvestigation(String investigationId)
      throws ApiException {
    return getSecurityAgentInvestigationWithHttpInfo(
            investigationId, new GetSecurityAgentInvestigationOptionalParameters())
        .getData();
  }

  /**
   * Get a Bits Security Analyst investigation.
   *
   * <p>See {@link #getSecurityAgentInvestigationWithHttpInfoAsync}.
   *
   * @param investigationId The ID of the investigation, as returned by the list. (required)
   * @return CompletableFuture&lt;SecurityAgentInvestigationResponse&gt;
   */
  public CompletableFuture<SecurityAgentInvestigationResponse> getSecurityAgentInvestigationAsync(
      String investigationId) {
    return getSecurityAgentInvestigationWithHttpInfoAsync(
            investigationId, new GetSecurityAgentInvestigationOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Bits Security Analyst investigation.
   *
   * <p>See {@link #getSecurityAgentInvestigationWithHttpInfo}.
   *
   * @param investigationId The ID of the investigation, as returned by the list. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentInvestigationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentInvestigationResponse getSecurityAgentInvestigation(
      String investigationId, GetSecurityAgentInvestigationOptionalParameters parameters)
      throws ApiException {
    return getSecurityAgentInvestigationWithHttpInfo(investigationId, parameters).getData();
  }

  /**
   * Get a Bits Security Analyst investigation.
   *
   * <p>See {@link #getSecurityAgentInvestigationWithHttpInfoAsync}.
   *
   * @param investigationId The ID of the investigation, as returned by the list. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentInvestigationResponse&gt;
   */
  public CompletableFuture<SecurityAgentInvestigationResponse> getSecurityAgentInvestigationAsync(
      String investigationId, GetSecurityAgentInvestigationOptionalParameters parameters) {
    return getSecurityAgentInvestigationWithHttpInfoAsync(investigationId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Bits Security Analyst investigation by its ID, with its verdict, conclusion, evidence,
   * steps, and response suggestions. While the investigation is running, the response has a <code>
   * Retry-After</code> header.
   *
   * @param investigationId The ID of the investigation, as returned by the list. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentInvestigationResponse&gt;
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
  public ApiResponse<SecurityAgentInvestigationResponse> getSecurityAgentInvestigationWithHttpInfo(
      String investigationId, GetSecurityAgentInvestigationOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentInvestigation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'investigationId' is set
    if (investigationId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'investigationId' when calling"
              + " getSecurityAgentInvestigation");
    }
    List<SecurityAgentInvestigationField> fieldsInvestigations = parameters.fieldsInvestigations;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/investigations/{investigation_id}"
            .replaceAll(
                "\\{" + "investigation_id" + "\\}",
                apiClient.escapeString(investigationId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "fields[investigations]", fieldsInvestigations));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentInvestigation",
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
        new GenericType<SecurityAgentInvestigationResponse>() {});
  }

  /**
   * Get a Bits Security Analyst investigation.
   *
   * <p>See {@link #getSecurityAgentInvestigationWithHttpInfo}.
   *
   * @param investigationId The ID of the investigation, as returned by the list. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentInvestigationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentInvestigationResponse>>
      getSecurityAgentInvestigationWithHttpInfoAsync(
          String investigationId, GetSecurityAgentInvestigationOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentInvestigation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'investigationId' is set
    if (investigationId == null) {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'investigationId' when calling"
                  + " getSecurityAgentInvestigation"));
      return result;
    }
    List<SecurityAgentInvestigationField> fieldsInvestigations = parameters.fieldsInvestigations;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/investigations/{investigation_id}"
            .replaceAll(
                "\\{" + "investigation_id" + "\\}",
                apiClient.escapeString(investigationId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "fields[investigations]", fieldsInvestigations));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentInvestigation",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationResponse>> result =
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
        new GenericType<SecurityAgentInvestigationResponse>() {});
  }

  /**
   * Get the user outreach policy.
   *
   * <p>See {@link #getSecurityAgentOutreachPolicyWithHttpInfo}.
   *
   * @return SecurityAgentOutreachPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentOutreachPolicyResponse getSecurityAgentOutreachPolicy() throws ApiException {
    return getSecurityAgentOutreachPolicyWithHttpInfo().getData();
  }

  /**
   * Get the user outreach policy.
   *
   * <p>See {@link #getSecurityAgentOutreachPolicyWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentOutreachPolicyResponse&gt;
   */
  public CompletableFuture<SecurityAgentOutreachPolicyResponse>
      getSecurityAgentOutreachPolicyAsync() {
    return getSecurityAgentOutreachPolicyWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the organization's user outreach policy for Bits Security Analyst: the outreach mode, the
   * per-rule automation state, the allowed email domains that user outreach can be sent to, and,
   * for the caller, domains that could be allowed next.
   *
   * @return ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;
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
  public ApiResponse<SecurityAgentOutreachPolicyResponse>
      getSecurityAgentOutreachPolicyWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentOutreachPolicy";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/outreach_policy";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentOutreachPolicy",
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /**
   * Get the user outreach policy.
   *
   * <p>See {@link #getSecurityAgentOutreachPolicyWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>>
      getSecurityAgentOutreachPolicyWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentOutreachPolicy";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/outreach_policy";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentOutreachPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /**
   * Get situational knowledge.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse getSecurityAgentSituationalKnowledge(
      String knowledgeId) throws ApiException {
    return getSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId).getData();
  }

  /**
   * Get situational knowledge.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeResponse>
      getSecurityAgentSituationalKnowledgeAsync(String knowledgeId) {
    return getSecurityAgentSituationalKnowledgeWithHttpInfoAsync(knowledgeId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a single situational knowledge entry by its ID, including its current <code>version</code>
   * and <code>provenance</code>. If pending suggestions are not enabled for your organization, a
   * <code>pending_approval</code> entry returns <code>404 Not Found</code>.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;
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
  public ApiResponse<SecurityAgentSituationalKnowledgeResponse>
      getSecurityAgentSituationalKnowledgeWithHttpInfo(String knowledgeId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'knowledgeId' when calling"
              + " getSecurityAgentSituationalKnowledge");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentSituationalKnowledge",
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
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /**
   * Get situational knowledge.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      getSecurityAgentSituationalKnowledgeWithHttpInfoAsync(String knowledgeId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'knowledgeId' when calling"
                  + " getSecurityAgentSituationalKnowledge"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentSituationalKnowledge",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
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
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /** Manage optional parameters to listSecurityAgentGlobalKnowledgeVersions. */
  public static class ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters {
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-indexed page number. (optional, default to 0)
     * @return ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters
     */
    public ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of versions to return per page (between 1 and 50). (optional, default
     *     to 20)
     * @return ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters
     */
    public ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List global knowledge versions.
   *
   * <p>See {@link #listSecurityAgentGlobalKnowledgeVersionsWithHttpInfo}.
   *
   * @return SecurityAgentGlobalKnowledgeVersionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGlobalKnowledgeVersionsResponse listSecurityAgentGlobalKnowledgeVersions()
      throws ApiException {
    return listSecurityAgentGlobalKnowledgeVersionsWithHttpInfo(
            new ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters())
        .getData();
  }

  /**
   * List global knowledge versions.
   *
   * <p>See {@link #listSecurityAgentGlobalKnowledgeVersionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentGlobalKnowledgeVersionsResponse&gt;
   */
  public CompletableFuture<SecurityAgentGlobalKnowledgeVersionsResponse>
      listSecurityAgentGlobalKnowledgeVersionsAsync() {
    return listSecurityAgentGlobalKnowledgeVersionsWithHttpInfoAsync(
            new ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List global knowledge versions.
   *
   * <p>See {@link #listSecurityAgentGlobalKnowledgeVersionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentGlobalKnowledgeVersionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGlobalKnowledgeVersionsResponse listSecurityAgentGlobalKnowledgeVersions(
      ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters parameters) throws ApiException {
    return listSecurityAgentGlobalKnowledgeVersionsWithHttpInfo(parameters).getData();
  }

  /**
   * List global knowledge versions.
   *
   * <p>See {@link #listSecurityAgentGlobalKnowledgeVersionsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentGlobalKnowledgeVersionsResponse&gt;
   */
  public CompletableFuture<SecurityAgentGlobalKnowledgeVersionsResponse>
      listSecurityAgentGlobalKnowledgeVersionsAsync(
          ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters parameters) {
    return listSecurityAgentGlobalKnowledgeVersionsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the append-only version history of the organization's global knowledge document, ordered
   * newest first. <code>meta.page.total_filtered_count</code> is the total number of saved versions
   * across all pages.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentGlobalKnowledgeVersionsResponse&gt;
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
  public ApiResponse<SecurityAgentGlobalKnowledgeVersionsResponse>
      listSecurityAgentGlobalKnowledgeVersionsWithHttpInfo(
          ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentGlobalKnowledgeVersions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/global_knowledge/versions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentGlobalKnowledgeVersions",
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
        new GenericType<SecurityAgentGlobalKnowledgeVersionsResponse>() {});
  }

  /**
   * List global knowledge versions.
   *
   * <p>See {@link #listSecurityAgentGlobalKnowledgeVersionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityAgentGlobalKnowledgeVersionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeVersionsResponse>>
      listSecurityAgentGlobalKnowledgeVersionsWithHttpInfoAsync(
          ListSecurityAgentGlobalKnowledgeVersionsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentGlobalKnowledgeVersions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeVersionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/global_knowledge/versions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentGlobalKnowledgeVersions",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeVersionsResponse>> result =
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
        new GenericType<SecurityAgentGlobalKnowledgeVersionsResponse>() {});
  }

  /** Manage optional parameters to listSecurityAgentGuidance. */
  public static class ListSecurityAgentGuidanceOptionalParameters {
    private String filterStatus;
    private String filterTag;
    private String filterQuery;
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set filterStatus.
     *
     * @param filterStatus Filter guidance entries by status (<code>enabled</code> or <code>disabled
     *     </code>). (optional)
     * @return ListSecurityAgentGuidanceOptionalParameters
     */
    public ListSecurityAgentGuidanceOptionalParameters filterStatus(String filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set filterTag.
     *
     * @param filterTag Filter guidance entries scoped to the specified signal tag (<code>key:value
     *     </code> or <code>key:*</code>). (optional)
     * @return ListSecurityAgentGuidanceOptionalParameters
     */
    public ListSecurityAgentGuidanceOptionalParameters filterTag(String filterTag) {
      this.filterTag = filterTag;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Search query matched against guidance name and content (maximum 256
     *     bytes). (optional)
     * @return ListSecurityAgentGuidanceOptionalParameters
     */
    public ListSecurityAgentGuidanceOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-indexed page number. (optional, default to 0)
     * @return ListSecurityAgentGuidanceOptionalParameters
     */
    public ListSecurityAgentGuidanceOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of guidance entries per page (between 1 and 50). (optional, default to
     *     10)
     * @return ListSecurityAgentGuidanceOptionalParameters
     */
    public ListSecurityAgentGuidanceOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List guidance.
   *
   * <p>See {@link #listSecurityAgentGuidanceWithHttpInfo}.
   *
   * @return SecurityAgentGuidanceListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGuidanceListResponse listSecurityAgentGuidance() throws ApiException {
    return listSecurityAgentGuidanceWithHttpInfo(new ListSecurityAgentGuidanceOptionalParameters())
        .getData();
  }

  /**
   * List guidance.
   *
   * <p>See {@link #listSecurityAgentGuidanceWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentGuidanceListResponse&gt;
   */
  public CompletableFuture<SecurityAgentGuidanceListResponse> listSecurityAgentGuidanceAsync() {
    return listSecurityAgentGuidanceWithHttpInfoAsync(
            new ListSecurityAgentGuidanceOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List guidance.
   *
   * <p>See {@link #listSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentGuidanceListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGuidanceListResponse listSecurityAgentGuidance(
      ListSecurityAgentGuidanceOptionalParameters parameters) throws ApiException {
    return listSecurityAgentGuidanceWithHttpInfo(parameters).getData();
  }

  /**
   * List guidance.
   *
   * <p>See {@link #listSecurityAgentGuidanceWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentGuidanceListResponse&gt;
   */
  public CompletableFuture<SecurityAgentGuidanceListResponse> listSecurityAgentGuidanceAsync(
      ListSecurityAgentGuidanceOptionalParameters parameters) {
    return listSecurityAgentGuidanceWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Bits Security Analyst guidance entries (playbooks and standard operating procedures).
   * Supports filtering by status, tag, and full-text query, with zero-indexed offset pagination.
   * <code>meta.page.total_filtered_count</code> is the total number of matching guidance entries
   * across all pages.
   *
   * <p><strong>Note</strong>: Bits Security Analyst uses guidance entries during investigations
   * only when playbooks are enabled for your organization. To enable playbooks, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentGuidanceListResponse&gt;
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
  public ApiResponse<SecurityAgentGuidanceListResponse> listSecurityAgentGuidanceWithHttpInfo(
      ListSecurityAgentGuidanceOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String filterStatus = parameters.filterStatus;
    String filterTag = parameters.filterTag;
    String filterQuery = parameters.filterQuery;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/guidance";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tag]", filterTag));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentGuidance",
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
        new GenericType<SecurityAgentGuidanceListResponse>() {});
  }

  /**
   * List guidance.
   *
   * <p>See {@link #listSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGuidanceListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGuidanceListResponse>>
      listSecurityAgentGuidanceWithHttpInfoAsync(
          ListSecurityAgentGuidanceOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String filterStatus = parameters.filterStatus;
    String filterTag = parameters.filterTag;
    String filterQuery = parameters.filterQuery;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/guidance";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tag]", filterTag));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentGuidance",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceListResponse>> result =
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
        new GenericType<SecurityAgentGuidanceListResponse>() {});
  }

  /** Manage optional parameters to listSecurityAgentGuidanceVersions. */
  public static class ListSecurityAgentGuidanceVersionsOptionalParameters {
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-indexed page number. (optional, default to 0)
     * @return ListSecurityAgentGuidanceVersionsOptionalParameters
     */
    public ListSecurityAgentGuidanceVersionsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of versions per page (between 1 and 50). (optional, default to 20)
     * @return ListSecurityAgentGuidanceVersionsOptionalParameters
     */
    public ListSecurityAgentGuidanceVersionsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List guidance versions.
   *
   * <p>See {@link #listSecurityAgentGuidanceVersionsWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return SecurityAgentGuidanceVersionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGuidanceVersionsResponse listSecurityAgentGuidanceVersions(String guidanceId)
      throws ApiException {
    return listSecurityAgentGuidanceVersionsWithHttpInfo(
            guidanceId, new ListSecurityAgentGuidanceVersionsOptionalParameters())
        .getData();
  }

  /**
   * List guidance versions.
   *
   * <p>See {@link #listSecurityAgentGuidanceVersionsWithHttpInfoAsync}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @return CompletableFuture&lt;SecurityAgentGuidanceVersionsResponse&gt;
   */
  public CompletableFuture<SecurityAgentGuidanceVersionsResponse>
      listSecurityAgentGuidanceVersionsAsync(String guidanceId) {
    return listSecurityAgentGuidanceVersionsWithHttpInfoAsync(
            guidanceId, new ListSecurityAgentGuidanceVersionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List guidance versions.
   *
   * <p>See {@link #listSecurityAgentGuidanceVersionsWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentGuidanceVersionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGuidanceVersionsResponse listSecurityAgentGuidanceVersions(
      String guidanceId, ListSecurityAgentGuidanceVersionsOptionalParameters parameters)
      throws ApiException {
    return listSecurityAgentGuidanceVersionsWithHttpInfo(guidanceId, parameters).getData();
  }

  /**
   * List guidance versions.
   *
   * <p>See {@link #listSecurityAgentGuidanceVersionsWithHttpInfoAsync}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentGuidanceVersionsResponse&gt;
   */
  public CompletableFuture<SecurityAgentGuidanceVersionsResponse>
      listSecurityAgentGuidanceVersionsAsync(
          String guidanceId, ListSecurityAgentGuidanceVersionsOptionalParameters parameters) {
    return listSecurityAgentGuidanceVersionsWithHttpInfoAsync(guidanceId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the append-only version history of a Bits Security Analyst guidance entry, ordered newest
   * first. <code>meta.page.total_filtered_count</code> is the total number of versions across all
   * pages.
   *
   * <p><strong>Note</strong>: Bits Security Analyst uses guidance entries during investigations
   * only when playbooks are enabled for your organization. To enable playbooks, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentGuidanceVersionsResponse&gt;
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
  public ApiResponse<SecurityAgentGuidanceVersionsResponse>
      listSecurityAgentGuidanceVersionsWithHttpInfo(
          String guidanceId, ListSecurityAgentGuidanceVersionsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentGuidanceVersions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'guidanceId' when calling"
              + " listSecurityAgentGuidanceVersions");
    }
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}/versions"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentGuidanceVersions",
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
        new GenericType<SecurityAgentGuidanceVersionsResponse>() {});
  }

  /**
   * List guidance versions.
   *
   * <p>See {@link #listSecurityAgentGuidanceVersionsWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGuidanceVersionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGuidanceVersionsResponse>>
      listSecurityAgentGuidanceVersionsWithHttpInfoAsync(
          String guidanceId, ListSecurityAgentGuidanceVersionsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentGuidanceVersions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceVersionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceVersionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'guidanceId' when calling"
                  + " listSecurityAgentGuidanceVersions"));
      return result;
    }
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}/versions"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentGuidanceVersions",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceVersionsResponse>> result =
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
        new GenericType<SecurityAgentGuidanceVersionsResponse>() {});
  }

  /** Manage optional parameters to listSecurityAgentInvestigations. */
  public static class ListSecurityAgentInvestigationsOptionalParameters {
    private String filterSignalId;
    private String filterTitle;
    private String filterFrom;
    private String filterTo;
    private String filterVerdict;
    private String filterState;
    private String filterRuleId;
    private String filterRuleType;
    private String filterSignalSeverity;
    private String filterSignalSource;
    private String filterTags;
    private String filterEntity;
    private String sort;
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set filterSignalId.
     *
     * @param filterSignalId List every investigation of this signal, newest first. Accepts the
     *     signal ID in its V1 form, which starts with <code>AQ</code>, or in its longer V3 form,
     *     which starts with <code>Aw</code>. Investigations carry the V1 form, so their <code>
     *     signal_id</code> can differ from the ID you pass. Can't be combined with other filters or
     *     with <code>sort</code>. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterSignalId(String filterSignalId) {
      this.filterSignalId = filterSignalId;
      return this;
    }

    /**
     * Set filterTitle.
     *
     * @param filterTitle Only investigations whose signal title contains this text,
     *     case-insensitive. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterTitle(String filterTitle) {
      this.filterTitle = filterTitle;
      return this;
    }

    /**
     * Set filterFrom.
     *
     * @param filterFrom Only investigations last updated at or after this time, as RFC 3339 or
     *     milliseconds since the epoch. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterFrom(String filterFrom) {
      this.filterFrom = filterFrom;
      return this;
    }

    /**
     * Set filterTo.
     *
     * @param filterTo Only investigations last updated at or before this time, as RFC 3339 or
     *     milliseconds since the epoch. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterTo(String filterTo) {
      this.filterTo = filterTo;
      return this;
    }

    /**
     * Set filterVerdict.
     *
     * @param filterVerdict Only investigations with one of these verdicts: <code>benign</code>,
     *     <code>suspicious</code>, or <code>malicious</code>. Comma-separated values; an
     *     investigation matches any of them. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterVerdict(String filterVerdict) {
      this.filterVerdict = filterVerdict;
      return this;
    }

    /**
     * Set filterState.
     *
     * @param filterState Only investigations in one of these states: <code>investigating</code> or
     *     <code>completed</code>. Investigations reported as <code>failed</code> match <code>
     *     investigating</code>. Comma-separated values; an investigation matches any of them.
     *     (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterState(String filterState) {
      this.filterState = filterState;
      return this;
    }

    /**
     * Set filterRuleId.
     *
     * @param filterRuleId Only investigations of signals from one of these detection rule IDs.
     *     Comma-separated values; an investigation matches any of them. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterRuleId(String filterRuleId) {
      this.filterRuleId = filterRuleId;
      return this;
    }

    /**
     * Set filterRuleType.
     *
     * @param filterRuleType Only investigations of signals from detection rules of one of these
     *     types, as returned by the count with <code>field=rule_type</code>. Comma-separated
     *     values; an investigation matches any of them. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterRuleType(String filterRuleType) {
      this.filterRuleType = filterRuleType;
      return this;
    }

    /**
     * Set filterSignalSeverity.
     *
     * @param filterSignalSeverity Only investigations of signals with one of these severities:
     *     <code>info</code>, <code>low</code>, <code>medium</code>, <code>high</code>, or <code>
     *     critical</code>. Comma-separated values; an investigation matches any of them. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterSignalSeverity(
        String filterSignalSeverity) {
      this.filterSignalSeverity = filterSignalSeverity;
      return this;
    }

    /**
     * Set filterSignalSource.
     *
     * @param filterSignalSource Only investigations of signals from one of these sources, as
     *     returned by the count with <code>field=signal_source</code>. Comma-separated values; an
     *     investigation matches any of them. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterSignalSource(
        String filterSignalSource) {
      this.filterSignalSource = filterSignalSource;
      return this;
    }

    /**
     * Set filterTags.
     *
     * @param filterTags Only investigations whose signal has all of these tags, written <code>
     *     key:value</code>. Comma-separated values; an investigation must have every one of them.
     *     (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterTags(String filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set filterEntity.
     *
     * @param filterEntity Only investigations whose signal has all of these entities. Write each
     *     entity as <code>attribute:value</code>, matching the values returned by the count
     *     endpoint with <code>field=entity</code>. Comma-separated values; an investigation must
     *     have every one of them. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters filterEntity(String filterEntity) {
      this.filterEntity = filterEntity;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort field, prefixed with <code>-</code> for descending: <code>updated_at</code>,
     *     <code>severity</code>, <code>verdict</code>, <code>rule_id</code>, or <code>signal_title
     *     </code>. Defaults to <code>-updated_at</code>. <code>verdict</code> sorts by severity (
     *     <code>benign</code>, <code>suspicious</code>, <code>malicious</code>), so <code>-verdict
     *     </code> puts <code>malicious</code> first. (optional)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Page number, starting at 1. (optional, default to 1)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of investigations per page. (optional, default to 25)
     * @return ListSecurityAgentInvestigationsOptionalParameters
     */
    public ListSecurityAgentInvestigationsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List Bits Security Analyst investigations.
   *
   * <p>See {@link #listSecurityAgentInvestigationsWithHttpInfo}.
   *
   * @return SecurityAgentInvestigationsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentInvestigationsListResponse listSecurityAgentInvestigations()
      throws ApiException {
    return listSecurityAgentInvestigationsWithHttpInfo(
            new ListSecurityAgentInvestigationsOptionalParameters())
        .getData();
  }

  /**
   * List Bits Security Analyst investigations.
   *
   * <p>See {@link #listSecurityAgentInvestigationsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentInvestigationsListResponse&gt;
   */
  public CompletableFuture<SecurityAgentInvestigationsListResponse>
      listSecurityAgentInvestigationsAsync() {
    return listSecurityAgentInvestigationsWithHttpInfoAsync(
            new ListSecurityAgentInvestigationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Bits Security Analyst investigations.
   *
   * <p>See {@link #listSecurityAgentInvestigationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentInvestigationsListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentInvestigationsListResponse listSecurityAgentInvestigations(
      ListSecurityAgentInvestigationsOptionalParameters parameters) throws ApiException {
    return listSecurityAgentInvestigationsWithHttpInfo(parameters).getData();
  }

  /**
   * List Bits Security Analyst investigations.
   *
   * <p>See {@link #listSecurityAgentInvestigationsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentInvestigationsListResponse&gt;
   */
  public CompletableFuture<SecurityAgentInvestigationsListResponse>
      listSecurityAgentInvestigationsAsync(
          ListSecurityAgentInvestigationsOptionalParameters parameters) {
    return listSecurityAgentInvestigationsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Bits Security Analyst investigations.
   *
   * <p>Without <code>filter[signal_id]</code>, returns the latest investigation of each signal,
   * filtered, sorted, and paginated. With <code>filter[signal_id]</code>, returns every
   * investigation of that signal, newest first. When the signal has no investigation, the first
   * page carries <code>meta.reason</code>, which says why.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentInvestigationsListResponse&gt;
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
  public ApiResponse<SecurityAgentInvestigationsListResponse>
      listSecurityAgentInvestigationsWithHttpInfo(
          ListSecurityAgentInvestigationsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentInvestigations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String filterSignalId = parameters.filterSignalId;
    String filterTitle = parameters.filterTitle;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    String filterVerdict = parameters.filterVerdict;
    String filterState = parameters.filterState;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleType = parameters.filterRuleType;
    String filterSignalSeverity = parameters.filterSignalSeverity;
    String filterSignalSource = parameters.filterSignalSource;
    String filterTags = parameters.filterTags;
    String filterEntity = parameters.filterEntity;
    String sort = parameters.sort;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/investigations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[signal_id]", filterSignalId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[title]", filterTitle));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[verdict]", filterVerdict));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[state]", filterState));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_id]", filterRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_type]", filterRuleType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_severity]", filterSignalSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_source]", filterSignalSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[entity]", filterEntity));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentInvestigations",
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
        new GenericType<SecurityAgentInvestigationsListResponse>() {});
  }

  /**
   * List Bits Security Analyst investigations.
   *
   * <p>See {@link #listSecurityAgentInvestigationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentInvestigationsListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentInvestigationsListResponse>>
      listSecurityAgentInvestigationsWithHttpInfoAsync(
          ListSecurityAgentInvestigationsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentInvestigations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationsListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String filterSignalId = parameters.filterSignalId;
    String filterTitle = parameters.filterTitle;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    String filterVerdict = parameters.filterVerdict;
    String filterState = parameters.filterState;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleType = parameters.filterRuleType;
    String filterSignalSeverity = parameters.filterSignalSeverity;
    String filterSignalSource = parameters.filterSignalSource;
    String filterTags = parameters.filterTags;
    String filterEntity = parameters.filterEntity;
    String sort = parameters.sort;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/investigations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[signal_id]", filterSignalId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[title]", filterTitle));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[verdict]", filterVerdict));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[state]", filterState));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_id]", filterRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule_type]", filterRuleType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_severity]", filterSignalSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[signal_source]", filterSignalSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[entity]", filterEntity));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentInvestigations",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationsListResponse>> result =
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
        new GenericType<SecurityAgentInvestigationsListResponse>() {});
  }

  /** Manage optional parameters to listSecurityAgentSituationalKnowledge. */
  public static class ListSecurityAgentSituationalKnowledgeOptionalParameters {
    private String filterStatus;
    private String filterTag;
    private String filterQuery;
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set filterStatus.
     *
     * @param filterStatus Filter entries by status (<code>enabled</code>, <code>disabled</code>, or
     *     <code>pending_approval</code>). Comma-separated values match any listed status.
     *     (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterStatus(
        String filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set filterTag.
     *
     * @param filterTag Filter entries that include the specified tag. Searches at most 1,000
     *     entries; a broader search returns <code>400 Bad Request</code>. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterTag(String filterTag) {
      this.filterTag = filterTag;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Full-text search query across title and content (maximum 256 bytes).
     *     (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-indexed page number. (optional, default to 0)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of situational knowledge entries per page (between 1 and 50).
     *     (optional, default to 10)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List situational knowledge.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @return SecurityAgentSituationalKnowledgeListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeListResponse listSecurityAgentSituationalKnowledge()
      throws ApiException {
    return listSecurityAgentSituationalKnowledgeWithHttpInfo(
            new ListSecurityAgentSituationalKnowledgeOptionalParameters())
        .getData();
  }

  /**
   * List situational knowledge.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeListResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeListResponse>
      listSecurityAgentSituationalKnowledgeAsync() {
    return listSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
            new ListSecurityAgentSituationalKnowledgeOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List situational knowledge.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentSituationalKnowledgeListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeListResponse listSecurityAgentSituationalKnowledge(
      ListSecurityAgentSituationalKnowledgeOptionalParameters parameters) throws ApiException {
    return listSecurityAgentSituationalKnowledgeWithHttpInfo(parameters).getData();
  }

  /**
   * List situational knowledge.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeListResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeListResponse>
      listSecurityAgentSituationalKnowledgeAsync(
          ListSecurityAgentSituationalKnowledgeOptionalParameters parameters) {
    return listSecurityAgentSituationalKnowledgeWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List situational knowledge entries and AI-suggested memories for Bits Security Analyst.
   * Supports filtering by status, tag, and full-text query, with zero-indexed offset pagination.
   * <code>meta.page.total_filtered_count</code> is the total number of matching entries across all
   * pages. <code>filter[tag]</code> searches at most 1,000 entries and returns <code>
   * 400 Bad Request</code> when more would need to be searched; narrow the request with <code>
   * filter[query]</code> or <code>filter[status]</code>. If pending suggestions are not enabled for
   * your organization, the list omits <code>pending_approval</code> entries and does not count
   * them.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentSituationalKnowledgeListResponse&gt;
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
  public ApiResponse<SecurityAgentSituationalKnowledgeListResponse>
      listSecurityAgentSituationalKnowledgeWithHttpInfo(
          ListSecurityAgentSituationalKnowledgeOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String filterStatus = parameters.filterStatus;
    String filterTag = parameters.filterTag;
    String filterQuery = parameters.filterQuery;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/situational_knowledge";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tag]", filterTag));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentSituationalKnowledge",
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
        new GenericType<SecurityAgentSituationalKnowledgeListResponse>() {});
  }

  /**
   * List situational knowledge.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeListResponse>>
      listSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          ListSecurityAgentSituationalKnowledgeOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String filterStatus = parameters.filterStatus;
    String filterTag = parameters.filterTag;
    String filterQuery = parameters.filterQuery;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/situational_knowledge";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tag]", filterTag));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentSituationalKnowledge",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeListResponse>> result =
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
        new GenericType<SecurityAgentSituationalKnowledgeListResponse>() {});
  }

  /** Manage optional parameters to listSecurityAgentSituationalKnowledgeVersions. */
  public static class ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters {
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-indexed page number. (optional, default to 0)
     * @return ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters pageNumber(
        Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of versions per page (between 1 and 50). (optional, default to 20)
     * @return ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List situational knowledge versions.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeVersionsWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return SecurityAgentSituationalKnowledgeVersionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeVersionsResponse
      listSecurityAgentSituationalKnowledgeVersions(String knowledgeId) throws ApiException {
    return listSecurityAgentSituationalKnowledgeVersionsWithHttpInfo(
            knowledgeId, new ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters())
        .getData();
  }

  /**
   * List situational knowledge versions.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeVersionsWithHttpInfoAsync}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeVersionsResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeVersionsResponse>
      listSecurityAgentSituationalKnowledgeVersionsAsync(String knowledgeId) {
    return listSecurityAgentSituationalKnowledgeVersionsWithHttpInfoAsync(
            knowledgeId, new ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List situational knowledge versions.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeVersionsWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentSituationalKnowledgeVersionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeVersionsResponse
      listSecurityAgentSituationalKnowledgeVersions(
          String knowledgeId,
          ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters parameters)
          throws ApiException {
    return listSecurityAgentSituationalKnowledgeVersionsWithHttpInfo(knowledgeId, parameters)
        .getData();
  }

  /**
   * List situational knowledge versions.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeVersionsWithHttpInfoAsync}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeVersionsResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeVersionsResponse>
      listSecurityAgentSituationalKnowledgeVersionsAsync(
          String knowledgeId,
          ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters parameters) {
    return listSecurityAgentSituationalKnowledgeVersionsWithHttpInfoAsync(knowledgeId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the append-only version history of a situational knowledge entry, ordered newest first.
   * <code>meta.page.total_filtered_count</code> is the total number of versions across all pages.
   * If pending suggestions are not enabled for your organization, a <code>pending_approval</code>
   * entry returns <code>404 Not Found</code>.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentSituationalKnowledgeVersionsResponse&gt;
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
  public ApiResponse<SecurityAgentSituationalKnowledgeVersionsResponse>
      listSecurityAgentSituationalKnowledgeVersionsWithHttpInfo(
          String knowledgeId,
          ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentSituationalKnowledgeVersions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'knowledgeId' when calling"
              + " listSecurityAgentSituationalKnowledgeVersions");
    }
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}/versions"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentSituationalKnowledgeVersions",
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
        new GenericType<SecurityAgentSituationalKnowledgeVersionsResponse>() {});
  }

  /**
   * List situational knowledge versions.
   *
   * <p>See {@link #listSecurityAgentSituationalKnowledgeVersionsWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeVersionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeVersionsResponse>>
      listSecurityAgentSituationalKnowledgeVersionsWithHttpInfoAsync(
          String knowledgeId,
          ListSecurityAgentSituationalKnowledgeVersionsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentSituationalKnowledgeVersions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeVersionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeVersionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'knowledgeId' when calling"
                  + " listSecurityAgentSituationalKnowledgeVersions"));
      return result;
    }
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}/versions"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentSituationalKnowledgeVersions",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeVersionsResponse>> result =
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
        new GenericType<SecurityAgentSituationalKnowledgeVersionsResponse>() {});
  }

  /**
   * Remove an allowed outreach domain.
   *
   * <p>See {@link #removeSecurityAgentOutreachPolicyDomainWithHttpInfo}.
   *
   * @param domain The allowed email domain to remove, for example <code>example.com</code>.
   *     Case-insensitive. (required)
   * @return SecurityAgentOutreachPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentOutreachPolicyResponse removeSecurityAgentOutreachPolicyDomain(String domain)
      throws ApiException {
    return removeSecurityAgentOutreachPolicyDomainWithHttpInfo(domain).getData();
  }

  /**
   * Remove an allowed outreach domain.
   *
   * <p>See {@link #removeSecurityAgentOutreachPolicyDomainWithHttpInfoAsync}.
   *
   * @param domain The allowed email domain to remove, for example <code>example.com</code>.
   *     Case-insensitive. (required)
   * @return CompletableFuture&lt;SecurityAgentOutreachPolicyResponse&gt;
   */
  public CompletableFuture<SecurityAgentOutreachPolicyResponse>
      removeSecurityAgentOutreachPolicyDomainAsync(String domain) {
    return removeSecurityAgentOutreachPolicyDomainWithHttpInfoAsync(domain)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Remove one allowed email domain, by its name.
   *
   * @param domain The allowed email domain to remove, for example <code>example.com</code>.
   *     Case-insensitive. (required)
   * @return ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentOutreachPolicyResponse>
      removeSecurityAgentOutreachPolicyDomainWithHttpInfo(String domain) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "removeSecurityAgentOutreachPolicyDomain";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'domain' is set
    if (domain == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'domain' when calling"
              + " removeSecurityAgentOutreachPolicyDomain");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/outreach_policy/allowed_domains/{domain}"
            .replaceAll("\\{" + "domain" + "\\}", apiClient.escapeString(domain.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.removeSecurityAgentOutreachPolicyDomain",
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /**
   * Remove an allowed outreach domain.
   *
   * <p>See {@link #removeSecurityAgentOutreachPolicyDomainWithHttpInfo}.
   *
   * @param domain The allowed email domain to remove, for example <code>example.com</code>.
   *     Case-insensitive. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>>
      removeSecurityAgentOutreachPolicyDomainWithHttpInfoAsync(String domain) {
    // Check if unstable operation is enabled
    String operationId = "removeSecurityAgentOutreachPolicyDomain";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'domain' is set
    if (domain == null) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'domain' when calling"
                  + " removeSecurityAgentOutreachPolicyDomain"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/outreach_policy/allowed_domains/{domain}"
            .replaceAll("\\{" + "domain" + "\\}", apiClient.escapeString(domain.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.removeSecurityAgentOutreachPolicyDomain",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /**
   * Update global knowledge.
   *
   * <p>See {@link #updateSecurityAgentGlobalKnowledgeWithHttpInfo}.
   *
   * @param body The new global knowledge content. (required)
   * @return SecurityAgentGlobalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGlobalKnowledgeResponse updateSecurityAgentGlobalKnowledge(
      SecurityAgentGlobalKnowledgeUpdateRequest body) throws ApiException {
    return updateSecurityAgentGlobalKnowledgeWithHttpInfo(body).getData();
  }

  /**
   * Update global knowledge.
   *
   * <p>See {@link #updateSecurityAgentGlobalKnowledgeWithHttpInfoAsync}.
   *
   * @param body The new global knowledge content. (required)
   * @return CompletableFuture&lt;SecurityAgentGlobalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentGlobalKnowledgeResponse>
      updateSecurityAgentGlobalKnowledgeAsync(SecurityAgentGlobalKnowledgeUpdateRequest body) {
    return updateSecurityAgentGlobalKnowledgeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the organization's global knowledge document for Bits Security Analyst by appending a
   * new version. The <code>content</code> field is capped at 10,000 bytes (<code>UTF-8</code> byte
   * length). Passing an empty string clears the document.
   *
   * @param body The new global knowledge content. (required)
   * @return ApiResponse&lt;SecurityAgentGlobalKnowledgeResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentGlobalKnowledgeResponse>
      updateSecurityAgentGlobalKnowledgeWithHttpInfo(SecurityAgentGlobalKnowledgeUpdateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentGlobalKnowledge";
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
          "Missing the required parameter 'body' when calling updateSecurityAgentGlobalKnowledge");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/global_knowledge";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentGlobalKnowledge",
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
        new GenericType<SecurityAgentGlobalKnowledgeResponse>() {});
  }

  /**
   * Update global knowledge.
   *
   * <p>See {@link #updateSecurityAgentGlobalKnowledgeWithHttpInfo}.
   *
   * @param body The new global knowledge content. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGlobalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>>
      updateSecurityAgentGlobalKnowledgeWithHttpInfoAsync(
          SecurityAgentGlobalKnowledgeUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentGlobalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentGlobalKnowledge"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/global_knowledge";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentGlobalKnowledge",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>> result =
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
        new GenericType<SecurityAgentGlobalKnowledgeResponse>() {});
  }

  /**
   * Update guidance.
   *
   * <p>See {@link #updateSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param body Fields to update on the guidance entry. (required)
   * @return SecurityAgentGuidanceResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGuidanceResponse updateSecurityAgentGuidance(
      String guidanceId, SecurityAgentGuidanceUpdateRequest body) throws ApiException {
    return updateSecurityAgentGuidanceWithHttpInfo(guidanceId, body).getData();
  }

  /**
   * Update guidance.
   *
   * <p>See {@link #updateSecurityAgentGuidanceWithHttpInfoAsync}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param body Fields to update on the guidance entry. (required)
   * @return CompletableFuture&lt;SecurityAgentGuidanceResponse&gt;
   */
  public CompletableFuture<SecurityAgentGuidanceResponse> updateSecurityAgentGuidanceAsync(
      String guidanceId, SecurityAgentGuidanceUpdateRequest body) {
    return updateSecurityAgentGuidanceWithHttpInfoAsync(guidanceId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an existing Bits Security Analyst guidance entry by appending a new version. Provide
   * <code>expected_version</code> for optimistic concurrency control; a mismatch returns <code>
   * 409 Conflict</code>.
   *
   * <p><strong>Note</strong>: Bits Security Analyst uses guidance entries during investigations
   * only when playbooks are enabled for your organization. To enable playbooks, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param body Fields to update on the guidance entry. (required)
   * @return ApiResponse&lt;SecurityAgentGuidanceResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentGuidanceResponse> updateSecurityAgentGuidanceWithHttpInfo(
      String guidanceId, SecurityAgentGuidanceUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'guidanceId' when calling updateSecurityAgentGuidance");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateSecurityAgentGuidance");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentGuidance",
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
        new GenericType<SecurityAgentGuidanceResponse>() {});
  }

  /**
   * Update guidance.
   *
   * <p>See {@link #updateSecurityAgentGuidanceWithHttpInfo}.
   *
   * @param guidanceId UUID of the guidance entry. (required)
   * @param body Fields to update on the guidance entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGuidanceResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>>
      updateSecurityAgentGuidanceWithHttpInfoAsync(
          String guidanceId, SecurityAgentGuidanceUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentGuidance";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'guidanceId' is set
    if (guidanceId == null) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'guidanceId' when calling"
                  + " updateSecurityAgentGuidance"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateSecurityAgentGuidance"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/guidance/{guidance_id}"
            .replaceAll(
                "\\{" + "guidance_id" + "\\}", apiClient.escapeString(guidanceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentGuidance",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentGuidanceResponse>> result =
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
        new GenericType<SecurityAgentGuidanceResponse>() {});
  }

  /**
   * Update the outreach mode.
   *
   * <p>See {@link #updateSecurityAgentOutreachModeWithHttpInfo}.
   *
   * @param body The new outreach mode. (required)
   * @return SecurityAgentOutreachModeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentOutreachModeResponse updateSecurityAgentOutreachMode(
      SecurityAgentOutreachModeUpdateRequest body) throws ApiException {
    return updateSecurityAgentOutreachModeWithHttpInfo(body).getData();
  }

  /**
   * Update the outreach mode.
   *
   * <p>See {@link #updateSecurityAgentOutreachModeWithHttpInfoAsync}.
   *
   * @param body The new outreach mode. (required)
   * @return CompletableFuture&lt;SecurityAgentOutreachModeResponse&gt;
   */
  public CompletableFuture<SecurityAgentOutreachModeResponse> updateSecurityAgentOutreachModeAsync(
      SecurityAgentOutreachModeUpdateRequest body) {
    return updateSecurityAgentOutreachModeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the organization's outreach mode: <code>off</code> (no user outreach), <code>manual</code>
   * (outreach is only sent when an analyst triggers it), or <code>automated</code> (rules with
   * outreach enabled auto-send automated interviews to users whose email domain is allowed).
   *
   * @param body The new outreach mode. (required)
   * @return ApiResponse&lt;SecurityAgentOutreachModeResponse&gt;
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
  public ApiResponse<SecurityAgentOutreachModeResponse> updateSecurityAgentOutreachModeWithHttpInfo(
      SecurityAgentOutreachModeUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentOutreachMode";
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
          "Missing the required parameter 'body' when calling updateSecurityAgentOutreachMode");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/outreach_policy";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentOutreachMode",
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
        new GenericType<SecurityAgentOutreachModeResponse>() {});
  }

  /**
   * Update the outreach mode.
   *
   * <p>See {@link #updateSecurityAgentOutreachModeWithHttpInfo}.
   *
   * @param body The new outreach mode. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentOutreachModeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentOutreachModeResponse>>
      updateSecurityAgentOutreachModeWithHttpInfoAsync(
          SecurityAgentOutreachModeUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentOutreachMode";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentOutreachModeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachModeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentOutreachMode"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/outreach_policy";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentOutreachMode",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachModeResponse>> result =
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
        new GenericType<SecurityAgentOutreachModeResponse>() {});
  }

  /**
   * Update outreach policy rules.
   *
   * <p>See {@link #updateSecurityAgentOutreachPolicyRulesWithHttpInfo}.
   *
   * @param body The rules to upsert. (required)
   * @return SecurityAgentOutreachPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentOutreachPolicyResponse updateSecurityAgentOutreachPolicyRules(
      SecurityAgentOutreachRulesUpdateRequest body) throws ApiException {
    return updateSecurityAgentOutreachPolicyRulesWithHttpInfo(body).getData();
  }

  /**
   * Update outreach policy rules.
   *
   * <p>See {@link #updateSecurityAgentOutreachPolicyRulesWithHttpInfoAsync}.
   *
   * @param body The rules to upsert. (required)
   * @return CompletableFuture&lt;SecurityAgentOutreachPolicyResponse&gt;
   */
  public CompletableFuture<SecurityAgentOutreachPolicyResponse>
      updateSecurityAgentOutreachPolicyRulesAsync(SecurityAgentOutreachRulesUpdateRequest body) {
    return updateSecurityAgentOutreachPolicyRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Upsert the outreach automation state of detection rules. Each rule in the request gets the
   * given state; rules not in the request keep their state. A rule with <code>is_enabled: true
   * </code> auto-sends automated interviews in <code>automated</code> mode.
   *
   * @param body The rules to upsert. (required)
   * @return ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentOutreachPolicyResponse>
      updateSecurityAgentOutreachPolicyRulesWithHttpInfo(
          SecurityAgentOutreachRulesUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentOutreachPolicyRules";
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
              + " updateSecurityAgentOutreachPolicyRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/outreach_policy/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentOutreachPolicyRules",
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /**
   * Update outreach policy rules.
   *
   * <p>See {@link #updateSecurityAgentOutreachPolicyRulesWithHttpInfo}.
   *
   * @param body The rules to upsert. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentOutreachPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>>
      updateSecurityAgentOutreachPolicyRulesWithHttpInfoAsync(
          SecurityAgentOutreachRulesUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentOutreachPolicyRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentOutreachPolicyRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/outreach_policy/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentOutreachPolicyRules",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentOutreachPolicyResponse>> result =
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
        new GenericType<SecurityAgentOutreachPolicyResponse>() {});
  }

  /**
   * Update situational knowledge.
   *
   * <p>See {@link #updateSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param body Fields to update on the situational knowledge entry. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse updateSecurityAgentSituationalKnowledge(
      String knowledgeId, SecurityAgentSituationalKnowledgeUpdateRequest body) throws ApiException {
    return updateSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId, body).getData();
  }

  /**
   * Update situational knowledge.
   *
   * <p>See {@link #updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param body Fields to update on the situational knowledge entry. (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeResponse>
      updateSecurityAgentSituationalKnowledgeAsync(
          String knowledgeId, SecurityAgentSituationalKnowledgeUpdateRequest body) {
    return updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync(knowledgeId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update an existing situational knowledge entry by appending a new version. Setting <code>status
   * </code> to <code>enabled</code> on a <code>pending_approval</code> entry approves the
   * AI-suggested memory; approving requires <code>expected_version</code>, and an approval without
   * it returns <code>400 Bad Request</code>. Provide <code>expected_version</code> for optimistic
   * concurrency control; a mismatch returns <code>409 Conflict</code>. Omitted fields are left
   * unchanged. Pass <code>null</code> for <code>expires_at</code> or <code>applicable_datasource
   * </code> to clear it. If pending suggestions are not enabled for your organization, a <code>
   * pending_approval</code> entry returns <code>404 Not Found</code>.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param body Fields to update on the situational knowledge entry. (required)
   * @return ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentSituationalKnowledgeResponse>
      updateSecurityAgentSituationalKnowledgeWithHttpInfo(
          String knowledgeId, SecurityAgentSituationalKnowledgeUpdateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'knowledgeId' when calling"
              + " updateSecurityAgentSituationalKnowledge");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityAgentSituationalKnowledge");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentSituationalKnowledge",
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
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /**
   * Update situational knowledge.
   *
   * <p>See {@link #updateSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId UUID of the situational knowledge entry. (required)
   * @param body Fields to update on the situational knowledge entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          String knowledgeId, SecurityAgentSituationalKnowledgeUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentSituationalKnowledge";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'knowledgeId' when calling"
                  + " updateSecurityAgentSituationalKnowledge"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentSituationalKnowledge"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentSituationalKnowledge",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>> result =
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
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }
}
