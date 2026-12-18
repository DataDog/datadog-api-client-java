package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.ErrorTrackingIngestionSource;
import com.datadog.api.client.v2.model.ErrorTrackingIngestionSummaryResponse;
import com.datadog.api.client.v2.model.ErrorTrackingSkipReasonsResponse;
import com.datadog.api.client.v2.model.GetIssueIncludeQueryParameterItem;
import com.datadog.api.client.v2.model.IssueAddTeamOwnerRequest;
import com.datadog.api.client.v2.model.IssueImpactResponse;
import com.datadog.api.client.v2.model.IssueImpactedAccountsResponse;
import com.datadog.api.client.v2.model.IssueImpactedUsersResponse;
import com.datadog.api.client.v2.model.IssueResponse;
import com.datadog.api.client.v2.model.IssueSampleBias;
import com.datadog.api.client.v2.model.IssueSnoozeRequest;
import com.datadog.api.client.v2.model.IssueUpdateAssigneeRequest;
import com.datadog.api.client.v2.model.IssueUpdateStateRequest;
import com.datadog.api.client.v2.model.IssuesSearchRequest;
import com.datadog.api.client.v2.model.IssuesSearchResponse;
import com.datadog.api.client.v2.model.SearchIssuesIncludeQueryParameterItem;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ErrorTrackingApi {
  private ApiClient apiClient;

  public ErrorTrackingApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ErrorTrackingApi(ApiClient apiClient) {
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
   * Add a team owner to an issue.
   *
   * <p>See {@link #addErrorTrackingIssueTeamOwnerWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Team to add as an owner of the issue. (required)
   * @return IssueResponse
   * @throws ApiException if fails to make API call
   */
  public IssueResponse addErrorTrackingIssueTeamOwner(String issueId, IssueAddTeamOwnerRequest body)
      throws ApiException {
    return addErrorTrackingIssueTeamOwnerWithHttpInfo(issueId, body).getData();
  }

  /**
   * Add a team owner to an issue.
   *
   * <p>See {@link #addErrorTrackingIssueTeamOwnerWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Team to add as an owner of the issue. (required)
   * @return CompletableFuture&lt;IssueResponse&gt;
   */
  public CompletableFuture<IssueResponse> addErrorTrackingIssueTeamOwnerAsync(
      String issueId, IssueAddTeamOwnerRequest body) {
    return addErrorTrackingIssueTeamOwnerWithHttpInfoAsync(issueId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Add a team as an owner of an issue by <code>issue_id</code>, with the <code>manual</code>
   * reason. Adding a team that already owns the issue keeps its current reason. The response
   * includes the issue's team owners.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Team to add as an owner of the issue. (required)
   * @return ApiResponse&lt;IssueResponse&gt;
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
  public ApiResponse<IssueResponse> addErrorTrackingIssueTeamOwnerWithHttpInfo(
      String issueId, IssueAddTeamOwnerRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "addErrorTrackingIssueTeamOwner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'issueId' when calling addErrorTrackingIssueTeamOwner");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling addErrorTrackingIssueTeamOwner");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/team_owners"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.addErrorTrackingIssueTeamOwner",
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Add a team owner to an issue.
   *
   * <p>See {@link #addErrorTrackingIssueTeamOwnerWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Team to add as an owner of the issue. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;IssueResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueResponse>>
      addErrorTrackingIssueTeamOwnerWithHttpInfoAsync(
          String issueId, IssueAddTeamOwnerRequest body) {
    // Check if unstable operation is enabled
    String operationId = "addErrorTrackingIssueTeamOwner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'issueId' when calling"
                  + " addErrorTrackingIssueTeamOwner"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling addErrorTrackingIssueTeamOwner"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/team_owners"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.addErrorTrackingIssueTeamOwner",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Remove the assignee of an issue.
   *
   * <p>See {@link #deleteIssueAssigneeWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteIssueAssignee(String issueId) throws ApiException {
    deleteIssueAssigneeWithHttpInfo(issueId);
  }

  /**
   * Remove the assignee of an issue.
   *
   * <p>See {@link #deleteIssueAssigneeWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteIssueAssigneeAsync(String issueId) {
    return deleteIssueAssigneeWithHttpInfoAsync(issueId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Remove the assignee of an issue by <code>issue_id</code>.
   *
   * @param issueId The identifier of the issue. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteIssueAssigneeWithHttpInfo(String issueId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'issueId' when calling deleteIssueAssignee");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/assignee"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.deleteIssueAssignee",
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
   * Remove the assignee of an issue.
   *
   * <p>See {@link #deleteIssueAssigneeWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteIssueAssigneeWithHttpInfoAsync(String issueId) {
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'issueId' when calling deleteIssueAssignee"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/assignee"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.deleteIssueAssignee",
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

  /** Manage optional parameters to getErrorTrackingIngestionSummary. */
  public static class GetErrorTrackingIngestionSummaryOptionalParameters {
    private String filterQuery;
    private List<ErrorTrackingIngestionSource> filterSource;

    /**
     * Set filterQuery.
     *
     * @param filterQuery Event search query to scope the ingestion summary. (optional)
     * @return GetErrorTrackingIngestionSummaryOptionalParameters
     */
    public GetErrorTrackingIngestionSummaryOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterSource.
     *
     * @param filterSource Comma-separated list of sources to include. Allowed values are <code>apm
     *     </code>, <code>logs</code>, <code>rum</code>, and <code>llmobs</code>. (optional)
     * @return GetErrorTrackingIngestionSummaryOptionalParameters
     */
    public GetErrorTrackingIngestionSummaryOptionalParameters filterSource(
        List<ErrorTrackingIngestionSource> filterSource) {
      this.filterSource = filterSource;
      return this;
    }
  }

  /**
   * Get the Error Tracking ingestion summary.
   *
   * <p>See {@link #getErrorTrackingIngestionSummaryWithHttpInfo}.
   *
   * @param filterFrom Start of the time window, in milliseconds since the Unix epoch. Must be
   *     before <code>filter[to]</code>. (required)
   * @param filterTo End of the time window, in milliseconds since the Unix epoch. (required)
   * @return ErrorTrackingIngestionSummaryResponse
   * @throws ApiException if fails to make API call
   */
  public ErrorTrackingIngestionSummaryResponse getErrorTrackingIngestionSummary(
      Long filterFrom, Long filterTo) throws ApiException {
    return getErrorTrackingIngestionSummaryWithHttpInfo(
            filterFrom, filterTo, new GetErrorTrackingIngestionSummaryOptionalParameters())
        .getData();
  }

  /**
   * Get the Error Tracking ingestion summary.
   *
   * <p>See {@link #getErrorTrackingIngestionSummaryWithHttpInfoAsync}.
   *
   * @param filterFrom Start of the time window, in milliseconds since the Unix epoch. Must be
   *     before <code>filter[to]</code>. (required)
   * @param filterTo End of the time window, in milliseconds since the Unix epoch. (required)
   * @return CompletableFuture&lt;ErrorTrackingIngestionSummaryResponse&gt;
   */
  public CompletableFuture<ErrorTrackingIngestionSummaryResponse>
      getErrorTrackingIngestionSummaryAsync(Long filterFrom, Long filterTo) {
    return getErrorTrackingIngestionSummaryWithHttpInfoAsync(
            filterFrom, filterTo, new GetErrorTrackingIngestionSummaryOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the Error Tracking ingestion summary.
   *
   * <p>See {@link #getErrorTrackingIngestionSummaryWithHttpInfo}.
   *
   * @param filterFrom Start of the time window, in milliseconds since the Unix epoch. Must be
   *     before <code>filter[to]</code>. (required)
   * @param filterTo End of the time window, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return ErrorTrackingIngestionSummaryResponse
   * @throws ApiException if fails to make API call
   */
  public ErrorTrackingIngestionSummaryResponse getErrorTrackingIngestionSummary(
      Long filterFrom, Long filterTo, GetErrorTrackingIngestionSummaryOptionalParameters parameters)
      throws ApiException {
    return getErrorTrackingIngestionSummaryWithHttpInfo(filterFrom, filterTo, parameters).getData();
  }

  /**
   * Get the Error Tracking ingestion summary.
   *
   * <p>See {@link #getErrorTrackingIngestionSummaryWithHttpInfoAsync}.
   *
   * @param filterFrom Start of the time window, in milliseconds since the Unix epoch. Must be
   *     before <code>filter[to]</code>. (required)
   * @param filterTo End of the time window, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ErrorTrackingIngestionSummaryResponse&gt;
   */
  public CompletableFuture<ErrorTrackingIngestionSummaryResponse>
      getErrorTrackingIngestionSummaryAsync(
          Long filterFrom,
          Long filterTo,
          GetErrorTrackingIngestionSummaryOptionalParameters parameters) {
    return getErrorTrackingIngestionSummaryWithHttpInfoAsync(filterFrom, filterTo, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get counts of tracked and skipped errors per source over a time window, along with top
   * breakdowns and event search queries for each entry. The response omits sources that you don't
   * have read access to.
   *
   * @param filterFrom Start of the time window, in milliseconds since the Unix epoch. Must be
   *     before <code>filter[to]</code>. (required)
   * @param filterTo End of the time window, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ErrorTrackingIngestionSummaryResponse&gt;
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
  public ApiResponse<ErrorTrackingIngestionSummaryResponse>
      getErrorTrackingIngestionSummaryWithHttpInfo(
          Long filterFrom,
          Long filterTo,
          GetErrorTrackingIngestionSummaryOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getErrorTrackingIngestionSummary";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterFrom' when calling"
              + " getErrorTrackingIngestionSummary");
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterTo' when calling"
              + " getErrorTrackingIngestionSummary");
    }
    String filterQuery = parameters.filterQuery;
    List<ErrorTrackingIngestionSource> filterSource = parameters.filterSource;
    // create path and map variables
    String localVarPath = "/api/v2/error-tracking/ingestion/summary";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "filter[source]", filterSource));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.getErrorTrackingIngestionSummary",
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
        new GenericType<ErrorTrackingIngestionSummaryResponse>() {});
  }

  /**
   * Get the Error Tracking ingestion summary.
   *
   * <p>See {@link #getErrorTrackingIngestionSummaryWithHttpInfo}.
   *
   * @param filterFrom Start of the time window, in milliseconds since the Unix epoch. Must be
   *     before <code>filter[to]</code>. (required)
   * @param filterTo End of the time window, in milliseconds since the Unix epoch. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ErrorTrackingIngestionSummaryResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ErrorTrackingIngestionSummaryResponse>>
      getErrorTrackingIngestionSummaryWithHttpInfoAsync(
          Long filterFrom,
          Long filterTo,
          GetErrorTrackingIngestionSummaryOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getErrorTrackingIngestionSummary";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ErrorTrackingIngestionSummaryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      CompletableFuture<ApiResponse<ErrorTrackingIngestionSummaryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterFrom' when calling"
                  + " getErrorTrackingIngestionSummary"));
      return result;
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      CompletableFuture<ApiResponse<ErrorTrackingIngestionSummaryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterTo' when calling"
                  + " getErrorTrackingIngestionSummary"));
      return result;
    }
    String filterQuery = parameters.filterQuery;
    List<ErrorTrackingIngestionSource> filterSource = parameters.filterSource;
    // create path and map variables
    String localVarPath = "/api/v2/error-tracking/ingestion/summary";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "filter[source]", filterSource));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.getErrorTrackingIngestionSummary",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ErrorTrackingIngestionSummaryResponse>> result =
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
        new GenericType<ErrorTrackingIngestionSummaryResponse>() {});
  }

  /** Manage optional parameters to getErrorTrackingIssueImpactedAccounts. */
  public static class GetErrorTrackingIssueImpactedAccountsOptionalParameters {
    private String filterQuery;
    private List<String> filterSegmentIds;
    private List<String> filterSegmentNames;
    private Boolean filterSegmentOnly;
    private Long pageSize;

    /**
     * Set filterQuery.
     *
     * @param filterQuery Error search query that narrows the issue's errors. Only matching errors
     *     are counted. Parentheses must be balanced. (optional)
     * @return GetErrorTrackingIssueImpactedAccountsOptionalParameters
     */
    public GetErrorTrackingIssueImpactedAccountsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterSegmentIds.
     *
     * @param filterSegmentIds Comma-separated list of Product Analytics segment IDs to count the
     *     impact on. Up to 10 segments in total with <code>filter[segment_names]</code>. Segments
     *     that aren't enabled in the organization for the requested entity are ignored. (optional)
     * @return GetErrorTrackingIssueImpactedAccountsOptionalParameters
     */
    public GetErrorTrackingIssueImpactedAccountsOptionalParameters filterSegmentIds(
        List<String> filterSegmentIds) {
      this.filterSegmentIds = filterSegmentIds;
      return this;
    }

    /**
     * Set filterSegmentNames.
     *
     * @param filterSegmentNames Comma-separated list of Product Analytics segment names to count
     *     the impact on, case-insensitive. Up to 10 segments in total with <code>
     *     filter[segment_ids]</code>. (optional)
     * @return GetErrorTrackingIssueImpactedAccountsOptionalParameters
     */
    public GetErrorTrackingIssueImpactedAccountsOptionalParameters filterSegmentNames(
        List<String> filterSegmentNames) {
      this.filterSegmentNames = filterSegmentNames;
      return this;
    }

    /**
     * Set filterSegmentOnly.
     *
     * @param filterSegmentOnly Whether to list only the entries that belong to at least one
     *     requested segment. Without requested segments, no entries are listed. (optional, default
     *     to false)
     * @return GetErrorTrackingIssueImpactedAccountsOptionalParameters
     */
    public GetErrorTrackingIssueImpactedAccountsOptionalParameters filterSegmentOnly(
        Boolean filterSegmentOnly) {
      this.filterSegmentOnly = filterSegmentOnly;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum number of most affected entries to list. Entries of the requested
     *     segments can be listed in addition: see <code>accounts</code> and <code>users</code> in
     *     the response. (optional, default to 100)
     * @return GetErrorTrackingIssueImpactedAccountsOptionalParameters
     */
    public GetErrorTrackingIssueImpactedAccountsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * Get the accounts affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedAccountsWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return IssueImpactedAccountsResponse
   * @throws ApiException if fails to make API call
   */
  public IssueImpactedAccountsResponse getErrorTrackingIssueImpactedAccounts(
      String issueId, Long filterFrom, Long filterTo) throws ApiException {
    return getErrorTrackingIssueImpactedAccountsWithHttpInfo(
            issueId,
            filterFrom,
            filterTo,
            new GetErrorTrackingIssueImpactedAccountsOptionalParameters())
        .getData();
  }

  /**
   * Get the accounts affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedAccountsWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return CompletableFuture&lt;IssueImpactedAccountsResponse&gt;
   */
  public CompletableFuture<IssueImpactedAccountsResponse>
      getErrorTrackingIssueImpactedAccountsAsync(String issueId, Long filterFrom, Long filterTo) {
    return getErrorTrackingIssueImpactedAccountsWithHttpInfoAsync(
            issueId,
            filterFrom,
            filterTo,
            new GetErrorTrackingIssueImpactedAccountsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the accounts affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedAccountsWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return IssueImpactedAccountsResponse
   * @throws ApiException if fails to make API call
   */
  public IssueImpactedAccountsResponse getErrorTrackingIssueImpactedAccounts(
      String issueId,
      Long filterFrom,
      Long filterTo,
      GetErrorTrackingIssueImpactedAccountsOptionalParameters parameters)
      throws ApiException {
    return getErrorTrackingIssueImpactedAccountsWithHttpInfo(
            issueId, filterFrom, filterTo, parameters)
        .getData();
  }

  /**
   * Get the accounts affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedAccountsWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;IssueImpactedAccountsResponse&gt;
   */
  public CompletableFuture<IssueImpactedAccountsResponse>
      getErrorTrackingIssueImpactedAccountsAsync(
          String issueId,
          Long filterFrom,
          Long filterTo,
          GetErrorTrackingIssueImpactedAccountsOptionalParameters parameters) {
    return getErrorTrackingIssueImpactedAccountsWithHttpInfoAsync(
            issueId, filterFrom, filterTo, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the accounts affected by an issue over a time window, most errors first, and the impact on
   * the requested Product Analytics account segments. Returns 400 for a missing or invalid time
   * window, or an invalid filter or <code>page[size]</code>. Returns 403 if the caller lacks the
   * <code>error_tracking_read</code> or <code>rum_apps_read</code> permission, or does not have
   * access to the issue's data. Returns 404 if the issue doesn't exist.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;IssueImpactedAccountsResponse&gt;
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
  public ApiResponse<IssueImpactedAccountsResponse>
      getErrorTrackingIssueImpactedAccountsWithHttpInfo(
          String issueId,
          Long filterFrom,
          Long filterTo,
          GetErrorTrackingIssueImpactedAccountsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getErrorTrackingIssueImpactedAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'issueId' when calling"
              + " getErrorTrackingIssueImpactedAccounts");
    }

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterFrom' when calling"
              + " getErrorTrackingIssueImpactedAccounts");
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterTo' when calling"
              + " getErrorTrackingIssueImpactedAccounts");
    }
    String filterQuery = parameters.filterQuery;
    List<String> filterSegmentIds = parameters.filterSegmentIds;
    List<String> filterSegmentNames = parameters.filterSegmentNames;
    Boolean filterSegmentOnly = parameters.filterSegmentOnly;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/impact/accounts"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_ids]", filterSegmentIds));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_names]", filterSegmentNames));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[segment_only]", filterSegmentOnly));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.getErrorTrackingIssueImpactedAccounts",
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
        new GenericType<IssueImpactedAccountsResponse>() {});
  }

  /**
   * Get the accounts affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedAccountsWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;IssueImpactedAccountsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueImpactedAccountsResponse>>
      getErrorTrackingIssueImpactedAccountsWithHttpInfoAsync(
          String issueId,
          Long filterFrom,
          Long filterTo,
          GetErrorTrackingIssueImpactedAccountsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getErrorTrackingIssueImpactedAccounts";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<IssueImpactedAccountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueImpactedAccountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'issueId' when calling"
                  + " getErrorTrackingIssueImpactedAccounts"));
      return result;
    }

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      CompletableFuture<ApiResponse<IssueImpactedAccountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterFrom' when calling"
                  + " getErrorTrackingIssueImpactedAccounts"));
      return result;
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      CompletableFuture<ApiResponse<IssueImpactedAccountsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterTo' when calling"
                  + " getErrorTrackingIssueImpactedAccounts"));
      return result;
    }
    String filterQuery = parameters.filterQuery;
    List<String> filterSegmentIds = parameters.filterSegmentIds;
    List<String> filterSegmentNames = parameters.filterSegmentNames;
    Boolean filterSegmentOnly = parameters.filterSegmentOnly;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/impact/accounts"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_ids]", filterSegmentIds));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_names]", filterSegmentNames));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[segment_only]", filterSegmentOnly));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.getErrorTrackingIssueImpactedAccounts",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueImpactedAccountsResponse>> result =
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
        new GenericType<IssueImpactedAccountsResponse>() {});
  }

  /** Manage optional parameters to getErrorTrackingIssueImpactedUsers. */
  public static class GetErrorTrackingIssueImpactedUsersOptionalParameters {
    private String filterQuery;
    private List<String> filterSegmentIds;
    private List<String> filterSegmentNames;
    private Boolean filterSegmentOnly;
    private Long pageSize;

    /**
     * Set filterQuery.
     *
     * @param filterQuery Error search query that narrows the issue's errors. Only matching errors
     *     are counted. Parentheses must be balanced. (optional)
     * @return GetErrorTrackingIssueImpactedUsersOptionalParameters
     */
    public GetErrorTrackingIssueImpactedUsersOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterSegmentIds.
     *
     * @param filterSegmentIds Comma-separated list of Product Analytics segment IDs to count the
     *     impact on. Up to 10 segments in total with <code>filter[segment_names]</code>. Segments
     *     that aren't enabled in the organization for the requested entity are ignored. (optional)
     * @return GetErrorTrackingIssueImpactedUsersOptionalParameters
     */
    public GetErrorTrackingIssueImpactedUsersOptionalParameters filterSegmentIds(
        List<String> filterSegmentIds) {
      this.filterSegmentIds = filterSegmentIds;
      return this;
    }

    /**
     * Set filterSegmentNames.
     *
     * @param filterSegmentNames Comma-separated list of Product Analytics segment names to count
     *     the impact on, case-insensitive. Up to 10 segments in total with <code>
     *     filter[segment_ids]</code>. (optional)
     * @return GetErrorTrackingIssueImpactedUsersOptionalParameters
     */
    public GetErrorTrackingIssueImpactedUsersOptionalParameters filterSegmentNames(
        List<String> filterSegmentNames) {
      this.filterSegmentNames = filterSegmentNames;
      return this;
    }

    /**
     * Set filterSegmentOnly.
     *
     * @param filterSegmentOnly Whether to list only the entries that belong to at least one
     *     requested segment. Without requested segments, no entries are listed. (optional, default
     *     to false)
     * @return GetErrorTrackingIssueImpactedUsersOptionalParameters
     */
    public GetErrorTrackingIssueImpactedUsersOptionalParameters filterSegmentOnly(
        Boolean filterSegmentOnly) {
      this.filterSegmentOnly = filterSegmentOnly;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum number of most affected entries to list. Entries of the requested
     *     segments can be listed in addition: see <code>accounts</code> and <code>users</code> in
     *     the response. (optional, default to 100)
     * @return GetErrorTrackingIssueImpactedUsersOptionalParameters
     */
    public GetErrorTrackingIssueImpactedUsersOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }
  }

  /**
   * Get the users affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedUsersWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return IssueImpactedUsersResponse
   * @throws ApiException if fails to make API call
   */
  public IssueImpactedUsersResponse getErrorTrackingIssueImpactedUsers(
      String issueId, Long filterFrom, Long filterTo) throws ApiException {
    return getErrorTrackingIssueImpactedUsersWithHttpInfo(
            issueId,
            filterFrom,
            filterTo,
            new GetErrorTrackingIssueImpactedUsersOptionalParameters())
        .getData();
  }

  /**
   * Get the users affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedUsersWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return CompletableFuture&lt;IssueImpactedUsersResponse&gt;
   */
  public CompletableFuture<IssueImpactedUsersResponse> getErrorTrackingIssueImpactedUsersAsync(
      String issueId, Long filterFrom, Long filterTo) {
    return getErrorTrackingIssueImpactedUsersWithHttpInfoAsync(
            issueId,
            filterFrom,
            filterTo,
            new GetErrorTrackingIssueImpactedUsersOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the users affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedUsersWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return IssueImpactedUsersResponse
   * @throws ApiException if fails to make API call
   */
  public IssueImpactedUsersResponse getErrorTrackingIssueImpactedUsers(
      String issueId,
      Long filterFrom,
      Long filterTo,
      GetErrorTrackingIssueImpactedUsersOptionalParameters parameters)
      throws ApiException {
    return getErrorTrackingIssueImpactedUsersWithHttpInfo(issueId, filterFrom, filterTo, parameters)
        .getData();
  }

  /**
   * Get the users affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedUsersWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;IssueImpactedUsersResponse&gt;
   */
  public CompletableFuture<IssueImpactedUsersResponse> getErrorTrackingIssueImpactedUsersAsync(
      String issueId,
      Long filterFrom,
      Long filterTo,
      GetErrorTrackingIssueImpactedUsersOptionalParameters parameters) {
    return getErrorTrackingIssueImpactedUsersWithHttpInfoAsync(
            issueId, filterFrom, filterTo, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the users affected by an issue over a time window, most errors first, and the impact on the
   * requested Product Analytics user segments. Returns 400 for a missing or invalid time window, or
   * an invalid filter or <code>page[size]</code>. Returns 403 if the caller lacks the <code>
   * error_tracking_read</code> or <code>rum_apps_read</code> permission, or does not have access to
   * the issue's data. Returns 404 if the issue doesn't exist.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;IssueImpactedUsersResponse&gt;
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
  public ApiResponse<IssueImpactedUsersResponse> getErrorTrackingIssueImpactedUsersWithHttpInfo(
      String issueId,
      Long filterFrom,
      Long filterTo,
      GetErrorTrackingIssueImpactedUsersOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getErrorTrackingIssueImpactedUsers";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'issueId' when calling"
              + " getErrorTrackingIssueImpactedUsers");
    }

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterFrom' when calling"
              + " getErrorTrackingIssueImpactedUsers");
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterTo' when calling"
              + " getErrorTrackingIssueImpactedUsers");
    }
    String filterQuery = parameters.filterQuery;
    List<String> filterSegmentIds = parameters.filterSegmentIds;
    List<String> filterSegmentNames = parameters.filterSegmentNames;
    Boolean filterSegmentOnly = parameters.filterSegmentOnly;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/impact/users"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_ids]", filterSegmentIds));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_names]", filterSegmentNames));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[segment_only]", filterSegmentOnly));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.getErrorTrackingIssueImpactedUsers",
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
        new GenericType<IssueImpactedUsersResponse>() {});
  }

  /**
   * Get the users affected by an issue.
   *
   * <p>See {@link #getErrorTrackingIssueImpactedUsersWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;IssueImpactedUsersResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueImpactedUsersResponse>>
      getErrorTrackingIssueImpactedUsersWithHttpInfoAsync(
          String issueId,
          Long filterFrom,
          Long filterTo,
          GetErrorTrackingIssueImpactedUsersOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getErrorTrackingIssueImpactedUsers";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<IssueImpactedUsersResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueImpactedUsersResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'issueId' when calling"
                  + " getErrorTrackingIssueImpactedUsers"));
      return result;
    }

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      CompletableFuture<ApiResponse<IssueImpactedUsersResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterFrom' when calling"
                  + " getErrorTrackingIssueImpactedUsers"));
      return result;
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      CompletableFuture<ApiResponse<IssueImpactedUsersResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterTo' when calling"
                  + " getErrorTrackingIssueImpactedUsers"));
      return result;
    }
    String filterQuery = parameters.filterQuery;
    List<String> filterSegmentIds = parameters.filterSegmentIds;
    List<String> filterSegmentNames = parameters.filterSegmentNames;
    Boolean filterSegmentOnly = parameters.filterSegmentOnly;
    Long pageSize = parameters.pageSize;
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/impact/users"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_ids]", filterSegmentIds));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[segment_names]", filterSegmentNames));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[segment_only]", filterSegmentOnly));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.getErrorTrackingIssueImpactedUsers",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueImpactedUsersResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssueImpactedUsersResponse>() {});
  }

  /** Manage optional parameters to getIssue. */
  public static class GetIssueOptionalParameters {
    private List<GetIssueIncludeQueryParameterItem> include;
    private List<IssueSampleBias> filterSamplesBiases;

    /**
     * Set include.
     *
     * @param include Comma-separated list of relationship objects that should be included in the
     *     response. Possible values are <code>assignee</code>, <code>bits_investigation</code>,
     *     <code>case</code>, <code>lifecycle</code>, <code>pull_requests</code>, <code>samples
     *     </code>, <code>team_owners</code>, and <code>watches</code>. Values must not contain
     *     spaces. <code>case</code> and <code>assignee</code> return nothing, without an error, if
     *     the caller lacks the <code>cases_read</code> permission. <code>case</code> doesn't
     *     include the case's comments: read them with the Case Management <code>ListCaseTimeline
     *     </code> endpoint, using the case ID. (optional)
     * @return GetIssueOptionalParameters
     */
    public GetIssueOptionalParameters include(List<GetIssueIncludeQueryParameterItem> include) {
      this.include = include;
      return this;
    }

    /**
     * Set filterSamplesBiases.
     *
     * @param filterSamplesBiases Comma-separated list of biases used to pick the samples returned
     *     with <code>include=samples</code>. Requires <code>include=samples</code>. Defaults to all
     *     biases. (optional)
     * @return GetIssueOptionalParameters
     */
    public GetIssueOptionalParameters filterSamplesBiases(
        List<IssueSampleBias> filterSamplesBiases) {
      this.filterSamplesBiases = filterSamplesBiases;
      return this;
    }
  }

  /**
   * Get the details of an error tracking issue.
   *
   * <p>See {@link #getIssueWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @return IssueResponse
   * @throws ApiException if fails to make API call
   */
  public IssueResponse getIssue(String issueId) throws ApiException {
    return getIssueWithHttpInfo(issueId, new GetIssueOptionalParameters()).getData();
  }

  /**
   * Get the details of an error tracking issue.
   *
   * <p>See {@link #getIssueWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @return CompletableFuture&lt;IssueResponse&gt;
   */
  public CompletableFuture<IssueResponse> getIssueAsync(String issueId) {
    return getIssueWithHttpInfoAsync(issueId, new GetIssueOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of an error tracking issue.
   *
   * <p>See {@link #getIssueWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param parameters Optional parameters for the request.
   * @return IssueResponse
   * @throws ApiException if fails to make API call
   */
  public IssueResponse getIssue(String issueId, GetIssueOptionalParameters parameters)
      throws ApiException {
    return getIssueWithHttpInfo(issueId, parameters).getData();
  }

  /**
   * Get the details of an error tracking issue.
   *
   * <p>See {@link #getIssueWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;IssueResponse&gt;
   */
  public CompletableFuture<IssueResponse> getIssueAsync(
      String issueId, GetIssueOptionalParameters parameters) {
    return getIssueWithHttpInfoAsync(issueId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve the full details for a specific error tracking issue, including attributes and
   * relationships. Returns 403 if the caller lacks the <code>error_tracking_read</code> permission
   * or does not have access to the issue's data.
   *
   * @param issueId The identifier of the issue. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;IssueResponse&gt;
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
  public ApiResponse<IssueResponse> getIssueWithHttpInfo(
      String issueId, GetIssueOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(400, "Missing the required parameter 'issueId' when calling getIssue");
    }
    List<GetIssueIncludeQueryParameterItem> include = parameters.include;
    List<IssueSampleBias> filterSamplesBiases = parameters.filterSamplesBiases;
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[samples.biases]", filterSamplesBiases));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.getIssue",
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Get the details of an error tracking issue.
   *
   * <p>See {@link #getIssueWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;IssueResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueResponse>> getIssueWithHttpInfoAsync(
      String issueId, GetIssueOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'issueId' when calling getIssue"));
      return result;
    }
    List<GetIssueIncludeQueryParameterItem> include = parameters.include;
    List<IssueSampleBias> filterSamplesBiases = parameters.filterSamplesBiases;
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("csv", "filter[samples.biases]", filterSamplesBiases));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.getIssue",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Get the impact of an error tracking issue.
   *
   * <p>See {@link #getIssueImpactWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return IssueImpactResponse
   * @throws ApiException if fails to make API call
   */
  public IssueImpactResponse getIssueImpact(String issueId, Long filterFrom, Long filterTo)
      throws ApiException {
    return getIssueImpactWithHttpInfo(issueId, filterFrom, filterTo).getData();
  }

  /**
   * Get the impact of an error tracking issue.
   *
   * <p>See {@link #getIssueImpactWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return CompletableFuture&lt;IssueImpactResponse&gt;
   */
  public CompletableFuture<IssueImpactResponse> getIssueImpactAsync(
      String issueId, Long filterFrom, Long filterTo) {
    return getIssueImpactWithHttpInfoAsync(issueId, filterFrom, filterTo)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get an issue's impact over a time window: its error counts by source, and the users, sessions,
   * accounts, RUM views, and endpoints it affects most. Returns 403 if the caller lacks the <code>
   * error_tracking_read</code> permission or does not have access to the issue's data.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return ApiResponse&lt;IssueImpactResponse&gt;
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
  public ApiResponse<IssueImpactResponse> getIssueImpactWithHttpInfo(
      String issueId, Long filterFrom, Long filterTo) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getIssueImpact";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'issueId' when calling getIssueImpact");
    }

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterFrom' when calling getIssueImpact");
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterTo' when calling getIssueImpact");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/impact"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.getIssueImpact",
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
        new GenericType<IssueImpactResponse>() {});
  }

  /**
   * Get the impact of an error tracking issue.
   *
   * <p>See {@link #getIssueImpactWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param filterFrom Start of the time window, inclusive, in milliseconds since the Unix epoch.
   *     The window is evaluated in whole seconds: <code>filter[from]</code> is rounded down to the
   *     second. Must be in an earlier second than <code>filter[to]</code>, otherwise the request
   *     returns 400. (required)
   * @param filterTo End of the time window, exclusive, in milliseconds since the Unix epoch. The
   *     window is evaluated in whole seconds: <code>filter[to]</code> is rounded down to the
   *     second. To include the issue's latest error, use its <code>last_seen</code> plus 1000.
   *     (required)
   * @return CompletableFuture&lt;ApiResponse&lt;IssueImpactResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueImpactResponse>> getIssueImpactWithHttpInfoAsync(
      String issueId, Long filterFrom, Long filterTo) {
    // Check if unstable operation is enabled
    String operationId = "getIssueImpact";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<IssueImpactResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueImpactResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'issueId' when calling getIssueImpact"));
      return result;
    }

    // verify the required parameter 'filterFrom' is set
    if (filterFrom == null) {
      CompletableFuture<ApiResponse<IssueImpactResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'filterFrom' when calling getIssueImpact"));
      return result;
    }

    // verify the required parameter 'filterTo' is set
    if (filterTo == null) {
      CompletableFuture<ApiResponse<IssueImpactResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'filterTo' when calling getIssueImpact"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/impact"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.getIssueImpact",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueImpactResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssueImpactResponse>() {});
  }

  /** Manage optional parameters to listErrorTrackingSkipReasons. */
  public static class ListErrorTrackingSkipReasonsOptionalParameters {
    private List<String> filterId;
    private List<ErrorTrackingIngestionSource> filterSource;

    /**
     * Set filterId.
     *
     * @param filterId Comma-separated list of skip reason IDs to return. (optional)
     * @return ListErrorTrackingSkipReasonsOptionalParameters
     */
    public ListErrorTrackingSkipReasonsOptionalParameters filterId(List<String> filterId) {
      this.filterId = filterId;
      return this;
    }

    /**
     * Set filterSource.
     *
     * @param filterSource Comma-separated list of sources to include. Allowed values are <code>apm
     *     </code>, <code>logs</code>, <code>rum</code>, and <code>llmobs</code>. (optional)
     * @return ListErrorTrackingSkipReasonsOptionalParameters
     */
    public ListErrorTrackingSkipReasonsOptionalParameters filterSource(
        List<ErrorTrackingIngestionSource> filterSource) {
      this.filterSource = filterSource;
      return this;
    }
  }

  /**
   * List Error Tracking skip reasons.
   *
   * <p>See {@link #listErrorTrackingSkipReasonsWithHttpInfo}.
   *
   * @return ErrorTrackingSkipReasonsResponse
   * @throws ApiException if fails to make API call
   */
  public ErrorTrackingSkipReasonsResponse listErrorTrackingSkipReasons() throws ApiException {
    return listErrorTrackingSkipReasonsWithHttpInfo(
            new ListErrorTrackingSkipReasonsOptionalParameters())
        .getData();
  }

  /**
   * List Error Tracking skip reasons.
   *
   * <p>See {@link #listErrorTrackingSkipReasonsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ErrorTrackingSkipReasonsResponse&gt;
   */
  public CompletableFuture<ErrorTrackingSkipReasonsResponse> listErrorTrackingSkipReasonsAsync() {
    return listErrorTrackingSkipReasonsWithHttpInfoAsync(
            new ListErrorTrackingSkipReasonsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List Error Tracking skip reasons.
   *
   * <p>See {@link #listErrorTrackingSkipReasonsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ErrorTrackingSkipReasonsResponse
   * @throws ApiException if fails to make API call
   */
  public ErrorTrackingSkipReasonsResponse listErrorTrackingSkipReasons(
      ListErrorTrackingSkipReasonsOptionalParameters parameters) throws ApiException {
    return listErrorTrackingSkipReasonsWithHttpInfo(parameters).getData();
  }

  /**
   * List Error Tracking skip reasons.
   *
   * <p>See {@link #listErrorTrackingSkipReasonsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ErrorTrackingSkipReasonsResponse&gt;
   */
  public CompletableFuture<ErrorTrackingSkipReasonsResponse> listErrorTrackingSkipReasonsAsync(
      ListErrorTrackingSkipReasonsOptionalParameters parameters) {
    return listErrorTrackingSkipReasonsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the reasons Error Tracking can skip errors. Each skip reason includes its category,
   * severity, the settings page where it's managed, and per-source explanations, resolutions, and
   * links.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ErrorTrackingSkipReasonsResponse&gt;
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
  public ApiResponse<ErrorTrackingSkipReasonsResponse> listErrorTrackingSkipReasonsWithHttpInfo(
      ListErrorTrackingSkipReasonsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listErrorTrackingSkipReasons";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    List<String> filterId = parameters.filterId;
    List<ErrorTrackingIngestionSource> filterSource = parameters.filterSource;
    // create path and map variables
    String localVarPath = "/api/v2/error-tracking/ingestion/skip_reasons";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "filter[id]", filterId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "filter[source]", filterSource));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.listErrorTrackingSkipReasons",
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
        new GenericType<ErrorTrackingSkipReasonsResponse>() {});
  }

  /**
   * List Error Tracking skip reasons.
   *
   * <p>See {@link #listErrorTrackingSkipReasonsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ErrorTrackingSkipReasonsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ErrorTrackingSkipReasonsResponse>>
      listErrorTrackingSkipReasonsWithHttpInfoAsync(
          ListErrorTrackingSkipReasonsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listErrorTrackingSkipReasons";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ErrorTrackingSkipReasonsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    List<String> filterId = parameters.filterId;
    List<ErrorTrackingIngestionSource> filterSource = parameters.filterSource;
    // create path and map variables
    String localVarPath = "/api/v2/error-tracking/ingestion/skip_reasons";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "filter[id]", filterId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "filter[source]", filterSource));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.listErrorTrackingSkipReasons",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ErrorTrackingSkipReasonsResponse>> result =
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
        new GenericType<ErrorTrackingSkipReasonsResponse>() {});
  }

  /**
   * Remove a team owner from an issue.
   *
   * <p>See {@link #removeErrorTrackingIssueTeamOwnerWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param teamId ID of the team to remove from the issue's owners. (required)
   * @throws ApiException if fails to make API call
   */
  public void removeErrorTrackingIssueTeamOwner(String issueId, String teamId) throws ApiException {
    removeErrorTrackingIssueTeamOwnerWithHttpInfo(issueId, teamId);
  }

  /**
   * Remove a team owner from an issue.
   *
   * <p>See {@link #removeErrorTrackingIssueTeamOwnerWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param teamId ID of the team to remove from the issue's owners. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> removeErrorTrackingIssueTeamOwnerAsync(
      String issueId, String teamId) {
    return removeErrorTrackingIssueTeamOwnerWithHttpInfoAsync(issueId, teamId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Remove a team from the owners of an issue by <code>issue_id</code> and <code>team_id</code>,
   * whatever its ownership reason. Automatic ownership does not add the team back. Removing a team
   * that does not own the issue succeeds.
   *
   * @param issueId The identifier of the issue. (required)
   * @param teamId ID of the team to remove from the issue's owners. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> removeErrorTrackingIssueTeamOwnerWithHttpInfo(
      String issueId, String teamId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "removeErrorTrackingIssueTeamOwner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'issueId' when calling"
              + " removeErrorTrackingIssueTeamOwner");
    }

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'teamId' when calling removeErrorTrackingIssueTeamOwner");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/team_owners/{team_id}"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()))
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.removeErrorTrackingIssueTeamOwner",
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
   * Remove a team owner from an issue.
   *
   * <p>See {@link #removeErrorTrackingIssueTeamOwnerWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param teamId ID of the team to remove from the issue's owners. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> removeErrorTrackingIssueTeamOwnerWithHttpInfoAsync(
      String issueId, String teamId) {
    // Check if unstable operation is enabled
    String operationId = "removeErrorTrackingIssueTeamOwner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'issueId' when calling"
                  + " removeErrorTrackingIssueTeamOwner"));
      return result;
    }

    // verify the required parameter 'teamId' is set
    if (teamId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'teamId' when calling"
                  + " removeErrorTrackingIssueTeamOwner"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/team_owners/{team_id}"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()))
            .replaceAll("\\{" + "team_id" + "\\}", apiClient.escapeString(teamId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.removeErrorTrackingIssueTeamOwner",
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

  /** Manage optional parameters to searchIssues. */
  public static class SearchIssuesOptionalParameters {
    private List<SearchIssuesIncludeQueryParameterItem> include;

    /**
     * Set include.
     *
     * @param include Comma-separated list of relationship objects that should be included in the
     *     response. Possible values are <code>issue</code>, <code>issue.assignee</code>, <code>
     *     issue.bits_investigation</code>, <code>issue.case</code>, <code>issue.impacted_sessions
     *     </code>, <code>issue.impacted_users</code>, <code>issue.pull_requests</code>, <code>
     *     issue.team_owners</code>, and <code>issue.watches</code>. Search results don't include
     *     curated samples. (optional)
     * @return SearchIssuesOptionalParameters
     */
    public SearchIssuesOptionalParameters include(
        List<SearchIssuesIncludeQueryParameterItem> include) {
      this.include = include;
      return this;
    }
  }

  /**
   * Search error tracking issues.
   *
   * <p>See {@link #searchIssuesWithHttpInfo}.
   *
   * @param body Search issues request payload. (required)
   * @return IssuesSearchResponse
   * @throws ApiException if fails to make API call
   */
  public IssuesSearchResponse searchIssues(IssuesSearchRequest body) throws ApiException {
    return searchIssuesWithHttpInfo(body, new SearchIssuesOptionalParameters()).getData();
  }

  /**
   * Search error tracking issues.
   *
   * <p>See {@link #searchIssuesWithHttpInfoAsync}.
   *
   * @param body Search issues request payload. (required)
   * @return CompletableFuture&lt;IssuesSearchResponse&gt;
   */
  public CompletableFuture<IssuesSearchResponse> searchIssuesAsync(IssuesSearchRequest body) {
    return searchIssuesWithHttpInfoAsync(body, new SearchIssuesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search error tracking issues.
   *
   * <p>See {@link #searchIssuesWithHttpInfo}.
   *
   * @param body Search issues request payload. (required)
   * @param parameters Optional parameters for the request.
   * @return IssuesSearchResponse
   * @throws ApiException if fails to make API call
   */
  public IssuesSearchResponse searchIssues(
      IssuesSearchRequest body, SearchIssuesOptionalParameters parameters) throws ApiException {
    return searchIssuesWithHttpInfo(body, parameters).getData();
  }

  /**
   * Search error tracking issues.
   *
   * <p>See {@link #searchIssuesWithHttpInfoAsync}.
   *
   * @param body Search issues request payload. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;IssuesSearchResponse&gt;
   */
  public CompletableFuture<IssuesSearchResponse> searchIssuesAsync(
      IssuesSearchRequest body, SearchIssuesOptionalParameters parameters) {
    return searchIssuesWithHttpInfoAsync(body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search issues endpoint allows you to programmatically search for issues within your
   * organization. This endpoint returns a list of issues that match a given search query, following
   * the event search syntax. The search results are limited to a maximum of 100 issues per issue
   * state. Returns 400 if neither <code>track</code> nor <code>persona</code> is specified, or if a
   * <code>team_ids</code> value does not match an existing team.
   *
   * @param body Search issues request payload. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;IssuesSearchResponse&gt;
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
  public ApiResponse<IssuesSearchResponse> searchIssuesWithHttpInfo(
      IssuesSearchRequest body, SearchIssuesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling searchIssues");
    }
    List<SearchIssuesIncludeQueryParameterItem> include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/error-tracking/issues/search";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.searchIssues",
            localVarPath,
            localVarQueryParams,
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
        new GenericType<IssuesSearchResponse>() {});
  }

  /**
   * Search error tracking issues.
   *
   * <p>See {@link #searchIssuesWithHttpInfo}.
   *
   * @param body Search issues request payload. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;IssuesSearchResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssuesSearchResponse>> searchIssuesWithHttpInfoAsync(
      IssuesSearchRequest body, SearchIssuesOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<IssuesSearchResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling searchIssues"));
      return result;
    }
    List<SearchIssuesIncludeQueryParameterItem> include = parameters.include;
    // create path and map variables
    String localVarPath = "/api/v2/error-tracking/issues/search";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "include", include));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.searchIssues",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssuesSearchResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssuesSearchResponse>() {});
  }

  /**
   * Snooze an issue.
   *
   * <p>See {@link #snoozeIssueWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Snooze issue request payload. (required)
   * @return IssueResponse
   * @throws ApiException if fails to make API call
   */
  public IssueResponse snoozeIssue(String issueId, IssueSnoozeRequest body) throws ApiException {
    return snoozeIssueWithHttpInfo(issueId, body).getData();
  }

  /**
   * Snooze an issue.
   *
   * <p>See {@link #snoozeIssueWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Snooze issue request payload. (required)
   * @return CompletableFuture&lt;IssueResponse&gt;
   */
  public CompletableFuture<IssueResponse> snoozeIssueAsync(
      String issueId, IssueSnoozeRequest body) {
    return snoozeIssueWithHttpInfoAsync(issueId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Snooze an issue by <code>issue_id</code>: move it to <code>IGNORED</code> until a condition is
   * met, then back to <code>OPEN</code>. The condition can be a number of occurrences, a number of
   * distinct values of an attribute such as <code>@usr.id</code>, an elapsed time, or any or all of
   * several conditions. Snoozing an issue that is already snoozed replaces its snooze. Updating the
   * state of the issue with <code>UpdateIssueState</code> cancels the snooze. The response includes
   * the watch that reopens the issue.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Snooze issue request payload. (required)
   * @return ApiResponse&lt;IssueResponse&gt;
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
  public ApiResponse<IssueResponse> snoozeIssueWithHttpInfo(String issueId, IssueSnoozeRequest body)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "snoozeIssue";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'issueId' when calling snoozeIssue");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling snoozeIssue");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/snooze"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.snoozeIssue",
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Snooze an issue.
   *
   * <p>See {@link #snoozeIssueWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Snooze issue request payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;IssueResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueResponse>> snoozeIssueWithHttpInfoAsync(
      String issueId, IssueSnoozeRequest body) {
    // Check if unstable operation is enabled
    String operationId = "snoozeIssue";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'issueId' when calling snoozeIssue"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling snoozeIssue"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/snooze"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.snoozeIssue",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Update the assignee of an issue.
   *
   * <p>See {@link #updateIssueAssigneeWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue assignee request payload. (required)
   * @return IssueResponse
   * @throws ApiException if fails to make API call
   */
  public IssueResponse updateIssueAssignee(String issueId, IssueUpdateAssigneeRequest body)
      throws ApiException {
    return updateIssueAssigneeWithHttpInfo(issueId, body).getData();
  }

  /**
   * Update the assignee of an issue.
   *
   * <p>See {@link #updateIssueAssigneeWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue assignee request payload. (required)
   * @return CompletableFuture&lt;IssueResponse&gt;
   */
  public CompletableFuture<IssueResponse> updateIssueAssigneeAsync(
      String issueId, IssueUpdateAssigneeRequest body) {
    return updateIssueAssigneeWithHttpInfoAsync(issueId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the assignee of an issue by <code>issue_id</code>.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue assignee request payload. (required)
   * @return ApiResponse&lt;IssueResponse&gt;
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
  public ApiResponse<IssueResponse> updateIssueAssigneeWithHttpInfo(
      String issueId, IssueUpdateAssigneeRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'issueId' when calling updateIssueAssignee");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateIssueAssignee");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/assignee"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.updateIssueAssignee",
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Update the assignee of an issue.
   *
   * <p>See {@link #updateIssueAssigneeWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue assignee request payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;IssueResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueResponse>> updateIssueAssigneeWithHttpInfoAsync(
      String issueId, IssueUpdateAssigneeRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'issueId' when calling updateIssueAssignee"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateIssueAssignee"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/assignee"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.updateIssueAssignee",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Update the state of an issue.
   *
   * <p>See {@link #updateIssueStateWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue state request payload. (required)
   * @return IssueResponse
   * @throws ApiException if fails to make API call
   */
  public IssueResponse updateIssueState(String issueId, IssueUpdateStateRequest body)
      throws ApiException {
    return updateIssueStateWithHttpInfo(issueId, body).getData();
  }

  /**
   * Update the state of an issue.
   *
   * <p>See {@link #updateIssueStateWithHttpInfoAsync}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue state request payload. (required)
   * @return CompletableFuture&lt;IssueResponse&gt;
   */
  public CompletableFuture<IssueResponse> updateIssueStateAsync(
      String issueId, IssueUpdateStateRequest body) {
    return updateIssueStateWithHttpInfoAsync(issueId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the state of an issue by <code>issue_id</code>. Use this endpoint to move an issue
   * between states such as <code>OPEN</code>, <code>RESOLVED</code>, or <code>IGNORED</code>.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue state request payload. (required)
   * @return ApiResponse&lt;IssueResponse&gt;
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
  public ApiResponse<IssueResponse> updateIssueStateWithHttpInfo(
      String issueId, IssueUpdateStateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'issueId' when calling updateIssueState");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateIssueState");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/state"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ErrorTrackingApi.updateIssueState",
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
        new GenericType<IssueResponse>() {});
  }

  /**
   * Update the state of an issue.
   *
   * <p>See {@link #updateIssueStateWithHttpInfo}.
   *
   * @param issueId The identifier of the issue. (required)
   * @param body Update issue state request payload. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;IssueResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IssueResponse>> updateIssueStateWithHttpInfoAsync(
      String issueId, IssueUpdateStateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'issueId' is set
    if (issueId == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'issueId' when calling updateIssueState"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateIssueState"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/error-tracking/issues/{issue_id}/state"
            .replaceAll("\\{" + "issue_id" + "\\}", apiClient.escapeString(issueId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ErrorTrackingApi.updateIssueState",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IssueResponse>> result = new CompletableFuture<>();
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
        new GenericType<IssueResponse>() {});
  }
}
