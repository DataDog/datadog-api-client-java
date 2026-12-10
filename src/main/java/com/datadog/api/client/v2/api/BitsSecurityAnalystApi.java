package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationCountField;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationCountsResponse;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationField;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationResponse;
import com.datadog.api.client.v2.model.SecurityAgentInvestigationsListResponse;
import com.datadog.api.client.v2.model.SecurityAgentOutreachDomainAddRequest;
import com.datadog.api.client.v2.model.SecurityAgentOutreachModeResponse;
import com.datadog.api.client.v2.model.SecurityAgentOutreachModeUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentOutreachPolicyResponse;
import com.datadog.api.client.v2.model.SecurityAgentOutreachRulesUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCountsResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeGroupBy;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeListResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeNonDeletedStatus;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.time.OffsetDateTime;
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
   * Create a Bits Security Analyst investigation.
   *
   * <p>See {@link #createSecurityAgentInvestigationWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityAgentInvestigationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentInvestigationResponse createSecurityAgentInvestigation(
      SecurityAgentInvestigationCreateRequest body) throws ApiException {
    return createSecurityAgentInvestigationWithHttpInfo(body).getData();
  }

  /**
   * Create a Bits Security Analyst investigation.
   *
   * <p>See {@link #createSecurityAgentInvestigationWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityAgentInvestigationResponse&gt;
   */
  public CompletableFuture<SecurityAgentInvestigationResponse>
      createSecurityAgentInvestigationAsync(SecurityAgentInvestigationCreateRequest body) {
    return createSecurityAgentInvestigationWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Start a Bits Security Analyst investigation of a signal, or get its investigation if it already
   * has one.
   *
   * <p>If the signal already has an investigation, in any state, the response has its latest
   * investigation. Otherwise, an investigation starts, and the response has the new investigation
   * in the <code>investigating</code> state. Set <code>rerun</code> to <code>true</code> to start a
   * new investigation of a signal that already has one. If the signal's investigation is still
   * running, the response has that investigation, and no new one starts. While the investigation is
   * <code>investigating</code>, the response has a <code>Retry-After</code> header. The
   * investigation is available right away from <code>
   * GET /api/v2/security_monitoring/security_agent/investigations/{investigation_id}</code>.
   *
   * <p>The response doesn't have the investigation's content: <code>conclusion</code>, <code>signal
   * </code>, <code>key_entities</code>, <code>key_evidence</code>, <code>steps</code>, and <code>
   * response_suggestions</code>. To get these attributes, get the investigation by its ID.
   *
   * <p>This endpoint is rate limited to 30 requests per minute per organization. Every
   * investigation it starts, including a rerun, counts toward the organization's monthly
   * investigation limit. Starting an investigation returns <code>429</code> with the code <code>
   * monthly_limit_reached</code> after the organization reaches that limit.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityAgentInvestigationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request  &#x60;signal_id&#x60; is missing or empty (&#x60;invalid_parameter&#x60;, with &#x60;source.pointer&#x60; set to &#x60;/data/attributes/signal_id&#x60;), or the body isn&#39;t a valid request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden  - &#x60;org_not_activated&#x60;: The organization hasn&#39;t activated Bits Security Analyst, or is a demo organization,   where investigations can&#39;t be started. - &#x60;preview_not_enabled&#x60;: The organization doesn&#39;t have access to this API in preview. </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found  The ID isn&#39;t a signal ID, or no signal with this ID exists in the organization (&#x60;signal_not_found&#x60;). </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict  The signal already has an investigation that this endpoint can&#39;t return, or another investigation of the signal is still starting (&#x60;already_investigated&#x60;). </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity  Bits Security Analyst doesn&#39;t investigate signals from this source (&#x60;signal_not_supported&#x60;). </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentInvestigationResponse>
      createSecurityAgentInvestigationWithHttpInfo(SecurityAgentInvestigationCreateRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityAgentInvestigation";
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
          "Missing the required parameter 'body' when calling createSecurityAgentInvestigation");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/investigations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.createSecurityAgentInvestigation",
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
        new GenericType<SecurityAgentInvestigationResponse>() {});
  }

  /**
   * Create a Bits Security Analyst investigation.
   *
   * <p>See {@link #createSecurityAgentInvestigationWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentInvestigationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentInvestigationResponse>>
      createSecurityAgentInvestigationWithHttpInfoAsync(
          SecurityAgentInvestigationCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityAgentInvestigation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentInvestigationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createSecurityAgentInvestigation"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/investigations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.createSecurityAgentInvestigation",
              localVarPath,
              new ArrayList<Pair>(),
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
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityAgentInvestigationResponse>() {});
  }

  /**
   * Create a situational knowledge entry.
   *
   * <p>See {@link #createSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param body The entry to create. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse createSecurityAgentSituationalKnowledge(
      SecurityAgentSituationalKnowledgeRequest body) throws ApiException {
    return createSecurityAgentSituationalKnowledgeWithHttpInfo(body).getData();
  }

  /**
   * Create a situational knowledge entry.
   *
   * <p>See {@link #createSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param body The entry to create. (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeResponse>
      createSecurityAgentSituationalKnowledgeAsync(SecurityAgentSituationalKnowledgeRequest body) {
    return createSecurityAgentSituationalKnowledgeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a situational knowledge entry. The server assigns its <code>knowledge_id</code>. A new
   * entry's <code>status</code> must be <code>enabled</code> or <code>disabled</code>.
   *
   * @param body The entry to create. (required)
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
          SecurityAgentSituationalKnowledgeRequest body) throws ApiException {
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
    String localVarPath = "/api/v2/security_monitoring/analyst_situational_knowledge";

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
   * Create a situational knowledge entry.
   *
   * <p>See {@link #createSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param body The entry to create. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      createSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          SecurityAgentSituationalKnowledgeRequest body) {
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
    String localVarPath = "/api/v2/security_monitoring/analyst_situational_knowledge";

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

  /** Manage optional parameters to deleteSecurityAgentSituationalKnowledge. */
  public static class DeleteSecurityAgentSituationalKnowledgeOptionalParameters {
    private Long expectedVersion;

    /**
     * Set expectedVersion.
     *
     * @param expectedVersion The version of the entry the caller reviewed. When set, the request
     *     fails with <code>409</code> if the entry changed since. (optional)
     * @return DeleteSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public DeleteSecurityAgentSituationalKnowledgeOptionalParameters expectedVersion(
        Long expectedVersion) {
      this.expectedVersion = expectedVersion;
      return this;
    }
  }

  /**
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse deleteSecurityAgentSituationalKnowledge(
      String knowledgeId) throws ApiException {
    return deleteSecurityAgentSituationalKnowledgeWithHttpInfo(
            knowledgeId, new DeleteSecurityAgentSituationalKnowledgeOptionalParameters())
        .getData();
  }

  /**
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeResponse>
      deleteSecurityAgentSituationalKnowledgeAsync(String knowledgeId) {
    return deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
            knowledgeId, new DeleteSecurityAgentSituationalKnowledgeOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse deleteSecurityAgentSituationalKnowledge(
      String knowledgeId, DeleteSecurityAgentSituationalKnowledgeOptionalParameters parameters)
      throws ApiException {
    return deleteSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId, parameters).getData();
  }

  /**
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeResponse>
      deleteSecurityAgentSituationalKnowledgeAsync(
          String knowledgeId,
          DeleteSecurityAgentSituationalKnowledgeOptionalParameters parameters) {
    return deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync(knowledgeId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a situational knowledge entry and return it with status <code>deleted</code>. Deleting a
   * deleted entry changes nothing.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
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
      deleteSecurityAgentSituationalKnowledgeWithHttpInfo(
          String knowledgeId, DeleteSecurityAgentSituationalKnowledgeOptionalParameters parameters)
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
    Long expectedVersion = parameters.expectedVersion;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/analyst_situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expected_version", expectedVersion));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.deleteSecurityAgentSituationalKnowledge",
            localVarPath,
            localVarQueryParams,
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
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /**
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          String knowledgeId,
          DeleteSecurityAgentSituationalKnowledgeOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentSituationalKnowledge";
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
                  + " deleteSecurityAgentSituationalKnowledge"));
      return result;
    }
    Long expectedVersion = parameters.expectedVersion;
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/analyst_situational_knowledge/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expected_version", expectedVersion));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.deleteSecurityAgentSituationalKnowledge",
              localVarPath,
              localVarQueryParams,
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
        "DELETE",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /** Manage optional parameters to getSecurityAgentInvestigation. */
  public static class GetSecurityAgentInvestigationOptionalParameters {
    private List<SecurityAgentInvestigationField> fieldsInvestigations;

    /**
     * Set fieldsInvestigations.
     *
     * @param fieldsInvestigations Attributes to return, comma-separated. Defaults to every
     *     attribute except <code>verdict_reasoning</code>, <code>step_details</code>, <code>
     *     process_lineage</code>, and <code>context_knowledge</code>, which are only returned when
     *     requested. (optional)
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
   * steps, and response suggestions. To also get the full reasoning behind the verdict, the
   * analysis of each step, the process trees, or the context knowledge the verdict used, request
   * <code>verdict_reasoning</code>, <code>step_details</code>, <code>process_lineage</code>, or
   * <code>context_knowledge</code> in <code>fields[investigations]</code>. While the investigation
   * is running, the response has a <code>Retry-After</code> header.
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
   * Get a situational knowledge entry.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse getSecurityAgentSituationalKnowledge(
      String knowledgeId) throws ApiException {
    return getSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId).getData();
  }

  /**
   * Get a situational knowledge entry.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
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
   * Get one situational knowledge entry. Returns <code>404</code> for an entry the list does not
   * return, such as a deleted entry.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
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
        "/api/v2/security_monitoring/analyst_situational_knowledge/{knowledge_id}"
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
   * Get a situational knowledge entry.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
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
        "/api/v2/security_monitoring/analyst_situational_knowledge/{knowledge_id}"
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

  /** Manage optional parameters to getSecurityAgentSituationalKnowledgeCounts. */
  public static class GetSecurityAgentSituationalKnowledgeCountsOptionalParameters {
    private String q;
    private SecurityAgentSituationalKnowledgeNonDeletedStatus status;
    private List<String> authorUuid;
    private List<String> knowledgeId;
    private OffsetDateTime expiresBefore;
    private OffsetDateTime expiresAfter;

    /**
     * Set q.
     *
     * @param q Keyword filter on title and content, at most 256 bytes. Matches partial words,
     *     reordered words, and small typos. (optional)
     * @return GetSecurityAgentSituationalKnowledgeCountsOptionalParameters
     */
    public GetSecurityAgentSituationalKnowledgeCountsOptionalParameters q(String q) {
      this.q = q;
      return this;
    }

    /**
     * Set status.
     *
     * @param status Only return entries with this status. When omitted, returns entries of every
     *     status except <code>deleted</code>. (optional)
     * @return GetSecurityAgentSituationalKnowledgeCountsOptionalParameters
     */
    public GetSecurityAgentSituationalKnowledgeCountsOptionalParameters status(
        SecurityAgentSituationalKnowledgeNonDeletedStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Set authorUuid.
     *
     * @param authorUuid Only return entries saved by one of these users. Repeat the parameter for
     *     several users, at most 100. (optional)
     * @return GetSecurityAgentSituationalKnowledgeCountsOptionalParameters
     */
    public GetSecurityAgentSituationalKnowledgeCountsOptionalParameters authorUuid(
        List<String> authorUuid) {
      this.authorUuid = authorUuid;
      return this;
    }

    /**
     * Set knowledgeId.
     *
     * @param knowledgeId Only return the entries with these IDs. Repeat the parameter for several
     *     entries, at most 100. IDs with no matching entry are left out. (optional)
     * @return GetSecurityAgentSituationalKnowledgeCountsOptionalParameters
     */
    public GetSecurityAgentSituationalKnowledgeCountsOptionalParameters knowledgeId(
        List<String> knowledgeId) {
      this.knowledgeId = knowledgeId;
      return this;
    }

    /**
     * Set expiresBefore.
     *
     * @param expiresBefore Only return entries that expire strictly before this time. Entries that
     *     never expire are left out. (optional)
     * @return GetSecurityAgentSituationalKnowledgeCountsOptionalParameters
     */
    public GetSecurityAgentSituationalKnowledgeCountsOptionalParameters expiresBefore(
        OffsetDateTime expiresBefore) {
      this.expiresBefore = expiresBefore;
      return this;
    }

    /**
     * Set expiresAfter.
     *
     * @param expiresAfter Only return entries that expire at or after this time, and entries that
     *     never expire. (optional)
     * @return GetSecurityAgentSituationalKnowledgeCountsOptionalParameters
     */
    public GetSecurityAgentSituationalKnowledgeCountsOptionalParameters expiresAfter(
        OffsetDateTime expiresAfter) {
      this.expiresAfter = expiresAfter;
      return this;
    }
  }

  /**
   * Count situational knowledge entries.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeCountsWithHttpInfo}.
   *
   * @param groupBy The fields to group by. Repeat the parameter to group by several fields.
   *     (required)
   * @return SecurityAgentSituationalKnowledgeCountsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeCountsResponse getSecurityAgentSituationalKnowledgeCounts(
      List<SecurityAgentSituationalKnowledgeGroupBy> groupBy) throws ApiException {
    return getSecurityAgentSituationalKnowledgeCountsWithHttpInfo(
            groupBy, new GetSecurityAgentSituationalKnowledgeCountsOptionalParameters())
        .getData();
  }

  /**
   * Count situational knowledge entries.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeCountsWithHttpInfoAsync}.
   *
   * @param groupBy The fields to group by. Repeat the parameter to group by several fields.
   *     (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeCountsResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeCountsResponse>
      getSecurityAgentSituationalKnowledgeCountsAsync(
          List<SecurityAgentSituationalKnowledgeGroupBy> groupBy) {
    return getSecurityAgentSituationalKnowledgeCountsWithHttpInfoAsync(
            groupBy, new GetSecurityAgentSituationalKnowledgeCountsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Count situational knowledge entries.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeCountsWithHttpInfo}.
   *
   * @param groupBy The fields to group by. Repeat the parameter to group by several fields.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentSituationalKnowledgeCountsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeCountsResponse getSecurityAgentSituationalKnowledgeCounts(
      List<SecurityAgentSituationalKnowledgeGroupBy> groupBy,
      GetSecurityAgentSituationalKnowledgeCountsOptionalParameters parameters)
      throws ApiException {
    return getSecurityAgentSituationalKnowledgeCountsWithHttpInfo(groupBy, parameters).getData();
  }

  /**
   * Count situational knowledge entries.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeCountsWithHttpInfoAsync}.
   *
   * @param groupBy The fields to group by. Repeat the parameter to group by several fields.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeCountsResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeCountsResponse>
      getSecurityAgentSituationalKnowledgeCountsAsync(
          List<SecurityAgentSituationalKnowledgeGroupBy> groupBy,
          GetSecurityAgentSituationalKnowledgeCountsOptionalParameters parameters) {
    return getSecurityAgentSituationalKnowledgeCountsWithHttpInfoAsync(groupBy, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Count the organization's situational knowledge entries that match the filters, grouped by the
   * <code>group_by</code> fields. Returns one bucket per combination of the grouped values, at most
   * 50 buckets, largest first.
   *
   * @param groupBy The fields to group by. Repeat the parameter to group by several fields.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentSituationalKnowledgeCountsResponse&gt;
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
  public ApiResponse<SecurityAgentSituationalKnowledgeCountsResponse>
      getSecurityAgentSituationalKnowledgeCountsWithHttpInfo(
          List<SecurityAgentSituationalKnowledgeGroupBy> groupBy,
          GetSecurityAgentSituationalKnowledgeCountsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentSituationalKnowledgeCounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'groupBy' is set
    if (groupBy == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'groupBy' when calling"
              + " getSecurityAgentSituationalKnowledgeCounts");
    }
    String q = parameters.q;
    SecurityAgentSituationalKnowledgeNonDeletedStatus status = parameters.status;
    List<String> authorUuid = parameters.authorUuid;
    List<String> knowledgeId = parameters.knowledgeId;
    OffsetDateTime expiresBefore = parameters.expiresBefore;
    OffsetDateTime expiresAfter = parameters.expiresAfter;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/analyst_situational_knowledge/counts";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "group_by", groupBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "q", q));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "status", status));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "author_uuid", authorUuid));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "knowledge_id", knowledgeId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_before", expiresBefore));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_after", expiresAfter));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentSituationalKnowledgeCounts",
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
        new GenericType<SecurityAgentSituationalKnowledgeCountsResponse>() {});
  }

  /**
   * Count situational knowledge entries.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeCountsWithHttpInfo}.
   *
   * @param groupBy The fields to group by. Repeat the parameter to group by several fields.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeCountsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeCountsResponse>>
      getSecurityAgentSituationalKnowledgeCountsWithHttpInfoAsync(
          List<SecurityAgentSituationalKnowledgeGroupBy> groupBy,
          GetSecurityAgentSituationalKnowledgeCountsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentSituationalKnowledgeCounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeCountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'groupBy' is set
    if (groupBy == null) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeCountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'groupBy' when calling"
                  + " getSecurityAgentSituationalKnowledgeCounts"));
      return result;
    }
    String q = parameters.q;
    SecurityAgentSituationalKnowledgeNonDeletedStatus status = parameters.status;
    List<String> authorUuid = parameters.authorUuid;
    List<String> knowledgeId = parameters.knowledgeId;
    OffsetDateTime expiresBefore = parameters.expiresBefore;
    OffsetDateTime expiresAfter = parameters.expiresAfter;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/analyst_situational_knowledge/counts";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "group_by", groupBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "q", q));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "status", status));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "author_uuid", authorUuid));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "knowledge_id", knowledgeId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_before", expiresBefore));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_after", expiresAfter));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentSituationalKnowledgeCounts",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeCountsResponse>> result =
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
        new GenericType<SecurityAgentSituationalKnowledgeCountsResponse>() {});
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
    private String q;
    private SecurityAgentSituationalKnowledgeNonDeletedStatus status;
    private List<String> authorUuid;
    private List<String> knowledgeId;
    private OffsetDateTime expiresBefore;
    private OffsetDateTime expiresAfter;
    private String sort;
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set q.
     *
     * @param q Keyword filter on title and content, at most 256 bytes. Matches partial words,
     *     reordered words, and small typos. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters q(String q) {
      this.q = q;
      return this;
    }

    /**
     * Set status.
     *
     * @param status Only return entries with this status. When omitted, returns entries of every
     *     status except <code>deleted</code>. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters status(
        SecurityAgentSituationalKnowledgeNonDeletedStatus status) {
      this.status = status;
      return this;
    }

    /**
     * Set authorUuid.
     *
     * @param authorUuid Only return entries saved by one of these users. Repeat the parameter for
     *     several users, at most 100. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters authorUuid(
        List<String> authorUuid) {
      this.authorUuid = authorUuid;
      return this;
    }

    /**
     * Set knowledgeId.
     *
     * @param knowledgeId Only return the entries with these IDs. Repeat the parameter for several
     *     entries, at most 100. IDs with no matching entry are left out. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters knowledgeId(
        List<String> knowledgeId) {
      this.knowledgeId = knowledgeId;
      return this;
    }

    /**
     * Set expiresBefore.
     *
     * @param expiresBefore Only return entries that expire strictly before this time. Entries that
     *     never expire are left out. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters expiresBefore(
        OffsetDateTime expiresBefore) {
      this.expiresBefore = expiresBefore;
      return this;
    }

    /**
     * Set expiresAfter.
     *
     * @param expiresAfter Only return entries that expire at or after this time, and entries that
     *     never expire. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters expiresAfter(
        OffsetDateTime expiresAfter) {
      this.expiresAfter = expiresAfter;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Comma-separated sort keys; prefix a key with <code>-</code> for descending order,
     *     like <code>status,-modified_at</code>. Allowed keys: <code>modified_at</code>, <code>
     *     created_at</code>, <code>expiration_time</code>, <code>status</code>, <code>author_uuid
     *     </code>, <code>description</code>. Defaults to <code>-modified_at</code>. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The 1-indexed page to return. Defaults to 1. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize The maximum number of entries per page. Defaults to 10; values above 50 are
     *     capped at 50. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List situational knowledge entries.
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
   * List situational knowledge entries.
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
   * List situational knowledge entries.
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
   * List situational knowledge entries.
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
   * List the organization's situational knowledge: short notes that Bits Security Analyst reads in
   * the investigations they apply to. Entries are filtered, sorted, and paginated; <code>
   * meta.total_count</code> is the size of the filtered set. Deleted entries are never returned.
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
    String q = parameters.q;
    SecurityAgentSituationalKnowledgeNonDeletedStatus status = parameters.status;
    List<String> authorUuid = parameters.authorUuid;
    List<String> knowledgeId = parameters.knowledgeId;
    OffsetDateTime expiresBefore = parameters.expiresBefore;
    OffsetDateTime expiresAfter = parameters.expiresAfter;
    String sort = parameters.sort;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/analyst_situational_knowledge";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "q", q));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "status", status));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "author_uuid", authorUuid));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "knowledge_id", knowledgeId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_before", expiresBefore));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_after", expiresAfter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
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
   * List situational knowledge entries.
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
    String q = parameters.q;
    SecurityAgentSituationalKnowledgeNonDeletedStatus status = parameters.status;
    List<String> authorUuid = parameters.authorUuid;
    List<String> knowledgeId = parameters.knowledgeId;
    OffsetDateTime expiresBefore = parameters.expiresBefore;
    OffsetDateTime expiresAfter = parameters.expiresAfter;
    String sort = parameters.sort;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/analyst_situational_knowledge";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "q", q));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "status", status));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "author_uuid", authorUuid));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "knowledge_id", knowledgeId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_before", expiresBefore));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "expires_after", expiresAfter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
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
   * Update a situational knowledge entry.
   *
   * <p>See {@link #updateSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param body The new fields of the entry. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse updateSecurityAgentSituationalKnowledge(
      String knowledgeId, SecurityAgentSituationalKnowledgeRequest body) throws ApiException {
    return updateSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId, body).getData();
  }

  /**
   * Update a situational knowledge entry.
   *
   * <p>See {@link #updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param body The new fields of the entry. (required)
   * @return CompletableFuture&lt;SecurityAgentSituationalKnowledgeResponse&gt;
   */
  public CompletableFuture<SecurityAgentSituationalKnowledgeResponse>
      updateSecurityAgentSituationalKnowledgeAsync(
          String knowledgeId, SecurityAgentSituationalKnowledgeRequest body) {
    return updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync(knowledgeId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Replace a situational knowledge entry with the given fields. Each change increments <code>
   * version</code>; sending the current fields again changes nothing.
   *
   * <p>To approve an entry Bits Security Analyst suggested (status <code>pending_approval</code>),
   * send the reviewed fields with <code>approve: true</code>, <code>status: enabled</code>, and the
   * reviewed <code>expected_version</code>. Editing a pending entry also requires <code>
   * expected_version</code>.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param body The new fields of the entry. (required)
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
          String knowledgeId, SecurityAgentSituationalKnowledgeRequest body) throws ApiException {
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
        "/api/v2/security_monitoring/analyst_situational_knowledge/{knowledge_id}"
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
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }

  /**
   * Update a situational knowledge entry.
   *
   * <p>See {@link #updateSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param body The new fields of the entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          String knowledgeId, SecurityAgentSituationalKnowledgeRequest body) {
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
        "/api/v2/security_monitoring/analyst_situational_knowledge/{knowledge_id}"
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
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityAgentSituationalKnowledgeResponse>() {});
  }
}
