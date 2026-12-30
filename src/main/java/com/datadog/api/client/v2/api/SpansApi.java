package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.Span;
import com.datadog.api.client.v2.model.SpansAggregateRequest;
import com.datadog.api.client.v2.model.SpansAggregateResponse;
import com.datadog.api.client.v2.model.SpansListRequest;
import com.datadog.api.client.v2.model.SpansListRequestAttributes;
import com.datadog.api.client.v2.model.SpansListRequestData;
import com.datadog.api.client.v2.model.SpansListRequestPage;
import com.datadog.api.client.v2.model.SpansListResponse;
import com.datadog.api.client.v2.model.SpansSort;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SpansApi {
  private ApiClient apiClient;

  public SpansApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public SpansApi(ApiClient apiClient) {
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
   * Aggregate spans.
   *
   * <p>See {@link #aggregateSpansWithHttpInfo}.
   *
   * @param body (required)
   * @return SpansAggregateResponse
   * @throws ApiException if fails to make API call
   */
  public SpansAggregateResponse aggregateSpans(SpansAggregateRequest body) throws ApiException {
    return aggregateSpansWithHttpInfo(body).getData();
  }

  /**
   * Aggregate spans.
   *
   * <p>See {@link #aggregateSpansWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SpansAggregateResponse&gt;
   */
  public CompletableFuture<SpansAggregateResponse> aggregateSpansAsync(SpansAggregateRequest body) {
    return aggregateSpansWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * The API endpoint to aggregate spans into buckets and compute metrics and timeseries. This
   * endpoint is rate limited to <code>300</code> requests per minute per organization.
   *
   * <p>A request can generate at most 10,000 groups across all <code>group_by</code> entries, or
   * 400,000 groups including time buckets when a <code>timeseries</code> compute is used. Set
   * <code>limit</code> on each <code>group_by</code> entry to stay within these bounds. Requests
   * over long time ranges or with many groups are more resource-intensive and can fail. To reduce
   * load, narrow the time range or lower the <code>limit</code> on each <code>group_by</code>
   * entry.
   *
   * @param body (required)
   * @return ApiResponse&lt;SpansAggregateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 408 </td><td> Request Timeout </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SpansAggregateResponse> aggregateSpansWithHttpInfo(SpansAggregateRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling aggregateSpans");
    }
    // create path and map variables
    String localVarPath = "/api/v2/spans/analytics/aggregate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SpansApi.aggregateSpans",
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
        new GenericType<SpansAggregateResponse>() {});
  }

  /**
   * Aggregate spans.
   *
   * <p>See {@link #aggregateSpansWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SpansAggregateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SpansAggregateResponse>> aggregateSpansWithHttpInfoAsync(
      SpansAggregateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SpansAggregateResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling aggregateSpans"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/spans/analytics/aggregate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SpansApi.aggregateSpans",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SpansAggregateResponse>> result = new CompletableFuture<>();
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
        new GenericType<SpansAggregateResponse>() {});
  }

  /**
   * Search spans.
   *
   * <p>See {@link #listSpansWithHttpInfo}.
   *
   * @param body (required)
   * @return SpansListResponse
   * @throws ApiException if fails to make API call
   */
  public SpansListResponse listSpans(SpansListRequest body) throws ApiException {
    return listSpansWithHttpInfo(body).getData();
  }

  /**
   * Search spans.
   *
   * <p>See {@link #listSpansWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SpansListResponse&gt;
   */
  public CompletableFuture<SpansListResponse> listSpansAsync(SpansListRequest body) {
    return listSpansWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search spans.
   *
   * <p>See {@link #listSpansWithHttpInfo}.
   *
   * @param body (required)
   * @return PaginationIterable&lt;Span&gt;
   */
  public PaginationIterable<Span> listSpansWithPagination(SpansListRequest body) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "body.getData.getAttributes.getPage.setCursor";
    Boolean valueSetterParamOptional = false;
    Integer limit;

    if (body.getData() == null) {
      body.setData(new SpansListRequestData());
    }

    if (body.getData().getAttributes() == null) {
      body.getData().setAttributes(new SpansListRequestAttributes());
    }

    if (body.getData().getAttributes().getPage() == null) {
      body.getData().getAttributes().setPage(new SpansListRequestPage());
    }

    if (body.getData().getAttributes().getPage().getLimit() == null) {
      limit = 10;
      body.getData().getAttributes().getPage().setLimit(limit);
    } else {
      limit = body.getData().getAttributes().getPage().getLimit();
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("body", body);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listSpans",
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
   * List endpoint returns spans that match a span search query. <a
   * href="/logs/guide/collect-multiple-logs-with-pagination?tab=v2api">Results are paginated</a>.
   *
   * <p>Use this endpoint to build complex spans filtering and search. Set <code>sort</code> to
   * <code>timestamp</code> (oldest first) or <code>-timestamp</code> (newest first). Omit <code>
   * page.cursor</code> for the first page. For subsequent pages, pass the response <code>
   * meta.page.after</code> as <code>page.cursor</code> with the same filters and sort, until no
   * cursor is returned. This endpoint is rate limited to <code>300</code> requests per minute per
   * organization.
   *
   * @param body (required)
   * @return ApiResponse&lt;SpansListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied. </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests: The rate limit set by the API has been exceeded. </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SpansListResponse> listSpansWithHttpInfo(SpansListRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(400, "Missing the required parameter 'body' when calling listSpans");
    }
    // create path and map variables
    String localVarPath = "/api/v2/spans/events/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SpansApi.listSpans",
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
        new GenericType<SpansListResponse>() {});
  }

  /**
   * Search spans.
   *
   * <p>See {@link #listSpansWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SpansListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SpansListResponse>> listSpansWithHttpInfoAsync(
      SpansListRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SpansListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'body' when calling listSpans"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/spans/events/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SpansApi.listSpans",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SpansListResponse>> result = new CompletableFuture<>();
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
        new GenericType<SpansListResponse>() {});
  }

  /** Manage optional parameters to listSpansGet. */
  public static class ListSpansGetOptionalParameters {
    private String filterQuery;
    private String filterFrom;
    private String filterTo;
    private SpansSort sort;
    private String pageCursor;
    private Integer pageLimit;
    private List<String> includeFields;

    /**
     * Set filterQuery.
     *
     * @param filterQuery The search query, following the <a
     *     href="https://docs.datadoghq.com/tracing/trace_explorer/query_syntax/">span search
     *     syntax</a>. Reserved fields (<code>service</code>, <code>env</code>, <code>version</code>
     *     , <code>resource_name</code>, <code>operation_name</code>, <code>status</code>, <code>
     *     span_id</code>, <code>trace_id</code>, <code>type</code>) take no <code>@</code> prefix,
     *     and neither do tags such as <code>host</code> or primary tags such as <code>datacenter
     *     </code>. Span attributes need one, for example <code>@span.kind:server</code> or <code>
     *     @http.status_code:500</code>. Wrap values that contain special characters such as <code>:
     *     </code>, <code>{</code>, <code>}</code>, <code>(</code>, <code>)</code>, or spaces in
     *     double quotes, for example <code>@http.route:"/api/v1/users/{id}"</code> or <code>
     *     resource_name:"GET /api/v1/users"</code>. Wildcards do not work inside quotes, so to
     *     combine a wildcard with special characters, escape each one with <code>\</code> instead,
     *     for example <code>resource_name:Clients\:\:*</code>. (optional)
     * @return ListSpansGetOptionalParameters
     */
    public ListSpansGetOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }

    /**
     * Set filterFrom.
     *
     * @param filterFrom Minimum timestamp for requested spans. Supports date-time ISO8601, date
     *     math, and regular timestamps (milliseconds). Pass a string, such as <code>"now-15m"
     *     </code> or an ISO8601 timestamp. In JavaScript, use <code>startDate.toISOString()</code>
     *     to convert the start <code>Date</code> to a string before passing it. (optional)
     * @return ListSpansGetOptionalParameters
     */
    public ListSpansGetOptionalParameters filterFrom(String filterFrom) {
      this.filterFrom = filterFrom;
      return this;
    }

    /**
     * Set filterTo.
     *
     * @param filterTo Maximum timestamp for requested spans. Supports date-time ISO8601, date math,
     *     and regular timestamps (milliseconds). Pass a string, such as <code>"now"</code> or an
     *     ISO8601 timestamp. In JavaScript, use <code>endDate.toISOString()</code> to convert the
     *     end <code>Date</code> to a string before passing it. (optional)
     * @return ListSpansGetOptionalParameters
     */
    public ListSpansGetOptionalParameters filterTo(String filterTo) {
      this.filterTo = filterTo;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort by <code>timestamp</code> for oldest first or <code>-timestamp</code> for
     *     newest first. (optional)
     * @return ListSpansGetOptionalParameters
     */
    public ListSpansGetOptionalParameters sort(SpansSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor List following results with a cursor provided in the previous query.
     *     (optional)
     * @return ListSpansGetOptionalParameters
     */
    public ListSpansGetOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of spans in the response. Use an integer, such as <code>25
     *     </code>, not a quoted number or a fractional value. (optional, default to 10)
     * @return ListSpansGetOptionalParameters
     */
    public ListSpansGetOptionalParameters pageLimit(Integer pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set includeFields.
     *
     * @param includeFields Span fields to return, for example <code>error.message</code>, <code>
     *     http.*</code>, or <code>kube_cluster_name</code>. Each entry matches custom attribute
     *     paths and tag keys, with or without a leading <code>@</code>, and <code>*</code> matches
     *     any run of characters. Selecting a parent such as <code>error</code> or <code>http</code>
     *     returns its whole object. The <code>custom</code>, <code>tags</code>, and <code>error
     *     </code> fields are filtered; top-level span fields such as IDs, <code>service</code>,
     *     <code>resource_name</code>, <code>status</code>, and timestamps are always returned. When
     *     omitted, all fields are returned. At most 100 entries of up to 256 characters each.
     *     Values may be passed as repeated query parameters or as a single comma-separated value.
     *     (optional)
     * @return ListSpansGetOptionalParameters
     */
    public ListSpansGetOptionalParameters includeFields(List<String> includeFields) {
      this.includeFields = includeFields;
      return this;
    }
  }

  /**
   * Get a list of spans.
   *
   * <p>See {@link #listSpansGetWithHttpInfo}.
   *
   * @return SpansListResponse
   * @throws ApiException if fails to make API call
   */
  public SpansListResponse listSpansGet() throws ApiException {
    return listSpansGetWithHttpInfo(new ListSpansGetOptionalParameters()).getData();
  }

  /**
   * Get a list of spans.
   *
   * <p>See {@link #listSpansGetWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SpansListResponse&gt;
   */
  public CompletableFuture<SpansListResponse> listSpansGetAsync() {
    return listSpansGetWithHttpInfoAsync(new ListSpansGetOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of spans.
   *
   * <p>See {@link #listSpansGetWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SpansListResponse
   * @throws ApiException if fails to make API call
   */
  public SpansListResponse listSpansGet(ListSpansGetOptionalParameters parameters)
      throws ApiException {
    return listSpansGetWithHttpInfo(parameters).getData();
  }

  /**
   * Get a list of spans.
   *
   * <p>See {@link #listSpansGetWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SpansListResponse&gt;
   */
  public CompletableFuture<SpansListResponse> listSpansGetAsync(
      ListSpansGetOptionalParameters parameters) {
    return listSpansGetWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of spans.
   *
   * <p>See {@link #listSpansGetWithHttpInfo}.
   *
   * @return PaginationIterable&lt;Span&gt;
   */
  public PaginationIterable<Span> listSpansGetWithPagination() {
    ListSpansGetOptionalParameters parameters = new ListSpansGetOptionalParameters();
    return listSpansGetWithPagination(parameters);
  }

  /**
   * Get a list of spans.
   *
   * <p>See {@link #listSpansGetWithHttpInfo}.
   *
   * @return SpansListResponse
   */
  public PaginationIterable<Span> listSpansGetWithPagination(
      ListSpansGetOptionalParameters parameters) {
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
            "listSpansGet",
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
   * List endpoint returns spans that match a span search query. <a
   * href="/logs/guide/collect-multiple-logs-with-pagination?tab=v2api">Results are paginated</a>.
   *
   * <p>Use this endpoint to see your latest spans. Omit <code>page[cursor]</code> for the first
   * page. For subsequent pages, pass the response <code>meta.page.after</code> as <code>
   * page[cursor]</code> with the same filters and sort, until no cursor is returned. This endpoint
   * is rate limited to <code>300</code> requests per minute per organization.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SpansListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied. </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests: The rate limit set by the API has been exceeded. </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SpansListResponse> listSpansGetWithHttpInfo(
      ListSpansGetOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    SpansSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    List<String> includeFields = parameters.includeFields;
    // create path and map variables
    String localVarPath = "/api/v2/spans/events";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "include_fields", includeFields));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.SpansApi.listSpansGet",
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
        new GenericType<SpansListResponse>() {});
  }

  /**
   * Get a list of spans.
   *
   * <p>See {@link #listSpansGetWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SpansListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SpansListResponse>> listSpansGetWithHttpInfoAsync(
      ListSpansGetOptionalParameters parameters) {
    Object localVarPostBody = null;
    String filterQuery = parameters.filterQuery;
    String filterFrom = parameters.filterFrom;
    String filterTo = parameters.filterTo;
    SpansSort sort = parameters.sort;
    String pageCursor = parameters.pageCursor;
    Integer pageLimit = parameters.pageLimit;
    List<String> includeFields = parameters.includeFields;
    // create path and map variables
    String localVarPath = "/api/v2/spans/events";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[from]", filterFrom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[to]", filterTo));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("multi", "include_fields", includeFields));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.SpansApi.listSpansGet",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SpansListResponse>> result = new CompletableFuture<>();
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
        new GenericType<SpansListResponse>() {});
  }
}
