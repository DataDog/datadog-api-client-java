package com.datadog.api.client.securitydetection.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.securitydetection.v2.model.EntityRiskContributorType;
import com.datadog.api.client.securitydetection.v2.model.EntityRiskContributorsResponse;
import com.datadog.api.client.securitydetection.v2.model.EntityRiskContributorsSort;
import com.datadog.api.client.securitydetection.v2.model.SecurityEntityRiskScoreAttributesSeverity;
import com.datadog.api.client.securitydetection.v2.model.SecurityEntityRiskScoreResponse;
import com.datadog.api.client.securitydetection.v2.model.SecurityEntityRiskScoresResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EntityRiskScoresApi {
  private ApiClient apiClient;

  public EntityRiskScoresApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public EntityRiskScoresApi(ApiClient apiClient) {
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

  /** Manage optional parameters to getEntityRiskContributors. */
  public static class GetEntityRiskContributorsOptionalParameters {
    private Long limit;
    private EntityRiskContributorsSort sort;
    private List<EntityRiskContributorType> filterType;
    private List<SecurityEntityRiskScoreAttributesSeverity> filterSeverity;
    private List<String> filterLogSource;
    private Boolean filterContributingOnly;

    /**
     * Set limit.
     *
     * @param limit Maximum number of top-ranked contributors to return, capped at 50. The top
     *     contributors are selected by score, then severity, then signal count. (optional, default
     *     to 10)
     * @return GetEntityRiskContributorsOptionalParameters
     */
    public GetEntityRiskContributorsOptionalParameters limit(Long limit) {
      this.limit = limit;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort key for the returned contributors. Sorting changes only the order of the
     *     results, not which contributors are selected. Allowed values are <code>
     *     score_contribution.score_impact</code>, <code>last_seen_at</code>, and <code>severity
     *     </code>. Add a <code>-</code> prefix to sort in descending order. When two contributors
     *     have equal values for the sort key, they are ordered by the same ranking used to select
     *     the top contributors (score impact, then severity, then signal count); any remaining ties
     *     resolve deterministically in a stable order. Ties are not otherwise flagged in the
     *     response. (optional, default to "-score_contribution.score_impact")
     * @return GetEntityRiskContributorsOptionalParameters
     */
    public GetEntityRiskContributorsOptionalParameters sort(EntityRiskContributorsSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Restrict results to the given contributor types. Repeat the parameter or
     *     separate values with commas. Allowed values are <code>detection_rule</code>, <code>
     *     misconfiguration</code>, and <code>identity_risk</code>. (optional)
     * @return GetEntityRiskContributorsOptionalParameters
     */
    public GetEntityRiskContributorsOptionalParameters filterType(
        List<EntityRiskContributorType> filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set filterSeverity.
     *
     * @param filterSeverity Restrict results to contributors with the given severities. Repeat the
     *     parameter or separate values with commas. Allowed values are <code>critical</code>,
     *     <code>high</code>, <code>medium</code>, <code>low</code>, and <code>info</code>.
     *     (optional)
     * @return GetEntityRiskContributorsOptionalParameters
     */
    public GetEntityRiskContributorsOptionalParameters filterSeverity(
        List<SecurityEntityRiskScoreAttributesSeverity> filterSeverity) {
      this.filterSeverity = filterSeverity;
      return this;
    }

    /**
     * Set filterLogSource.
     *
     * @param filterLogSource Restrict detection-rule contributors to those that evaluate the given
     *     log sources. Repeat the parameter or separate values with commas. (optional)
     * @return GetEntityRiskContributorsOptionalParameters
     */
    public GetEntityRiskContributorsOptionalParameters filterLogSource(
        List<String> filterLogSource) {
      this.filterLogSource = filterLogSource;
      return this;
    }

    /**
     * Set filterContributingOnly.
     *
     * @param filterContributingOnly Return only contributors that add points to the risk score.
     *     Defaults to <code>true</code>. Set to <code>false</code> to also include rules that add
     *     zero points, which still contribute through the <code>rule_diversity</code> modifier.
     *     (optional, default to true)
     * @return GetEntityRiskContributorsOptionalParameters
     */
    public GetEntityRiskContributorsOptionalParameters filterContributingOnly(
        Boolean filterContributingOnly) {
      this.filterContributingOnly = filterContributingOnly;
      return this;
    }
  }

  /**
   * Get Entity Risk Contributors.
   *
   * <p>See {@link #getEntityRiskContributorsWithHttpInfo}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @return EntityRiskContributorsResponse
   * @throws ApiException if fails to make API call
   */
  public EntityRiskContributorsResponse getEntityRiskContributors(String entityId)
      throws ApiException {
    return getEntityRiskContributorsWithHttpInfo(
            entityId, new GetEntityRiskContributorsOptionalParameters())
        .getData();
  }

  /**
   * Get Entity Risk Contributors.
   *
   * <p>See {@link #getEntityRiskContributorsWithHttpInfoAsync}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @return CompletableFuture&lt;EntityRiskContributorsResponse&gt;
   */
  public CompletableFuture<EntityRiskContributorsResponse> getEntityRiskContributorsAsync(
      String entityId) {
    return getEntityRiskContributorsWithHttpInfoAsync(
            entityId, new GetEntityRiskContributorsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get Entity Risk Contributors.
   *
   * <p>See {@link #getEntityRiskContributorsWithHttpInfo}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @param parameters Optional parameters for the request.
   * @return EntityRiskContributorsResponse
   * @throws ApiException if fails to make API call
   */
  public EntityRiskContributorsResponse getEntityRiskContributors(
      String entityId, GetEntityRiskContributorsOptionalParameters parameters) throws ApiException {
    return getEntityRiskContributorsWithHttpInfo(entityId, parameters).getData();
  }

  /**
   * Get Entity Risk Contributors.
   *
   * <p>See {@link #getEntityRiskContributorsWithHttpInfoAsync}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;EntityRiskContributorsResponse&gt;
   */
  public CompletableFuture<EntityRiskContributorsResponse> getEntityRiskContributorsAsync(
      String entityId, GetEntityRiskContributorsOptionalParameters parameters) {
    return getEntityRiskContributorsWithHttpInfoAsync(entityId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the contributors driving an entity's risk score over a fixed two-week window: the detection
   * rules, misconfigurations, and identity risks behind the score, ranked across types by their
   * score impact. The response also includes the per-type composition of the score and any
   * entity-level score modifiers. Use this endpoint to find what drives an entity's risk score. For
   * deeper investigation of the individual signals or findings, look up the returned <code>
   * signal_ids</code> and finding identifiers with the Security Signals and Security Findings APIs.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;EntityRiskContributorsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<EntityRiskContributorsResponse> getEntityRiskContributorsWithHttpInfo(
      String entityId, GetEntityRiskContributorsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getEntityRiskContributors";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'entityId' is set
    if (entityId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'entityId' when calling getEntityRiskContributors");
    }
    Long limit = parameters.limit;
    EntityRiskContributorsSort sort = parameters.sort;
    List<EntityRiskContributorType> filterType = parameters.filterType;
    List<SecurityEntityRiskScoreAttributesSeverity> filterSeverity = parameters.filterSeverity;
    List<String> filterLogSource = parameters.filterLogSource;
    Boolean filterContributingOnly = parameters.filterContributingOnly;
    // create path and map variables
    String localVarPath =
        "/api/v2/security/siem/entity_risks/{entity_id}/contributors"
            .replaceAll("\\{" + "entity_id" + "\\}", apiClient.escapeString(entityId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[type]", filterType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[severity]", filterSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[log_source]", filterLogSource));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[contributing_only]", filterContributingOnly));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.EntityRiskScoresApi.getEntityRiskContributors",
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
        new GenericType<EntityRiskContributorsResponse>() {});
  }

  /**
   * Get Entity Risk Contributors.
   *
   * <p>See {@link #getEntityRiskContributorsWithHttpInfo}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;EntityRiskContributorsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<EntityRiskContributorsResponse>>
      getEntityRiskContributorsWithHttpInfoAsync(
          String entityId, GetEntityRiskContributorsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getEntityRiskContributors";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<EntityRiskContributorsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'entityId' is set
    if (entityId == null) {
      CompletableFuture<ApiResponse<EntityRiskContributorsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'entityId' when calling getEntityRiskContributors"));
      return result;
    }
    Long limit = parameters.limit;
    EntityRiskContributorsSort sort = parameters.sort;
    List<EntityRiskContributorType> filterType = parameters.filterType;
    List<SecurityEntityRiskScoreAttributesSeverity> filterSeverity = parameters.filterSeverity;
    List<String> filterLogSource = parameters.filterLogSource;
    Boolean filterContributingOnly = parameters.filterContributingOnly;
    // create path and map variables
    String localVarPath =
        "/api/v2/security/siem/entity_risks/{entity_id}/contributors"
            .replaceAll("\\{" + "entity_id" + "\\}", apiClient.escapeString(entityId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "limit", limit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[type]", filterType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[severity]", filterSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[log_source]", filterLogSource));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[contributing_only]", filterContributingOnly));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.EntityRiskScoresApi.getEntityRiskContributors",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<EntityRiskContributorsResponse>> result =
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
        new GenericType<EntityRiskContributorsResponse>() {});
  }

  /**
   * Get Entity Risk Score.
   *
   * <p>See {@link #getEntityRiskScoreWithHttpInfo}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @return SecurityEntityRiskScoreResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityEntityRiskScoreResponse getEntityRiskScore(String entityId) throws ApiException {
    return getEntityRiskScoreWithHttpInfo(entityId).getData();
  }

  /**
   * Get Entity Risk Score.
   *
   * <p>See {@link #getEntityRiskScoreWithHttpInfoAsync}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @return CompletableFuture&lt;SecurityEntityRiskScoreResponse&gt;
   */
  public CompletableFuture<SecurityEntityRiskScoreResponse> getEntityRiskScoreAsync(
      String entityId) {
    return getEntityRiskScoreWithHttpInfoAsync(entityId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the risk score for a specific entity by its ID. Returns security risk assessment including
   * risk score, severity, detected signals, misconfigurations, and identity risks.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @return ApiResponse&lt;SecurityEntityRiskScoreResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityEntityRiskScoreResponse> getEntityRiskScoreWithHttpInfo(
      String entityId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getEntityRiskScore";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'entityId' is set
    if (entityId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'entityId' when calling getEntityRiskScore");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security-entities/risk-scores/{entity_id}"
            .replaceAll("\\{" + "entity_id" + "\\}", apiClient.escapeString(entityId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.EntityRiskScoresApi.getEntityRiskScore",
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
        new GenericType<SecurityEntityRiskScoreResponse>() {});
  }

  /**
   * Get Entity Risk Score.
   *
   * <p>See {@link #getEntityRiskScoreWithHttpInfo}.
   *
   * @param entityId The URL-encoded unique identifier for the entity. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityEntityRiskScoreResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityEntityRiskScoreResponse>>
      getEntityRiskScoreWithHttpInfoAsync(String entityId) {
    // Check if unstable operation is enabled
    String operationId = "getEntityRiskScore";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityEntityRiskScoreResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'entityId' is set
    if (entityId == null) {
      CompletableFuture<ApiResponse<SecurityEntityRiskScoreResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'entityId' when calling getEntityRiskScore"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security-entities/risk-scores/{entity_id}"
            .replaceAll("\\{" + "entity_id" + "\\}", apiClient.escapeString(entityId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.EntityRiskScoresApi.getEntityRiskScore",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityEntityRiskScoreResponse>> result =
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
        new GenericType<SecurityEntityRiskScoreResponse>() {});
  }

  /** Manage optional parameters to listEntityRiskScores. */
  public static class ListEntityRiskScoresOptionalParameters {
    private Long from;
    private Long to;
    private Long pageSize;
    private Long pageNumber;
    private String pageQueryId;
    private String filterSort;
    private String filterQuery;
    private List<String> entityType;

    /**
     * Set from.
     *
     * @param from Start time for the query in Unix timestamp (milliseconds). Defaults to 2 weeks
     *     ago. (optional)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters from(Long from) {
      this.from = from;
      return this;
    }

    /**
     * Set to.
     *
     * @param to End time for the query in Unix timestamp (milliseconds). Defaults to now.
     *     (optional)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters to(Long to) {
      this.to = to;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Size of the page to return. Maximum is 1000. (optional, default to 10)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Page number to return (1-indexed). (optional, default to 1)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set pageQueryId.
     *
     * @param pageQueryId Query ID for pagination consistency. (optional)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters pageQueryId(String pageQueryId) {
      this.pageQueryId = pageQueryId;
      return this;
    }

    /**
     * Set filterSort.
     *
     * @param filterSort Sort order for results. Format: <code>field:direction</code> where
     *     direction is <code>asc</code> or <code>desc</code>. Supported fields: <code>riskScore
     *     </code>, <code>lastDetected</code>, <code>firstDetected</code>, <code>entityName</code>,
     *     <code>signalsDetected</code>. (optional)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters filterSort(String filterSort) {
      this.filterSort = filterSort;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Supports filtering by entity attributes, risk scores, severity, and more.
     *     Terms take the form <code>field:value</code> and can be combined with the boolean
     *     operators <code>AND</code> and <code>OR</code>. Example: <code>
     *     severity:critical AND entityType:aws_iam_user</code> (optional)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set entityType.
     *
     * @param entityType Filter by entity type(s). Can specify multiple values. (optional)
     * @return ListEntityRiskScoresOptionalParameters
     */
    public ListEntityRiskScoresOptionalParameters entityType(List<String> entityType) {
      this.entityType = entityType;
      return this;
    }
  }

  /**
   * List Entity Risk Scores.
   *
   * <p>See {@link #listEntityRiskScoresWithHttpInfo}.
   *
   * @return SecurityEntityRiskScoresResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityEntityRiskScoresResponse listEntityRiskScores() throws ApiException {
    return listEntityRiskScoresWithHttpInfo(new ListEntityRiskScoresOptionalParameters()).getData();
  }

  /**
   * List Entity Risk Scores.
   *
   * <p>See {@link #listEntityRiskScoresWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityEntityRiskScoresResponse&gt;
   */
  public CompletableFuture<SecurityEntityRiskScoresResponse> listEntityRiskScoresAsync() {
    return listEntityRiskScoresWithHttpInfoAsync(new ListEntityRiskScoresOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Entity Risk Scores.
   *
   * <p>See {@link #listEntityRiskScoresWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityEntityRiskScoresResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityEntityRiskScoresResponse listEntityRiskScores(
      ListEntityRiskScoresOptionalParameters parameters) throws ApiException {
    return listEntityRiskScoresWithHttpInfo(parameters).getData();
  }

  /**
   * List Entity Risk Scores.
   *
   * <p>See {@link #listEntityRiskScoresWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityEntityRiskScoresResponse&gt;
   */
  public CompletableFuture<SecurityEntityRiskScoresResponse> listEntityRiskScoresAsync(
      ListEntityRiskScoresOptionalParameters parameters) {
    return listEntityRiskScoresWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of entity risk scores for your organization. Entity risk scores provide security
   * risk assessment for entities like cloud resources, identities, or services based on detected
   * signals, misconfigurations, and identity risks.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityEntityRiskScoresResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityEntityRiskScoresResponse> listEntityRiskScoresWithHttpInfo(
      ListEntityRiskScoresOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listEntityRiskScores";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long from = parameters.from;
    Long to = parameters.to;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String pageQueryId = parameters.pageQueryId;
    String filterSort = parameters.filterSort;
    String filterQuery = parameters.filterQuery;
    List<String> entityType = parameters.entityType;
    // create path and map variables
    String localVarPath = "/api/v2/security-entities/risk-scores";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[queryId]", pageQueryId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[sort]", filterSort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "entityType", entityType));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-detection",
            com.datadog.api.client.securitydetection.Version.VERSION,
            "v2.EntityRiskScoresApi.listEntityRiskScores",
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
        new GenericType<SecurityEntityRiskScoresResponse>() {});
  }

  /**
   * List Entity Risk Scores.
   *
   * <p>See {@link #listEntityRiskScoresWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityEntityRiskScoresResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityEntityRiskScoresResponse>>
      listEntityRiskScoresWithHttpInfoAsync(ListEntityRiskScoresOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listEntityRiskScores";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityEntityRiskScoresResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long from = parameters.from;
    Long to = parameters.to;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    String pageQueryId = parameters.pageQueryId;
    String filterSort = parameters.filterSort;
    String filterQuery = parameters.filterQuery;
    List<String> entityType = parameters.entityType;
    // create path and map variables
    String localVarPath = "/api/v2/security-entities/risk-scores";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[queryId]", pageQueryId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[sort]", filterSort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "entityType", entityType));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-detection",
              com.datadog.api.client.securitydetection.Version.VERSION,
              "v2.EntityRiskScoresApi.listEntityRiskScores",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityEntityRiskScoresResponse>> result =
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
        new GenericType<SecurityEntityRiskScoresResponse>() {});
  }
}
