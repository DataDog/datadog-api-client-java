package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionListResponse;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionResponse;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionUpdateRequest;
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
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeListResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeSort;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeStatus;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSkillCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSkillListResponse;
import com.datadog.api.client.v2.model.SecurityAgentSkillResponse;
import com.datadog.api.client.v2.model.SecurityAgentSkillStatus;
import com.datadog.api.client.v2.model.SecurityAgentSkillUpdateRequest;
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
   *       <tr><td> 403 </td><td> Forbidden  - &#x60;org_not_activated&#x60;: The organization hasn&#39;t activated Bits Security Analyst, or is a demo organization,   where investigations can&#39;t be started. </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found  The ID isn&#39;t a signal ID, or no signal with this ID exists in the organization (&#x60;signal_not_found&#x60;). </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict  The signal already has an investigation that this endpoint can&#39;t return, or another investigation of the signal is still starting (&#x60;already_investigated&#x60;). </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity  Bits Security Analyst doesn&#39;t investigate signals from this source (&#x60;signal_not_supported&#x60;). </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentInvestigationResponse>
      createSecurityAgentInvestigationWithHttpInfo(SecurityAgentInvestigationCreateRequest body)
          throws ApiException {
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
      SecurityAgentSituationalKnowledgeCreateRequest body) throws ApiException {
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
      createSecurityAgentSituationalKnowledgeAsync(
          SecurityAgentSituationalKnowledgeCreateRequest body) {
    return createSecurityAgentSituationalKnowledgeWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a situational knowledge entry (a context entry, shown as Situational Context in
   * Datadog).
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
          SecurityAgentSituationalKnowledgeCreateRequest body) throws ApiException {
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
   * Create a situational knowledge entry.
   *
   * <p>See {@link #createSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param body The entry to create. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      createSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          SecurityAgentSituationalKnowledgeCreateRequest body) {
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
   * Create a skill.
   *
   * <p>See {@link #createSecurityAgentSkillWithHttpInfo}.
   *
   * @param body The skill to create. (required)
   * @return SecurityAgentSkillResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSkillResponse createSecurityAgentSkill(SecurityAgentSkillCreateRequest body)
      throws ApiException {
    return createSecurityAgentSkillWithHttpInfo(body).getData();
  }

  /**
   * Create a skill.
   *
   * <p>See {@link #createSecurityAgentSkillWithHttpInfoAsync}.
   *
   * @param body The skill to create. (required)
   * @return CompletableFuture&lt;SecurityAgentSkillResponse&gt;
   */
  public CompletableFuture<SecurityAgentSkillResponse> createSecurityAgentSkillAsync(
      SecurityAgentSkillCreateRequest body) {
    return createSecurityAgentSkillWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a skill (also called a playbook).
   *
   * @param body The skill to create. (required)
   * @return ApiResponse&lt;SecurityAgentSkillResponse&gt;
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
  public ApiResponse<SecurityAgentSkillResponse> createSecurityAgentSkillWithHttpInfo(
      SecurityAgentSkillCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createSecurityAgentSkill");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/skills";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.createSecurityAgentSkill",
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
        new GenericType<SecurityAgentSkillResponse>() {});
  }

  /**
   * Create a skill.
   *
   * <p>See {@link #createSecurityAgentSkillWithHttpInfo}.
   *
   * @param body The skill to create. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSkillResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSkillResponse>>
      createSecurityAgentSkillWithHttpInfoAsync(SecurityAgentSkillCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentSkillResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createSecurityAgentSkill"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/skills";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.createSecurityAgentSkill",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSkillResponse>> result = new CompletableFuture<>();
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
        new GenericType<SecurityAgentSkillResponse>() {});
  }

  /**
   * Delete an integration connection.
   *
   * <p>See {@link #deleteSecurityAgentIntegrationConnectionWithHttpInfo}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityAgentIntegrationConnection(String source) throws ApiException {
    deleteSecurityAgentIntegrationConnectionWithHttpInfo(source);
  }

  /**
   * Delete an integration connection.
   *
   * <p>See {@link #deleteSecurityAgentIntegrationConnectionWithHttpInfoAsync}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityAgentIntegrationConnectionAsync(String source) {
    return deleteSecurityAgentIntegrationConnectionWithHttpInfoAsync(source)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Stop using a connection for an external tool. The connection itself is not deleted. If you can
   * edit it and no other tool uses it, Bits Security Analyst also loses its access to it. Bits
   * Security Analyst no longer investigates the signals of a tool that needs a connection for
   * investigations, such as CrowdStrike or SentinelOne.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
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
  public ApiResponse<Void> deleteSecurityAgentIntegrationConnectionWithHttpInfo(String source)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'source' is set
    if (source == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'source' when calling"
              + " deleteSecurityAgentIntegrationConnection");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/integration_connections/{source}"
            .replaceAll("\\{" + "source" + "\\}", apiClient.escapeString(source.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.deleteSecurityAgentIntegrationConnection",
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
   * Delete an integration connection.
   *
   * <p>See {@link #deleteSecurityAgentIntegrationConnectionWithHttpInfo}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityAgentIntegrationConnectionWithHttpInfoAsync(String source) {
    Object localVarPostBody = null;

    // verify the required parameter 'source' is set
    if (source == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'source' when calling"
                  + " deleteSecurityAgentIntegrationConnection"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/integration_connections/{source}"
            .replaceAll("\\{" + "source" + "\\}", apiClient.escapeString(source.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.deleteSecurityAgentIntegrationConnection",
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
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityAgentSituationalKnowledge(String knowledgeId) throws ApiException {
    deleteSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId);
  }

  /**
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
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
   * Delete a situational knowledge entry (a context entry, shown as Situational Context in
   * Datadog).
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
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
  public ApiResponse<Void> deleteSecurityAgentSituationalKnowledgeWithHttpInfo(String knowledgeId)
      throws ApiException {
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
   * Delete a situational knowledge entry.
   *
   * <p>See {@link #deleteSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteSecurityAgentSituationalKnowledgeWithHttpInfoAsync(String knowledgeId) {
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
   * Delete a skill.
   *
   * <p>See {@link #deleteSecurityAgentSkillWithHttpInfo}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityAgentSkill(String knowledgeId) throws ApiException {
    deleteSecurityAgentSkillWithHttpInfo(knowledgeId);
  }

  /**
   * Delete a skill.
   *
   * <p>See {@link #deleteSecurityAgentSkillWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityAgentSkillAsync(String knowledgeId) {
    return deleteSecurityAgentSkillWithHttpInfoAsync(knowledgeId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a skill (also called a playbook).
   *
   * @param knowledgeId The ID of the skill. (required)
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
  public ApiResponse<Void> deleteSecurityAgentSkillWithHttpInfo(String knowledgeId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'knowledgeId' when calling deleteSecurityAgentSkill");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/skills/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.deleteSecurityAgentSkill",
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
   * Delete a skill.
   *
   * <p>See {@link #deleteSecurityAgentSkillWithHttpInfo}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityAgentSkillWithHttpInfoAsync(
      String knowledgeId) {
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'knowledgeId' when calling"
                  + " deleteSecurityAgentSkill"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/skills/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.deleteSecurityAgentSkill",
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
   * Get the global knowledge.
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
   * Get the global knowledge.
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
   * Get the organization's global knowledge, shown as General Org Context in Datadog: one free-text
   * document that Bits Security Analyst reads in every investigation.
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
   * Get the global knowledge.
   *
   * <p>See {@link #getSecurityAgentGlobalKnowledgeWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGlobalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>>
      getSecurityAgentGlobalKnowledgeWithHttpInfoAsync() {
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
   * Get an integration connection.
   *
   * <p>See {@link #getSecurityAgentIntegrationConnectionWithHttpInfo}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @return SecurityAgentIntegrationConnectionResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentIntegrationConnectionResponse getSecurityAgentIntegrationConnection(
      String source) throws ApiException {
    return getSecurityAgentIntegrationConnectionWithHttpInfo(source).getData();
  }

  /**
   * Get an integration connection.
   *
   * <p>See {@link #getSecurityAgentIntegrationConnectionWithHttpInfoAsync}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @return CompletableFuture&lt;SecurityAgentIntegrationConnectionResponse&gt;
   */
  public CompletableFuture<SecurityAgentIntegrationConnectionResponse>
      getSecurityAgentIntegrationConnectionAsync(String source) {
    return getSecurityAgentIntegrationConnectionWithHttpInfoAsync(source)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the Action Platform connection that Bits Security Analyst uses for an external tool.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @return ApiResponse&lt;SecurityAgentIntegrationConnectionResponse&gt;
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
  public ApiResponse<SecurityAgentIntegrationConnectionResponse>
      getSecurityAgentIntegrationConnectionWithHttpInfo(String source) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'source' is set
    if (source == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'source' when calling"
              + " getSecurityAgentIntegrationConnection");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/integration_connections/{source}"
            .replaceAll("\\{" + "source" + "\\}", apiClient.escapeString(source.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentIntegrationConnection",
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
        new GenericType<SecurityAgentIntegrationConnectionResponse>() {});
  }

  /**
   * Get an integration connection.
   *
   * <p>See {@link #getSecurityAgentIntegrationConnectionWithHttpInfo}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentIntegrationConnectionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionResponse>>
      getSecurityAgentIntegrationConnectionWithHttpInfoAsync(String source) {
    Object localVarPostBody = null;

    // verify the required parameter 'source' is set
    if (source == null) {
      CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'source' when calling"
                  + " getSecurityAgentIntegrationConnection"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/integration_connections/{source}"
            .replaceAll("\\{" + "source" + "\\}", apiClient.escapeString(source.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentIntegrationConnection",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionResponse>> result =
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
        new GenericType<SecurityAgentIntegrationConnectionResponse>() {});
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
   * Get a situational knowledge entry (a context entry, shown as Situational Context in Datadog) by
   * its ID.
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
   * Get a situational knowledge entry.
   *
   * <p>See {@link #getSecurityAgentSituationalKnowledgeWithHttpInfo}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      getSecurityAgentSituationalKnowledgeWithHttpInfoAsync(String knowledgeId) {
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

  /**
   * Get a skill.
   *
   * <p>See {@link #getSecurityAgentSkillWithHttpInfo}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @return SecurityAgentSkillResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSkillResponse getSecurityAgentSkill(String knowledgeId) throws ApiException {
    return getSecurityAgentSkillWithHttpInfo(knowledgeId).getData();
  }

  /**
   * Get a skill.
   *
   * <p>See {@link #getSecurityAgentSkillWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @return CompletableFuture&lt;SecurityAgentSkillResponse&gt;
   */
  public CompletableFuture<SecurityAgentSkillResponse> getSecurityAgentSkillAsync(
      String knowledgeId) {
    return getSecurityAgentSkillWithHttpInfoAsync(knowledgeId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a skill (also called a playbook) by its ID.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @return ApiResponse&lt;SecurityAgentSkillResponse&gt;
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
  public ApiResponse<SecurityAgentSkillResponse> getSecurityAgentSkillWithHttpInfo(
      String knowledgeId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'knowledgeId' when calling getSecurityAgentSkill");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/skills/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentSkill",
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
        new GenericType<SecurityAgentSkillResponse>() {});
  }

  /**
   * Get a skill.
   *
   * <p>See {@link #getSecurityAgentSkillWithHttpInfo}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSkillResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSkillResponse>>
      getSecurityAgentSkillWithHttpInfoAsync(String knowledgeId) {
    Object localVarPostBody = null;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      CompletableFuture<ApiResponse<SecurityAgentSkillResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'knowledgeId' when calling getSecurityAgentSkill"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/skills/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentSkill",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSkillResponse>> result = new CompletableFuture<>();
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
        new GenericType<SecurityAgentSkillResponse>() {});
  }

  /**
   * List integration connections.
   *
   * <p>See {@link #listSecurityAgentIntegrationConnectionsWithHttpInfo}.
   *
   * @return SecurityAgentIntegrationConnectionListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentIntegrationConnectionListResponse listSecurityAgentIntegrationConnections()
      throws ApiException {
    return listSecurityAgentIntegrationConnectionsWithHttpInfo().getData();
  }

  /**
   * List integration connections.
   *
   * <p>See {@link #listSecurityAgentIntegrationConnectionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentIntegrationConnectionListResponse&gt;
   */
  public CompletableFuture<SecurityAgentIntegrationConnectionListResponse>
      listSecurityAgentIntegrationConnectionsAsync() {
    return listSecurityAgentIntegrationConnectionsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the Action Platform connection that Bits Security Analyst uses for each external tool. A
   * tool with no connection is not in the list.
   *
   * @return ApiResponse&lt;SecurityAgentIntegrationConnectionListResponse&gt;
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
  public ApiResponse<SecurityAgentIntegrationConnectionListResponse>
      listSecurityAgentIntegrationConnectionsWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/integration_connections";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentIntegrationConnections",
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
        new GenericType<SecurityAgentIntegrationConnectionListResponse>() {});
  }

  /**
   * List integration connections.
   *
   * <p>See {@link #listSecurityAgentIntegrationConnectionsWithHttpInfo}.
   *
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityAgentIntegrationConnectionListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionListResponse>>
      listSecurityAgentIntegrationConnectionsWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/integration_connections";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentIntegrationConnections",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionListResponse>> result =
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
        new GenericType<SecurityAgentIntegrationConnectionListResponse>() {});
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
    private String filterQuery;
    private SecurityAgentSituationalKnowledgeStatus filterStatus;
    private List<String> filterId;
    private List<String> filterAuthorUuid;
    private OffsetDateTime filterExpiresBefore;
    private OffsetDateTime filterExpiresAfter;
    private SecurityAgentSituationalKnowledgeSort sort;
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set filterQuery.
     *
     * @param filterQuery Keyword filter on title and content, at most 256 characters. An empty
     *     value returns <code>400</code>. A whitespace-only value is read as no keyword filter.
     *     (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterStatus.
     *
     * @param filterStatus Only return entries with this status. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterStatus(
        SecurityAgentSituationalKnowledgeStatus filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set filterId.
     *
     * @param filterId Only return the entries with these IDs. Repeat the parameter for several
     *     entries, at most 100. An empty value returns <code>400</code>. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterId(List<String> filterId) {
      this.filterId = filterId;
      return this;
    }

    /**
     * Set filterAuthorUuid.
     *
     * @param filterAuthorUuid Only return entries whose current version was saved by one of these
     *     users. Repeat the parameter for several users, at most 100. An empty value returns <code>
     *     400</code>. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterAuthorUuid(
        List<String> filterAuthorUuid) {
      this.filterAuthorUuid = filterAuthorUuid;
      return this;
    }

    /**
     * Set filterExpiresBefore.
     *
     * @param filterExpiresBefore Only return entries that expire before this time. Entries that
     *     never expire are left out. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterExpiresBefore(
        OffsetDateTime filterExpiresBefore) {
      this.filterExpiresBefore = filterExpiresBefore;
      return this;
    }

    /**
     * Set filterExpiresAfter.
     *
     * @param filterExpiresAfter Only return entries that expire at or after this time, and entries
     *     that never expire. (optional)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters filterExpiresAfter(
        OffsetDateTime filterExpiresAfter) {
      this.filterExpiresAfter = filterExpiresAfter;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort field, prefixed with <code>-</code> for descending. <code>title</code> sorts
     *     by title, or by content for entries without a title. (optional, default to
     *     "-modified_at")
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters sort(
        SecurityAgentSituationalKnowledgeSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Page number, starting at 1. (optional, default to 1)
     * @return ListSecurityAgentSituationalKnowledgeOptionalParameters
     */
    public ListSecurityAgentSituationalKnowledgeOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of entries per page, at most 50. Larger values return <code>400</code>
     *     . (optional, default to 10)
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
   * List the organization's situational knowledge (context entries, shown as Situational Context in
   * Datadog): short notes Bits Security Analyst reads when they apply to an investigation.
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
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    SecurityAgentSituationalKnowledgeStatus filterStatus = parameters.filterStatus;
    List<String> filterId = parameters.filterId;
    List<String> filterAuthorUuid = parameters.filterAuthorUuid;
    OffsetDateTime filterExpiresBefore = parameters.filterExpiresBefore;
    OffsetDateTime filterExpiresAfter = parameters.filterExpiresAfter;
    SecurityAgentSituationalKnowledgeSort sort = parameters.sort;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/situational_knowledge";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[author_uuid]", filterAuthorUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[expires_before]", filterExpiresBefore));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[expires_after]", filterExpiresAfter));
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
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    SecurityAgentSituationalKnowledgeStatus filterStatus = parameters.filterStatus;
    List<String> filterId = parameters.filterId;
    List<String> filterAuthorUuid = parameters.filterAuthorUuid;
    OffsetDateTime filterExpiresBefore = parameters.filterExpiresBefore;
    OffsetDateTime filterExpiresAfter = parameters.filterExpiresAfter;
    SecurityAgentSituationalKnowledgeSort sort = parameters.sort;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/situational_knowledge";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[author_uuid]", filterAuthorUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[expires_before]", filterExpiresBefore));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[expires_after]", filterExpiresAfter));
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

  /** Manage optional parameters to listSecurityAgentSkills. */
  public static class ListSecurityAgentSkillsOptionalParameters {
    private SecurityAgentSkillStatus filterStatus;
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set filterStatus.
     *
     * @param filterStatus Only return skills with this status. (optional)
     * @return ListSecurityAgentSkillsOptionalParameters
     */
    public ListSecurityAgentSkillsOptionalParameters filterStatus(
        SecurityAgentSkillStatus filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Page number, starting at 1. (optional, default to 1)
     * @return ListSecurityAgentSkillsOptionalParameters
     */
    public ListSecurityAgentSkillsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of skills per page, at most 50. Larger values return <code>400</code>.
     *     (optional, default to 10)
     * @return ListSecurityAgentSkillsOptionalParameters
     */
    public ListSecurityAgentSkillsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List skills.
   *
   * <p>See {@link #listSecurityAgentSkillsWithHttpInfo}.
   *
   * @return SecurityAgentSkillListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSkillListResponse listSecurityAgentSkills() throws ApiException {
    return listSecurityAgentSkillsWithHttpInfo(new ListSecurityAgentSkillsOptionalParameters())
        .getData();
  }

  /**
   * List skills.
   *
   * <p>See {@link #listSecurityAgentSkillsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentSkillListResponse&gt;
   */
  public CompletableFuture<SecurityAgentSkillListResponse> listSecurityAgentSkillsAsync() {
    return listSecurityAgentSkillsWithHttpInfoAsync(new ListSecurityAgentSkillsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List skills.
   *
   * <p>See {@link #listSecurityAgentSkillsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentSkillListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSkillListResponse listSecurityAgentSkills(
      ListSecurityAgentSkillsOptionalParameters parameters) throws ApiException {
    return listSecurityAgentSkillsWithHttpInfo(parameters).getData();
  }

  /**
   * List skills.
   *
   * <p>See {@link #listSecurityAgentSkillsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentSkillListResponse&gt;
   */
  public CompletableFuture<SecurityAgentSkillListResponse> listSecurityAgentSkillsAsync(
      ListSecurityAgentSkillsOptionalParameters parameters) {
    return listSecurityAgentSkillsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the organization's skills: step-by-step guidance, also called playbooks, that Bits
   * Security Analyst follows in the investigations their tags match.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentSkillListResponse&gt;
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
  public ApiResponse<SecurityAgentSkillListResponse> listSecurityAgentSkillsWithHttpInfo(
      ListSecurityAgentSkillsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    SecurityAgentSkillStatus filterStatus = parameters.filterStatus;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/skills";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentSkills",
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
        new GenericType<SecurityAgentSkillListResponse>() {});
  }

  /**
   * List skills.
   *
   * <p>See {@link #listSecurityAgentSkillsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSkillListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSkillListResponse>>
      listSecurityAgentSkillsWithHttpInfoAsync(
          ListSecurityAgentSkillsOptionalParameters parameters) {
    Object localVarPostBody = null;
    SecurityAgentSkillStatus filterStatus = parameters.filterStatus;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/skills";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentSkills",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSkillListResponse>> result =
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
        new GenericType<SecurityAgentSkillListResponse>() {});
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
   * Update the global knowledge.
   *
   * <p>See {@link #updateSecurityAgentGlobalKnowledgeWithHttpInfo}.
   *
   * @param body The new global knowledge. (required)
   * @return SecurityAgentGlobalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentGlobalKnowledgeResponse updateSecurityAgentGlobalKnowledge(
      SecurityAgentGlobalKnowledgeUpdateRequest body) throws ApiException {
    return updateSecurityAgentGlobalKnowledgeWithHttpInfo(body).getData();
  }

  /**
   * Update the global knowledge.
   *
   * <p>See {@link #updateSecurityAgentGlobalKnowledgeWithHttpInfoAsync}.
   *
   * @param body The new global knowledge. (required)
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
   * Replace the whole global knowledge document, shown as General Org Context in Datadog. To change
   * part of it, get it first and send the full new text.
   *
   * @param body The new global knowledge. (required)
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
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityAgentGlobalKnowledgeResponse>() {});
  }

  /**
   * Update the global knowledge.
   *
   * <p>See {@link #updateSecurityAgentGlobalKnowledgeWithHttpInfo}.
   *
   * @param body The new global knowledge. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentGlobalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentGlobalKnowledgeResponse>>
      updateSecurityAgentGlobalKnowledgeWithHttpInfoAsync(
          SecurityAgentGlobalKnowledgeUpdateRequest body) {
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
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityAgentGlobalKnowledgeResponse>() {});
  }

  /**
   * Set an integration connection.
   *
   * <p>See {@link #updateSecurityAgentIntegrationConnectionWithHttpInfo}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @param body The connection to use. (required)
   * @return SecurityAgentIntegrationConnectionResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentIntegrationConnectionResponse updateSecurityAgentIntegrationConnection(
      String source, SecurityAgentIntegrationConnectionUpdateRequest body) throws ApiException {
    return updateSecurityAgentIntegrationConnectionWithHttpInfo(source, body).getData();
  }

  /**
   * Set an integration connection.
   *
   * <p>See {@link #updateSecurityAgentIntegrationConnectionWithHttpInfoAsync}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @param body The connection to use. (required)
   * @return CompletableFuture&lt;SecurityAgentIntegrationConnectionResponse&gt;
   */
  public CompletableFuture<SecurityAgentIntegrationConnectionResponse>
      updateSecurityAgentIntegrationConnectionAsync(
          String source, SecurityAgentIntegrationConnectionUpdateRequest body) {
    return updateSecurityAgentIntegrationConnectionWithHttpInfoAsync(source, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Set the Action Platform connection that Bits Security Analyst uses for an external tool. This
   * replaces the tool's current connection, if it has one.
   *
   * <p>If access to the connection is restricted, this also gives Bits Security Analyst the <code>
   * resolver</code> relation in the connection's restriction policy. It removes that relation from
   * the previous connection when no other tool uses it and you can edit that connection. If you
   * manage the policy elsewhere, such as in Terraform, keep the <code>resolver</code> relation in
   * it: without it, Bits Security Analyst cannot use the connection.
   *
   * <p>An application key with scopes also needs <code>connections_read</code> and <code>
   * connections_write</code>.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @param body The connection to use. (required)
   * @return ApiResponse&lt;SecurityAgentIntegrationConnectionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentIntegrationConnectionResponse>
      updateSecurityAgentIntegrationConnectionWithHttpInfo(
          String source, SecurityAgentIntegrationConnectionUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'source' is set
    if (source == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'source' when calling"
              + " updateSecurityAgentIntegrationConnection");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateSecurityAgentIntegrationConnection");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/integration_connections/{source}"
            .replaceAll("\\{" + "source" + "\\}", apiClient.escapeString(source.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentIntegrationConnection",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth"});
    return apiClient.invokeAPI(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SecurityAgentIntegrationConnectionResponse>() {});
  }

  /**
   * Set an integration connection.
   *
   * <p>See {@link #updateSecurityAgentIntegrationConnectionWithHttpInfo}.
   *
   * @param source The external tool. You can set a connection for <code>aws</code>, <code>azure
   *     </code>, <code>cloudflare</code>, <code>crowdstrike</code>, <code>gcp</code>, <code>github
   *     </code>, <code>gitlab</code>, <code>googleworkspace</code>, <code>kubernetes</code>, <code>
   *     okta</code>, and <code>sentinelone</code>. (required)
   * @param body The connection to use. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentIntegrationConnectionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionResponse>>
      updateSecurityAgentIntegrationConnectionWithHttpInfoAsync(
          String source, SecurityAgentIntegrationConnectionUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'source' is set
    if (source == null) {
      CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'source' when calling"
                  + " updateSecurityAgentIntegrationConnection"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentIntegrationConnection"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/integration_connections/{source}"
            .replaceAll("\\{" + "source" + "\\}", apiClient.escapeString(source.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentIntegrationConnection",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentIntegrationConnectionResponse>> result =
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
        new GenericType<SecurityAgentIntegrationConnectionResponse>() {});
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
   * @param body The new entry. (required)
   * @return SecurityAgentSituationalKnowledgeResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSituationalKnowledgeResponse updateSecurityAgentSituationalKnowledge(
      String knowledgeId, SecurityAgentSituationalKnowledgeUpdateRequest body) throws ApiException {
    return updateSecurityAgentSituationalKnowledgeWithHttpInfo(knowledgeId, body).getData();
  }

  /**
   * Update a situational knowledge entry.
   *
   * <p>See {@link #updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param body The new entry. (required)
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
   * Replace a situational knowledge entry (a context entry, shown as Situational Context in
   * Datadog). The request replaces the whole entry: send <code>content</code>, <code>status</code>,
   * and the optional attributes to keep, and omit the ones that are unset or that you want to
   * clear. The entry keeps its ID and gets a new version.
   *
   * @param knowledgeId The ID of the situational knowledge entry. (required)
   * @param body The new entry. (required)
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
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentSituationalKnowledgeResponse>
      updateSecurityAgentSituationalKnowledgeWithHttpInfo(
          String knowledgeId, SecurityAgentSituationalKnowledgeUpdateRequest body)
          throws ApiException {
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
   * @param body The new entry. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSituationalKnowledgeResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSituationalKnowledgeResponse>>
      updateSecurityAgentSituationalKnowledgeWithHttpInfoAsync(
          String knowledgeId, SecurityAgentSituationalKnowledgeUpdateRequest body) {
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
   * Update a skill.
   *
   * <p>See {@link #updateSecurityAgentSkillWithHttpInfo}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @param body The new skill. (required)
   * @return SecurityAgentSkillResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSkillResponse updateSecurityAgentSkill(
      String knowledgeId, SecurityAgentSkillUpdateRequest body) throws ApiException {
    return updateSecurityAgentSkillWithHttpInfo(knowledgeId, body).getData();
  }

  /**
   * Update a skill.
   *
   * <p>See {@link #updateSecurityAgentSkillWithHttpInfoAsync}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @param body The new skill. (required)
   * @return CompletableFuture&lt;SecurityAgentSkillResponse&gt;
   */
  public CompletableFuture<SecurityAgentSkillResponse> updateSecurityAgentSkillAsync(
      String knowledgeId, SecurityAgentSkillUpdateRequest body) {
    return updateSecurityAgentSkillWithHttpInfoAsync(knowledgeId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Replace a skill (also called a playbook). The request replaces the whole skill: send <code>name
   * </code>, <code>content</code>, <code>status</code>, and the tags to keep, and omit <code>tags
   * </code> to clear them. The skill keeps its ID and gets a new version.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @param body The new skill. (required)
   * @return ApiResponse&lt;SecurityAgentSkillResponse&gt;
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
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityAgentSkillResponse> updateSecurityAgentSkillWithHttpInfo(
      String knowledgeId, SecurityAgentSkillUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'knowledgeId' when calling updateSecurityAgentSkill");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateSecurityAgentSkill");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/skills/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentSkill",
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
        new GenericType<SecurityAgentSkillResponse>() {});
  }

  /**
   * Update a skill.
   *
   * <p>See {@link #updateSecurityAgentSkillWithHttpInfo}.
   *
   * @param knowledgeId The ID of the skill. (required)
   * @param body The new skill. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSkillResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSkillResponse>>
      updateSecurityAgentSkillWithHttpInfoAsync(
          String knowledgeId, SecurityAgentSkillUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'knowledgeId' is set
    if (knowledgeId == null) {
      CompletableFuture<ApiResponse<SecurityAgentSkillResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'knowledgeId' when calling"
                  + " updateSecurityAgentSkill"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentSkillResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateSecurityAgentSkill"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/skills/{knowledge_id}"
            .replaceAll(
                "\\{" + "knowledge_id" + "\\}", apiClient.escapeString(knowledgeId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentSkill",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSkillResponse>> result = new CompletableFuture<>();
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
        new GenericType<SecurityAgentSkillResponse>() {});
  }
}
