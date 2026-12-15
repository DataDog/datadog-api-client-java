package com.datadog.api.client.rum.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.PaginationIterable;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.rum.v2.model.ListSourcemapsResponse;
import com.datadog.api.client.rum.v2.model.RUMAggregateRequest;
import com.datadog.api.client.rum.v2.model.RUMAnalyticsAggregateResponse;
import com.datadog.api.client.rum.v2.model.RUMApplicationCreateRequest;
import com.datadog.api.client.rum.v2.model.RUMApplicationResponse;
import com.datadog.api.client.rum.v2.model.RUMApplicationUpdateRequest;
import com.datadog.api.client.rum.v2.model.RUMApplicationsResponse;
import com.datadog.api.client.rum.v2.model.RUMEvent;
import com.datadog.api.client.rum.v2.model.RUMEventProcessingState;
import com.datadog.api.client.rum.v2.model.RUMEventsResponse;
import com.datadog.api.client.rum.v2.model.RUMGeoIPProcessingResponse;
import com.datadog.api.client.rum.v2.model.RUMGeoIPProcessingUpdateRequest;
import com.datadog.api.client.rum.v2.model.RUMProductAnalyticsRetentionState;
import com.datadog.api.client.rum.v2.model.RUMQueryPageOptions;
import com.datadog.api.client.rum.v2.model.RUMSearchEventsRequest;
import com.datadog.api.client.rum.v2.model.RUMSort;
import com.datadog.api.client.rum.v2.model.RUMTimeseriesAggregateResponse;
import com.datadog.api.client.rum.v2.model.RUMTimeseriesAggregation;
import com.datadog.api.client.rum.v2.model.RUMTimeseriesName;
import com.datadog.api.client.rum.v2.model.RUMTimeseriesResponse;
import com.datadog.api.client.rum.v2.model.ServiceRepositoryInfoRequest;
import com.datadog.api.client.rum.v2.model.ServiceRepositoryInfoResponse;
import com.datadog.api.client.rum.v2.model.SourcemapFileResponse;
import com.datadog.api.client.rum.v2.model.SourcemapMapKind;
import com.datadog.api.client.rum.v2.model.SourcemapSearchBy;
import com.datadog.api.client.rum.v2.model.SourcemapSymbolType;
import com.datadog.api.client.rum.v2.model.SourcemapsResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RumApi {
  private ApiClient apiClient;

  public RumApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public RumApi(ApiClient apiClient) {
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
   * Aggregate RUM events.
   *
   * <p>See {@link #aggregateRUMEventsWithHttpInfo}.
   *
   * @param body (required)
   * @return RUMAnalyticsAggregateResponse
   * @throws ApiException if fails to make API call
   */
  public RUMAnalyticsAggregateResponse aggregateRUMEvents(RUMAggregateRequest body)
      throws ApiException {
    return aggregateRUMEventsWithHttpInfo(body).getData();
  }

  /**
   * Aggregate RUM events.
   *
   * <p>See {@link #aggregateRUMEventsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;RUMAnalyticsAggregateResponse&gt;
   */
  public CompletableFuture<RUMAnalyticsAggregateResponse> aggregateRUMEventsAsync(
      RUMAggregateRequest body) {
    return aggregateRUMEventsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Aggregate RUM events into buckets of computed metrics and timeseries. Use this endpoint for
   * counts, percentiles, top-N breakdowns, and timeseries. To read individual events, use <code>
   * SearchRUMEvents</code> or <code>ListRUMEvents</code>.
   *
   * <p><code>filter</code> selects the events with the <a
   * href="https://docs.datadoghq.com/real_user_monitoring/explorer/search_syntax/">RUM search
   * syntax</a> and a time range (<code>from</code> and <code>to</code> accept date math such as
   * <code>now-15m</code>, ISO 8601 dates, and timestamps in milliseconds). Each <code>compute
   * </code> rule produces one value (<code>type: total</code>) or one list of time points (<code>
   * type: timeseries</code>) per bucket, keyed <code>c0</code>, <code>c1</code>, and so on, in the
   * response. Each <code>group_by</code> rule splits the events into buckets by a facet, returned
   * in <code>by</code>. Use <code>histogram</code> on a numeric facet to bucket it by ranges.
   *
   * @param body (required)
   * @return ApiResponse&lt;RUMAnalyticsAggregateResponse&gt;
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
  public ApiResponse<RUMAnalyticsAggregateResponse> aggregateRUMEventsWithHttpInfo(
      RUMAggregateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling aggregateRUMEvents");
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/analytics/aggregate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.aggregateRUMEvents",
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
        new GenericType<RUMAnalyticsAggregateResponse>() {});
  }

  /**
   * Aggregate RUM events.
   *
   * <p>See {@link #aggregateRUMEventsWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMAnalyticsAggregateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMAnalyticsAggregateResponse>>
      aggregateRUMEventsWithHttpInfoAsync(RUMAggregateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<RUMAnalyticsAggregateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling aggregateRUMEvents"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/analytics/aggregate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.aggregateRUMEvents",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMAnalyticsAggregateResponse>> result =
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
        new GenericType<RUMAnalyticsAggregateResponse>() {});
  }

  /**
   * Aggregate RUM session timeseries.
   *
   * <p>See {@link #aggregateRUMTimeseriesWithHttpInfo}.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @param aggregations Comma-separated operations per value column. Surrounding spaces and empty
   *     entries are ignored. (required)
   * @return RUMTimeseriesAggregateResponse
   * @throws ApiException if fails to make API call
   */
  public RUMTimeseriesAggregateResponse aggregateRUMTimeseries(
      UUID sessionId,
      UUID applicationId,
      RUMTimeseriesName timeseriesName,
      Long from,
      Long to,
      List<RUMTimeseriesAggregation> aggregations)
      throws ApiException {
    return aggregateRUMTimeseriesWithHttpInfo(
            sessionId, applicationId, timeseriesName, from, to, aggregations)
        .getData();
  }

  /**
   * Aggregate RUM session timeseries.
   *
   * <p>See {@link #aggregateRUMTimeseriesWithHttpInfoAsync}.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @param aggregations Comma-separated operations per value column. Surrounding spaces and empty
   *     entries are ignored. (required)
   * @return CompletableFuture&lt;RUMTimeseriesAggregateResponse&gt;
   */
  public CompletableFuture<RUMTimeseriesAggregateResponse> aggregateRUMTimeseriesAsync(
      UUID sessionId,
      UUID applicationId,
      RUMTimeseriesName timeseriesName,
      Long from,
      Long to,
      List<RUMTimeseriesAggregation> aggregations) {
    return aggregateRUMTimeseriesWithHttpInfoAsync(
            sessionId, applicationId, timeseriesName, from, to, aggregations)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Compute min, max, avg, and sum over samples for the requested RUM Performance Timeseries signal
   * from one RUM application and session within an inclusive time window.
   *
   * <p>The count is the number of included timestamps. Empty columns have null aggregation values.
   * Invalid stored events and batches with incompatible value columns are skipped. If no valid
   * events match, the result is empty. Duplicate timestamps are retained. Permission checks may
   * return legacy string errors in the <code>errors</code> array.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @param aggregations Comma-separated operations per value column. Surrounding spaces and empty
   *     entries are ignored. (required)
   * @return ApiResponse&lt;RUMTimeseriesAggregateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successful response </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<RUMTimeseriesAggregateResponse> aggregateRUMTimeseriesWithHttpInfo(
      UUID sessionId,
      UUID applicationId,
      RUMTimeseriesName timeseriesName,
      Long from,
      Long to,
      List<RUMTimeseriesAggregation> aggregations)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'sessionId' is set
    if (sessionId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'sessionId' when calling aggregateRUMTimeseries");
    }

    // verify the required parameter 'applicationId' is set
    if (applicationId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'applicationId' when calling aggregateRUMTimeseries");
    }

    // verify the required parameter 'timeseriesName' is set
    if (timeseriesName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'timeseriesName' when calling aggregateRUMTimeseries");
    }

    // verify the required parameter 'from' is set
    if (from == null) {
      throw new ApiException(
          400, "Missing the required parameter 'from' when calling aggregateRUMTimeseries");
    }

    // verify the required parameter 'to' is set
    if (to == null) {
      throw new ApiException(
          400, "Missing the required parameter 'to' when calling aggregateRUMTimeseries");
    }

    // verify the required parameter 'aggregations' is set
    if (aggregations == null) {
      throw new ApiException(
          400, "Missing the required parameter 'aggregations' when calling aggregateRUMTimeseries");
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/query/timeseries/aggregate";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "session_id", sessionId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "application_id", applicationId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "timeseries_name", timeseriesName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "aggregations", aggregations));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.aggregateRUMTimeseries",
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
        new GenericType<RUMTimeseriesAggregateResponse>() {});
  }

  /**
   * Aggregate RUM session timeseries.
   *
   * <p>See {@link #aggregateRUMTimeseriesWithHttpInfo}.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @param aggregations Comma-separated operations per value column. Surrounding spaces and empty
   *     entries are ignored. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMTimeseriesAggregateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>>
      aggregateRUMTimeseriesWithHttpInfoAsync(
          UUID sessionId,
          UUID applicationId,
          RUMTimeseriesName timeseriesName,
          Long from,
          Long to,
          List<RUMTimeseriesAggregation> aggregations) {
    Object localVarPostBody = null;

    // verify the required parameter 'sessionId' is set
    if (sessionId == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'sessionId' when calling aggregateRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'applicationId' is set
    if (applicationId == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'applicationId' when calling"
                  + " aggregateRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'timeseriesName' is set
    if (timeseriesName == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'timeseriesName' when calling"
                  + " aggregateRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'from' is set
    if (from == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'from' when calling aggregateRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'to' is set
    if (to == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'to' when calling aggregateRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'aggregations' is set
    if (aggregations == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'aggregations' when calling aggregateRUMTimeseries"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/query/timeseries/aggregate";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "session_id", sessionId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "application_id", applicationId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "timeseries_name", timeseriesName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "aggregations", aggregations));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.aggregateRUMTimeseries",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMTimeseriesAggregateResponse>> result =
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
        new GenericType<RUMTimeseriesAggregateResponse>() {});
  }

  /**
   * Create a new RUM application.
   *
   * <p>See {@link #createRUMApplicationWithHttpInfo}.
   *
   * @param body (required)
   * @return RUMApplicationResponse
   * @throws ApiException if fails to make API call
   */
  public RUMApplicationResponse createRUMApplication(RUMApplicationCreateRequest body)
      throws ApiException {
    return createRUMApplicationWithHttpInfo(body).getData();
  }

  /**
   * Create a new RUM application.
   *
   * <p>See {@link #createRUMApplicationWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;RUMApplicationResponse&gt;
   */
  public CompletableFuture<RUMApplicationResponse> createRUMApplicationAsync(
      RUMApplicationCreateRequest body) {
    return createRUMApplicationWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a RUM application in your organization. The application ID is generated by Datadog and
   * returned in <code>data.attributes.application_id</code>. A client token is created with the
   * application and returned in <code>data.attributes.client_token</code>. Use both to initialize
   * the RUM SDK. The application is created with the default retention filters unless <code>
   * create_default_retention_filters</code> is <code>false</code>.
   *
   * @param body (required)
   * @return ApiResponse&lt;RUMApplicationResponse&gt;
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
  public ApiResponse<RUMApplicationResponse> createRUMApplicationWithHttpInfo(
      RUMApplicationCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createRUMApplication");
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/applications";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.createRUMApplication",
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
        new GenericType<RUMApplicationResponse>() {});
  }

  /**
   * Create a new RUM application.
   *
   * <p>See {@link #createRUMApplicationWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMApplicationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMApplicationResponse>>
      createRUMApplicationWithHttpInfoAsync(RUMApplicationCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<RUMApplicationResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createRUMApplication"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/applications";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.createRUMApplication",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMApplicationResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMApplicationResponse>() {});
  }

  /**
   * Delete a RUM application.
   *
   * <p>See {@link #deleteRUMApplicationWithHttpInfo}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteRUMApplication(UUID id) throws ApiException {
    deleteRUMApplicationWithHttpInfo(id);
  }

  /**
   * Delete a RUM application.
   *
   * <p>See {@link #deleteRUMApplicationWithHttpInfoAsync}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteRUMApplicationAsync(UUID id) {
    return deleteRUMApplicationWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete an existing RUM application in your organization. The application is disabled and its
   * client token is revoked, so the RUM SDK stops sending events for it. The application cannot be
   * re-enabled through the API, and its application ID cannot be reused. Deleting an application
   * with Product Analytics enabled requires the <code>product_analytics_apps_write</code>
   * permission.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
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
  public ApiResponse<Void> deleteRUMApplicationWithHttpInfo(UUID id) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling deleteRUMApplication");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.deleteRUMApplication",
            null,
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
   * Delete a RUM application.
   *
   * <p>See {@link #deleteRUMApplicationWithHttpInfo}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteRUMApplicationWithHttpInfoAsync(UUID id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling deleteRUMApplication"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.deleteRUMApplication",
              null,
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

  /** Manage optional parameters to deleteSourcemaps. */
  public static class DeleteSourcemapsOptionalParameters {
    private SourcemapSymbolType symbolType;
    private List<String> filterService;
    private List<String> filterVersion;
    private List<String> filterVariant;
    private List<String> filterId;
    private List<String> filterBuildId;
    private List<String> filterUuid;
    private List<String> filterPlatform;
    private List<String> filterBuildNumber;
    private List<String> filterBundleName;
    private List<String> filterArch;
    private List<String> filterSymbolSource;
    private List<String> filterOrigin;
    private List<String> filterOriginVersion;
    private String filterFilename;
    private String filterDebugId;
    private String filterGnuBuildId;
    private String filterGoBuildId;
    private String filterFileHash;

    /**
     * Set symbolType.
     *
     * @param symbolType WASM symbol representation. Only supported for <code>mapkind=wasm</code>.
     *     Defaults to <code>dwarf</code>, which requires <code>filter[build_id]</code>. <code>
     *     sourcemap</code> requires <code>filter[service]</code> and <code>filter[version]</code>.
     *     (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters symbolType(SourcemapSymbolType symbolType) {
      this.symbolType = symbolType;
      return this;
    }

    /**
     * Set filterService.
     *
     * @param filterService Filter by service names (multiple values allowed). Required for <code>js
     *     </code>, <code>jvm</code>, <code>react</code>, and <code>flutter</code> map kinds, and
     *     for <code>wasm</code> with <code>symbol_type=sourcemap</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterService(List<String> filterService) {
      this.filterService = filterService;
      return this;
    }

    /**
     * Set filterVersion.
     *
     * @param filterVersion Filter by version values (multiple values allowed, maximum 10). Required
     *     for <code>js</code>, <code>jvm</code>, <code>react</code>, and <code>flutter</code> map
     *     kinds, and for <code>wasm</code> with <code>symbol_type=sourcemap</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterVersion(List<String> filterVersion) {
      this.filterVersion = filterVersion;
      return this;
    }

    /**
     * Set filterVariant.
     *
     * @param filterVariant Filter by variant values (multiple values allowed). Supported for <code>
     *     jvm</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterVariant(List<String> filterVariant) {
      this.filterVariant = filterVariant;
      return this;
    }

    /**
     * Set filterId.
     *
     * @param filterId Filter by source map ID values (multiple values allowed). Supported for all
     *     map kinds. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterId(List<String> filterId) {
      this.filterId = filterId;
      return this;
    }

    /**
     * Set filterBuildId.
     *
     * @param filterBuildId Filter by build ID values (multiple values allowed). Supported for
     *     <code>jvm</code>, <code>ndk</code>, <code>il2cpp</code>, <code>wasm</code>, and <code>
     *     portable_pdb</code>. Required for <code>wasm</code> with <code>symbol_type=dwarf</code>.
     *     (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterBuildId(List<String> filterBuildId) {
      this.filterBuildId = filterBuildId;
      return this;
    }

    /**
     * Set filterUuid.
     *
     * @param filterUuid Filter by UUID values (multiple values allowed). Supported for <code>ios
     *     </code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterUuid(List<String> filterUuid) {
      this.filterUuid = filterUuid;
      return this;
    }

    /**
     * Set filterPlatform.
     *
     * @param filterPlatform Filter by platform values (multiple values allowed). Supported for
     *     <code>react</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterPlatform(List<String> filterPlatform) {
      this.filterPlatform = filterPlatform;
      return this;
    }

    /**
     * Set filterBuildNumber.
     *
     * @param filterBuildNumber Filter by build number values (multiple values allowed). Supported
     *     for <code>react</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterBuildNumber(List<String> filterBuildNumber) {
      this.filterBuildNumber = filterBuildNumber;
      return this;
    }

    /**
     * Set filterBundleName.
     *
     * @param filterBundleName Filter by bundle name values (multiple values allowed). Supported for
     *     <code>react</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterBundleName(List<String> filterBundleName) {
      this.filterBundleName = filterBundleName;
      return this;
    }

    /**
     * Set filterArch.
     *
     * @param filterArch Filter by architecture values (multiple values allowed). Supported for
     *     <code>flutter</code>, <code>elf</code>, and <code>ndk</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterArch(List<String> filterArch) {
      this.filterArch = filterArch;
      return this;
    }

    /**
     * Set filterSymbolSource.
     *
     * @param filterSymbolSource Filter by symbol source values (multiple values allowed). Supported
     *     for <code>elf</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterSymbolSource(List<String> filterSymbolSource) {
      this.filterSymbolSource = filterSymbolSource;
      return this;
    }

    /**
     * Set filterOrigin.
     *
     * @param filterOrigin Filter by origin values (multiple values allowed). Supported for <code>
     *     elf</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterOrigin(List<String> filterOrigin) {
      this.filterOrigin = filterOrigin;
      return this;
    }

    /**
     * Set filterOriginVersion.
     *
     * @param filterOriginVersion Filter by origin version values (multiple values allowed).
     *     Supported for <code>elf</code>. (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterOriginVersion(
        List<String> filterOriginVersion) {
      this.filterOriginVersion = filterOriginVersion;
      return this;
    }

    /**
     * Set filterFilename.
     *
     * @param filterFilename Filter by filename (single value). Supported for <code>js</code>,
     *     <code>elf</code>, <code>ndk</code>, <code>wasm</code>, and <code>portable_pdb</code>.
     *     (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterFilename(String filterFilename) {
      this.filterFilename = filterFilename;
      return this;
    }

    /**
     * Set filterDebugId.
     *
     * @param filterDebugId Filter by debug ID (single value). Supported for <code>react</code>.
     *     (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterDebugId(String filterDebugId) {
      this.filterDebugId = filterDebugId;
      return this;
    }

    /**
     * Set filterGnuBuildId.
     *
     * @param filterGnuBuildId Filter by GNU build ID (single value). Supported for <code>elf</code>
     *     . (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterGnuBuildId(String filterGnuBuildId) {
      this.filterGnuBuildId = filterGnuBuildId;
      return this;
    }

    /**
     * Set filterGoBuildId.
     *
     * @param filterGoBuildId Filter by Go build ID (single value). Supported for <code>elf</code>.
     *     (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterGoBuildId(String filterGoBuildId) {
      this.filterGoBuildId = filterGoBuildId;
      return this;
    }

    /**
     * Set filterFileHash.
     *
     * @param filterFileHash Filter by file hash (single value). Supported for <code>elf</code>.
     *     (optional)
     * @return DeleteSourcemapsOptionalParameters
     */
    public DeleteSourcemapsOptionalParameters filterFileHash(String filterFileHash) {
      this.filterFileHash = filterFileHash;
      return this;
    }
  }

  /**
   * Delete source maps.
   *
   * <p>See {@link #deleteSourcemapsWithHttpInfo}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be deleted
   *     without performing the actual deletion. When set to <code>false</code>, performs the
   *     deletion. (required)
   * @return SourcemapsResponse
   * @throws ApiException if fails to make API call
   */
  public SourcemapsResponse deleteSourcemaps(SourcemapMapKind mapkind, Boolean dryRun)
      throws ApiException {
    return deleteSourcemapsWithHttpInfo(mapkind, dryRun, new DeleteSourcemapsOptionalParameters())
        .getData();
  }

  /**
   * Delete source maps.
   *
   * <p>See {@link #deleteSourcemapsWithHttpInfoAsync}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be deleted
   *     without performing the actual deletion. When set to <code>false</code>, performs the
   *     deletion. (required)
   * @return CompletableFuture&lt;SourcemapsResponse&gt;
   */
  public CompletableFuture<SourcemapsResponse> deleteSourcemapsAsync(
      SourcemapMapKind mapkind, Boolean dryRun) {
    return deleteSourcemapsWithHttpInfoAsync(
            mapkind, dryRun, new DeleteSourcemapsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete source maps.
   *
   * <p>See {@link #deleteSourcemapsWithHttpInfo}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be deleted
   *     without performing the actual deletion. When set to <code>false</code>, performs the
   *     deletion. (required)
   * @param parameters Optional parameters for the request.
   * @return SourcemapsResponse
   * @throws ApiException if fails to make API call
   */
  public SourcemapsResponse deleteSourcemaps(
      SourcemapMapKind mapkind, Boolean dryRun, DeleteSourcemapsOptionalParameters parameters)
      throws ApiException {
    return deleteSourcemapsWithHttpInfo(mapkind, dryRun, parameters).getData();
  }

  /**
   * Delete source maps.
   *
   * <p>See {@link #deleteSourcemapsWithHttpInfoAsync}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be deleted
   *     without performing the actual deletion. When set to <code>false</code>, performs the
   *     deletion. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SourcemapsResponse&gt;
   */
  public CompletableFuture<SourcemapsResponse> deleteSourcemapsAsync(
      SourcemapMapKind mapkind, Boolean dryRun, DeleteSourcemapsOptionalParameters parameters) {
    return deleteSourcemapsWithHttpInfoAsync(mapkind, dryRun, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deletes source maps matching the specified filter criteria. Supports dry-run mode to preview
   * which source maps would be deleted without performing the actual deletion.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be deleted
   *     without performing the actual deletion. When set to <code>false</code>, performs the
   *     deletion. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SourcemapsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SourcemapsResponse> deleteSourcemapsWithHttpInfo(
      SourcemapMapKind mapkind, Boolean dryRun, DeleteSourcemapsOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'mapkind' is set
    if (mapkind == null) {
      throw new ApiException(
          400, "Missing the required parameter 'mapkind' when calling deleteSourcemaps");
    }

    // verify the required parameter 'dryRun' is set
    if (dryRun == null) {
      throw new ApiException(
          400, "Missing the required parameter 'dryRun' when calling deleteSourcemaps");
    }
    SourcemapSymbolType symbolType = parameters.symbolType;
    List<String> filterService = parameters.filterService;
    List<String> filterVersion = parameters.filterVersion;
    List<String> filterVariant = parameters.filterVariant;
    List<String> filterId = parameters.filterId;
    List<String> filterBuildId = parameters.filterBuildId;
    List<String> filterUuid = parameters.filterUuid;
    List<String> filterPlatform = parameters.filterPlatform;
    List<String> filterBuildNumber = parameters.filterBuildNumber;
    List<String> filterBundleName = parameters.filterBundleName;
    List<String> filterArch = parameters.filterArch;
    List<String> filterSymbolSource = parameters.filterSymbolSource;
    List<String> filterOrigin = parameters.filterOrigin;
    List<String> filterOriginVersion = parameters.filterOriginVersion;
    String filterFilename = parameters.filterFilename;
    String filterDebugId = parameters.filterDebugId;
    String filterGnuBuildId = parameters.filterGnuBuildId;
    String filterGoBuildId = parameters.filterGoBuildId;
    String filterFileHash = parameters.filterFileHash;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "mapkind", mapkind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "dry_run", dryRun));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "symbol_type", symbolType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[service]", filterService));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[version]", filterVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[variant]", filterVariant));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_id]", filterBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[uuid]", filterUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_number]", filterBuildNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[bundle_name]", filterBundleName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[symbol_source]", filterSymbolSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[origin_version]", filterOriginVersion));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[filename]", filterFilename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[debug_id]", filterDebugId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[gnu_build_id]", filterGnuBuildId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[go_build_id]", filterGoBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[file_hash]", filterFileHash));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.deleteSourcemaps",
            null,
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
        new GenericType<SourcemapsResponse>() {});
  }

  /**
   * Delete source maps.
   *
   * <p>See {@link #deleteSourcemapsWithHttpInfo}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be deleted
   *     without performing the actual deletion. When set to <code>false</code>, performs the
   *     deletion. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SourcemapsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SourcemapsResponse>> deleteSourcemapsWithHttpInfoAsync(
      SourcemapMapKind mapkind, Boolean dryRun, DeleteSourcemapsOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'mapkind' is set
    if (mapkind == null) {
      CompletableFuture<ApiResponse<SourcemapsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'mapkind' when calling deleteSourcemaps"));
      return result;
    }

    // verify the required parameter 'dryRun' is set
    if (dryRun == null) {
      CompletableFuture<ApiResponse<SourcemapsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'dryRun' when calling deleteSourcemaps"));
      return result;
    }
    SourcemapSymbolType symbolType = parameters.symbolType;
    List<String> filterService = parameters.filterService;
    List<String> filterVersion = parameters.filterVersion;
    List<String> filterVariant = parameters.filterVariant;
    List<String> filterId = parameters.filterId;
    List<String> filterBuildId = parameters.filterBuildId;
    List<String> filterUuid = parameters.filterUuid;
    List<String> filterPlatform = parameters.filterPlatform;
    List<String> filterBuildNumber = parameters.filterBuildNumber;
    List<String> filterBundleName = parameters.filterBundleName;
    List<String> filterArch = parameters.filterArch;
    List<String> filterSymbolSource = parameters.filterSymbolSource;
    List<String> filterOrigin = parameters.filterOrigin;
    List<String> filterOriginVersion = parameters.filterOriginVersion;
    String filterFilename = parameters.filterFilename;
    String filterDebugId = parameters.filterDebugId;
    String filterGnuBuildId = parameters.filterGnuBuildId;
    String filterGoBuildId = parameters.filterGoBuildId;
    String filterFileHash = parameters.filterFileHash;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "mapkind", mapkind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "dry_run", dryRun));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "symbol_type", symbolType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[service]", filterService));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[version]", filterVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[variant]", filterVariant));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_id]", filterBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[uuid]", filterUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_number]", filterBuildNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[bundle_name]", filterBundleName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[symbol_source]", filterSymbolSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[origin_version]", filterOriginVersion));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[filename]", filterFilename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[debug_id]", filterDebugId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[gnu_build_id]", filterGnuBuildId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[go_build_id]", filterGoBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[file_hash]", filterFileHash));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.deleteSourcemaps",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SourcemapsResponse>> result = new CompletableFuture<>();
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
        new GenericType<SourcemapsResponse>() {});
  }

  /**
   * Get a RUM application.
   *
   * <p>See {@link #getRUMApplicationWithHttpInfo}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @return RUMApplicationResponse
   * @throws ApiException if fails to make API call
   */
  public RUMApplicationResponse getRUMApplication(UUID id) throws ApiException {
    return getRUMApplicationWithHttpInfo(id).getData();
  }

  /**
   * Get a RUM application.
   *
   * <p>See {@link #getRUMApplicationWithHttpInfoAsync}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @return CompletableFuture&lt;RUMApplicationResponse&gt;
   */
  public CompletableFuture<RUMApplicationResponse> getRUMApplicationAsync(UUID id) {
    return getRUMApplicationWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the RUM application with the given ID in your organization. Unlike <code>GetRUMApplications
   * </code>, the response includes the <code>client_token</code> used to initialize the RUM SDK.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @return ApiResponse&lt;RUMApplicationResponse&gt;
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
  public ApiResponse<RUMApplicationResponse> getRUMApplicationWithHttpInfo(UUID id)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getRUMApplication");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.getRUMApplication",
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
        new GenericType<RUMApplicationResponse>() {});
  }

  /**
   * Get a RUM application.
   *
   * <p>See {@link #getRUMApplicationWithHttpInfo}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMApplicationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMApplicationResponse>> getRUMApplicationWithHttpInfoAsync(
      UUID id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<RUMApplicationResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling getRUMApplication"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.getRUMApplication",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMApplicationResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMApplicationResponse>() {});
  }

  /** Manage optional parameters to getRUMApplications. */
  public static class GetRUMApplicationsOptionalParameters {
    private Boolean filterRumEnabled;
    private Boolean filterProductAnalyticsEnabled;
    private Boolean filterErrorFocusedModeEnabled;
    private Boolean filterRemoteConfigEnabled;
    private RUMEventProcessingState filterRumEventProcessingState;
    private RUMProductAnalyticsRetentionState filterProductAnalyticsRetentionState;

    /**
     * Set filterRumEnabled.
     *
     * @param filterRumEnabled Only return applications for which RUM event processing is enabled (
     *     <code>true</code>) or not (<code>false</code>). (optional)
     * @return GetRUMApplicationsOptionalParameters
     */
    public GetRUMApplicationsOptionalParameters filterRumEnabled(Boolean filterRumEnabled) {
      this.filterRumEnabled = filterRumEnabled;
      return this;
    }

    /**
     * Set filterProductAnalyticsEnabled.
     *
     * @param filterProductAnalyticsEnabled Only return applications for which Product Analytics is
     *     enabled (<code>true</code>) or not (<code>false</code>). (optional)
     * @return GetRUMApplicationsOptionalParameters
     */
    public GetRUMApplicationsOptionalParameters filterProductAnalyticsEnabled(
        Boolean filterProductAnalyticsEnabled) {
      this.filterProductAnalyticsEnabled = filterProductAnalyticsEnabled;
      return this;
    }

    /**
     * Set filterErrorFocusedModeEnabled.
     *
     * @param filterErrorFocusedModeEnabled Only return applications that run in error-focused mode
     *     (<code>true</code>) or not (<code>false</code>). (optional)
     * @return GetRUMApplicationsOptionalParameters
     */
    public GetRUMApplicationsOptionalParameters filterErrorFocusedModeEnabled(
        Boolean filterErrorFocusedModeEnabled) {
      this.filterErrorFocusedModeEnabled = filterErrorFocusedModeEnabled;
      return this;
    }

    /**
     * Set filterRemoteConfigEnabled.
     *
     * @param filterRemoteConfigEnabled Only return applications that have an SDK remote
     *     configuration (<code>true</code>) or not (<code>false</code>). (optional)
     * @return GetRUMApplicationsOptionalParameters
     */
    public GetRUMApplicationsOptionalParameters filterRemoteConfigEnabled(
        Boolean filterRemoteConfigEnabled) {
      this.filterRemoteConfigEnabled = filterRemoteConfigEnabled;
      return this;
    }

    /**
     * Set filterRumEventProcessingState.
     *
     * @param filterRumEventProcessingState Only return applications with this RUM event processing
     *     state. (optional)
     * @return GetRUMApplicationsOptionalParameters
     */
    public GetRUMApplicationsOptionalParameters filterRumEventProcessingState(
        RUMEventProcessingState filterRumEventProcessingState) {
      this.filterRumEventProcessingState = filterRumEventProcessingState;
      return this;
    }

    /**
     * Set filterProductAnalyticsRetentionState.
     *
     * @param filterProductAnalyticsRetentionState Only return applications with this Product
     *     Analytics retention state. (optional)
     * @return GetRUMApplicationsOptionalParameters
     */
    public GetRUMApplicationsOptionalParameters filterProductAnalyticsRetentionState(
        RUMProductAnalyticsRetentionState filterProductAnalyticsRetentionState) {
      this.filterProductAnalyticsRetentionState = filterProductAnalyticsRetentionState;
      return this;
    }
  }

  /**
   * List all the RUM applications.
   *
   * <p>See {@link #getRUMApplicationsWithHttpInfo}.
   *
   * @return RUMApplicationsResponse
   * @throws ApiException if fails to make API call
   */
  public RUMApplicationsResponse getRUMApplications() throws ApiException {
    return getRUMApplicationsWithHttpInfo(new GetRUMApplicationsOptionalParameters()).getData();
  }

  /**
   * List all the RUM applications.
   *
   * <p>See {@link #getRUMApplicationsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;RUMApplicationsResponse&gt;
   */
  public CompletableFuture<RUMApplicationsResponse> getRUMApplicationsAsync() {
    return getRUMApplicationsWithHttpInfoAsync(new GetRUMApplicationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all the RUM applications.
   *
   * <p>See {@link #getRUMApplicationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return RUMApplicationsResponse
   * @throws ApiException if fails to make API call
   */
  public RUMApplicationsResponse getRUMApplications(GetRUMApplicationsOptionalParameters parameters)
      throws ApiException {
    return getRUMApplicationsWithHttpInfo(parameters).getData();
  }

  /**
   * List all the RUM applications.
   *
   * <p>See {@link #getRUMApplicationsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;RUMApplicationsResponse&gt;
   */
  public CompletableFuture<RUMApplicationsResponse> getRUMApplicationsAsync(
      GetRUMApplicationsOptionalParameters parameters) {
    return getRUMApplicationsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the enabled RUM applications of your organization. Applications deleted with <code>
   * DeleteRUMApplication</code> are not returned. The response is not paginated and does not
   * include the <code>client_token</code>. Use <code>GetRUMApplication</code> to retrieve it. Use
   * the <code>application_id</code> of an item as the <code>id</code> path parameter of the other
   * application operations, and as <code>@application.id</code> in RUM event queries.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;RUMApplicationsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<RUMApplicationsResponse> getRUMApplicationsWithHttpInfo(
      GetRUMApplicationsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Boolean filterRumEnabled = parameters.filterRumEnabled;
    Boolean filterProductAnalyticsEnabled = parameters.filterProductAnalyticsEnabled;
    Boolean filterErrorFocusedModeEnabled = parameters.filterErrorFocusedModeEnabled;
    Boolean filterRemoteConfigEnabled = parameters.filterRemoteConfigEnabled;
    RUMEventProcessingState filterRumEventProcessingState =
        parameters.filterRumEventProcessingState;
    RUMProductAnalyticsRetentionState filterProductAnalyticsRetentionState =
        parameters.filterProductAnalyticsRetentionState;
    // create path and map variables
    String localVarPath = "/api/v2/rum/applications";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rum_enabled]", filterRumEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[product_analytics_enabled]", filterProductAnalyticsEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[error_focused_mode_enabled]", filterErrorFocusedModeEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[remote_config_enabled]", filterRemoteConfigEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[rum_event_processing_state]", filterRumEventProcessingState));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[product_analytics_retention_state]", filterProductAnalyticsRetentionState));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.getRUMApplications",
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
        new GenericType<RUMApplicationsResponse>() {});
  }

  /**
   * List all the RUM applications.
   *
   * <p>See {@link #getRUMApplicationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;RUMApplicationsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMApplicationsResponse>>
      getRUMApplicationsWithHttpInfoAsync(GetRUMApplicationsOptionalParameters parameters) {
    Object localVarPostBody = null;
    Boolean filterRumEnabled = parameters.filterRumEnabled;
    Boolean filterProductAnalyticsEnabled = parameters.filterProductAnalyticsEnabled;
    Boolean filterErrorFocusedModeEnabled = parameters.filterErrorFocusedModeEnabled;
    Boolean filterRemoteConfigEnabled = parameters.filterRemoteConfigEnabled;
    RUMEventProcessingState filterRumEventProcessingState =
        parameters.filterRumEventProcessingState;
    RUMProductAnalyticsRetentionState filterProductAnalyticsRetentionState =
        parameters.filterProductAnalyticsRetentionState;
    // create path and map variables
    String localVarPath = "/api/v2/rum/applications";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rum_enabled]", filterRumEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[product_analytics_enabled]", filterProductAnalyticsEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[error_focused_mode_enabled]", filterErrorFocusedModeEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[remote_config_enabled]", filterRemoteConfigEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[rum_event_processing_state]", filterRumEventProcessingState));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[product_analytics_retention_state]", filterProductAnalyticsRetentionState));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.getRUMApplications",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMApplicationsResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMApplicationsResponse>() {});
  }

  /**
   * Get GeoIP processing configuration.
   *
   * <p>See {@link #getRUMGeoIPProcessingWithHttpInfo}.
   *
   * @param appId RUM application ID. (required)
   * @return RUMGeoIPProcessingResponse
   * @throws ApiException if fails to make API call
   */
  public RUMGeoIPProcessingResponse getRUMGeoIPProcessing(UUID appId) throws ApiException {
    return getRUMGeoIPProcessingWithHttpInfo(appId).getData();
  }

  /**
   * Get GeoIP processing configuration.
   *
   * <p>See {@link #getRUMGeoIPProcessingWithHttpInfoAsync}.
   *
   * @param appId RUM application ID. (required)
   * @return CompletableFuture&lt;RUMGeoIPProcessingResponse&gt;
   */
  public CompletableFuture<RUMGeoIPProcessingResponse> getRUMGeoIPProcessingAsync(UUID appId) {
    return getRUMGeoIPProcessingWithHttpInfoAsync(appId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the GeoIP processing configuration of a RUM application, which controls whether the client
   * IP and the geolocation attributes derived from it are removed from collected events.
   *
   * @param appId RUM application ID. (required)
   * @return ApiResponse&lt;RUMGeoIPProcessingResponse&gt;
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
  public ApiResponse<RUMGeoIPProcessingResponse> getRUMGeoIPProcessingWithHttpInfo(UUID appId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'appId' is set
    if (appId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'appId' when calling getRUMGeoIPProcessing");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{app_id}/geoip_processing"
            .replaceAll("\\{" + "app_id" + "\\}", apiClient.escapeString(appId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.getRUMGeoIPProcessing",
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
        new GenericType<RUMGeoIPProcessingResponse>() {});
  }

  /**
   * Get GeoIP processing configuration.
   *
   * <p>See {@link #getRUMGeoIPProcessingWithHttpInfo}.
   *
   * @param appId RUM application ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMGeoIPProcessingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMGeoIPProcessingResponse>>
      getRUMGeoIPProcessingWithHttpInfoAsync(UUID appId) {
    Object localVarPostBody = null;

    // verify the required parameter 'appId' is set
    if (appId == null) {
      CompletableFuture<ApiResponse<RUMGeoIPProcessingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'appId' when calling getRUMGeoIPProcessing"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{app_id}/geoip_processing"
            .replaceAll("\\{" + "app_id" + "\\}", apiClient.escapeString(appId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.getRUMGeoIPProcessing",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMGeoIPProcessingResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMGeoIPProcessingResponse>() {});
  }

  /**
   * Get service repository information.
   *
   * <p>See {@link #getServiceRepositoryInfoWithHttpInfo}.
   *
   * @param body (required)
   * @return ServiceRepositoryInfoResponse
   * @throws ApiException if fails to make API call
   */
  public ServiceRepositoryInfoResponse getServiceRepositoryInfo(ServiceRepositoryInfoRequest body)
      throws ApiException {
    return getServiceRepositoryInfoWithHttpInfo(body).getData();
  }

  /**
   * Get service repository information.
   *
   * <p>See {@link #getServiceRepositoryInfoWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ServiceRepositoryInfoResponse&gt;
   */
  public CompletableFuture<ServiceRepositoryInfoResponse> getServiceRepositoryInfoAsync(
      ServiceRepositoryInfoRequest body) {
    return getServiceRepositoryInfoWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the repository URL and commit SHA associated with a debug ID or a given service and
   * version. Provide either <code>debug_id</code>, or both <code>service</code> and <code>version
   * </code>. When <code>debug_id</code> is set, it takes precedence.
   *
   * @param body (required)
   * @return ApiResponse&lt;ServiceRepositoryInfoResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ServiceRepositoryInfoResponse> getServiceRepositoryInfoWithHttpInfo(
      ServiceRepositoryInfoRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling getServiceRepositoryInfo");
    }
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps/service_repository_info";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.getServiceRepositoryInfo",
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
        new GenericType<ServiceRepositoryInfoResponse>() {});
  }

  /**
   * Get service repository information.
   *
   * <p>See {@link #getServiceRepositoryInfoWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ServiceRepositoryInfoResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ServiceRepositoryInfoResponse>>
      getServiceRepositoryInfoWithHttpInfoAsync(ServiceRepositoryInfoRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ServiceRepositoryInfoResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling getServiceRepositoryInfo"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps/service_repository_info";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.getServiceRepositoryInfo",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ServiceRepositoryInfoResponse>> result =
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
        new GenericType<ServiceRepositoryInfoResponse>() {});
  }

  /** Manage optional parameters to getSourcemaps. */
  public static class GetSourcemapsOptionalParameters {
    private UUID debugId;
    private String filename;
    private String service;
    private String version;

    /**
     * Set debugId.
     *
     * @param debugId The debug ID of the JavaScript source map, in UUID format. When provided,
     *     filename, service, and version are not required and are ignored. (optional)
     * @return GetSourcemapsOptionalParameters
     */
    public GetSourcemapsOptionalParameters debugId(UUID debugId) {
      this.debugId = debugId;
      return this;
    }

    /**
     * Set filename.
     *
     * @param filename The path to the source map file. Required when <code>debug_id</code> is
     *     omitted. (optional)
     * @return GetSourcemapsOptionalParameters
     */
    public GetSourcemapsOptionalParameters filename(String filename) {
      this.filename = filename;
      return this;
    }

    /**
     * Set service.
     *
     * @param service The service name associated with the source map. Required when <code>debug_id
     *     </code> is omitted. (optional)
     * @return GetSourcemapsOptionalParameters
     */
    public GetSourcemapsOptionalParameters service(String service) {
      this.service = service;
      return this;
    }

    /**
     * Set version.
     *
     * @param version The version of the service associated with the source map. Required when
     *     <code>debug_id</code> is omitted. (optional)
     * @return GetSourcemapsOptionalParameters
     */
    public GetSourcemapsOptionalParameters version(String version) {
      this.version = version;
      return this;
    }
  }

  /**
   * Get a JavaScript source map.
   *
   * <p>See {@link #getSourcemapsWithHttpInfo}.
   *
   * @return SourcemapFileResponse
   * @throws ApiException if fails to make API call
   */
  public SourcemapFileResponse getSourcemaps() throws ApiException {
    return getSourcemapsWithHttpInfo(new GetSourcemapsOptionalParameters()).getData();
  }

  /**
   * Get a JavaScript source map.
   *
   * <p>See {@link #getSourcemapsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SourcemapFileResponse&gt;
   */
  public CompletableFuture<SourcemapFileResponse> getSourcemapsAsync() {
    return getSourcemapsWithHttpInfoAsync(new GetSourcemapsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a JavaScript source map.
   *
   * <p>See {@link #getSourcemapsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SourcemapFileResponse
   * @throws ApiException if fails to make API call
   */
  public SourcemapFileResponse getSourcemaps(GetSourcemapsOptionalParameters parameters)
      throws ApiException {
    return getSourcemapsWithHttpInfo(parameters).getData();
  }

  /**
   * Get a JavaScript source map.
   *
   * <p>See {@link #getSourcemapsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SourcemapFileResponse&gt;
   */
  public CompletableFuture<SourcemapFileResponse> getSourcemapsAsync(
      GetSourcemapsOptionalParameters parameters) {
    return getSourcemapsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieves the content of a specific JavaScript source map file. Provide either <code>debug_id
   * </code> with a UUID, or all three of <code>filename</code>, <code>service</code>, and <code>
   * version</code>. When <code>debug_id</code> is provided, filename, service, and version are not
   * required and are ignored.
   *
   * <p><strong>Examples:</strong> the following commands use the US1 API host. Replace the host
   * with the API host for your site, and the filename, service, version, and debug ID with values
   * from your organization. Use <code>--get</code> so curl sends the parameters in the query
   * string.
   *
   * <p><strong>1. Retrieve a source map by debug ID</strong>
   *
   * <p>Provide <code>debug_id</code> with a UUID. No filename, service, or version is required.
   *
   * <p><code>bash
   * curl -sS --get "https://api.datadoghq.com/api/v2/sourcemaps" \
   *   -H "Accept: application/json" \
   *   -H "Authorization: Bearer ${DD_BEARER_TOKEN}" \
   *   --data-urlencode "debug_id=00000000-0000-4000-8000-000000000001"</code>
   *
   * <p><strong>2. Retrieve a source map by service and version</strong>
   *
   * <p>Provide <code>filename</code> together with <code>service</code> and <code>version</code>.
   *
   * <p><code>bash
   * curl -sS --get "https://api.datadoghq.com/api/v2/sourcemaps" \
   *   -H "Accept: application/json" \
   *   -H "Authorization: Bearer ${DD_BEARER_TOKEN}" \
   *   --data-urlencode "filename=js/bundle.min.js.map" \
   *   --data-urlencode "service=my-web-service" \
   *   --data-urlencode "version=1.0.0"</code>
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SourcemapFileResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SourcemapFileResponse> getSourcemapsWithHttpInfo(
      GetSourcemapsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    UUID debugId = parameters.debugId;
    String filename = parameters.filename;
    String service = parameters.service;
    String version = parameters.version;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "debug_id", debugId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filename", filename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "service", service));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "version", version));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.getSourcemaps",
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
        new GenericType<SourcemapFileResponse>() {});
  }

  /**
   * Get a JavaScript source map.
   *
   * <p>See {@link #getSourcemapsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SourcemapFileResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SourcemapFileResponse>> getSourcemapsWithHttpInfoAsync(
      GetSourcemapsOptionalParameters parameters) {
    Object localVarPostBody = null;
    UUID debugId = parameters.debugId;
    String filename = parameters.filename;
    String service = parameters.service;
    String version = parameters.version;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "debug_id", debugId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filename", filename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "service", service));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "version", version));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.getSourcemaps",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SourcemapFileResponse>> result = new CompletableFuture<>();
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
        new GenericType<SourcemapFileResponse>() {});
  }

  /** Manage optional parameters to listRUMEvents. */
  public static class ListRUMEventsOptionalParameters {
    private String filterQuery;
    private String filterFrom;
    private String filterTo;
    private RUMSort sort;
    private String pageCursor;
    private Integer pageLimit;

    /**
     * Set filterQuery.
     *
     * @param filterQuery Search query following the <a
     *     href="https://docs.datadoghq.com/real_user_monitoring/explorer/search_syntax/">RUM search
     *     syntax</a>. Defaults to <code>*</code>. (optional)
     * @return ListRUMEventsOptionalParameters
     */
    public ListRUMEventsOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterFrom.
     *
     * @param filterFrom Minimum time for requested events, inclusive. Accepts date math (for
     *     example <code>now-15m</code>), an ISO 8601 date, or a timestamp in milliseconds. Defaults
     *     to <code>now-15m</code>. (optional)
     * @return ListRUMEventsOptionalParameters
     */
    public ListRUMEventsOptionalParameters filterFrom(String filterFrom) {
      this.filterFrom = filterFrom;
      return this;
    }

    /**
     * Set filterTo.
     *
     * @param filterTo Maximum time for requested events. Accepts the same formats as <code>
     *     filter[from]</code>. Defaults to <code>now</code>. (optional)
     * @return ListRUMEventsOptionalParameters
     */
    public ListRUMEventsOptionalParameters filterTo(String filterTo) {
      this.filterTo = filterTo;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Order of events in results, by event timestamp. (optional)
     * @return ListRUMEventsOptionalParameters
     */
    public ListRUMEventsOptionalParameters sort(RUMSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor Cursor to get the next page of results, taken from <code>meta.page.after
     *     </code> or <code>links.next</code> of the previous response. Use it with the same other
     *     parameters. (optional)
     * @return ListRUMEventsOptionalParameters
     */
    public ListRUMEventsOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of events in the response. Between 1 and 1000. (optional,
     *     default to 10)
     * @return ListRUMEventsOptionalParameters
     */
    public ListRUMEventsOptionalParameters pageLimit(Integer pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * Get a list of RUM events.
   *
   * <p>See {@link #listRUMEventsWithHttpInfo}.
   *
   * @return RUMEventsResponse
   * @throws ApiException if fails to make API call
   */
  public RUMEventsResponse listRUMEvents() throws ApiException {
    return listRUMEventsWithHttpInfo(new ListRUMEventsOptionalParameters()).getData();
  }

  /**
   * Get a list of RUM events.
   *
   * <p>See {@link #listRUMEventsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;RUMEventsResponse&gt;
   */
  public CompletableFuture<RUMEventsResponse> listRUMEventsAsync() {
    return listRUMEventsWithHttpInfoAsync(new ListRUMEventsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of RUM events.
   *
   * <p>See {@link #listRUMEventsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return RUMEventsResponse
   * @throws ApiException if fails to make API call
   */
  public RUMEventsResponse listRUMEvents(ListRUMEventsOptionalParameters parameters)
      throws ApiException {
    return listRUMEventsWithHttpInfo(parameters).getData();
  }

  /**
   * Get a list of RUM events.
   *
   * <p>See {@link #listRUMEventsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;RUMEventsResponse&gt;
   */
  public CompletableFuture<RUMEventsResponse> listRUMEventsAsync(
      ListRUMEventsOptionalParameters parameters) {
    return listRUMEventsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of RUM events.
   *
   * <p>See {@link #listRUMEventsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;RUMEvent&gt;
   */
  public PaginationIterable<RUMEvent> listRUMEventsWithPagination() {
    ListRUMEventsOptionalParameters parameters = new ListRUMEventsOptionalParameters();
    return listRUMEventsWithPagination(parameters);
  }

  /**
   * Get a list of RUM events.
   *
   * <p>See {@link #listRUMEventsWithHttpInfo}.
   *
   * @return RUMEventsResponse
   */
  public PaginationIterable<RUMEvent> listRUMEventsWithPagination(
      ListRUMEventsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Integer limit;

    if (parameters.pageLimit == null) {
      limit = 10;
      parameters.pageLimit(limit);
    } else {
      limit = parameters.pageLimit;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listRUMEvents",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            true,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Returns the RUM events that match a RUM search query within a time range. Use this endpoint to
   * see your latest RUM events with a simple query. For long filters, use <code>SearchRUMEvents
   * </code>. To compute counts, percentiles, or timeseries, use <code>AggregateRUMEvents</code>.
   *
   * <p>The query follows the <a
   * href="https://docs.datadoghq.com/real_user_monitoring/explorer/search_syntax/">RUM search
   * syntax</a>. Without <code>filter[from]</code> and <code>filter[to]</code>, the endpoint
   * searches the last 15 minutes.
   *
   * <p><a
   * href="https://docs.datadoghq.com/logs/guide/collect-multiple-logs-with-pagination">Results are
   * paginated</a>: <code>page[limit]</code> is at most 1000 (default 10). When more results are
   * available, the response contains <code>meta.page.after</code> and <code>links.next</code>.
   * Request <code>links.next</code>, or send <code>meta.page.after</code> as <code>page[cursor]
   * </code> with the same other parameters, and repeat until they are absent.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;RUMEventsResponse&gt;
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
  public ApiResponse<RUMEventsResponse> listRUMEventsWithHttpInfo(
      ListRUMEventsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    RUMSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/rum/events";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.listRUMEvents",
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
        new GenericType<RUMEventsResponse>() {});
  }

  /**
   * Get a list of RUM events.
   *
   * <p>See {@link #listRUMEventsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;RUMEventsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMEventsResponse>> listRUMEventsWithHttpInfoAsync(
      ListRUMEventsOptionalParameters parameters) {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    RUMSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath = "/api/v2/rum/events";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.listRUMEvents",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMEventsResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMEventsResponse>() {});
  }

  /** Manage optional parameters to listSourcemaps. */
  public static class ListSourcemapsOptionalParameters {
    private SourcemapSearchBy searchBy;
    private SourcemapMapKind mapkind;
    private SourcemapSymbolType symbolType;
    private String pageAfter;
    private Long pageSize;
    private Long pageNumber;
    private List<String> filterService;
    private List<String> filterVersion;
    private List<String> filterVariant;
    private List<String> filterId;
    private List<String> filterBuildId;
    private List<String> filterUuid;
    private List<String> filterPlatform;
    private List<String> filterBuildNumber;
    private List<String> filterBundleName;
    private List<String> filterArch;
    private List<String> filterSymbolSource;
    private List<String> filterOrigin;
    private List<String> filterOriginVersion;
    private String filterFilename;
    private UUID filterDebugId;
    private String filterGnuBuildId;
    private String filterGoBuildId;
    private String filterFileHash;

    /**
     * Set searchBy.
     *
     * @param searchBy Set to <code>debug_id</code> to browse JavaScript source maps indexed by
     *     debug ID. Only supported for <code>mapkind=js</code>. Omit for service/version searches
     *     or a specific <code>filter[debug_id]</code> lookup. In debug-ID browse mode, service,
     *     version, and filename filters are not supported. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters searchBy(SourcemapSearchBy searchBy) {
      this.searchBy = searchBy;
      return this;
    }

    /**
     * Set mapkind.
     *
     * @param mapkind The type of source map. Defaults to <code>js</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters mapkind(SourcemapMapKind mapkind) {
      this.mapkind = mapkind;
      return this;
    }

    /**
     * Set symbolType.
     *
     * @param symbolType WASM symbol representation. Only supported for <code>mapkind=wasm</code>.
     *     Defaults to <code>dwarf</code>, which requires <code>filter[build_id]</code>. <code>
     *     sourcemap</code> requires <code>filter[service]</code> and <code>filter[version]</code>.
     *     (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters symbolType(SourcemapSymbolType symbolType) {
      this.symbolType = symbolType;
      return this;
    }

    /**
     * Set pageAfter.
     *
     * @param pageAfter Cursor for the next page of a JavaScript listing. Use the value from <code>
     *     meta.page.next_cursor</code> and keep the same search mode and filters. Omit on the first
     *     request. Not supported for other map kinds or for a specific <code>filter[debug_id]
     *     </code> lookup without <code>search_by=debug_id</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters pageAfter(String pageAfter) {
      this.pageAfter = pageAfter;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize The number of results per page. Defaults to 100. Must be at least 1; values
     *     above 1000 are capped at 1000. (optional, default to 100)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber Legacy page number, starting from 1. Prefer <code>page[after]</code> for
     *     JavaScript listings. Not supported with <code>search_by=debug_id</code>. Other map kinds
     *     default to page 1 when pagination parameters are omitted. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterService.
     *
     * @param filterService Filter by service names (multiple values allowed). Required for <code>
     *     jvm</code>, <code>react</code>, and <code>flutter</code> map kinds, and for <code>wasm
     *     </code> with <code>symbol_type=sourcemap</code>. Also required for <code>js</code> unless
     *     searching by <code>filter[debug_id]</code> or browsing with <code>search_by=debug_id
     *     </code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterService(List<String> filterService) {
      this.filterService = filterService;
      return this;
    }

    /**
     * Set filterVersion.
     *
     * @param filterVersion Filter by version values (multiple values allowed). Required for <code>
     *     jvm</code>, <code>react</code>, and <code>flutter</code> map kinds, and for <code>wasm
     *     </code> with <code>symbol_type=sourcemap</code>. Also required for <code>js</code> unless
     *     searching by <code>filter[debug_id]</code> or browsing with <code>search_by=debug_id
     *     </code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterVersion(List<String> filterVersion) {
      this.filterVersion = filterVersion;
      return this;
    }

    /**
     * Set filterVariant.
     *
     * @param filterVariant Filter by variant values (multiple values allowed). Supported for <code>
     *     jvm</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterVariant(List<String> filterVariant) {
      this.filterVariant = filterVariant;
      return this;
    }

    /**
     * Set filterId.
     *
     * @param filterId Filter by source map ID values (multiple values allowed). Supported for all
     *     map kinds. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterId(List<String> filterId) {
      this.filterId = filterId;
      return this;
    }

    /**
     * Set filterBuildId.
     *
     * @param filterBuildId Filter by build ID values (multiple values allowed). Supported for
     *     <code>jvm</code>, <code>ndk</code>, <code>il2cpp</code>, <code>wasm</code>, and <code>
     *     portable_pdb</code>. Required for <code>wasm</code> with <code>symbol_type=dwarf</code>.
     *     (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterBuildId(List<String> filterBuildId) {
      this.filterBuildId = filterBuildId;
      return this;
    }

    /**
     * Set filterUuid.
     *
     * @param filterUuid Filter by UUID values (multiple values allowed). Supported for <code>ios
     *     </code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterUuid(List<String> filterUuid) {
      this.filterUuid = filterUuid;
      return this;
    }

    /**
     * Set filterPlatform.
     *
     * @param filterPlatform Filter by platform values (multiple values allowed). Supported for
     *     <code>react</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterPlatform(List<String> filterPlatform) {
      this.filterPlatform = filterPlatform;
      return this;
    }

    /**
     * Set filterBuildNumber.
     *
     * @param filterBuildNumber Filter by build number values (multiple values allowed). Supported
     *     for <code>react</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterBuildNumber(List<String> filterBuildNumber) {
      this.filterBuildNumber = filterBuildNumber;
      return this;
    }

    /**
     * Set filterBundleName.
     *
     * @param filterBundleName Filter by bundle name values (multiple values allowed). Supported for
     *     <code>react</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterBundleName(List<String> filterBundleName) {
      this.filterBundleName = filterBundleName;
      return this;
    }

    /**
     * Set filterArch.
     *
     * @param filterArch Filter by architecture values (multiple values allowed). Supported for
     *     <code>flutter</code>, <code>elf</code>, and <code>ndk</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterArch(List<String> filterArch) {
      this.filterArch = filterArch;
      return this;
    }

    /**
     * Set filterSymbolSource.
     *
     * @param filterSymbolSource Filter by symbol source values (multiple values allowed). Supported
     *     for <code>elf</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterSymbolSource(List<String> filterSymbolSource) {
      this.filterSymbolSource = filterSymbolSource;
      return this;
    }

    /**
     * Set filterOrigin.
     *
     * @param filterOrigin Filter by origin values (multiple values allowed). Supported for <code>
     *     elf</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterOrigin(List<String> filterOrigin) {
      this.filterOrigin = filterOrigin;
      return this;
    }

    /**
     * Set filterOriginVersion.
     *
     * @param filterOriginVersion Filter by origin version values (multiple values allowed).
     *     Supported for <code>elf</code>. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterOriginVersion(List<String> filterOriginVersion) {
      this.filterOriginVersion = filterOriginVersion;
      return this;
    }

    /**
     * Set filterFilename.
     *
     * @param filterFilename Filter by filename (single value). Supported for <code>js</code>,
     *     <code>elf</code>, <code>ndk</code>, <code>wasm</code>, and <code>portable_pdb</code>.
     *     (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterFilename(String filterFilename) {
      this.filterFilename = filterFilename;
      return this;
    }

    /**
     * Set filterDebugId.
     *
     * @param filterDebugId Filter by a single debug ID in UUID format. Supported for <code>js
     *     </code> and <code>react</code>. For <code>js</code>, the lookup returns at most one
     *     result and does not require service/version filters. For <code>react</code>,
     *     service/version filters remain required. (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterDebugId(UUID filterDebugId) {
      this.filterDebugId = filterDebugId;
      return this;
    }

    /**
     * Set filterGnuBuildId.
     *
     * @param filterGnuBuildId Filter by GNU build ID (single value). Supported for <code>elf</code>
     *     . (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterGnuBuildId(String filterGnuBuildId) {
      this.filterGnuBuildId = filterGnuBuildId;
      return this;
    }

    /**
     * Set filterGoBuildId.
     *
     * @param filterGoBuildId Filter by Go build ID (single value). Supported for <code>elf</code>.
     *     (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterGoBuildId(String filterGoBuildId) {
      this.filterGoBuildId = filterGoBuildId;
      return this;
    }

    /**
     * Set filterFileHash.
     *
     * @param filterFileHash Filter by file hash (single value). Supported for <code>elf</code>.
     *     (optional)
     * @return ListSourcemapsOptionalParameters
     */
    public ListSourcemapsOptionalParameters filterFileHash(String filterFileHash) {
      this.filterFileHash = filterFileHash;
      return this;
    }
  }

  /**
   * List source maps.
   *
   * <p>See {@link #listSourcemapsWithHttpInfo}.
   *
   * @return ListSourcemapsResponse
   * @throws ApiException if fails to make API call
   */
  public ListSourcemapsResponse listSourcemaps() throws ApiException {
    return listSourcemapsWithHttpInfo(new ListSourcemapsOptionalParameters()).getData();
  }

  /**
   * List source maps.
   *
   * <p>See {@link #listSourcemapsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListSourcemapsResponse&gt;
   */
  public CompletableFuture<ListSourcemapsResponse> listSourcemapsAsync() {
    return listSourcemapsWithHttpInfoAsync(new ListSourcemapsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List source maps.
   *
   * <p>See {@link #listSourcemapsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListSourcemapsResponse
   * @throws ApiException if fails to make API call
   */
  public ListSourcemapsResponse listSourcemaps(ListSourcemapsOptionalParameters parameters)
      throws ApiException {
    return listSourcemapsWithHttpInfo(parameters).getData();
  }

  /**
   * List source maps.
   *
   * <p>See {@link #listSourcemapsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListSourcemapsResponse&gt;
   */
  public CompletableFuture<ListSourcemapsResponse> listSourcemapsAsync(
      ListSourcemapsOptionalParameters parameters) {
    return listSourcemapsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieves a paginated list of source maps. Send filters as query parameters, not in a JSON
   * request body. <code>mapkind</code> defaults to <code>js</code>.
   *
   * <p>For JavaScript source maps, choose one of the three request shapes below.
   *
   * <p><strong>Examples:</strong> the following commands use the US1 API host. Replace the host
   * with the API host for your site, and the service, version, debug ID, and cursor with values
   * from your organization. Use <code>--get</code> so curl sends the filters in the query string;
   * <code>-X GET</code> with <code>--data-urlencode</code> sends them in the request body instead.
   *
   * <p><strong>1. List by service and version</strong>
   *
   * <p>Provide both <code>filter[service]</code> and <code>filter[version]</code> to search source
   * maps indexed by service and version. Omit <code>search_by</code>.
   *
   * <p><strong>Pagination:</strong> prefer cursor pagination. Omit <code>page[after]</code> and
   * <code>page[number]</code> on the first request. To get the next page, pass <code>
   * meta.page.next_cursor</code> as <code>page[after]</code>, keeping the same filters. Continue
   * until <code>meta.page.has_more_results</code> is <code>false</code>. Do not decode or modify
   * the cursor. Legacy page-number pagination is also supported, starting at <code>page[number]=1
   * </code>.
   *
   * <p><code>bash
   * curl -sS --get "https://api.datadoghq.com/api/v2/sourcemaps/list" \
   *   -H "Accept: application/json" \
   *   -H "Authorization: Bearer ${DD_BEARER_TOKEN}" \
   *   --data-urlencode "mapkind=js" \
   *   --data-urlencode "filter[service]=my-web-service" \
   *   --data-urlencode "filter[version]=1.0.0" \
   *   --data-urlencode "page[size]=10"</code>
   *
   * <p><strong>2. Find a specific JavaScript debug ID</strong>
   *
   * <p>Provide <code>filter[debug_id]</code> with a UUID. Service and version filters are not
   * required. Omit <code>search_by</code>.
   *
   * <p><strong>Pagination:</strong> the lookup returns at most one result, so no pagination is
   * needed. <code>page[after]</code> is not supported.
   *
   * <p><code>bash
   * curl -sS --get "https://api.datadoghq.com/api/v2/sourcemaps/list" \
   *   -H "Accept: application/json" \
   *   -H "Authorization: Bearer ${DD_BEARER_TOKEN}" \
   *   --data-urlencode "mapkind=js" \
   *   --data-urlencode "filter[debug_id]=00000000-0000-4000-8000-000000000001"</code>
   *
   * <p><strong>3. Browse source maps indexed by debug ID</strong>
   *
   * <p>Set <code>search_by=debug_id</code> without specifying a debug ID. Do not send service,
   * version, or filename filters in this mode.
   *
   * <p><strong>Pagination:</strong> this mode requires cursor pagination; <code>page[number]</code>
   * is not supported. Omit <code>page[after]</code> on the first request. To get the next page,
   * pass <code>meta.page.next_cursor</code> as <code>page[after]</code>, keeping the same search
   * mode and filters. Continue until <code>meta.page.has_more_results</code> is <code>false</code>.
   * Do not decode or modify the cursor.
   *
   * <p>First page:
   *
   * <p><code>bash
   * curl -sS --get "https://api.datadoghq.com/api/v2/sourcemaps/list" \
   *   -H "Accept: application/json" \
   *   -H "Authorization: Bearer ${DD_BEARER_TOKEN}" \
   *   --data-urlencode "mapkind=js" \
   *   --data-urlencode "search_by=debug_id" \
   *   --data-urlencode "page[size]=10"</code>
   *
   * <p>Next page:
   *
   * <p><code>bash
   * curl -sS --get "https://api.datadoghq.com/api/v2/sourcemaps/list" \
   *   -H "Accept: application/json" \
   *   -H "Authorization: Bearer ${DD_BEARER_TOKEN}" \
   *   --data-urlencode "mapkind=js" \
   *   --data-urlencode "search_by=debug_id" \
   *   --data-urlencode "page[size]=10" \
   *   --data-urlencode "page[after]=&lt;meta.page.next_cursor&gt;"</code>
   *
   * <p>For other map kinds, use <code>page[number]</code>, starting at 1.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListSourcemapsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 413 </td><td> Request Entity Too Large </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ListSourcemapsResponse> listSourcemapsWithHttpInfo(
      ListSourcemapsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    SourcemapSearchBy searchBy = parameters.searchBy;
    SourcemapMapKind mapkind = parameters.mapkind;
    SourcemapSymbolType symbolType = parameters.symbolType;
    String pageAfter = parameters.pageAfter;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    List<String> filterService = parameters.filterService;
    List<String> filterVersion = parameters.filterVersion;
    List<String> filterVariant = parameters.filterVariant;
    List<String> filterId = parameters.filterId;
    List<String> filterBuildId = parameters.filterBuildId;
    List<String> filterUuid = parameters.filterUuid;
    List<String> filterPlatform = parameters.filterPlatform;
    List<String> filterBuildNumber = parameters.filterBuildNumber;
    List<String> filterBundleName = parameters.filterBundleName;
    List<String> filterArch = parameters.filterArch;
    List<String> filterSymbolSource = parameters.filterSymbolSource;
    List<String> filterOrigin = parameters.filterOrigin;
    List<String> filterOriginVersion = parameters.filterOriginVersion;
    String filterFilename = parameters.filterFilename;
    UUID filterDebugId = parameters.filterDebugId;
    String filterGnuBuildId = parameters.filterGnuBuildId;
    String filterGoBuildId = parameters.filterGoBuildId;
    String filterFileHash = parameters.filterFileHash;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps/list";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search_by", searchBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "mapkind", mapkind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "symbol_type", symbolType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[after]", pageAfter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[service]", filterService));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[version]", filterVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[variant]", filterVariant));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_id]", filterBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[uuid]", filterUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_number]", filterBuildNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[bundle_name]", filterBundleName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[symbol_source]", filterSymbolSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[origin_version]", filterOriginVersion));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[filename]", filterFilename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[debug_id]", filterDebugId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[gnu_build_id]", filterGnuBuildId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[go_build_id]", filterGoBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[file_hash]", filterFileHash));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.listSourcemaps",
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
        new GenericType<ListSourcemapsResponse>() {});
  }

  /**
   * List source maps.
   *
   * <p>See {@link #listSourcemapsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListSourcemapsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListSourcemapsResponse>> listSourcemapsWithHttpInfoAsync(
      ListSourcemapsOptionalParameters parameters) {
    Object localVarPostBody = null;
    SourcemapSearchBy searchBy = parameters.searchBy;
    SourcemapMapKind mapkind = parameters.mapkind;
    SourcemapSymbolType symbolType = parameters.symbolType;
    String pageAfter = parameters.pageAfter;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    List<String> filterService = parameters.filterService;
    List<String> filterVersion = parameters.filterVersion;
    List<String> filterVariant = parameters.filterVariant;
    List<String> filterId = parameters.filterId;
    List<String> filterBuildId = parameters.filterBuildId;
    List<String> filterUuid = parameters.filterUuid;
    List<String> filterPlatform = parameters.filterPlatform;
    List<String> filterBuildNumber = parameters.filterBuildNumber;
    List<String> filterBundleName = parameters.filterBundleName;
    List<String> filterArch = parameters.filterArch;
    List<String> filterSymbolSource = parameters.filterSymbolSource;
    List<String> filterOrigin = parameters.filterOrigin;
    List<String> filterOriginVersion = parameters.filterOriginVersion;
    String filterFilename = parameters.filterFilename;
    UUID filterDebugId = parameters.filterDebugId;
    String filterGnuBuildId = parameters.filterGnuBuildId;
    String filterGoBuildId = parameters.filterGoBuildId;
    String filterFileHash = parameters.filterFileHash;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps/list";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search_by", searchBy));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "mapkind", mapkind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "symbol_type", symbolType));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[after]", pageAfter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[service]", filterService));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[version]", filterVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[variant]", filterVariant));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_id]", filterBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[uuid]", filterUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_number]", filterBuildNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[bundle_name]", filterBundleName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[symbol_source]", filterSymbolSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[origin_version]", filterOriginVersion));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[filename]", filterFilename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[debug_id]", filterDebugId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[gnu_build_id]", filterGnuBuildId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[go_build_id]", filterGoBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[file_hash]", filterFileHash));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.listSourcemaps",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListSourcemapsResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListSourcemapsResponse>() {});
  }

  /**
   * Query RUM session timeseries.
   *
   * <p>See {@link #queryRUMTimeseriesWithHttpInfo}.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @return RUMTimeseriesResponse
   * @throws ApiException if fails to make API call
   */
  public RUMTimeseriesResponse queryRUMTimeseries(
      UUID sessionId, UUID applicationId, RUMTimeseriesName timeseriesName, Long from, Long to)
      throws ApiException {
    return queryRUMTimeseriesWithHttpInfo(sessionId, applicationId, timeseriesName, from, to)
        .getData();
  }

  /**
   * Query RUM session timeseries.
   *
   * <p>See {@link #queryRUMTimeseriesWithHttpInfoAsync}.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @return CompletableFuture&lt;RUMTimeseriesResponse&gt;
   */
  public CompletableFuture<RUMTimeseriesResponse> queryRUMTimeseriesAsync(
      UUID sessionId, UUID applicationId, RUMTimeseriesName timeseriesName, Long from, Long to) {
    return queryRUMTimeseriesWithHttpInfoAsync(sessionId, applicationId, timeseriesName, from, to)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Return samples for the requested RUM Performance Timeseries signal from one RUM application and
   * session within an inclusive time window.
   *
   * <p>The value columns are aligned with timestamps returned as decimal strings in Unix
   * nanoseconds to preserve browser precision. Invalid stored events and batches with incompatible
   * value columns are skipped. If no valid events match, the result is empty. Duplicate timestamps
   * are retained. Permission checks may return legacy string errors in the <code>errors</code>
   * array.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @return ApiResponse&lt;RUMTimeseriesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Successful response </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Unauthorized </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<RUMTimeseriesResponse> queryRUMTimeseriesWithHttpInfo(
      UUID sessionId, UUID applicationId, RUMTimeseriesName timeseriesName, Long from, Long to)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'sessionId' is set
    if (sessionId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'sessionId' when calling queryRUMTimeseries");
    }

    // verify the required parameter 'applicationId' is set
    if (applicationId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'applicationId' when calling queryRUMTimeseries");
    }

    // verify the required parameter 'timeseriesName' is set
    if (timeseriesName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'timeseriesName' when calling queryRUMTimeseries");
    }

    // verify the required parameter 'from' is set
    if (from == null) {
      throw new ApiException(
          400, "Missing the required parameter 'from' when calling queryRUMTimeseries");
    }

    // verify the required parameter 'to' is set
    if (to == null) {
      throw new ApiException(
          400, "Missing the required parameter 'to' when calling queryRUMTimeseries");
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/query/timeseries";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "session_id", sessionId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "application_id", applicationId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "timeseries_name", timeseriesName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.queryRUMTimeseries",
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
        new GenericType<RUMTimeseriesResponse>() {});
  }

  /**
   * Query RUM session timeseries.
   *
   * <p>See {@link #queryRUMTimeseriesWithHttpInfo}.
   *
   * @param sessionId Identifier of the RUM session. (required)
   * @param applicationId Identifier of the RUM application. (required)
   * @param timeseriesName Performance signal to query. (required)
   * @param from Inclusive window start in Unix milliseconds. (required)
   * @param to Inclusive window end in Unix milliseconds. Must be greater than or equal to <code>
   *     from</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMTimeseriesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMTimeseriesResponse>> queryRUMTimeseriesWithHttpInfoAsync(
      UUID sessionId, UUID applicationId, RUMTimeseriesName timeseriesName, Long from, Long to) {
    Object localVarPostBody = null;

    // verify the required parameter 'sessionId' is set
    if (sessionId == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'sessionId' when calling queryRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'applicationId' is set
    if (applicationId == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'applicationId' when calling queryRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'timeseriesName' is set
    if (timeseriesName == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'timeseriesName' when calling queryRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'from' is set
    if (from == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'from' when calling queryRUMTimeseries"));
      return result;
    }

    // verify the required parameter 'to' is set
    if (to == null) {
      CompletableFuture<ApiResponse<RUMTimeseriesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'to' when calling queryRUMTimeseries"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/query/timeseries";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "session_id", sessionId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "application_id", applicationId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "timeseries_name", timeseriesName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "from", from));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "to", to));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.queryRUMTimeseries",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMTimeseriesResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMTimeseriesResponse>() {});
  }

  /** Manage optional parameters to restoreSourcemaps. */
  public static class RestoreSourcemapsOptionalParameters {
    private SourcemapSymbolType symbolType;
    private List<String> filterService;
    private List<String> filterVersion;
    private List<String> filterVariant;
    private List<String> filterId;
    private List<String> filterBuildId;
    private List<String> filterUuid;
    private List<String> filterPlatform;
    private List<String> filterBuildNumber;
    private List<String> filterBundleName;
    private List<String> filterArch;
    private List<String> filterSymbolSource;
    private List<String> filterOrigin;
    private List<String> filterOriginVersion;
    private String filterFilename;
    private String filterDebugId;
    private String filterGnuBuildId;
    private String filterGoBuildId;
    private String filterFileHash;

    /**
     * Set symbolType.
     *
     * @param symbolType WASM symbol representation. Only supported for <code>mapkind=wasm</code>.
     *     Defaults to <code>dwarf</code>, which requires <code>filter[build_id]</code>. <code>
     *     sourcemap</code> requires <code>filter[service]</code> and <code>filter[version]</code>.
     *     (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters symbolType(SourcemapSymbolType symbolType) {
      this.symbolType = symbolType;
      return this;
    }

    /**
     * Set filterService.
     *
     * @param filterService Filter by service names (multiple values allowed). Required for <code>js
     *     </code>, <code>jvm</code>, <code>react</code>, and <code>flutter</code> map kinds, and
     *     for <code>wasm</code> with <code>symbol_type=sourcemap</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterService(List<String> filterService) {
      this.filterService = filterService;
      return this;
    }

    /**
     * Set filterVersion.
     *
     * @param filterVersion Filter by version values (multiple values allowed, maximum 10). Required
     *     for <code>js</code>, <code>jvm</code>, <code>react</code>, and <code>flutter</code> map
     *     kinds, and for <code>wasm</code> with <code>symbol_type=sourcemap</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterVersion(List<String> filterVersion) {
      this.filterVersion = filterVersion;
      return this;
    }

    /**
     * Set filterVariant.
     *
     * @param filterVariant Filter by variant values (multiple values allowed). Supported for <code>
     *     jvm</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterVariant(List<String> filterVariant) {
      this.filterVariant = filterVariant;
      return this;
    }

    /**
     * Set filterId.
     *
     * @param filterId Filter by source map ID values (multiple values allowed). Supported for all
     *     map kinds. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterId(List<String> filterId) {
      this.filterId = filterId;
      return this;
    }

    /**
     * Set filterBuildId.
     *
     * @param filterBuildId Filter by build ID values (multiple values allowed). Supported for
     *     <code>jvm</code>, <code>ndk</code>, <code>il2cpp</code>, <code>wasm</code>, and <code>
     *     portable_pdb</code>. Required for <code>wasm</code> with <code>symbol_type=dwarf</code>.
     *     (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterBuildId(List<String> filterBuildId) {
      this.filterBuildId = filterBuildId;
      return this;
    }

    /**
     * Set filterUuid.
     *
     * @param filterUuid Filter by UUID values (multiple values allowed). Supported for <code>ios
     *     </code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterUuid(List<String> filterUuid) {
      this.filterUuid = filterUuid;
      return this;
    }

    /**
     * Set filterPlatform.
     *
     * @param filterPlatform Filter by platform values (multiple values allowed). Supported for
     *     <code>react</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterPlatform(List<String> filterPlatform) {
      this.filterPlatform = filterPlatform;
      return this;
    }

    /**
     * Set filterBuildNumber.
     *
     * @param filterBuildNumber Filter by build number values (multiple values allowed). Supported
     *     for <code>react</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterBuildNumber(List<String> filterBuildNumber) {
      this.filterBuildNumber = filterBuildNumber;
      return this;
    }

    /**
     * Set filterBundleName.
     *
     * @param filterBundleName Filter by bundle name values (multiple values allowed). Supported for
     *     <code>react</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterBundleName(List<String> filterBundleName) {
      this.filterBundleName = filterBundleName;
      return this;
    }

    /**
     * Set filterArch.
     *
     * @param filterArch Filter by architecture values (multiple values allowed). Supported for
     *     <code>flutter</code>, <code>elf</code>, and <code>ndk</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterArch(List<String> filterArch) {
      this.filterArch = filterArch;
      return this;
    }

    /**
     * Set filterSymbolSource.
     *
     * @param filterSymbolSource Filter by symbol source values (multiple values allowed). Supported
     *     for <code>elf</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterSymbolSource(List<String> filterSymbolSource) {
      this.filterSymbolSource = filterSymbolSource;
      return this;
    }

    /**
     * Set filterOrigin.
     *
     * @param filterOrigin Filter by origin values (multiple values allowed). Supported for <code>
     *     elf</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterOrigin(List<String> filterOrigin) {
      this.filterOrigin = filterOrigin;
      return this;
    }

    /**
     * Set filterOriginVersion.
     *
     * @param filterOriginVersion Filter by origin version values (multiple values allowed).
     *     Supported for <code>elf</code>. (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterOriginVersion(
        List<String> filterOriginVersion) {
      this.filterOriginVersion = filterOriginVersion;
      return this;
    }

    /**
     * Set filterFilename.
     *
     * @param filterFilename Filter by filename (single value). Supported for <code>js</code>,
     *     <code>elf</code>, <code>ndk</code>, <code>wasm</code>, and <code>portable_pdb</code>.
     *     (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterFilename(String filterFilename) {
      this.filterFilename = filterFilename;
      return this;
    }

    /**
     * Set filterDebugId.
     *
     * @param filterDebugId Filter by debug ID (single value). Supported for <code>react</code>.
     *     (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterDebugId(String filterDebugId) {
      this.filterDebugId = filterDebugId;
      return this;
    }

    /**
     * Set filterGnuBuildId.
     *
     * @param filterGnuBuildId Filter by GNU build ID (single value). Supported for <code>elf</code>
     *     . (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterGnuBuildId(String filterGnuBuildId) {
      this.filterGnuBuildId = filterGnuBuildId;
      return this;
    }

    /**
     * Set filterGoBuildId.
     *
     * @param filterGoBuildId Filter by Go build ID (single value). Supported for <code>elf</code>.
     *     (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterGoBuildId(String filterGoBuildId) {
      this.filterGoBuildId = filterGoBuildId;
      return this;
    }

    /**
     * Set filterFileHash.
     *
     * @param filterFileHash Filter by file hash (single value). Supported for <code>elf</code>.
     *     (optional)
     * @return RestoreSourcemapsOptionalParameters
     */
    public RestoreSourcemapsOptionalParameters filterFileHash(String filterFileHash) {
      this.filterFileHash = filterFileHash;
      return this;
    }
  }

  /**
   * Restore source maps.
   *
   * <p>See {@link #restoreSourcemapsWithHttpInfo}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be restored
   *     without performing the actual restoration. When set to <code>false</code>, performs the
   *     restoration. (required)
   * @return SourcemapsResponse
   * @throws ApiException if fails to make API call
   */
  public SourcemapsResponse restoreSourcemaps(SourcemapMapKind mapkind, Boolean dryRun)
      throws ApiException {
    return restoreSourcemapsWithHttpInfo(mapkind, dryRun, new RestoreSourcemapsOptionalParameters())
        .getData();
  }

  /**
   * Restore source maps.
   *
   * <p>See {@link #restoreSourcemapsWithHttpInfoAsync}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be restored
   *     without performing the actual restoration. When set to <code>false</code>, performs the
   *     restoration. (required)
   * @return CompletableFuture&lt;SourcemapsResponse&gt;
   */
  public CompletableFuture<SourcemapsResponse> restoreSourcemapsAsync(
      SourcemapMapKind mapkind, Boolean dryRun) {
    return restoreSourcemapsWithHttpInfoAsync(
            mapkind, dryRun, new RestoreSourcemapsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Restore source maps.
   *
   * <p>See {@link #restoreSourcemapsWithHttpInfo}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be restored
   *     without performing the actual restoration. When set to <code>false</code>, performs the
   *     restoration. (required)
   * @param parameters Optional parameters for the request.
   * @return SourcemapsResponse
   * @throws ApiException if fails to make API call
   */
  public SourcemapsResponse restoreSourcemaps(
      SourcemapMapKind mapkind, Boolean dryRun, RestoreSourcemapsOptionalParameters parameters)
      throws ApiException {
    return restoreSourcemapsWithHttpInfo(mapkind, dryRun, parameters).getData();
  }

  /**
   * Restore source maps.
   *
   * <p>See {@link #restoreSourcemapsWithHttpInfoAsync}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be restored
   *     without performing the actual restoration. When set to <code>false</code>, performs the
   *     restoration. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SourcemapsResponse&gt;
   */
  public CompletableFuture<SourcemapsResponse> restoreSourcemapsAsync(
      SourcemapMapKind mapkind, Boolean dryRun, RestoreSourcemapsOptionalParameters parameters) {
    return restoreSourcemapsWithHttpInfoAsync(mapkind, dryRun, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Restores previously deleted source maps matching the specified filter criteria. Supports
   * dry-run mode to preview which source maps would be restored without performing the actual
   * restoration.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be restored
   *     without performing the actual restoration. When set to <code>false</code>, performs the
   *     restoration. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SourcemapsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SourcemapsResponse> restoreSourcemapsWithHttpInfo(
      SourcemapMapKind mapkind, Boolean dryRun, RestoreSourcemapsOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'mapkind' is set
    if (mapkind == null) {
      throw new ApiException(
          400, "Missing the required parameter 'mapkind' when calling restoreSourcemaps");
    }

    // verify the required parameter 'dryRun' is set
    if (dryRun == null) {
      throw new ApiException(
          400, "Missing the required parameter 'dryRun' when calling restoreSourcemaps");
    }
    SourcemapSymbolType symbolType = parameters.symbolType;
    List<String> filterService = parameters.filterService;
    List<String> filterVersion = parameters.filterVersion;
    List<String> filterVariant = parameters.filterVariant;
    List<String> filterId = parameters.filterId;
    List<String> filterBuildId = parameters.filterBuildId;
    List<String> filterUuid = parameters.filterUuid;
    List<String> filterPlatform = parameters.filterPlatform;
    List<String> filterBuildNumber = parameters.filterBuildNumber;
    List<String> filterBundleName = parameters.filterBundleName;
    List<String> filterArch = parameters.filterArch;
    List<String> filterSymbolSource = parameters.filterSymbolSource;
    List<String> filterOrigin = parameters.filterOrigin;
    List<String> filterOriginVersion = parameters.filterOriginVersion;
    String filterFilename = parameters.filterFilename;
    String filterDebugId = parameters.filterDebugId;
    String filterGnuBuildId = parameters.filterGnuBuildId;
    String filterGoBuildId = parameters.filterGoBuildId;
    String filterFileHash = parameters.filterFileHash;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps/restore";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "mapkind", mapkind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "dry_run", dryRun));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "symbol_type", symbolType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[service]", filterService));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[version]", filterVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[variant]", filterVariant));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_id]", filterBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[uuid]", filterUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_number]", filterBuildNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[bundle_name]", filterBundleName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[symbol_source]", filterSymbolSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[origin_version]", filterOriginVersion));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[filename]", filterFilename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[debug_id]", filterDebugId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[gnu_build_id]", filterGnuBuildId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[go_build_id]", filterGoBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[file_hash]", filterFileHash));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.restoreSourcemaps",
            null,
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SourcemapsResponse>() {});
  }

  /**
   * Restore source maps.
   *
   * <p>See {@link #restoreSourcemapsWithHttpInfo}.
   *
   * @param mapkind The type of source map. Valid values are <code>js</code>, <code>jvm</code>,
   *     <code>ios</code>, <code>react</code>, <code>flutter</code>, <code>elf</code>, <code>ndk
   *     </code>, <code>il2cpp</code>, <code>wasm</code>, <code>portable_pdb</code>. (required)
   * @param dryRun When set to <code>true</code>, returns the source maps that would be restored
   *     without performing the actual restoration. When set to <code>false</code>, performs the
   *     restoration. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SourcemapsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SourcemapsResponse>> restoreSourcemapsWithHttpInfoAsync(
      SourcemapMapKind mapkind, Boolean dryRun, RestoreSourcemapsOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'mapkind' is set
    if (mapkind == null) {
      CompletableFuture<ApiResponse<SourcemapsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'mapkind' when calling restoreSourcemaps"));
      return result;
    }

    // verify the required parameter 'dryRun' is set
    if (dryRun == null) {
      CompletableFuture<ApiResponse<SourcemapsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'dryRun' when calling restoreSourcemaps"));
      return result;
    }
    SourcemapSymbolType symbolType = parameters.symbolType;
    List<String> filterService = parameters.filterService;
    List<String> filterVersion = parameters.filterVersion;
    List<String> filterVariant = parameters.filterVariant;
    List<String> filterId = parameters.filterId;
    List<String> filterBuildId = parameters.filterBuildId;
    List<String> filterUuid = parameters.filterUuid;
    List<String> filterPlatform = parameters.filterPlatform;
    List<String> filterBuildNumber = parameters.filterBuildNumber;
    List<String> filterBundleName = parameters.filterBundleName;
    List<String> filterArch = parameters.filterArch;
    List<String> filterSymbolSource = parameters.filterSymbolSource;
    List<String> filterOrigin = parameters.filterOrigin;
    List<String> filterOriginVersion = parameters.filterOriginVersion;
    String filterFilename = parameters.filterFilename;
    String filterDebugId = parameters.filterDebugId;
    String filterGnuBuildId = parameters.filterGnuBuildId;
    String filterGoBuildId = parameters.filterGoBuildId;
    String filterFileHash = parameters.filterFileHash;
    // create path and map variables
    String localVarPath = "/api/v2/sourcemaps/restore";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "mapkind", mapkind));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "dry_run", dryRun));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "symbol_type", symbolType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[service]", filterService));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[version]", filterVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[variant]", filterVariant));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[id]", filterId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_id]", filterBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[uuid]", filterUuid));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[build_number]", filterBuildNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[bundle_name]", filterBundleName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[symbol_source]", filterSymbolSource));
    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "filter[origin_version]", filterOriginVersion));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[filename]", filterFilename));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[debug_id]", filterDebugId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[gnu_build_id]", filterGnuBuildId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[go_build_id]", filterGoBuildId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[file_hash]", filterFileHash));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.restoreSourcemaps",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SourcemapsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "PATCH",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<SourcemapsResponse>() {});
  }

  /**
   * Search RUM events.
   *
   * <p>See {@link #searchRUMEventsWithHttpInfo}.
   *
   * @param body (required)
   * @return RUMEventsResponse
   * @throws ApiException if fails to make API call
   */
  public RUMEventsResponse searchRUMEvents(RUMSearchEventsRequest body) throws ApiException {
    return searchRUMEventsWithHttpInfo(body).getData();
  }

  /**
   * Search RUM events.
   *
   * <p>See {@link #searchRUMEventsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;RUMEventsResponse&gt;
   */
  public CompletableFuture<RUMEventsResponse> searchRUMEventsAsync(RUMSearchEventsRequest body) {
    return searchRUMEventsWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search RUM events.
   *
   * <p>See {@link #searchRUMEventsWithHttpInfo}.
   *
   * @param body (required)
   * @return PaginationIterable&lt;RUMEvent&gt;
   */
  public PaginationIterable<RUMEvent> searchRUMEventsWithPagination(RUMSearchEventsRequest body) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "body.getPage.setCursor";
    Boolean valueSetterParamOptional = false;
    Integer limit;

    if (body.getPage() == null) {
      body.setPage(new RUMQueryPageOptions());
    }

    if (body.getPage().getLimit() == null) {
      limit = 10;
      body.getPage().setLimit(limit);
    } else {
      limit = body.getPage().getLimit();
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("body", body);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "searchRUMEvents",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            true,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Returns the RUM events that match a RUM search query within a time range, as a list of
   * individual events. Use this endpoint when the filter is too long for a query string, or to set
   * <code>options</code>. To compute counts, percentiles, or timeseries instead of reading events,
   * use <code>AggregateRUMEvents</code>.
   *
   * <p>The query follows the <a
   * href="https://docs.datadoghq.com/real_user_monitoring/explorer/search_syntax/">RUM search
   * syntax</a>. <code>filter.from</code> and <code>filter.to</code> accept date math (<code>now-15m
   * </code>), ISO 8601 dates, and timestamps in milliseconds.
   *
   * <p><a
   * href="https://docs.datadoghq.com/logs/guide/collect-multiple-logs-with-pagination">Results are
   * paginated</a>: <code>page.limit</code> is at most 1000 (default 10). When more results are
   * available, the response contains <code>meta.page.after</code>. Send it as <code>page.cursor
   * </code>, with the same <code>filter</code> and <code>sort</code>, to get the next page, and
   * repeat until <code>meta.page.after</code> is absent.
   *
   * @param body (required)
   * @return ApiResponse&lt;RUMEventsResponse&gt;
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
  public ApiResponse<RUMEventsResponse> searchRUMEventsWithHttpInfo(RUMSearchEventsRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling searchRUMEvents");
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/events/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.searchRUMEvents",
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
        new GenericType<RUMEventsResponse>() {});
  }

  /**
   * Search RUM events.
   *
   * <p>See {@link #searchRUMEventsWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMEventsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMEventsResponse>> searchRUMEventsWithHttpInfoAsync(
      RUMSearchEventsRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<RUMEventsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling searchRUMEvents"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/rum/events/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.searchRUMEvents",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMEventsResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMEventsResponse>() {});
  }

  /**
   * Update a RUM application.
   *
   * <p>See {@link #updateRUMApplicationWithHttpInfo}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @param body (required)
   * @return RUMApplicationResponse
   * @throws ApiException if fails to make API call
   */
  public RUMApplicationResponse updateRUMApplication(UUID id, RUMApplicationUpdateRequest body)
      throws ApiException {
    return updateRUMApplicationWithHttpInfo(id, body).getData();
  }

  /**
   * Update a RUM application.
   *
   * <p>See {@link #updateRUMApplicationWithHttpInfoAsync}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;RUMApplicationResponse&gt;
   */
  public CompletableFuture<RUMApplicationResponse> updateRUMApplicationAsync(
      UUID id, RUMApplicationUpdateRequest body) {
    return updateRUMApplicationWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the RUM application with the given ID in your organization. This is a partial update:
   * only the attributes present in the request are changed. <code>data.id</code> must match the
   * <code>id</code> path parameter.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;RUMApplicationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity. The &#x60;data.id&#x60; of the request body does not match the &#x60;id&#x60; path parameter. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<RUMApplicationResponse> updateRUMApplicationWithHttpInfo(
      UUID id, RUMApplicationUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateRUMApplication");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateRUMApplication");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.updateRUMApplication",
            null,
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
        new GenericType<RUMApplicationResponse>() {});
  }

  /**
   * Update a RUM application.
   *
   * <p>See {@link #updateRUMApplicationWithHttpInfo}.
   *
   * @param id ID of the RUM application, returned as <code>application_id</code> by <code>
   *     GetRUMApplications</code> and <code>CreateRUMApplication</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMApplicationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMApplicationResponse>>
      updateRUMApplicationWithHttpInfoAsync(UUID id, RUMApplicationUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<RUMApplicationResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling updateRUMApplication"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<RUMApplicationResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateRUMApplication"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.updateRUMApplication",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMApplicationResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMApplicationResponse>() {});
  }

  /**
   * Update GeoIP processing configuration.
   *
   * <p>See {@link #updateRUMGeoIPProcessingWithHttpInfo}.
   *
   * @param appId RUM application ID. (required)
   * @param body The new GeoIP processing configuration. (required)
   * @return RUMGeoIPProcessingResponse
   * @throws ApiException if fails to make API call
   */
  public RUMGeoIPProcessingResponse updateRUMGeoIPProcessing(
      UUID appId, RUMGeoIPProcessingUpdateRequest body) throws ApiException {
    return updateRUMGeoIPProcessingWithHttpInfo(appId, body).getData();
  }

  /**
   * Update GeoIP processing configuration.
   *
   * <p>See {@link #updateRUMGeoIPProcessingWithHttpInfoAsync}.
   *
   * @param appId RUM application ID. (required)
   * @param body The new GeoIP processing configuration. (required)
   * @return CompletableFuture&lt;RUMGeoIPProcessingResponse&gt;
   */
  public CompletableFuture<RUMGeoIPProcessingResponse> updateRUMGeoIPProcessingAsync(
      UUID appId, RUMGeoIPProcessingUpdateRequest body) {
    return updateRUMGeoIPProcessingWithHttpInfoAsync(appId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the GeoIP processing configuration of a RUM application. This is a partial update: only
   * the attributes present in the request are changed. <code>data.type</code> must be <code>
   * rum_geoip_processing</code> and <code>data.id</code> must match the <code>app_id</code> path
   * parameter, otherwise <code>409</code> is returned. <code>409</code> is also returned when the
   * RUM pipelines of the organization change during the update: retry the request. The error <code>
   * detail</code> tells the two cases apart.
   *
   * @param appId RUM application ID. (required)
   * @param body The new GeoIP processing configuration. (required)
   * @return ApiResponse&lt;RUMGeoIPProcessingResponse&gt;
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
  public ApiResponse<RUMGeoIPProcessingResponse> updateRUMGeoIPProcessingWithHttpInfo(
      UUID appId, RUMGeoIPProcessingUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'appId' is set
    if (appId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'appId' when calling updateRUMGeoIPProcessing");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateRUMGeoIPProcessing");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{app_id}/geoip_processing"
            .replaceAll("\\{" + "app_id" + "\\}", apiClient.escapeString(appId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "rum",
            com.datadog.api.client.rum.Version.VERSION,
            "v2.RumApi.updateRUMGeoIPProcessing",
            null,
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
        new GenericType<RUMGeoIPProcessingResponse>() {});
  }

  /**
   * Update GeoIP processing configuration.
   *
   * <p>See {@link #updateRUMGeoIPProcessingWithHttpInfo}.
   *
   * @param appId RUM application ID. (required)
   * @param body The new GeoIP processing configuration. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RUMGeoIPProcessingResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RUMGeoIPProcessingResponse>>
      updateRUMGeoIPProcessingWithHttpInfoAsync(UUID appId, RUMGeoIPProcessingUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'appId' is set
    if (appId == null) {
      CompletableFuture<ApiResponse<RUMGeoIPProcessingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'appId' when calling updateRUMGeoIPProcessing"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<RUMGeoIPProcessingResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateRUMGeoIPProcessing"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/rum/applications/{app_id}/geoip_processing"
            .replaceAll("\\{" + "app_id" + "\\}", apiClient.escapeString(appId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "rum",
              com.datadog.api.client.rum.Version.VERSION,
              "v2.RumApi.updateRUMGeoIPProcessing",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RUMGeoIPProcessingResponse>> result = new CompletableFuture<>();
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
        new GenericType<RUMGeoIPProcessingResponse>() {});
  }
}
