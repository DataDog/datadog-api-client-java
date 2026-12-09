package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionListResponse;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionResponse;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionUpdateRequest;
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
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationListResponse;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationResponse;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationsBulkUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationsBulkUpdateResponse;
import com.datadog.api.client.v2.model.SecurityAgentSettingsResponse;
import com.datadog.api.client.v2.model.SecurityAgentSettingsUpdateRequest;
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
   * Delete an action connection binding.
   *
   * <p>See {@link #deleteSecurityAgentActionConnectionWithHttpInfo}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityAgentActionConnection(String sourceId) throws ApiException {
    deleteSecurityAgentActionConnectionWithHttpInfo(sourceId);
  }

  /**
   * Delete an action connection binding.
   *
   * <p>See {@link #deleteSecurityAgentActionConnectionWithHttpInfoAsync}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityAgentActionConnectionAsync(String sourceId) {
    return deleteSecurityAgentActionConnectionWithHttpInfoAsync(sourceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Remove the Workflow Automation action connection binding for an external source in Bits
   * Security Analyst.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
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
  public ApiResponse<Void> deleteSecurityAgentActionConnectionWithHttpInfo(String sourceId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentActionConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sourceId' is set
    if (sourceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'sourceId' when calling"
              + " deleteSecurityAgentActionConnection");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/action_connections/{source_id}"
            .replaceAll("\\{" + "source_id" + "\\}", apiClient.escapeString(sourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.deleteSecurityAgentActionConnection",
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
   * Delete an action connection binding.
   *
   * <p>See {@link #deleteSecurityAgentActionConnectionWithHttpInfo}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityAgentActionConnectionWithHttpInfoAsync(
      String sourceId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentActionConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sourceId' is set
    if (sourceId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'sourceId' when calling"
                  + " deleteSecurityAgentActionConnection"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/action_connections/{source_id}"
            .replaceAll("\\{" + "source_id" + "\\}", apiClient.escapeString(sourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.deleteSecurityAgentActionConnection",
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
   * Deactivate a detection rule.
   *
   * <p>See {@link #deleteSecurityAgentRuleActivationWithHttpInfo}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityAgentRuleActivation(String ruleId) throws ApiException {
    deleteSecurityAgentRuleActivationWithHttpInfo(ruleId);
  }

  /**
   * Deactivate a detection rule.
   *
   * <p>See {@link #deleteSecurityAgentRuleActivationWithHttpInfoAsync}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityAgentRuleActivationAsync(String ruleId) {
    return deleteSecurityAgentRuleActivationWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Disable Bits Security Analyst investigations for a single Cloud SIEM detection rule. This
   * endpoint skips compatibility checks so deprecated or deleted detection rules can always be
   * cleanly deactivated.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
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
  public ApiResponse<Void> deleteSecurityAgentRuleActivationWithHttpInfo(String ruleId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentRuleActivation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling deleteSecurityAgentRuleActivation");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/rule_activations/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.deleteSecurityAgentRuleActivation",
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
   * Deactivate a detection rule.
   *
   * <p>See {@link #deleteSecurityAgentRuleActivationWithHttpInfo}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityAgentRuleActivationWithHttpInfoAsync(
      String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityAgentRuleActivation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " deleteSecurityAgentRuleActivation"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/rule_activations/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.deleteSecurityAgentRuleActivation",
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
   * Get an action connection binding.
   *
   * <p>See {@link #getSecurityAgentActionConnectionWithHttpInfo}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @return SecurityAgentActionConnectionResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentActionConnectionResponse getSecurityAgentActionConnection(String sourceId)
      throws ApiException {
    return getSecurityAgentActionConnectionWithHttpInfo(sourceId).getData();
  }

  /**
   * Get an action connection binding.
   *
   * <p>See {@link #getSecurityAgentActionConnectionWithHttpInfoAsync}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @return CompletableFuture&lt;SecurityAgentActionConnectionResponse&gt;
   */
  public CompletableFuture<SecurityAgentActionConnectionResponse>
      getSecurityAgentActionConnectionAsync(String sourceId) {
    return getSecurityAgentActionConnectionWithHttpInfoAsync(sourceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the Workflow Automation action connection binding configured for a specific external source
   * in Bits Security Analyst.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @return ApiResponse&lt;SecurityAgentActionConnectionResponse&gt;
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
  public ApiResponse<SecurityAgentActionConnectionResponse>
      getSecurityAgentActionConnectionWithHttpInfo(String sourceId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentActionConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sourceId' is set
    if (sourceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'sourceId' when calling"
              + " getSecurityAgentActionConnection");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/action_connections/{source_id}"
            .replaceAll("\\{" + "source_id" + "\\}", apiClient.escapeString(sourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentActionConnection",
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
        new GenericType<SecurityAgentActionConnectionResponse>() {});
  }

  /**
   * Get an action connection binding.
   *
   * <p>See {@link #getSecurityAgentActionConnectionWithHttpInfo}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentActionConnectionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>>
      getSecurityAgentActionConnectionWithHttpInfoAsync(String sourceId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentActionConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sourceId' is set
    if (sourceId == null) {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'sourceId' when calling"
                  + " getSecurityAgentActionConnection"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/action_connections/{source_id}"
            .replaceAll("\\{" + "source_id" + "\\}", apiClient.escapeString(sourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentActionConnection",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>> result =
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
        new GenericType<SecurityAgentActionConnectionResponse>() {});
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
   * Get a detection rule activation.
   *
   * <p>See {@link #getSecurityAgentRuleActivationWithHttpInfo}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @return SecurityAgentRuleActivationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentRuleActivationResponse getSecurityAgentRuleActivation(String ruleId)
      throws ApiException {
    return getSecurityAgentRuleActivationWithHttpInfo(ruleId).getData();
  }

  /**
   * Get a detection rule activation.
   *
   * <p>See {@link #getSecurityAgentRuleActivationWithHttpInfoAsync}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @return CompletableFuture&lt;SecurityAgentRuleActivationResponse&gt;
   */
  public CompletableFuture<SecurityAgentRuleActivationResponse> getSecurityAgentRuleActivationAsync(
      String ruleId) {
    return getSecurityAgentRuleActivationWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the Bits Security Analyst activation status and compatibility metadata for a single Cloud
   * SIEM detection rule.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @return ApiResponse&lt;SecurityAgentRuleActivationResponse&gt;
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
  public ApiResponse<SecurityAgentRuleActivationResponse>
      getSecurityAgentRuleActivationWithHttpInfo(String ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentRuleActivation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling getSecurityAgentRuleActivation");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/rule_activations/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentRuleActivation",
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
        new GenericType<SecurityAgentRuleActivationResponse>() {});
  }

  /**
   * Get a detection rule activation.
   *
   * <p>See {@link #getSecurityAgentRuleActivationWithHttpInfo}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentRuleActivationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>>
      getSecurityAgentRuleActivationWithHttpInfoAsync(String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentRuleActivation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " getSecurityAgentRuleActivation"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/rule_activations/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentRuleActivation",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>> result =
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
        new GenericType<SecurityAgentRuleActivationResponse>() {});
  }

  /**
   * Get Bits Security Analyst settings.
   *
   * <p>See {@link #getSecurityAgentSettingsWithHttpInfo}.
   *
   * @return SecurityAgentSettingsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSettingsResponse getSecurityAgentSettings() throws ApiException {
    return getSecurityAgentSettingsWithHttpInfo().getData();
  }

  /**
   * Get Bits Security Analyst settings.
   *
   * <p>See {@link #getSecurityAgentSettingsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentSettingsResponse&gt;
   */
  public CompletableFuture<SecurityAgentSettingsResponse> getSecurityAgentSettingsAsync() {
    return getSecurityAgentSettingsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the organization's Bits Security Analyst configuration settings, including activation
   * state, minimum signal severity, filter query, signal grouping settings, rule tuning thresholds,
   * and standalone mode.
   *
   * <p>Organizations that have not saved custom settings return <code>200 OK</code> with the
   * default values.
   *
   * @return ApiResponse&lt;SecurityAgentSettingsResponse&gt;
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
  public ApiResponse<SecurityAgentSettingsResponse> getSecurityAgentSettingsWithHttpInfo()
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentSettings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/settings";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.getSecurityAgentSettings",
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
        new GenericType<SecurityAgentSettingsResponse>() {});
  }

  /**
   * Get Bits Security Analyst settings.
   *
   * <p>See {@link #getSecurityAgentSettingsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSettingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSettingsResponse>>
      getSecurityAgentSettingsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "getSecurityAgentSettings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSettingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/settings";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.getSecurityAgentSettings",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSettingsResponse>> result =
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
        new GenericType<SecurityAgentSettingsResponse>() {});
  }

  /**
   * List action connection bindings.
   *
   * <p>See {@link #listSecurityAgentActionConnectionsWithHttpInfo}.
   *
   * @return SecurityAgentActionConnectionListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentActionConnectionListResponse listSecurityAgentActionConnections()
      throws ApiException {
    return listSecurityAgentActionConnectionsWithHttpInfo().getData();
  }

  /**
   * List action connection bindings.
   *
   * <p>See {@link #listSecurityAgentActionConnectionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentActionConnectionListResponse&gt;
   */
  public CompletableFuture<SecurityAgentActionConnectionListResponse>
      listSecurityAgentActionConnectionsAsync() {
    return listSecurityAgentActionConnectionsWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all external tool action connection bindings configured for Bits Security Analyst in the
   * organization. Each binding maps a supported external source identifier to a Workflow Automation
   * action connection UUID.
   *
   * @return ApiResponse&lt;SecurityAgentActionConnectionListResponse&gt;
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
  public ApiResponse<SecurityAgentActionConnectionListResponse>
      listSecurityAgentActionConnectionsWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentActionConnections";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/action_connections";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentActionConnections",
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
        new GenericType<SecurityAgentActionConnectionListResponse>() {});
  }

  /**
   * List action connection bindings.
   *
   * <p>See {@link #listSecurityAgentActionConnectionsWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentActionConnectionListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentActionConnectionListResponse>>
      listSecurityAgentActionConnectionsWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentActionConnections";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/action_connections";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentActionConnections",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionListResponse>> result =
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
        new GenericType<SecurityAgentActionConnectionListResponse>() {});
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

  /** Manage optional parameters to listSecurityAgentRuleActivations. */
  public static class ListSecurityAgentRuleActivationsOptionalParameters {
    private Boolean filterCompatible;
    private Boolean filterEnabled;
    private Long pageNumber;
    private Long pageSize;

    /**
     * Set filterCompatible.
     *
     * @param filterCompatible Filter detection rules by whether they are compatible with Bits
     *     Security Analyst. (optional)
     * @return ListSecurityAgentRuleActivationsOptionalParameters
     */
    public ListSecurityAgentRuleActivationsOptionalParameters filterCompatible(
        Boolean filterCompatible) {
      this.filterCompatible = filterCompatible;
      return this;
    }

    /**
     * Set filterEnabled.
     *
     * @param filterEnabled Filter detection rules by whether Bits Security Analyst investigation is
     *     enabled. (optional)
     * @return ListSecurityAgentRuleActivationsOptionalParameters
     */
    public ListSecurityAgentRuleActivationsOptionalParameters filterEnabled(Boolean filterEnabled) {
      this.filterEnabled = filterEnabled;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Zero-indexed page number to return. (optional, default to 0)
     * @return ListSecurityAgentRuleActivationsOptionalParameters
     */
    public ListSecurityAgentRuleActivationsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of rule activations per page (<code>1</code> to <code>100</code>).
     *     (optional, default to 25)
     * @return ListSecurityAgentRuleActivationsOptionalParameters
     */
    public ListSecurityAgentRuleActivationsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * List detection rule activations.
   *
   * <p>See {@link #listSecurityAgentRuleActivationsWithHttpInfo}.
   *
   * @return SecurityAgentRuleActivationListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentRuleActivationListResponse listSecurityAgentRuleActivations()
      throws ApiException {
    return listSecurityAgentRuleActivationsWithHttpInfo(
            new ListSecurityAgentRuleActivationsOptionalParameters())
        .getData();
  }

  /**
   * List detection rule activations.
   *
   * <p>See {@link #listSecurityAgentRuleActivationsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityAgentRuleActivationListResponse&gt;
   */
  public CompletableFuture<SecurityAgentRuleActivationListResponse>
      listSecurityAgentRuleActivationsAsync() {
    return listSecurityAgentRuleActivationsWithHttpInfoAsync(
            new ListSecurityAgentRuleActivationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List detection rule activations.
   *
   * <p>See {@link #listSecurityAgentRuleActivationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityAgentRuleActivationListResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentRuleActivationListResponse listSecurityAgentRuleActivations(
      ListSecurityAgentRuleActivationsOptionalParameters parameters) throws ApiException {
    return listSecurityAgentRuleActivationsWithHttpInfo(parameters).getData();
  }

  /**
   * List detection rule activations.
   *
   * <p>See {@link #listSecurityAgentRuleActivationsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityAgentRuleActivationListResponse&gt;
   */
  public CompletableFuture<SecurityAgentRuleActivationListResponse>
      listSecurityAgentRuleActivationsAsync(
          ListSecurityAgentRuleActivationsOptionalParameters parameters) {
    return listSecurityAgentRuleActivationsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Cloud SIEM detection rule activation states for Bits Security Analyst with optional
   * compatibility and enabled filters and offset pagination.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityAgentRuleActivationListResponse&gt;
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
  public ApiResponse<SecurityAgentRuleActivationListResponse>
      listSecurityAgentRuleActivationsWithHttpInfo(
          ListSecurityAgentRuleActivationsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentRuleActivations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Boolean filterCompatible = parameters.filterCompatible;
    Boolean filterEnabled = parameters.filterEnabled;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/rule_activations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[compatible]", filterCompatible));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[enabled]", filterEnabled));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.listSecurityAgentRuleActivations",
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
        new GenericType<SecurityAgentRuleActivationListResponse>() {});
  }

  /**
   * List detection rule activations.
   *
   * <p>See {@link #listSecurityAgentRuleActivationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentRuleActivationListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentRuleActivationListResponse>>
      listSecurityAgentRuleActivationsWithHttpInfoAsync(
          ListSecurityAgentRuleActivationsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityAgentRuleActivations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Boolean filterCompatible = parameters.filterCompatible;
    Boolean filterEnabled = parameters.filterEnabled;
    Long pageNumber = parameters.pageNumber;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/rule_activations";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[compatible]", filterCompatible));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[enabled]", filterEnabled));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.listSecurityAgentRuleActivations",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationListResponse>> result =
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
        new GenericType<SecurityAgentRuleActivationListResponse>() {});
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
   * Set an action connection binding.
   *
   * <p>See {@link #updateSecurityAgentActionConnectionWithHttpInfo}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @param body Action connection binding attributes. (required)
   * @return SecurityAgentActionConnectionResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentActionConnectionResponse updateSecurityAgentActionConnection(
      String sourceId, SecurityAgentActionConnectionUpdateRequest body) throws ApiException {
    return updateSecurityAgentActionConnectionWithHttpInfo(sourceId, body).getData();
  }

  /**
   * Set an action connection binding.
   *
   * <p>See {@link #updateSecurityAgentActionConnectionWithHttpInfoAsync}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @param body Action connection binding attributes. (required)
   * @return CompletableFuture&lt;SecurityAgentActionConnectionResponse&gt;
   */
  public CompletableFuture<SecurityAgentActionConnectionResponse>
      updateSecurityAgentActionConnectionAsync(
          String sourceId, SecurityAgentActionConnectionUpdateRequest body) {
    return updateSecurityAgentActionConnectionWithHttpInfoAsync(sourceId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Bind a Workflow Automation action connection UUID to an external source for Bits Security
   * Analyst. Only supported external source identifiers are accepted. Sensitive integrations (such
   * as <code>sentinelone</code> and <code>crowdstrike</code>) must be enabled for your
   * organization, and return <code>403 Forbidden</code> otherwise. To enable them, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @param body Action connection binding attributes. (required)
   * @return ApiResponse&lt;SecurityAgentActionConnectionResponse&gt;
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
  public ApiResponse<SecurityAgentActionConnectionResponse>
      updateSecurityAgentActionConnectionWithHttpInfo(
          String sourceId, SecurityAgentActionConnectionUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentActionConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'sourceId' is set
    if (sourceId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'sourceId' when calling"
              + " updateSecurityAgentActionConnection");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateSecurityAgentActionConnection");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/action_connections/{source_id}"
            .replaceAll("\\{" + "source_id" + "\\}", apiClient.escapeString(sourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentActionConnection",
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
        new GenericType<SecurityAgentActionConnectionResponse>() {});
  }

  /**
   * Set an action connection binding.
   *
   * <p>See {@link #updateSecurityAgentActionConnectionWithHttpInfo}.
   *
   * @param sourceId The external source identifier (for example, <code>urlscan</code>, <code>
   *     sentinelone</code>, or <code>crowdstrike</code>). (required)
   * @param body Action connection binding attributes. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentActionConnectionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>>
      updateSecurityAgentActionConnectionWithHttpInfoAsync(
          String sourceId, SecurityAgentActionConnectionUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentActionConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'sourceId' is set
    if (sourceId == null) {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'sourceId' when calling"
                  + " updateSecurityAgentActionConnection"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentActionConnection"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/action_connections/{source_id}"
            .replaceAll("\\{" + "source_id" + "\\}", apiClient.escapeString(sourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentActionConnection",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentActionConnectionResponse>> result =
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
        new GenericType<SecurityAgentActionConnectionResponse>() {});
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
   * Set a detection rule activation.
   *
   * <p>See {@link #updateSecurityAgentRuleActivationWithHttpInfo}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @param body Activation state for the detection rule. (required)
   * @return SecurityAgentRuleActivationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentRuleActivationResponse updateSecurityAgentRuleActivation(
      String ruleId, SecurityAgentRuleActivationUpdateRequest body) throws ApiException {
    return updateSecurityAgentRuleActivationWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Set a detection rule activation.
   *
   * <p>See {@link #updateSecurityAgentRuleActivationWithHttpInfoAsync}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @param body Activation state for the detection rule. (required)
   * @return CompletableFuture&lt;SecurityAgentRuleActivationResponse&gt;
   */
  public CompletableFuture<SecurityAgentRuleActivationResponse>
      updateSecurityAgentRuleActivationAsync(
          String ruleId, SecurityAgentRuleActivationUpdateRequest body) {
    return updateSecurityAgentRuleActivationWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Enable or disable Bits Security Analyst investigations for a single Cloud SIEM detection rule.
   * Enabling a rule requires the rule to be compatible with Bits Security Analyst.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @param body Activation state for the detection rule. (required)
   * @return ApiResponse&lt;SecurityAgentRuleActivationResponse&gt;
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
  public ApiResponse<SecurityAgentRuleActivationResponse>
      updateSecurityAgentRuleActivationWithHttpInfo(
          String ruleId, SecurityAgentRuleActivationUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentRuleActivation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'ruleId' when calling updateSecurityAgentRuleActivation");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateSecurityAgentRuleActivation");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/rule_activations/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentRuleActivation",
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
        new GenericType<SecurityAgentRuleActivationResponse>() {});
  }

  /**
   * Set a detection rule activation.
   *
   * <p>See {@link #updateSecurityAgentRuleActivationWithHttpInfo}.
   *
   * @param ruleId The Cloud SIEM detection rule ID. (required)
   * @param body Activation state for the detection rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentRuleActivationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>>
      updateSecurityAgentRuleActivationWithHttpInfoAsync(
          String ruleId, SecurityAgentRuleActivationUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentRuleActivation";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " updateSecurityAgentRuleActivation"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentRuleActivation"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security_monitoring/security_agent/rule_activations/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentRuleActivation",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationResponse>> result =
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
        new GenericType<SecurityAgentRuleActivationResponse>() {});
  }

  /**
   * Bulk update detection rule activations.
   *
   * <p>See {@link #updateSecurityAgentRuleActivationsWithHttpInfo}.
   *
   * @param body List of rule activation updates to apply. (required)
   * @return SecurityAgentRuleActivationsBulkUpdateResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentRuleActivationsBulkUpdateResponse updateSecurityAgentRuleActivations(
      SecurityAgentRuleActivationsBulkUpdateRequest body) throws ApiException {
    return updateSecurityAgentRuleActivationsWithHttpInfo(body).getData();
  }

  /**
   * Bulk update detection rule activations.
   *
   * <p>See {@link #updateSecurityAgentRuleActivationsWithHttpInfoAsync}.
   *
   * @param body List of rule activation updates to apply. (required)
   * @return CompletableFuture&lt;SecurityAgentRuleActivationsBulkUpdateResponse&gt;
   */
  public CompletableFuture<SecurityAgentRuleActivationsBulkUpdateResponse>
      updateSecurityAgentRuleActivationsAsync(SecurityAgentRuleActivationsBulkUpdateRequest body) {
    return updateSecurityAgentRuleActivationsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Enable or disable Bits Security Analyst investigations for multiple Cloud SIEM detection rules
   * in a single request.
   *
   * @param body List of rule activation updates to apply. (required)
   * @return ApiResponse&lt;SecurityAgentRuleActivationsBulkUpdateResponse&gt;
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
  public ApiResponse<SecurityAgentRuleActivationsBulkUpdateResponse>
      updateSecurityAgentRuleActivationsWithHttpInfo(
          SecurityAgentRuleActivationsBulkUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentRuleActivations";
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
          "Missing the required parameter 'body' when calling updateSecurityAgentRuleActivations");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/rule_activations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentRuleActivations",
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
        new GenericType<SecurityAgentRuleActivationsBulkUpdateResponse>() {});
  }

  /**
   * Bulk update detection rule activations.
   *
   * <p>See {@link #updateSecurityAgentRuleActivationsWithHttpInfo}.
   *
   * @param body List of rule activation updates to apply. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;SecurityAgentRuleActivationsBulkUpdateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentRuleActivationsBulkUpdateResponse>>
      updateSecurityAgentRuleActivationsWithHttpInfoAsync(
          SecurityAgentRuleActivationsBulkUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentRuleActivations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationsBulkUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationsBulkUpdateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateSecurityAgentRuleActivations"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/rule_activations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentRuleActivations",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentRuleActivationsBulkUpdateResponse>> result =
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
        new GenericType<SecurityAgentRuleActivationsBulkUpdateResponse>() {});
  }

  /**
   * Update Bits Security Analyst settings.
   *
   * <p>See {@link #updateSecurityAgentSettingsWithHttpInfo}.
   *
   * @param body Settings attributes to update. (required)
   * @return SecurityAgentSettingsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityAgentSettingsResponse updateSecurityAgentSettings(
      SecurityAgentSettingsUpdateRequest body) throws ApiException {
    return updateSecurityAgentSettingsWithHttpInfo(body).getData();
  }

  /**
   * Update Bits Security Analyst settings.
   *
   * <p>See {@link #updateSecurityAgentSettingsWithHttpInfoAsync}.
   *
   * @param body Settings attributes to update. (required)
   * @return CompletableFuture&lt;SecurityAgentSettingsResponse&gt;
   */
  public CompletableFuture<SecurityAgentSettingsResponse> updateSecurityAgentSettingsAsync(
      SecurityAgentSettingsUpdateRequest body) {
    return updateSecurityAgentSettingsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Partially update the organization's Bits Security Analyst configuration settings. Omitted
   * fields remain unchanged.
   *
   * <p>Setting <code>activated: true</code> through this API enables investigations without
   * automatically activating compatible detection rules. Setting <code>activated: false</code>
   * pauses investigations non-destructively while preserving active rules, <code>filter_query
   * </code>, and <code>min_severity</code> (unlike the deactivate toggle in the Datadog app, which
   * resets configuration).
   *
   * <p>Updating <code>grouping_settings</code> requires signal grouping to be enabled for your
   * organization, and returns <code>403 Forbidden</code> otherwise. To enable it, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog support</a>. Each strategy ID is verified
   * against Cloud SIEM.
   *
   * @param body Settings attributes to update. (required)
   * @return ApiResponse&lt;SecurityAgentSettingsResponse&gt;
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
  public ApiResponse<SecurityAgentSettingsResponse> updateSecurityAgentSettingsWithHttpInfo(
      SecurityAgentSettingsUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentSettings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateSecurityAgentSettings");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/settings";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.BitsSecurityAnalystApi.updateSecurityAgentSettings",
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
        new GenericType<SecurityAgentSettingsResponse>() {});
  }

  /**
   * Update Bits Security Analyst settings.
   *
   * <p>See {@link #updateSecurityAgentSettingsWithHttpInfo}.
   *
   * @param body Settings attributes to update. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityAgentSettingsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityAgentSettingsResponse>>
      updateSecurityAgentSettingsWithHttpInfoAsync(SecurityAgentSettingsUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityAgentSettings";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityAgentSettingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityAgentSettingsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateSecurityAgentSettings"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/security_agent/settings";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.BitsSecurityAnalystApi.updateSecurityAgentSettings",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityAgentSettingsResponse>> result =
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
        new GenericType<SecurityAgentSettingsResponse>() {});
  }
}
