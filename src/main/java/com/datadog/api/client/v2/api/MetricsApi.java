package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.DerivedMetricCreateRequest;
import com.datadog.api.client.v2.model.DerivedMetricResponse;
import com.datadog.api.client.v2.model.HistoricalMetricsConfigurationCreateRequest;
import com.datadog.api.client.v2.model.HistoricalMetricsConfigurationResponse;
import com.datadog.api.client.v2.model.IntakePayloadAccepted;
import com.datadog.api.client.v2.model.MetricAllTagsResponse;
import com.datadog.api.client.v2.model.MetricAssetsResponse;
import com.datadog.api.client.v2.model.MetricContentEncoding;
import com.datadog.api.client.v2.model.MetricEstimateResponse;
import com.datadog.api.client.v2.model.MetricMetadataListResponse;
import com.datadog.api.client.v2.model.MetricPayload;
import com.datadog.api.client.v2.model.MetricPercentileAggregationRequest;
import com.datadog.api.client.v2.model.MetricPercentileAggregationResponse;
import com.datadog.api.client.v2.model.MetricSuggestedTagsAndAggregationsResponse;
import com.datadog.api.client.v2.model.MetricTagAggregationEstimateListResponse;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleCreateRequest;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleListResponse;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleResponse;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleUpdateRequest;
import com.datadog.api.client.v2.model.MetricTagCardinalitiesResponse;
import com.datadog.api.client.v2.model.MetricTagConfigurationCreateRequest;
import com.datadog.api.client.v2.model.MetricTagConfigurationMetricTypeCategory;
import com.datadog.api.client.v2.model.MetricTagConfigurationResponse;
import com.datadog.api.client.v2.model.MetricTagConfigurationUpdateRequest;
import com.datadog.api.client.v2.model.MetricVolumesResponse;
import com.datadog.api.client.v2.model.MetricsAndMetricTagConfigurations;
import com.datadog.api.client.v2.model.MetricsAndMetricTagConfigurationsResponse;
import com.datadog.api.client.v2.model.ScalarFormulaQueryRequest;
import com.datadog.api.client.v2.model.ScalarFormulaQueryResponse;
import com.datadog.api.client.v2.model.TagIndexingRuleCreateRequest;
import com.datadog.api.client.v2.model.TagIndexingRuleExemptionCreateRequest;
import com.datadog.api.client.v2.model.TagIndexingRuleExemptionData;
import com.datadog.api.client.v2.model.TagIndexingRuleExemptionResponse;
import com.datadog.api.client.v2.model.TagIndexingRuleExemptionSort;
import com.datadog.api.client.v2.model.TagIndexingRuleExemptionUpdateRequest;
import com.datadog.api.client.v2.model.TagIndexingRuleExemptionsResponse;
import com.datadog.api.client.v2.model.TagIndexingRuleOrderRequest;
import com.datadog.api.client.v2.model.TagIndexingRuleResponse;
import com.datadog.api.client.v2.model.TagIndexingRuleUpdateRequest;
import com.datadog.api.client.v2.model.TagIndexingRulesResponse;
import com.datadog.api.client.v2.model.TimeseriesFormulaQueryRequest;
import com.datadog.api.client.v2.model.TimeseriesFormulaQueryResponse;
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
public class MetricsApi {
  private ApiClient apiClient;

  public MetricsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public MetricsApi(ApiClient apiClient) {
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
   * Create a derived metric.
   *
   * <p>See {@link #createDerivedMetricWithHttpInfo}.
   *
   * @param body (required)
   * @return DerivedMetricResponse
   * @throws ApiException if fails to make API call
   */
  public DerivedMetricResponse createDerivedMetric(DerivedMetricCreateRequest body)
      throws ApiException {
    return createDerivedMetricWithHttpInfo(body).getData();
  }

  /**
   * Create a derived metric.
   *
   * <p>See {@link #createDerivedMetricWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;DerivedMetricResponse&gt;
   */
  public CompletableFuture<DerivedMetricResponse> createDerivedMetricAsync(
      DerivedMetricCreateRequest body) {
    return createDerivedMetricWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a derived metric for the org. The metric name is supplied as the resource <code>id
   * </code>, and the <code>definition</code> sets the formula and the queries the formula is
   * computed from. Requires the <code>Manage Tags for Metrics</code> permission.
   *
   * @param body (required)
   * @return ApiResponse&lt;DerivedMetricResponse&gt;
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
  public ApiResponse<DerivedMetricResponse> createDerivedMetricWithHttpInfo(
      DerivedMetricCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createDerivedMetric");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/derived-metrics";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.createDerivedMetric",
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
        new GenericType<DerivedMetricResponse>() {});
  }

  /**
   * Create a derived metric.
   *
   * <p>See {@link #createDerivedMetricWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DerivedMetricResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DerivedMetricResponse>> createDerivedMetricWithHttpInfoAsync(
      DerivedMetricCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DerivedMetricResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createDerivedMetric"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/derived-metrics";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.createDerivedMetric",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DerivedMetricResponse>> result = new CompletableFuture<>();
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
        new GenericType<DerivedMetricResponse>() {});
  }

  /**
   * Enable historical metrics ingestion.
   *
   * <p>See {@link #createHistoricalMetricsConfigurationWithHttpInfo}.
   *
   * @param body (required)
   * @return HistoricalMetricsConfigurationResponse
   * @throws ApiException if fails to make API call
   */
  public HistoricalMetricsConfigurationResponse createHistoricalMetricsConfiguration(
      HistoricalMetricsConfigurationCreateRequest body) throws ApiException {
    return createHistoricalMetricsConfigurationWithHttpInfo(body).getData();
  }

  /**
   * Enable historical metrics ingestion.
   *
   * <p>See {@link #createHistoricalMetricsConfigurationWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;HistoricalMetricsConfigurationResponse&gt;
   */
  public CompletableFuture<HistoricalMetricsConfigurationResponse>
      createHistoricalMetricsConfigurationAsync(HistoricalMetricsConfigurationCreateRequest body) {
    return createHistoricalMetricsConfigurationWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Enable historical metrics ingestion for a metric. Idempotent: enabling an already-enabled
   * metric returns 200 instead of 201. Not supported for distribution metrics, metrics with an
   * existing tag configuration, or most standard (non-custom) metrics.
   *
   * @param body (required)
   * @return ApiResponse&lt;HistoricalMetricsConfigurationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<HistoricalMetricsConfigurationResponse>
      createHistoricalMetricsConfigurationWithHttpInfo(
          HistoricalMetricsConfigurationCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createHistoricalMetricsConfiguration");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/historical-metrics-configurations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.createHistoricalMetricsConfiguration",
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
        new GenericType<HistoricalMetricsConfigurationResponse>() {});
  }

  /**
   * Enable historical metrics ingestion.
   *
   * <p>See {@link #createHistoricalMetricsConfigurationWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;HistoricalMetricsConfigurationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<HistoricalMetricsConfigurationResponse>>
      createHistoricalMetricsConfigurationWithHttpInfoAsync(
          HistoricalMetricsConfigurationCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<HistoricalMetricsConfigurationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createHistoricalMetricsConfiguration"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/historical-metrics-configurations";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.createHistoricalMetricsConfiguration",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<HistoricalMetricsConfigurationResponse>> result =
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
        new GenericType<HistoricalMetricsConfigurationResponse>() {});
  }

  /**
   * Create a tag aggregation rule.
   *
   * <p>See {@link #createTagAggregationRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return MetricTagAggregationRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagAggregationRuleMutationResponse createTagAggregationRule(
      MetricTagAggregationRuleCreateRequest body) throws ApiException {
    return createTagAggregationRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a tag aggregation rule.
   *
   * <p>See {@link #createTagAggregationRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;MetricTagAggregationRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricTagAggregationRuleMutationResponse> createTagAggregationRuleAsync(
      MetricTagAggregationRuleCreateRequest body) {
    return createTagAggregationRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create one tag aggregation rule. Each metric's tags are copied from its tag configuration.
   * Metrics without a tag configuration, and metrics that are not distributions or rates submitted
   * through the Datadog Agent, are skipped and counted in the response. The request fails when
   * every metric is skipped.
   *
   * @param body (required)
   * @return ApiResponse&lt;MetricTagAggregationRuleMutationResponse&gt;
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
  public ApiResponse<MetricTagAggregationRuleMutationResponse> createTagAggregationRuleWithHttpInfo(
      MetricTagAggregationRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createTagAggregationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createTagAggregationRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-aggregation-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.createTagAggregationRule",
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
        new GenericType<MetricTagAggregationRuleMutationResponse>() {});
  }

  /**
   * Create a tag aggregation rule.
   *
   * <p>See {@link #createTagAggregationRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagAggregationRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>>
      createTagAggregationRuleWithHttpInfoAsync(MetricTagAggregationRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createTagAggregationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createTagAggregationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-aggregation-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.createTagAggregationRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>> result =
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
        new GenericType<MetricTagAggregationRuleMutationResponse>() {});
  }

  /**
   * Create a tag configuration.
   *
   * <p>See {@link #createTagConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return MetricTagConfigurationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagConfigurationResponse createTagConfiguration(
      String metricName, MetricTagConfigurationCreateRequest body) throws ApiException {
    return createTagConfigurationWithHttpInfo(metricName, body).getData();
  }

  /**
   * Create a tag configuration.
   *
   * <p>See {@link #createTagConfigurationWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricTagConfigurationResponse&gt;
   */
  public CompletableFuture<MetricTagConfigurationResponse> createTagConfigurationAsync(
      String metricName, MetricTagConfigurationCreateRequest body) {
    return createTagConfigurationWithHttpInfoAsync(metricName, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Define queryable tag keys for an existing count, gauge, rate, distribution, or native histogram
   * metric. Distribution and native histogram metrics support percentile aggregations. By setting
   * <code>exclude_tags_mode</code> to true, the behavior is changed from an allow-list to a
   * deny-list, and tags in the defined list are not queryable. Can only be used with application
   * keys of users with the <code>Manage Tags for Metrics</code> permission.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricTagConfigurationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request  If the tag configuration is too large to be stored, the error message is &#x60;Tag configuration is too large to be stored. The limit applies to the total encoded size of the tags list, not to a fixed number of tags. Retrying the same request will fail. Remove tags that are not needed for querying, or use shorter tag keys, then resubmit.&#x60; </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricTagConfigurationResponse> createTagConfigurationWithHttpInfo(
      String metricName, MetricTagConfigurationCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling createTagConfiguration");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createTagConfiguration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.createTagConfiguration",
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
        new GenericType<MetricTagConfigurationResponse>() {});
  }

  /**
   * Create a tag configuration.
   *
   * <p>See {@link #createTagConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagConfigurationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagConfigurationResponse>>
      createTagConfigurationWithHttpInfoAsync(
          String metricName, MetricTagConfigurationCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling createTagConfiguration"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createTagConfiguration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.createTagConfiguration",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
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
        new GenericType<MetricTagConfigurationResponse>() {});
  }

  /**
   * Create a tag indexing rule.
   *
   * <p>See {@link #createTagIndexingRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return TagIndexingRuleResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleResponse createTagIndexingRule(TagIndexingRuleCreateRequest body)
      throws ApiException {
    return createTagIndexingRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a tag indexing rule.
   *
   * <p>See {@link #createTagIndexingRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;TagIndexingRuleResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleResponse> createTagIndexingRuleAsync(
      TagIndexingRuleCreateRequest body) {
    return createTagIndexingRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a tag indexing rule for the org. <code>rule_order</code> is assigned server-side as
   * max+1 among existing rules; use the reorder endpoint to change the evaluation order. Every rule
   * that matches a metric applies, in <code>rule_order</code>; a rule with <code>
   * override_previous_rules</code> set to <code>false</code> (merge) adds to the tags configured by
   * earlier rules, and a rule with <code>override_previous_rules</code> set to <code>true</code>
   * replaces them. Requires the <code>Manage Tags for Metrics</code> permission.
   *
   * <p>Limits: - An org can have at most 1,000 active tag indexing rules. Creating a rule when the
   * org already has 1,000 active rules returns a 403 error with the title <code>
   * Tag indexing rule limit reached</code>. - Tag indexing rules are unavailable for orgs with more
   * than 700,000 custom metrics; requests from those orgs return a 403 error with the title <code>
   * Tag indexing rules unavailable</code>. - <code>name</code> can be at most 200 characters, and
   * <code>metric_name_matches</code> can contain at most 50 patterns of at most 200 characters
   * each. Requests that exceed these limits return a 400 error.
   *
   * @param body (required)
   * @return ApiResponse&lt;TagIndexingRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRuleResponse> createTagIndexingRuleWithHttpInfo(
      TagIndexingRuleCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createTagIndexingRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-indexing-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.createTagIndexingRule",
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
        new GenericType<TagIndexingRuleResponse>() {});
  }

  /**
   * Create a tag indexing rule.
   *
   * <p>See {@link #createTagIndexingRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRuleResponse>>
      createTagIndexingRuleWithHttpInfoAsync(TagIndexingRuleCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createTagIndexingRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-indexing-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.createTagIndexingRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<TagIndexingRuleResponse>() {});
  }

  /**
   * Create a tag indexing rule exemption.
   *
   * <p>See {@link #createTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return TagIndexingRuleExemptionResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleExemptionResponse createTagIndexingRuleExemption(
      String metricName, TagIndexingRuleExemptionCreateRequest body) throws ApiException {
    return createTagIndexingRuleExemptionWithHttpInfo(metricName, body).getData();
  }

  /**
   * Create a tag indexing rule exemption.
   *
   * <p>See {@link #createTagIndexingRuleExemptionWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;TagIndexingRuleExemptionResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleExemptionResponse> createTagIndexingRuleExemptionAsync(
      String metricName, TagIndexingRuleExemptionCreateRequest body) {
    return createTagIndexingRuleExemptionWithHttpInfoAsync(metricName, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Exempt a metric from all tag indexing rules. The response includes the created exemption
   * resource. Requires the <code>Manage Tags for Metrics</code> permission.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return ApiResponse&lt;TagIndexingRuleExemptionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRuleExemptionResponse> createTagIndexingRuleExemptionWithHttpInfo(
      String metricName, TagIndexingRuleExemptionCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " createTagIndexingRuleExemption");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createTagIndexingRuleExemption");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.createTagIndexingRuleExemption",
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
        new GenericType<TagIndexingRuleExemptionResponse>() {});
  }

  /**
   * Create a tag indexing rule exemption.
   *
   * <p>See {@link #createTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRuleExemptionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>>
      createTagIndexingRuleExemptionWithHttpInfoAsync(
          String metricName, TagIndexingRuleExemptionCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " createTagIndexingRuleExemption"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createTagIndexingRuleExemption"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.createTagIndexingRuleExemption",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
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
        new GenericType<TagIndexingRuleExemptionResponse>() {});
  }

  /**
   * Delete a derived metric.
   *
   * <p>See {@link #deleteDerivedMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteDerivedMetric(String metricName) throws ApiException {
    deleteDerivedMetricWithHttpInfo(metricName);
  }

  /**
   * Delete a derived metric.
   *
   * <p>See {@link #deleteDerivedMetricWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteDerivedMetricAsync(String metricName) {
    return deleteDerivedMetricWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a derived metric by name. Idempotent: returns 204 regardless of whether the derived
   * metric existed. Requires the <code>Manage Tags for Metrics</code> permission.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteDerivedMetricWithHttpInfo(String metricName) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling deleteDerivedMetric");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/derived-metrics/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.deleteDerivedMetric",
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
   * Delete a derived metric.
   *
   * <p>See {@link #deleteDerivedMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteDerivedMetricWithHttpInfoAsync(
      String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'metricName' when calling deleteDerivedMetric"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/derived-metrics/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.deleteDerivedMetric",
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
   * Delete a historical metrics configuration.
   *
   * <p>See {@link #deleteHistoricalMetricsConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteHistoricalMetricsConfiguration(String metricName) throws ApiException {
    deleteHistoricalMetricsConfigurationWithHttpInfo(metricName);
  }

  /**
   * Delete a historical metrics configuration.
   *
   * <p>See {@link #deleteHistoricalMetricsConfigurationWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteHistoricalMetricsConfigurationAsync(String metricName) {
    return deleteHistoricalMetricsConfigurationWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Disable historical metrics ingestion for a metric. Idempotent: always returns 204, whether or
   * not the configuration existed or the metric itself still exists, so that Terraform destroy
   * succeeds for a metric removed out-of-band.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteHistoricalMetricsConfigurationWithHttpInfo(String metricName)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " deleteHistoricalMetricsConfiguration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/historical-metrics-configurations/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.deleteHistoricalMetricsConfiguration",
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
   * Delete a historical metrics configuration.
   *
   * <p>See {@link #deleteHistoricalMetricsConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteHistoricalMetricsConfigurationWithHttpInfoAsync(
      String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " deleteHistoricalMetricsConfiguration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/historical-metrics-configurations/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.deleteHistoricalMetricsConfiguration",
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
   * Disable percentile aggregations.
   *
   * <p>See {@link #deleteMetricPercentileAggregationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteMetricPercentileAggregations(String metricName) throws ApiException {
    deleteMetricPercentileAggregationsWithHttpInfo(metricName);
  }

  /**
   * Disable percentile aggregations.
   *
   * <p>See {@link #deleteMetricPercentileAggregationsWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteMetricPercentileAggregationsAsync(String metricName) {
    return deleteMetricPercentileAggregationsWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Disable percentile aggregations for one metric without deleting the metric or its tag
   * configuration. Existing tag keys, allow-list or deny-list mode, and tag indexing rule ownership
   * are preserved. A tag configuration is not required or created.
   *
   * <p>Returns <code>204 No Content</code> with an empty response body when disabling succeeds,
   * when percentiles are already disabled, when the metric or its distribution aggregation
   * configuration is missing or deleted, or when the metric is no longer a distribution metric.
   * Unlike PUT with <code>enabled: false</code>, DELETE treats a non-distribution metric as a
   * successful no-op. Derived and other ineligible distribution metrics are still rejected with
   * <code>400 Bad Request</code>; other failures are not treated as successful cleanup.
   *
   * <p>Subsequent GET requests are eventually consistent and can temporarily contain the previous
   * setting. Errors use an <code>errors</code> array of strings. Requires either the <code>
   * metric_percentiles_write</code> or <code>metric_tags_write</code> permission. Grant <code>
   * metric_percentiles_write</code> alone for least-privilege percentile management without metric
   * tag write access.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request  The distribution metric is ineligible for percentile configuration. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteMetricPercentileAggregationsWithHttpInfo(String metricName)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " deleteMetricPercentileAggregations");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/percentile-aggregations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.deleteMetricPercentileAggregations",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth"});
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
   * Disable percentile aggregations.
   *
   * <p>See {@link #deleteMetricPercentileAggregationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteMetricPercentileAggregationsWithHttpInfoAsync(
      String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " deleteMetricPercentileAggregations"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/percentile-aggregations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.deleteMetricPercentileAggregations",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"*/*"},
              new String[] {"apiKeyAuth", "appKeyAuth"});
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
   * Delete a tag aggregation rule.
   *
   * <p>See {@link #deleteTagAggregationRuleWithHttpInfo}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTagAggregationRule(String id) throws ApiException {
    deleteTagAggregationRuleWithHttpInfo(id);
  }

  /**
   * Delete a tag aggregation rule.
   *
   * <p>See {@link #deleteTagAggregationRuleWithHttpInfoAsync}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteTagAggregationRuleAsync(String id) {
    return deleteTagAggregationRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete one tag aggregation rule.
   *
   * @param id Tag aggregation rule ID. (required)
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
  public ApiResponse<Void> deleteTagAggregationRuleWithHttpInfo(String id) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteTagAggregationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling deleteTagAggregationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-aggregation-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.deleteTagAggregationRule",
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
   * Delete a tag aggregation rule.
   *
   * <p>See {@link #deleteTagAggregationRuleWithHttpInfo}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteTagAggregationRuleWithHttpInfoAsync(String id) {
    // Check if unstable operation is enabled
    String operationId = "deleteTagAggregationRule";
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
              400, "Missing the required parameter 'id' when calling deleteTagAggregationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-aggregation-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.deleteTagAggregationRule",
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
   * Delete a tag configuration.
   *
   * <p>See {@link #deleteTagConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTagConfiguration(String metricName) throws ApiException {
    deleteTagConfigurationWithHttpInfo(metricName);
  }

  /**
   * Delete a tag configuration.
   *
   * <p>See {@link #deleteTagConfigurationWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteTagConfigurationAsync(String metricName) {
    return deleteTagConfigurationWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deletes a metric's tag configuration. Can only be used with application keys from users with
   * the <code>Manage Tags for Metrics</code> permission. Note: This operation is irreversible.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteTagConfigurationWithHttpInfo(String metricName)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling deleteTagConfiguration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.deleteTagConfiguration",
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
   * Delete a tag configuration.
   *
   * <p>See {@link #deleteTagConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteTagConfigurationWithHttpInfoAsync(
      String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling deleteTagConfiguration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.deleteTagConfiguration",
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
   * Delete a tag indexing rule.
   *
   * <p>See {@link #deleteTagIndexingRuleWithHttpInfo}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTagIndexingRule(String id) throws ApiException {
    deleteTagIndexingRuleWithHttpInfo(id);
  }

  /**
   * Delete a tag indexing rule.
   *
   * <p>See {@link #deleteTagIndexingRuleWithHttpInfoAsync}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteTagIndexingRuleAsync(String id) {
    return deleteTagIndexingRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Soft-delete a tag indexing rule. Idempotent: returns 204 whether the rule existed or was
   * already deleted. Remaining rules in the org are automatically re-sequenced to keep <code>
   * rule_order</code> dense and 1-based. Requires the <code>Manage Tags for Metrics</code>
   * permission.
   *
   * @param id ID of the tag indexing rule. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteTagIndexingRuleWithHttpInfo(String id) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling deleteTagIndexingRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-indexing-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.deleteTagIndexingRule",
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
   * Delete a tag indexing rule.
   *
   * <p>See {@link #deleteTagIndexingRuleWithHttpInfo}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteTagIndexingRuleWithHttpInfoAsync(String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling deleteTagIndexingRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-indexing-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.deleteTagIndexingRule",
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
   * Delete a tag indexing rule exemption.
   *
   * <p>See {@link #deleteTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTagIndexingRuleExemption(String metricName) throws ApiException {
    deleteTagIndexingRuleExemptionWithHttpInfo(metricName);
  }

  /**
   * Delete a tag indexing rule exemption.
   *
   * <p>See {@link #deleteTagIndexingRuleExemptionWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteTagIndexingRuleExemptionAsync(String metricName) {
    return deleteTagIndexingRuleExemptionWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Remove a metric's exemption from tag indexing rules. Idempotent: returns 204 whether or not an
   * exemption existed. Any associated legacy tag configuration record is also removed. Requires the
   * <code>Manage Tags for Metrics</code> permission.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteTagIndexingRuleExemptionWithHttpInfo(String metricName)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " deleteTagIndexingRuleExemption");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.deleteTagIndexingRuleExemption",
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
   * Delete a tag indexing rule exemption.
   *
   * <p>See {@link #deleteTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteTagIndexingRuleExemptionWithHttpInfoAsync(
      String metricName) {
    // Check if unstable operation is enabled
    String operationId = "deleteTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " deleteTagIndexingRuleExemption"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.deleteTagIndexingRuleExemption",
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

  /** Manage optional parameters to estimateMetricsOutputSeries. */
  public static class EstimateMetricsOutputSeriesOptionalParameters {
    private String filterGroups;
    private Boolean filterExcludeTagsMode;
    private Integer filterHoursAgo;
    private Integer filterNumAggregations;
    private Boolean filterPct;
    private Integer filterTimespanH;

    /**
     * Set filterGroups.
     *
     * @param filterGroups Comma-separated list of tag keys that the metric is configured to query
     *     with. For example: <code>filter[groups]=app,host</code>. (optional)
     * @return EstimateMetricsOutputSeriesOptionalParameters
     */
    public EstimateMetricsOutputSeriesOptionalParameters filterGroups(String filterGroups) {
      this.filterGroups = filterGroups;
      return this;
    }

    /**
     * Set filterExcludeTagsMode.
     *
     * @param filterExcludeTagsMode When <code>true</code>, <code>filter[groups]</code> is treated
     *     as an exclude list instead of an include list. Defaults to <code>false</code>. (optional)
     * @return EstimateMetricsOutputSeriesOptionalParameters
     */
    public EstimateMetricsOutputSeriesOptionalParameters filterExcludeTagsMode(
        Boolean filterExcludeTagsMode) {
      this.filterExcludeTagsMode = filterExcludeTagsMode;
      return this;
    }

    /**
     * Set filterHoursAgo.
     *
     * @param filterHoursAgo The number of hours of look back (from now) to estimate cardinality
     *     with. If unspecified, it defaults to 0 hours (the most recent data). Values below 0
     *     return <code>400 Bad Request</code>. (optional)
     * @return EstimateMetricsOutputSeriesOptionalParameters
     */
    public EstimateMetricsOutputSeriesOptionalParameters filterHoursAgo(Integer filterHoursAgo) {
      this.filterHoursAgo = filterHoursAgo;
      return this;
    }

    /**
     * Set filterNumAggregations.
     *
     * @param filterNumAggregations Deprecated. Number of aggregations has no impact on volume.
     *     (optional)
     * @return EstimateMetricsOutputSeriesOptionalParameters
     */
    public EstimateMetricsOutputSeriesOptionalParameters filterNumAggregations(
        Integer filterNumAggregations) {
      this.filterNumAggregations = filterNumAggregations;
      return this;
    }

    /**
     * Set filterPct.
     *
     * @param filterPct Deprecated. This query parameter has no effect on the estimate. (optional)
     * @return EstimateMetricsOutputSeriesOptionalParameters
     */
    public EstimateMetricsOutputSeriesOptionalParameters filterPct(Boolean filterPct) {
      this.filterPct = filterPct;
      return this;
    }

    /**
     * Set filterTimespanH.
     *
     * @param filterTimespanH A window, in hours, from the look back to estimate cardinality with.
     *     The minimum and default is 1 hour. Smaller values return <code>400 Bad Request</code>.
     *     (optional)
     * @return EstimateMetricsOutputSeriesOptionalParameters
     */
    public EstimateMetricsOutputSeriesOptionalParameters filterTimespanH(Integer filterTimespanH) {
      this.filterTimespanH = filterTimespanH;
      return this;
    }
  }

  /**
   * Tag Configuration Cardinality Estimator.
   *
   * <p>See {@link #estimateMetricsOutputSeriesWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricEstimateResponse
   * @throws ApiException if fails to make API call
   */
  public MetricEstimateResponse estimateMetricsOutputSeries(String metricName) throws ApiException {
    return estimateMetricsOutputSeriesWithHttpInfo(
            metricName, new EstimateMetricsOutputSeriesOptionalParameters())
        .getData();
  }

  /**
   * Tag Configuration Cardinality Estimator.
   *
   * <p>See {@link #estimateMetricsOutputSeriesWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricEstimateResponse&gt;
   */
  public CompletableFuture<MetricEstimateResponse> estimateMetricsOutputSeriesAsync(
      String metricName) {
    return estimateMetricsOutputSeriesWithHttpInfoAsync(
            metricName, new EstimateMetricsOutputSeriesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Tag Configuration Cardinality Estimator.
   *
   * <p>See {@link #estimateMetricsOutputSeriesWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return MetricEstimateResponse
   * @throws ApiException if fails to make API call
   */
  public MetricEstimateResponse estimateMetricsOutputSeries(
      String metricName, EstimateMetricsOutputSeriesOptionalParameters parameters)
      throws ApiException {
    return estimateMetricsOutputSeriesWithHttpInfo(metricName, parameters).getData();
  }

  /**
   * Tag Configuration Cardinality Estimator.
   *
   * <p>See {@link #estimateMetricsOutputSeriesWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricEstimateResponse&gt;
   */
  public CompletableFuture<MetricEstimateResponse> estimateMetricsOutputSeriesAsync(
      String metricName, EstimateMetricsOutputSeriesOptionalParameters parameters) {
    return estimateMetricsOutputSeriesWithHttpInfoAsync(metricName, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the estimated cardinality for a metric with a given tag, percentile and number of
   * aggregations configuration using Metrics without Limits&trade;.
   *
   * <p>To compare current volumes across many metrics, use <code>GET /api/v2/metrics</code> with
   * <code>include=metric_volumes</code> instead of calling this endpoint for each metric.
   *
   * <p>A <code>404 Not Found</code> response means that no metric with this name exists in your
   * organization. A <code>400 Bad Request</code> response means that a query parameter is invalid,
   * or that the metric has no data in the queried window. For no data, the error message says so
   * and names the window that was queried, which can differ from the requested one.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricEstimateResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> API error response. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> API error response. </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> API error response. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricEstimateResponse> estimateMetricsOutputSeriesWithHttpInfo(
      String metricName, EstimateMetricsOutputSeriesOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling estimateMetricsOutputSeries");
    }
    String filterGroups = parameters.filterGroups;
    Boolean filterExcludeTagsMode = parameters.filterExcludeTagsMode;
    Integer filterHoursAgo = parameters.filterHoursAgo;
    Integer filterNumAggregations = parameters.filterNumAggregations;
    Boolean filterPct = parameters.filterPct;
    Integer filterTimespanH = parameters.filterTimespanH;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/estimate"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[groups]", filterGroups));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[exclude_tags_mode]", filterExcludeTagsMode));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[hours_ago]", filterHoursAgo));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[num_aggregations]", filterNumAggregations));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[pct]", filterPct));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[timespan_h]", filterTimespanH));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.estimateMetricsOutputSeries",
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
        new GenericType<MetricEstimateResponse>() {});
  }

  /**
   * Tag Configuration Cardinality Estimator.
   *
   * <p>See {@link #estimateMetricsOutputSeriesWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricEstimateResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricEstimateResponse>>
      estimateMetricsOutputSeriesWithHttpInfoAsync(
          String metricName, EstimateMetricsOutputSeriesOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricEstimateResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " estimateMetricsOutputSeries"));
      return result;
    }
    String filterGroups = parameters.filterGroups;
    Boolean filterExcludeTagsMode = parameters.filterExcludeTagsMode;
    Integer filterHoursAgo = parameters.filterHoursAgo;
    Integer filterNumAggregations = parameters.filterNumAggregations;
    Boolean filterPct = parameters.filterPct;
    Integer filterTimespanH = parameters.filterTimespanH;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/estimate"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[groups]", filterGroups));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[exclude_tags_mode]", filterExcludeTagsMode));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[hours_ago]", filterHoursAgo));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[num_aggregations]", filterNumAggregations));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[pct]", filterPct));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[timespan_h]", filterTimespanH));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.estimateMetricsOutputSeries",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricEstimateResponse>> result = new CompletableFuture<>();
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
        new GenericType<MetricEstimateResponse>() {});
  }

  /**
   * Get a derived metric.
   *
   * <p>See {@link #getDerivedMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return DerivedMetricResponse
   * @throws ApiException if fails to make API call
   */
  public DerivedMetricResponse getDerivedMetric(String metricName) throws ApiException {
    return getDerivedMetricWithHttpInfo(metricName).getData();
  }

  /**
   * Get a derived metric.
   *
   * <p>See {@link #getDerivedMetricWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;DerivedMetricResponse&gt;
   */
  public CompletableFuture<DerivedMetricResponse> getDerivedMetricAsync(String metricName) {
    return getDerivedMetricWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the definition of a derived metric by name.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;DerivedMetricResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DerivedMetricResponse> getDerivedMetricWithHttpInfo(String metricName)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling getDerivedMetric");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/derived-metrics/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.getDerivedMetric",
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
        new GenericType<DerivedMetricResponse>() {});
  }

  /**
   * Get a derived metric.
   *
   * <p>See {@link #getDerivedMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DerivedMetricResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DerivedMetricResponse>> getDerivedMetricWithHttpInfoAsync(
      String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<DerivedMetricResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'metricName' when calling getDerivedMetric"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/derived-metrics/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.getDerivedMetric",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DerivedMetricResponse>> result = new CompletableFuture<>();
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
        new GenericType<DerivedMetricResponse>() {});
  }

  /**
   * Get a historical metrics configuration.
   *
   * <p>See {@link #getHistoricalMetricsConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return HistoricalMetricsConfigurationResponse
   * @throws ApiException if fails to make API call
   */
  public HistoricalMetricsConfigurationResponse getHistoricalMetricsConfiguration(String metricName)
      throws ApiException {
    return getHistoricalMetricsConfigurationWithHttpInfo(metricName).getData();
  }

  /**
   * Get a historical metrics configuration.
   *
   * <p>See {@link #getHistoricalMetricsConfigurationWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;HistoricalMetricsConfigurationResponse&gt;
   */
  public CompletableFuture<HistoricalMetricsConfigurationResponse>
      getHistoricalMetricsConfigurationAsync(String metricName) {
    return getHistoricalMetricsConfigurationWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the historical metrics ingestion configuration for a metric. Existence of the resource
   * means historical metrics ingestion is enabled; returns 404 when it is not enabled for the
   * metric.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;HistoricalMetricsConfigurationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<HistoricalMetricsConfigurationResponse>
      getHistoricalMetricsConfigurationWithHttpInfo(String metricName) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " getHistoricalMetricsConfiguration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/historical-metrics-configurations/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.getHistoricalMetricsConfiguration",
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
        new GenericType<HistoricalMetricsConfigurationResponse>() {});
  }

  /**
   * Get a historical metrics configuration.
   *
   * <p>See {@link #getHistoricalMetricsConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;HistoricalMetricsConfigurationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<HistoricalMetricsConfigurationResponse>>
      getHistoricalMetricsConfigurationWithHttpInfoAsync(String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<HistoricalMetricsConfigurationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " getHistoricalMetricsConfiguration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/historical-metrics-configurations/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.getHistoricalMetricsConfiguration",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<HistoricalMetricsConfigurationResponse>> result =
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
        new GenericType<HistoricalMetricsConfigurationResponse>() {});
  }

  /**
   * Get percentile aggregations.
   *
   * <p>See {@link #getMetricPercentileAggregationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricPercentileAggregationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricPercentileAggregationResponse getMetricPercentileAggregations(String metricName)
      throws ApiException {
    return getMetricPercentileAggregationsWithHttpInfo(metricName).getData();
  }

  /**
   * Get percentile aggregations.
   *
   * <p>See {@link #getMetricPercentileAggregationsWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricPercentileAggregationResponse&gt;
   */
  public CompletableFuture<MetricPercentileAggregationResponse>
      getMetricPercentileAggregationsAsync(String metricName) {
    return getMetricPercentileAggregationsWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the percentile aggregation setting for one distribution metric. A tag configuration is not
   * required. A distribution metric with disabled percentile aggregations returns <code>200 OK
   * </code> with <code>enabled: false</code>, not <code>404 Not Found</code>.
   *
   * <p>Returns <code>404 Not Found</code> if the metric or its distribution aggregation
   * configuration is missing or deleted, or if the metric is no longer a distribution metric. Reads
   * are eventually consistent: after a PUT or DELETE, this response can temporarily contain the
   * previous setting.
   *
   * <p>Errors use an <code>errors</code> array of strings. Requires the <code>metrics_read</code>
   * permission.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;MetricPercentileAggregationResponse&gt;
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
  public ApiResponse<MetricPercentileAggregationResponse>
      getMetricPercentileAggregationsWithHttpInfo(String metricName) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " getMetricPercentileAggregations");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/percentile-aggregations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.getMetricPercentileAggregations",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<MetricPercentileAggregationResponse>() {});
  }

  /**
   * Get percentile aggregations.
   *
   * <p>See {@link #getMetricPercentileAggregationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricPercentileAggregationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricPercentileAggregationResponse>>
      getMetricPercentileAggregationsWithHttpInfoAsync(String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricPercentileAggregationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " getMetricPercentileAggregations"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/percentile-aggregations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.getMetricPercentileAggregations",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricPercentileAggregationResponse>> result =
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
        new GenericType<MetricPercentileAggregationResponse>() {});
  }

  /**
   * Get tag key cardinality details.
   *
   * <p>See {@link #getMetricTagCardinalityDetailsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricTagCardinalitiesResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagCardinalitiesResponse getMetricTagCardinalityDetails(String metricName)
      throws ApiException {
    return getMetricTagCardinalityDetailsWithHttpInfo(metricName).getData();
  }

  /**
   * Get tag key cardinality details.
   *
   * <p>See {@link #getMetricTagCardinalityDetailsWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricTagCardinalitiesResponse&gt;
   */
  public CompletableFuture<MetricTagCardinalitiesResponse> getMetricTagCardinalityDetailsAsync(
      String metricName) {
    return getMetricTagCardinalityDetailsWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the cardinality details of tags for a specific metric.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;MetricTagCardinalitiesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricTagCardinalitiesResponse> getMetricTagCardinalityDetailsWithHttpInfo(
      String metricName) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " getMetricTagCardinalityDetails");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-cardinalities"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.getMetricTagCardinalityDetails",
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
        new GenericType<MetricTagCardinalitiesResponse>() {});
  }

  /**
   * Get tag key cardinality details.
   *
   * <p>See {@link #getMetricTagCardinalityDetailsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagCardinalitiesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagCardinalitiesResponse>>
      getMetricTagCardinalityDetailsWithHttpInfoAsync(String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricTagCardinalitiesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " getMetricTagCardinalityDetails"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-cardinalities"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.getMetricTagCardinalityDetails",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagCardinalitiesResponse>> result =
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
        new GenericType<MetricTagCardinalitiesResponse>() {});
  }

  /** Manage optional parameters to getTagAggregationRule. */
  public static class GetTagAggregationRuleOptionalParameters {
    private Long pageOffset;
    private Long pageLimit;
    private String filterSearch;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset of the first metric to return. (optional, default to 0)
     * @return GetTagAggregationRuleOptionalParameters
     */
    public GetTagAggregationRuleOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of metrics to return. (optional, default to 100)
     * @return GetTagAggregationRuleOptionalParameters
     */
    public GetTagAggregationRuleOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set filterSearch.
     *
     * @param filterSearch Search on the metric name. Use <code>*</code> as a wildcard: - <code>foo*
     *     </code> matches names that start with <code>foo</code>. - <code>*foo</code> matches names
     *     that end with <code>foo</code>. - <code>foo</code> or <code>*foo*</code> matches names
     *     that contain <code>foo</code>. (optional)
     * @return GetTagAggregationRuleOptionalParameters
     */
    public GetTagAggregationRuleOptionalParameters filterSearch(String filterSearch) {
      this.filterSearch = filterSearch;
      return this;
    }
  }

  /**
   * Get a tag aggregation rule.
   *
   * <p>See {@link #getTagAggregationRuleWithHttpInfo}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @return MetricTagAggregationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagAggregationRuleResponse getTagAggregationRule(String id) throws ApiException {
    return getTagAggregationRuleWithHttpInfo(id, new GetTagAggregationRuleOptionalParameters())
        .getData();
  }

  /**
   * Get a tag aggregation rule.
   *
   * <p>See {@link #getTagAggregationRuleWithHttpInfoAsync}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @return CompletableFuture&lt;MetricTagAggregationRuleResponse&gt;
   */
  public CompletableFuture<MetricTagAggregationRuleResponse> getTagAggregationRuleAsync(String id) {
    return getTagAggregationRuleWithHttpInfoAsync(id, new GetTagAggregationRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a tag aggregation rule.
   *
   * <p>See {@link #getTagAggregationRuleWithHttpInfo}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return MetricTagAggregationRuleResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagAggregationRuleResponse getTagAggregationRule(
      String id, GetTagAggregationRuleOptionalParameters parameters) throws ApiException {
    return getTagAggregationRuleWithHttpInfo(id, parameters).getData();
  }

  /**
   * Get a tag aggregation rule.
   *
   * <p>See {@link #getTagAggregationRuleWithHttpInfoAsync}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricTagAggregationRuleResponse&gt;
   */
  public CompletableFuture<MetricTagAggregationRuleResponse> getTagAggregationRuleAsync(
      String id, GetTagAggregationRuleOptionalParameters parameters) {
    return getTagAggregationRuleWithHttpInfoAsync(id, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get one tag aggregation rule: a page of its metrics, with the rule in meta.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricTagAggregationRuleResponse&gt;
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
  public ApiResponse<MetricTagAggregationRuleResponse> getTagAggregationRuleWithHttpInfo(
      String id, GetTagAggregationRuleOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getTagAggregationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getTagAggregationRule");
    }
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-aggregation-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.getTagAggregationRule",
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
        new GenericType<MetricTagAggregationRuleResponse>() {});
  }

  /**
   * Get a tag aggregation rule.
   *
   * <p>See {@link #getTagAggregationRuleWithHttpInfo}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagAggregationRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagAggregationRuleResponse>>
      getTagAggregationRuleWithHttpInfoAsync(
          String id, GetTagAggregationRuleOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getTagAggregationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling getTagAggregationRule"));
      return result;
    }
    Long pageOffset = parameters.pageOffset;
    Long pageLimit = parameters.pageLimit;
    String filterSearch = parameters.filterSearch;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-aggregation-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[search]", filterSearch));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.getTagAggregationRule",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleResponse>> result =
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
        new GenericType<MetricTagAggregationRuleResponse>() {});
  }

  /**
   * Get a tag indexing rule.
   *
   * <p>See {@link #getTagIndexingRuleWithHttpInfo}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @return TagIndexingRuleResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleResponse getTagIndexingRule(String id) throws ApiException {
    return getTagIndexingRuleWithHttpInfo(id).getData();
  }

  /**
   * Get a tag indexing rule.
   *
   * <p>See {@link #getTagIndexingRuleWithHttpInfoAsync}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @return CompletableFuture&lt;TagIndexingRuleResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleResponse> getTagIndexingRuleAsync(String id) {
    return getTagIndexingRuleWithHttpInfoAsync(id)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a single tag indexing rule by its UUID.
   *
   * @param id ID of the tag indexing rule. (required)
   * @return ApiResponse&lt;TagIndexingRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRuleResponse> getTagIndexingRuleWithHttpInfo(String id)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling getTagIndexingRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-indexing-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.getTagIndexingRule",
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
        new GenericType<TagIndexingRuleResponse>() {});
  }

  /**
   * Get a tag indexing rule.
   *
   * <p>See {@link #getTagIndexingRuleWithHttpInfo}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRuleResponse>>
      getTagIndexingRuleWithHttpInfoAsync(String id) {
    Object localVarPostBody = null;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling getTagIndexingRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-indexing-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.getTagIndexingRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<TagIndexingRuleResponse>() {});
  }

  /**
   * Get a tag indexing rule exemption.
   *
   * <p>See {@link #getTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return TagIndexingRuleExemptionResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleExemptionResponse getTagIndexingRuleExemption(String metricName)
      throws ApiException {
    return getTagIndexingRuleExemptionWithHttpInfo(metricName).getData();
  }

  /**
   * Get a tag indexing rule exemption.
   *
   * <p>See {@link #getTagIndexingRuleExemptionWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;TagIndexingRuleExemptionResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleExemptionResponse> getTagIndexingRuleExemptionAsync(
      String metricName) {
    return getTagIndexingRuleExemptionWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns why a metric is excluded from tag indexing rules. Returns 200 with <code>kind=exemption
   * </code> when an explicit exemption exists, 200 with <code>kind=legacy_tag_configuration</code>
   * when the metric has a legacy tag configuration acting as an implicit exclusion, or 404 when
   * neither applies.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;TagIndexingRuleExemptionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRuleExemptionResponse> getTagIndexingRuleExemptionWithHttpInfo(
      String metricName) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling getTagIndexingRuleExemption");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.getTagIndexingRuleExemption",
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
        new GenericType<TagIndexingRuleExemptionResponse>() {});
  }

  /**
   * Get a tag indexing rule exemption.
   *
   * <p>See {@link #getTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRuleExemptionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>>
      getTagIndexingRuleExemptionWithHttpInfoAsync(String metricName) {
    // Check if unstable operation is enabled
    String operationId = "getTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " getTagIndexingRuleExemption"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.getTagIndexingRuleExemption",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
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
        new GenericType<TagIndexingRuleExemptionResponse>() {});
  }

  /** Manage optional parameters to listActiveMetricConfigurations. */
  public static class ListActiveMetricConfigurationsOptionalParameters {
    private Long windowSeconds;

    /**
     * Set windowSeconds.
     *
     * @param windowSeconds The number of seconds of look back (from now). Default value is 604,800
     *     (1 week), and the minimum value is 14,400 (4 hours). Values below the minimum return
     *     <code>400 Bad Request</code>. (optional)
     * @return ListActiveMetricConfigurationsOptionalParameters
     */
    public ListActiveMetricConfigurationsOptionalParameters windowSeconds(Long windowSeconds) {
      this.windowSeconds = windowSeconds;
      return this;
    }
  }

  /**
   * List active tags and aggregations.
   *
   * <p>See {@link #listActiveMetricConfigurationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricSuggestedTagsAndAggregationsResponse
   * @throws ApiException if fails to make API call
   */
  public MetricSuggestedTagsAndAggregationsResponse listActiveMetricConfigurations(
      String metricName) throws ApiException {
    return listActiveMetricConfigurationsWithHttpInfo(
            metricName, new ListActiveMetricConfigurationsOptionalParameters())
        .getData();
  }

  /**
   * List active tags and aggregations.
   *
   * <p>See {@link #listActiveMetricConfigurationsWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricSuggestedTagsAndAggregationsResponse&gt;
   */
  public CompletableFuture<MetricSuggestedTagsAndAggregationsResponse>
      listActiveMetricConfigurationsAsync(String metricName) {
    return listActiveMetricConfigurationsWithHttpInfoAsync(
            metricName, new ListActiveMetricConfigurationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List active tags and aggregations.
   *
   * <p>See {@link #listActiveMetricConfigurationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return MetricSuggestedTagsAndAggregationsResponse
   * @throws ApiException if fails to make API call
   */
  public MetricSuggestedTagsAndAggregationsResponse listActiveMetricConfigurations(
      String metricName, ListActiveMetricConfigurationsOptionalParameters parameters)
      throws ApiException {
    return listActiveMetricConfigurationsWithHttpInfo(metricName, parameters).getData();
  }

  /**
   * List active tags and aggregations.
   *
   * <p>See {@link #listActiveMetricConfigurationsWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricSuggestedTagsAndAggregationsResponse&gt;
   */
  public CompletableFuture<MetricSuggestedTagsAndAggregationsResponse>
      listActiveMetricConfigurationsAsync(
          String metricName, ListActiveMetricConfigurationsOptionalParameters parameters) {
    return listActiveMetricConfigurationsWithHttpInfoAsync(metricName, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tags and aggregations that are actively queried on dashboards, notebooks, monitors, the
   * Metrics Explorer, and using the API for a given metric name.
   *
   * <p>To find which of many metrics are queried or not queried, use <code>GET /api/v2/metrics
   * </code> with <code>filter[queried]</code> instead of calling this endpoint for each metric.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricSuggestedTagsAndAggregationsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricSuggestedTagsAndAggregationsResponse>
      listActiveMetricConfigurationsWithHttpInfo(
          String metricName, ListActiveMetricConfigurationsOptionalParameters parameters)
          throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " listActiveMetricConfigurations");
    }
    Long windowSeconds = parameters.windowSeconds;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/active-configurations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listActiveMetricConfigurations",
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
        new GenericType<MetricSuggestedTagsAndAggregationsResponse>() {});
  }

  /**
   * List active tags and aggregations.
   *
   * <p>See {@link #listActiveMetricConfigurationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricSuggestedTagsAndAggregationsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricSuggestedTagsAndAggregationsResponse>>
      listActiveMetricConfigurationsWithHttpInfoAsync(
          String metricName, ListActiveMetricConfigurationsOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricSuggestedTagsAndAggregationsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " listActiveMetricConfigurations"));
      return result;
    }
    Long windowSeconds = parameters.windowSeconds;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/active-configurations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listActiveMetricConfigurations",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricSuggestedTagsAndAggregationsResponse>> result =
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
        new GenericType<MetricSuggestedTagsAndAggregationsResponse>() {});
  }

  /**
   * Related Assets to a Metric.
   *
   * <p>See {@link #listMetricAssetsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricAssetsResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAssetsResponse listMetricAssets(String metricName) throws ApiException {
    return listMetricAssetsWithHttpInfo(metricName).getData();
  }

  /**
   * Related Assets to a Metric.
   *
   * <p>See {@link #listMetricAssetsWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricAssetsResponse&gt;
   */
  public CompletableFuture<MetricAssetsResponse> listMetricAssetsAsync(String metricName) {
    return listMetricAssetsWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns dashboards, monitors, notebooks, and SLOs that a metric is stored in, if any. Updated
   * every 24 hours.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;MetricAssetsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> API error response. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> API error response. </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> API error response. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricAssetsResponse> listMetricAssetsWithHttpInfo(String metricName)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling listMetricAssets");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/assets"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listMetricAssets",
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
        new GenericType<MetricAssetsResponse>() {});
  }

  /**
   * Related Assets to a Metric.
   *
   * <p>See {@link #listMetricAssetsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAssetsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAssetsResponse>> listMetricAssetsWithHttpInfoAsync(
      String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricAssetsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'metricName' when calling listMetricAssets"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/assets"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listMetricAssets",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAssetsResponse>> result = new CompletableFuture<>();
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
        new GenericType<MetricAssetsResponse>() {});
  }

  /**
   * List metadata for multiple metrics.
   *
   * <p>See {@link #listMetricMetadataWithHttpInfo}.
   *
   * @param filterMetricName Comma-separated list of metric names, at most 50 distinct names of up
   *     to 350 characters each, and at most 17,549 characters in total. Duplicate names are removed
   *     before counting, and results keep the order of each name's first occurrence. A name that
   *     isn't a valid metric name is treated like any other metric that doesn't exist: it's left
   *     out of <code>data</code> rather than failing the request. (required)
   * @return MetricMetadataListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricMetadataListResponse listMetricMetadata(String filterMetricName)
      throws ApiException {
    return listMetricMetadataWithHttpInfo(filterMetricName).getData();
  }

  /**
   * List metadata for multiple metrics.
   *
   * <p>See {@link #listMetricMetadataWithHttpInfoAsync}.
   *
   * @param filterMetricName Comma-separated list of metric names, at most 50 distinct names of up
   *     to 350 characters each, and at most 17,549 characters in total. Duplicate names are removed
   *     before counting, and results keep the order of each name's first occurrence. A name that
   *     isn't a valid metric name is treated like any other metric that doesn't exist: it's left
   *     out of <code>data</code> rather than failing the request. (required)
   * @return CompletableFuture&lt;MetricMetadataListResponse&gt;
   */
  public CompletableFuture<MetricMetadataListResponse> listMetricMetadataAsync(
      String filterMetricName) {
    return listMetricMetadataWithHttpInfoAsync(filterMetricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get metadata for up to 50 metrics in one request: type, description, units, StatsD interval,
   * percentile and historical metrics settings, how the metric is ingested, and the product that
   * reports it. Results are returned in the order the metrics were requested. Metrics that don't
   * exist are left out of <code>data</code>, and no not-found entry is returned. To find missing
   * metrics, compare the returned <code>id</code> values with the names you requested. If the
   * service can't check which of the requested metrics belong to your organization, the whole
   * request fails with a server error instead of leaving metrics out; retry the request.
   *
   * @param filterMetricName Comma-separated list of metric names, at most 50 distinct names of up
   *     to 350 characters each, and at most 17,549 characters in total. Duplicate names are removed
   *     before counting, and results keep the order of each name's first occurrence. A name that
   *     isn't a valid metric name is treated like any other metric that doesn't exist: it's left
   *     out of <code>data</code> rather than failing the request. (required)
   * @return ApiResponse&lt;MetricMetadataListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricMetadataListResponse> listMetricMetadataWithHttpInfo(
      String filterMetricName) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listMetricMetadata";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'filterMetricName' is set
    if (filterMetricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterMetricName' when calling listMetricMetadata");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/metadata";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_name]", filterMetricName));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listMetricMetadata",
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
        new GenericType<MetricMetadataListResponse>() {});
  }

  /**
   * List metadata for multiple metrics.
   *
   * <p>See {@link #listMetricMetadataWithHttpInfo}.
   *
   * @param filterMetricName Comma-separated list of metric names, at most 50 distinct names of up
   *     to 350 characters each, and at most 17,549 characters in total. Duplicate names are removed
   *     before counting, and results keep the order of each name's first occurrence. A name that
   *     isn't a valid metric name is treated like any other metric that doesn't exist: it's left
   *     out of <code>data</code> rather than failing the request. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricMetadataListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricMetadataListResponse>>
      listMetricMetadataWithHttpInfoAsync(String filterMetricName) {
    // Check if unstable operation is enabled
    String operationId = "listMetricMetadata";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricMetadataListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'filterMetricName' is set
    if (filterMetricName == null) {
      CompletableFuture<ApiResponse<MetricMetadataListResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterMetricName' when calling listMetricMetadata"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/metadata";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_name]", filterMetricName));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listMetricMetadata",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricMetadataListResponse>> result = new CompletableFuture<>();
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
        new GenericType<MetricMetadataListResponse>() {});
  }

  /**
   * List metric tag aggregation estimates.
   *
   * <p>See {@link #listMetricTagAggregationEstimatesWithHttpInfo}.
   *
   * @param filterMetricName Comma-separated list of metric names to estimate, at most 10 distinct
   *     names. (required)
   * @return MetricTagAggregationEstimateListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagAggregationEstimateListResponse listMetricTagAggregationEstimates(
      String filterMetricName) throws ApiException {
    return listMetricTagAggregationEstimatesWithHttpInfo(filterMetricName).getData();
  }

  /**
   * List metric tag aggregation estimates.
   *
   * <p>See {@link #listMetricTagAggregationEstimatesWithHttpInfoAsync}.
   *
   * @param filterMetricName Comma-separated list of metric names to estimate, at most 10 distinct
   *     names. (required)
   * @return CompletableFuture&lt;MetricTagAggregationEstimateListResponse&gt;
   */
  public CompletableFuture<MetricTagAggregationEstimateListResponse>
      listMetricTagAggregationEstimatesAsync(String filterMetricName) {
    return listMetricTagAggregationEstimatesWithHttpInfoAsync(filterMetricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Estimate the Ingested cardinality of metrics once Agent-side tag aggregation is applied,
   * compared with their current Ingested cardinality. The Agent aggregates a metric down to its
   * configured tags but always keeps <code>host</code>, so the estimate groups the metric by its
   * configured tags and <code>host</code>. A metric that can't be estimated gets a non-<code>ok
   * </code> status instead of failing the request.
   *
   * @param filterMetricName Comma-separated list of metric names to estimate, at most 10 distinct
   *     names. (required)
   * @return ApiResponse&lt;MetricTagAggregationEstimateListResponse&gt;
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
  public ApiResponse<MetricTagAggregationEstimateListResponse>
      listMetricTagAggregationEstimatesWithHttpInfo(String filterMetricName) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listMetricTagAggregationEstimates";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'filterMetricName' is set
    if (filterMetricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'filterMetricName' when calling"
              + " listMetricTagAggregationEstimates");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-aggregation-estimates";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_name]", filterMetricName));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listMetricTagAggregationEstimates",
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
        new GenericType<MetricTagAggregationEstimateListResponse>() {});
  }

  /**
   * List metric tag aggregation estimates.
   *
   * <p>See {@link #listMetricTagAggregationEstimatesWithHttpInfo}.
   *
   * @param filterMetricName Comma-separated list of metric names to estimate, at most 10 distinct
   *     names. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagAggregationEstimateListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagAggregationEstimateListResponse>>
      listMetricTagAggregationEstimatesWithHttpInfoAsync(String filterMetricName) {
    // Check if unstable operation is enabled
    String operationId = "listMetricTagAggregationEstimates";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricTagAggregationEstimateListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'filterMetricName' is set
    if (filterMetricName == null) {
      CompletableFuture<ApiResponse<MetricTagAggregationEstimateListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'filterMetricName' when calling"
                  + " listMetricTagAggregationEstimates"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-aggregation-estimates";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_name]", filterMetricName));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listMetricTagAggregationEstimates",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagAggregationEstimateListResponse>> result =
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
        new GenericType<MetricTagAggregationEstimateListResponse>() {});
  }

  /**
   * List tag aggregation rules.
   *
   * <p>See {@link #listTagAggregationRulesWithHttpInfo}.
   *
   * @return MetricTagAggregationRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagAggregationRuleListResponse listTagAggregationRules() throws ApiException {
    return listTagAggregationRulesWithHttpInfo().getData();
  }

  /**
   * List tag aggregation rules.
   *
   * <p>See {@link #listTagAggregationRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MetricTagAggregationRuleListResponse&gt;
   */
  public CompletableFuture<MetricTagAggregationRuleListResponse> listTagAggregationRulesAsync() {
    return listTagAggregationRulesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tag aggregation rule summaries, newest updated first, then by rule name.
   *
   * @return ApiResponse&lt;MetricTagAggregationRuleListResponse&gt;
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
  public ApiResponse<MetricTagAggregationRuleListResponse> listTagAggregationRulesWithHttpInfo()
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listTagAggregationRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-aggregation-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listTagAggregationRules",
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
        new GenericType<MetricTagAggregationRuleListResponse>() {});
  }

  /**
   * List tag aggregation rules.
   *
   * <p>See {@link #listTagAggregationRulesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagAggregationRuleListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagAggregationRuleListResponse>>
      listTagAggregationRulesWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listTagAggregationRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleListResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-aggregation-rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listTagAggregationRules",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleListResponse>> result =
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
        new GenericType<MetricTagAggregationRuleListResponse>() {});
  }

  /**
   * List tag configuration by name.
   *
   * <p>See {@link #listTagConfigurationByNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricTagConfigurationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagConfigurationResponse listTagConfigurationByName(String metricName)
      throws ApiException {
    return listTagConfigurationByNameWithHttpInfo(metricName).getData();
  }

  /**
   * List tag configuration by name.
   *
   * <p>See {@link #listTagConfigurationByNameWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricTagConfigurationResponse&gt;
   */
  public CompletableFuture<MetricTagConfigurationResponse> listTagConfigurationByNameAsync(
      String metricName) {
    return listTagConfigurationByNameWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the tag configuration for the given metric name.
   *
   * <p>A metric may exist and submit data without having a tag configuration. Both cases return
   * <code>404 Not Found</code>, with different messages: <code>
   * No tag configuration for &lt;metric_name&gt;</code> when the metric exists without a tag
   * configuration, and <code>&lt;metric_name&gt; not found</code> when no metric with this name
   * exists in your organization.
   *
   * <p>To list tag configurations for many metrics, use <code>GET /api/v2/metrics</code> with
   * <code>filter[configured]=true</code> instead of calling this endpoint for each metric.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;MetricTagConfigurationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> No tag configuration exists for the metric </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricTagConfigurationResponse> listTagConfigurationByNameWithHttpInfo(
      String metricName) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling listTagConfigurationByName");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listTagConfigurationByName",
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
        new GenericType<MetricTagConfigurationResponse>() {});
  }

  /**
   * List tag configuration by name.
   *
   * <p>See {@link #listTagConfigurationByNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagConfigurationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagConfigurationResponse>>
      listTagConfigurationByNameWithHttpInfoAsync(String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " listTagConfigurationByName"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listTagConfigurationByName",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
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
        new GenericType<MetricTagConfigurationResponse>() {});
  }

  /** Manage optional parameters to listTagConfigurations. */
  public static class ListTagConfigurationsOptionalParameters {
    private Boolean filterConfigured;
    private Boolean filterIsConfigurable;
    private Boolean filterIsCustom;
    private String filterTagsConfigured;
    private MetricTagConfigurationMetricTypeCategory filterMetricType;
    private Boolean filterIncludePercentiles;
    private Boolean filterQueried;
    private Long filterQueriedWindowSeconds;
    private String filterTags;
    private Boolean filterRelatedAssets;
    private String filterMetricsId;
    private Boolean filterHistoricalMetrics;
    private String include;
    private String sort;
    private Long windowSeconds;
    private Integer pageSize;
    private String pageCursor;

    /**
     * Set filterConfigured.
     *
     * @param filterConfigured Only return custom metrics that have been configured (<code>true
     *     </code>) or not configured (<code>false</code>) with Metrics Without Limits. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterConfigured(Boolean filterConfigured) {
      this.filterConfigured = filterConfigured;
      return this;
    }

    /**
     * Set filterIsConfigurable.
     *
     * @param filterIsConfigurable Only return metrics that are eligible (<code>true</code>) or
     *     ineligible (<code>false</code>) for configuration with Metrics Without Limits. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterIsConfigurable(
        Boolean filterIsConfigurable) {
      this.filterIsConfigurable = filterIsConfigurable;
      return this;
    }

    /**
     * Set filterIsCustom.
     *
     * @param filterIsCustom Only return custom metrics (<code>true</code>) or standard metrics (
     *     <code>false</code>). (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterIsCustom(Boolean filterIsCustom) {
      this.filterIsCustom = filterIsCustom;
      return this;
    }

    /**
     * Set filterTagsConfigured.
     *
     * @param filterTagsConfigured Only return metrics that have the given tag key(s) in their
     *     Metrics Without Limits configuration (included or excluded). (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterTagsConfigured(
        String filterTagsConfigured) {
      this.filterTagsConfigured = filterTagsConfigured;
      return this;
    }

    /**
     * Set filterMetricType.
     *
     * @param filterMetricType Only return metrics of the given metric type. If omitted, metrics of
     *     all types are returned. <code>distribution</code> also matches OpenTelemetry histograms;
     *     use <code>exponential_histogram</code> or <code>explicit_histogram</code> to return only
     *     one kind of OpenTelemetry histogram. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterMetricType(
        MetricTagConfigurationMetricTypeCategory filterMetricType) {
      this.filterMetricType = filterMetricType;
      return this;
    }

    /**
     * Set filterIncludePercentiles.
     *
     * @param filterIncludePercentiles Only return distribution metrics that have percentile
     *     aggregations enabled (true) or disabled (false). (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterIncludePercentiles(
        Boolean filterIncludePercentiles) {
      this.filterIncludePercentiles = filterIncludePercentiles;
      return this;
    }

    /**
     * Set filterQueried.
     *
     * @param filterQueried Only return metrics that have been queried (true) or not queried (false)
     *     in the look back window. Set the window with <code>filter[queried][window][seconds]
     *     </code>; if omitted, a default window is used. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterQueried(Boolean filterQueried) {
      this.filterQueried = filterQueried;
      return this;
    }

    /**
     * Set filterQueriedWindowSeconds.
     *
     * @param filterQueriedWindowSeconds The look-back window for <code>filter[queried]</code>, in
     *     seconds. You must also set <code>filter[queried]</code>, or the request returns a 400
     *     error. The default value is 2,592,000 seconds (30 days), the maximum value is 15,552,000
     *     seconds (180 days), and the minimum value is 0. With <code>0</code>, the window ends now,
     *     so <code>filter[queried]=true</code> returns almost no metrics and <code>
     *     filter[queried]=false</code> returns all metrics. For example: <code>
     *     filter[queried]=true&amp;filter[queried][window][seconds]=604800</code>. (optional,
     *     default to 2592000)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterQueriedWindowSeconds(
        Long filterQueriedWindowSeconds) {
      this.filterQueriedWindowSeconds = filterQueriedWindowSeconds;
      return this;
    }

    /**
     * Set filterTags.
     *
     * @param filterTags Only return metrics that were submitted with tags matching this expression.
     *     You can use AND, OR, IN, and wildcards. For example: <code>
     *     filter[tags]=env IN (staging,test) AND service:web*</code>. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterTags(String filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set filterRelatedAssets.
     *
     * @param filterRelatedAssets Only return metrics that are used in at least one dashboard,
     *     monitor, notebook, or SLO. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterRelatedAssets(
        Boolean filterRelatedAssets) {
      this.filterRelatedAssets = filterRelatedAssets;
      return this;
    }

    /**
     * Set filterMetricsId.
     *
     * @param filterMetricsId Only return metrics whose name matches this value. A value without
     *     <code>*</code> matches metric names that contain it, ignoring case (for example, <code>
     *     http.request</code> matches <code>app.HTTP.request.count</code>). A full metric name also
     *     matches longer names that contain it. <code>*</code> is a wildcard that can appear
     *     anywhere and more than once, and these patterns also ignore case: <code>*.request.count
     *     </code> matches names that end with <code>.request.count</code>, and <code>app.*.count
     *     </code> matches names that start with <code>app.</code> and end with <code>.count</code>.
     *     The exception is a value whose only <code>*</code> is at the end (for example, <code>
     *     http.request*</code>): it matches names that start with that text and is case-sensitive.
     *     Spaces are treated as <code>*</code>. Only one value is accepted; repeating the parameter
     *     returns <code>400 Bad Request</code>. Allowed characters are letters, digits, <code>_
     *     </code>, <code>.</code>, <code>*</code>, and spaces. Surrounding spaces are ignored, and
     *     an empty or spaces-only value is ignored. The value can be at most 200 characters (the
     *     longest metric name); a longer value returns <code>400 Bad Request</code>. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterMetricsId(String filterMetricsId) {
      this.filterMetricsId = filterMetricsId;
      return this;
    }

    /**
     * Set filterHistoricalMetrics.
     *
     * @param filterHistoricalMetrics Only return metrics that have historical metrics ingestion
     *     enabled (<code>true</code>) or not enabled (<code>false</code>). (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters filterHistoricalMetrics(
        Boolean filterHistoricalMetrics) {
      this.filterHistoricalMetrics = filterHistoricalMetrics;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Include related resources in the response. Set to <code>metric_volumes</code>
     *     to include indexed and ingested volume counts for each metric. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort results by metric volume. Prefix a key with <code>-</code> for descending
     *     order. Supported keys: <code>metric_volumes.indexed_volume</code>, <code>
     *     metric_volumes.ingested_volume</code>, <code>metric_volumes.indexed_volume_delta</code>,
     *     <code>metric_volumes.ingested_volume_delta</code>. Requires a paginated request (<code>
     *     page[size]</code> or <code>page[cursor]</code>). (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set windowSeconds.
     *
     * @param windowSeconds Only return metrics that have been actively reporting in this window.
     *     The default value is 3,600 seconds (1 hour), the maximum value is 5,184,000 seconds (60
     *     days), and the minimum value is 0. With <code>0</code>, the API returns only metrics that
     *     reported in the last few minutes. (optional, default to 3600)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters windowSeconds(Long windowSeconds) {
      this.windowSeconds = windowSeconds;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum number of results per page. Always send it: without <code>page[size]
     *     </code> or <code>page[cursor]</code>, the response is not paginated and is capped at
     *     250,000 metrics by default, with no indication when results are left out. Send <code>
     *     page[size]</code> on the first request to opt in to pagination. On subsequent requests,
     *     send <code>page[cursor]</code> set to the value of <code>meta.pagination.next_cursor
     *     </code> from the previous response. To retain a custom page size, include <code>
     *     page[size]</code> on every request. The default value is 10000, the maximum value is
     *     10000, and the minimum value is 1. (optional, default to 10000)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters pageSize(Integer pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor Cursor for pagination. Use <code>page[size]</code> to opt-in to pagination
     *     and get the first page; for subsequent pages, use the value from <code>
     *     meta.pagination.next_cursor</code> in the response. Pagination is complete when <code>
     *     next_cursor</code> is null. An expired cursor returns <code>410 Gone</code>; restart from
     *     the first page without <code>page[cursor]</code>. (optional)
     * @return ListTagConfigurationsOptionalParameters
     */
    public ListTagConfigurationsOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }
  }

  /**
   * List all metrics with volumes and query activity.
   *
   * <p>See {@link #listTagConfigurationsWithHttpInfo}.
   *
   * @return MetricsAndMetricTagConfigurationsResponse
   * @throws ApiException if fails to make API call
   */
  public MetricsAndMetricTagConfigurationsResponse listTagConfigurations() throws ApiException {
    return listTagConfigurationsWithHttpInfo(new ListTagConfigurationsOptionalParameters())
        .getData();
  }

  /**
   * List all metrics with volumes and query activity.
   *
   * <p>See {@link #listTagConfigurationsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;MetricsAndMetricTagConfigurationsResponse&gt;
   */
  public CompletableFuture<MetricsAndMetricTagConfigurationsResponse> listTagConfigurationsAsync() {
    return listTagConfigurationsWithHttpInfoAsync(new ListTagConfigurationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all metrics with volumes and query activity.
   *
   * <p>See {@link #listTagConfigurationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return MetricsAndMetricTagConfigurationsResponse
   * @throws ApiException if fails to make API call
   */
  public MetricsAndMetricTagConfigurationsResponse listTagConfigurations(
      ListTagConfigurationsOptionalParameters parameters) throws ApiException {
    return listTagConfigurationsWithHttpInfo(parameters).getData();
  }

  /**
   * List all metrics with volumes and query activity.
   *
   * <p>See {@link #listTagConfigurationsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricsAndMetricTagConfigurationsResponse&gt;
   */
  public CompletableFuture<MetricsAndMetricTagConfigurationsResponse> listTagConfigurationsAsync(
      ListTagConfigurationsOptionalParameters parameters) {
    return listTagConfigurationsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all metrics with volumes and query activity.
   *
   * <p>See {@link #listTagConfigurationsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;MetricsAndMetricTagConfigurations&gt;
   */
  public PaginationIterable<MetricsAndMetricTagConfigurations>
      listTagConfigurationsWithPagination() {
    ListTagConfigurationsOptionalParameters parameters =
        new ListTagConfigurationsOptionalParameters();
    return listTagConfigurationsWithPagination(parameters);
  }

  /**
   * List all metrics with volumes and query activity.
   *
   * <p>See {@link #listTagConfigurationsWithHttpInfo}.
   *
   * @return MetricsAndMetricTagConfigurationsResponse
   */
  public PaginationIterable<MetricsAndMetricTagConfigurations> listTagConfigurationsWithPagination(
      ListTagConfigurationsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPagination.getNextCursor";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Integer limit;

    if (parameters.pageSize == null) {
      limit = 10000;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listTagConfigurations",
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
   * Get a list of actively reporting metrics for your organization, with optional volumes, query
   * activity, and tag configuration filters. When you need volumes, query activity, or tag
   * configuration status for many metrics, use this endpoint instead of calling per-metric
   * endpoints (such as <code>GET /api/v2/metrics/{metric_name}/volumes</code> or <code>
   * GET /api/v2/metrics/{metric_name}/tags</code>) in a loop, which is slower and quickly reaches
   * rate limits. This endpoint does not return the tag keys or values that a metric was submitted
   * with.
   *
   * <p>Always paginate: send <code>page[size]</code> (up to 10000; a few hundred to a few thousand
   * is typical) and follow <code>meta.pagination.next_cursor</code> (or <code>links.next</code>)
   * until it is null or missing. Without <code>page[size]</code> or <code>page[cursor]</code>, the
   * response is not paginated: it returns matching metrics in one response, with no pagination
   * metadata, up to a limit of 250,000 metrics by default (some organizations have a different
   * limit). Metrics beyond the limit are left out without any indication. Unpaginated requests in
   * large organizations can also be slow or time out, and clients with response-size limits may
   * fail or truncate the response. If a request with <code>page[cursor]</code> returns <code>
   * 410 Gone</code>, the cursor has expired: restart from the first page (send <code>page[size]
   * </code> without <code>page[cursor]</code>).
   *
   * <ul>
   *   <li><strong>Volumes</strong>: <code>include=metric_volumes</code> adds the indexed and
   *       ingested volume of each metric. The volume is a fixed one-hour value and is not affected
   *       by <code>window[seconds]</code>. Volumes are not returned inside <code>data</code>: each
   *       metric with volume data has a <code>relationships.metric_volumes.data</code> reference,
   *       and the volumes themselves are returned as <code>metric_volumes</code> resources in the
   *       top-level <code>included</code> array. To join them, match <code>included[].id</code> to
   *       the <code>id</code> of <code>data[]</code> items with type <code>metrics</code>; both are
   *       the metric name. <code>manage_tags</code> items in <code>data</code> repeat the same
   *       <code>id</code>, so skip them when joining. Metrics without volume data, such as standard
   *       (non-custom) metrics, have no <code>metric_volumes</code> reference or entry.
   *   <li><strong>Top metrics by volume</strong>: <code>sort=-metric_volumes.indexed_volume</code>
   *       together with <code>include=metric_volumes</code> and <code>page[size]</code> (for
   *       example, <code>page[size]=20</code>) returns the metrics with the highest indexed volume
   *       first. Sorting requires a paginated request.
   *   <li><strong>Volume for a family of metrics</strong>: <code>filter[metrics.id]=http.request*
   *       </code> with <code>include=metric_volumes</code> and <code>page[size]</code> returns
   *       volumes for every metric whose name starts with <code>http.request</code> (a value whose
   *       only <code>*</code> is at the end is case-sensitive). A value without <code>*</code>
   *       matches names that contain it, ignoring case.
   *   <li><strong>Unqueried metrics</strong>: <code>filter[queried]=false</code> with <code>
   *       filter[queried][window][seconds]</code> (for example, <code>2592000</code> for 30 days)
   *       and <code>page[size]</code> returns metrics that were not queried in that window.
   *   <li><strong>Metrics without a tag configuration</strong>: <code>filter[configured]=false
   *       </code> with <code>page[size]</code> returns custom metrics that have no Metrics without
   *       Limits&trade; tag configuration.
   *   <li><strong>Metric types</strong>: if <code>filter[metric_type]</code> is omitted, metrics of
   *       all types are returned.
   * </ul>
   *
   * <p>Examples: - Top 20 metrics by indexed volume: <code>
   * GET /api/v2/metrics?include=metric_volumes&amp;sort=-metric_volumes.indexed_volume&amp;page[size]=20
   * </code> - Metrics not queried in the last 30 days, with their volumes: <code>
   * GET /api/v2/metrics?filter[queried]=false&amp;filter[queried][window][seconds]=2592000&amp;include=metric_volumes&amp;page[size]=1000
   * </code> - Metrics without a tag configuration: <code>
   * GET /api/v2/metrics?filter[configured]=false&amp;page[size]=1000</code> - Volumes for metrics
   * whose name starts with <code>http.request</code>: <code>
   * GET /api/v2/metrics?filter[metrics.id]=http.request*&amp;include=metric_volumes&amp;page[size]=1000
   * </code>
   *
   * <p>Query parameters use bracket notation (for example, <code>filter[tags]</code>, <code>
   * filter[queried][window][seconds]</code>). Pass them as standard URL query strings, URL-encoding
   * the brackets if your client does not handle them. For example: <code>
   * GET /api/v2/metrics?filter[tags]=env:prod&amp;window[seconds]=86400&amp;page[size]=500</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricsAndMetricTagConfigurationsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 410 </td><td> Gone </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricsAndMetricTagConfigurationsResponse> listTagConfigurationsWithHttpInfo(
      ListTagConfigurationsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Boolean filterConfigured = parameters.filterConfigured;
    Boolean filterIsConfigurable = parameters.filterIsConfigurable;
    Boolean filterIsCustom = parameters.filterIsCustom;
    String filterTagsConfigured = parameters.filterTagsConfigured;
    MetricTagConfigurationMetricTypeCategory filterMetricType = parameters.filterMetricType;
    Boolean filterIncludePercentiles = parameters.filterIncludePercentiles;
    Boolean filterQueried = parameters.filterQueried;
    Long filterQueriedWindowSeconds = parameters.filterQueriedWindowSeconds;
    String filterTags = parameters.filterTags;
    Boolean filterRelatedAssets = parameters.filterRelatedAssets;
    String filterMetricsId = parameters.filterMetricsId;
    Boolean filterHistoricalMetrics = parameters.filterHistoricalMetrics;
    String include = parameters.include;
    String sort = parameters.sort;
    Long windowSeconds = parameters.windowSeconds;
    Integer pageSize = parameters.pageSize;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/metrics";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[configured]", filterConfigured));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[is_configurable]", filterIsConfigurable));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[is_custom]", filterIsCustom));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[tags_configured]", filterTagsConfigured));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_type]", filterMetricType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_percentiles]", filterIncludePercentiles));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[queried]", filterQueried));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[queried][window][seconds]", filterQueriedWindowSeconds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[related_assets]", filterRelatedAssets));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metrics.id]", filterMetricsId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[historical_metrics]", filterHistoricalMetrics));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listTagConfigurations",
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
        new GenericType<MetricsAndMetricTagConfigurationsResponse>() {});
  }

  /**
   * List all metrics with volumes and query activity.
   *
   * <p>See {@link #listTagConfigurationsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricsAndMetricTagConfigurationsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricsAndMetricTagConfigurationsResponse>>
      listTagConfigurationsWithHttpInfoAsync(ListTagConfigurationsOptionalParameters parameters) {
    Object localVarPostBody = null;
    Boolean filterConfigured = parameters.filterConfigured;
    Boolean filterIsConfigurable = parameters.filterIsConfigurable;
    Boolean filterIsCustom = parameters.filterIsCustom;
    String filterTagsConfigured = parameters.filterTagsConfigured;
    MetricTagConfigurationMetricTypeCategory filterMetricType = parameters.filterMetricType;
    Boolean filterIncludePercentiles = parameters.filterIncludePercentiles;
    Boolean filterQueried = parameters.filterQueried;
    Long filterQueriedWindowSeconds = parameters.filterQueriedWindowSeconds;
    String filterTags = parameters.filterTags;
    Boolean filterRelatedAssets = parameters.filterRelatedAssets;
    String filterMetricsId = parameters.filterMetricsId;
    Boolean filterHistoricalMetrics = parameters.filterHistoricalMetrics;
    String include = parameters.include;
    String sort = parameters.sort;
    Long windowSeconds = parameters.windowSeconds;
    Integer pageSize = parameters.pageSize;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/metrics";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[configured]", filterConfigured));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[is_configurable]", filterIsConfigurable));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[is_custom]", filterIsCustom));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[tags_configured]", filterTagsConfigured));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_type]", filterMetricType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_percentiles]", filterIncludePercentiles));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[queried]", filterQueried));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[queried][window][seconds]", filterQueriedWindowSeconds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[related_assets]", filterRelatedAssets));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metrics.id]", filterMetricsId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[historical_metrics]", filterHistoricalMetrics));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listTagConfigurations",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricsAndMetricTagConfigurationsResponse>> result =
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
        new GenericType<MetricsAndMetricTagConfigurationsResponse>() {});
  }

  /** Manage optional parameters to listTagIndexingRuleExemptions. */
  public static class ListTagIndexingRuleExemptionsOptionalParameters {
    private String filterMetricPrefix;
    private Boolean filterSafe;
    private UUID filterTagIndexingRuleId;
    private TagIndexingRuleExemptionSort sort;
    private Integer pageSize;
    private String pageCursor;

    /**
     * Set filterMetricPrefix.
     *
     * @param filterMetricPrefix Filter exemptions to metrics whose names start with this literal
     *     prefix. Matching is case-sensitive. Wildcard characters are treated literally. (optional)
     * @return ListTagIndexingRuleExemptionsOptionalParameters
     */
    public ListTagIndexingRuleExemptionsOptionalParameters filterMetricPrefix(
        String filterMetricPrefix) {
      this.filterMetricPrefix = filterMetricPrefix;
      return this;
    }

    /**
     * Set filterSafe.
     *
     * @param filterSafe Filter exemptions by whether they are safe to remove. An exemption is
     *     considered safe when a fresh, usable estimate indicates that removing it would not
     *     increase indexed volume and would not drop tags used to query the metric in monitors,
     *     dashboards, notebooks, or SLOs. Set to <code>true</code> to return safe-to-remove
     *     exemptions, or <code>false</code> to return all other exemptions, including those with
     *     unavailable or stale estimates. (optional)
     * @return ListTagIndexingRuleExemptionsOptionalParameters
     */
    public ListTagIndexingRuleExemptionsOptionalParameters filterSafe(Boolean filterSafe) {
      this.filterSafe = filterSafe;
      return this;
    }

    /**
     * Set filterTagIndexingRuleId.
     *
     * @param filterTagIndexingRuleId Filter exemptions to metrics matched by the tag indexing rule
     *     with this UUID. (optional)
     * @return ListTagIndexingRuleExemptionsOptionalParameters
     */
    public ListTagIndexingRuleExemptionsOptionalParameters filterTagIndexingRuleId(
        UUID filterTagIndexingRuleId) {
      this.filterTagIndexingRuleId = filterTagIndexingRuleId;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Sort field. Prefix the field with <code>-</code> for descending order. The
     *     default is <code>estimated_change_in_volume</code> in ascending order, with the largest
     *     reductions (most negative values) first. (optional, default to
     *     "estimated_change_in_volume")
     * @return ListTagIndexingRuleExemptionsOptionalParameters
     */
    public ListTagIndexingRuleExemptionsOptionalParameters sort(TagIndexingRuleExemptionSort sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum number of results per page. Defaults to 10000; accepts values from 1
     *     to 10000. If <code>meta.pagination.next_cursor</code> is non-null, request the next page
     *     by passing that value as <code>page[cursor]</code>. Continue until <code>next_cursor
     *     </code> is null. (optional, default to 10000)
     * @return ListTagIndexingRuleExemptionsOptionalParameters
     */
    public ListTagIndexingRuleExemptionsOptionalParameters pageSize(Integer pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageCursor.
     *
     * @param pageCursor Cursor for pagination. Use <code>page[size]</code> to opt-in to pagination
     *     and get the first page; for subsequent pages, use the value from <code>
     *     meta.pagination.next_cursor</code> in the response. Pagination is complete when <code>
     *     next_cursor</code> is null. (optional)
     * @return ListTagIndexingRuleExemptionsOptionalParameters
     */
    public ListTagIndexingRuleExemptionsOptionalParameters pageCursor(String pageCursor) {
      this.pageCursor = pageCursor;
      return this;
    }
  }

  /**
   * List tag indexing rule exemptions.
   *
   * <p>See {@link #listTagIndexingRuleExemptionsWithHttpInfo}.
   *
   * @return TagIndexingRuleExemptionsResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleExemptionsResponse listTagIndexingRuleExemptions() throws ApiException {
    return listTagIndexingRuleExemptionsWithHttpInfo(
            new ListTagIndexingRuleExemptionsOptionalParameters())
        .getData();
  }

  /**
   * List tag indexing rule exemptions.
   *
   * <p>See {@link #listTagIndexingRuleExemptionsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;TagIndexingRuleExemptionsResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleExemptionsResponse> listTagIndexingRuleExemptionsAsync() {
    return listTagIndexingRuleExemptionsWithHttpInfoAsync(
            new ListTagIndexingRuleExemptionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tag indexing rule exemptions.
   *
   * <p>See {@link #listTagIndexingRuleExemptionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return TagIndexingRuleExemptionsResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleExemptionsResponse listTagIndexingRuleExemptions(
      ListTagIndexingRuleExemptionsOptionalParameters parameters) throws ApiException {
    return listTagIndexingRuleExemptionsWithHttpInfo(parameters).getData();
  }

  /**
   * List tag indexing rule exemptions.
   *
   * <p>See {@link #listTagIndexingRuleExemptionsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TagIndexingRuleExemptionsResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleExemptionsResponse> listTagIndexingRuleExemptionsAsync(
      ListTagIndexingRuleExemptionsOptionalParameters parameters) {
    return listTagIndexingRuleExemptionsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tag indexing rule exemptions.
   *
   * <p>See {@link #listTagIndexingRuleExemptionsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;TagIndexingRuleExemptionData&gt;
   */
  public PaginationIterable<TagIndexingRuleExemptionData>
      listTagIndexingRuleExemptionsWithPagination() {
    ListTagIndexingRuleExemptionsOptionalParameters parameters =
        new ListTagIndexingRuleExemptionsOptionalParameters();
    return listTagIndexingRuleExemptionsWithPagination(parameters);
  }

  /**
   * List tag indexing rule exemptions.
   *
   * <p>See {@link #listTagIndexingRuleExemptionsWithHttpInfo}.
   *
   * @return TagIndexingRuleExemptionsResponse
   */
  public PaginationIterable<TagIndexingRuleExemptionData>
      listTagIndexingRuleExemptionsWithPagination(
          ListTagIndexingRuleExemptionsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPagination.getNextCursor";
    String valueSetterPath = "pageCursor";
    Boolean valueSetterParamOptional = true;
    Integer limit;

    if (parameters.pageSize == null) {
      limit = 10000;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listTagIndexingRuleExemptions",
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
   * Returns explicit exemptions and legacy tag configurations that exclude metrics from tag
   * indexing rules. You can filter results by metric name prefix, whether an exemption is safe to
   * remove, or the UUID of a matching tag indexing rule. You can sort results by metric name or by
   * estimated change in indexed volume.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TagIndexingRuleExemptionsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRuleExemptionsResponse> listTagIndexingRuleExemptionsWithHttpInfo(
      ListTagIndexingRuleExemptionsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listTagIndexingRuleExemptions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String filterMetricPrefix = parameters.filterMetricPrefix;
    Boolean filterSafe = parameters.filterSafe;
    UUID filterTagIndexingRuleId = parameters.filterTagIndexingRuleId;
    TagIndexingRuleExemptionSort sort = parameters.sort;
    Integer pageSize = parameters.pageSize;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/list-tag-indexing-rule-exemptions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_prefix]", filterMetricPrefix));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[safe]", filterSafe));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[tag_indexing_rule_id]", filterTagIndexingRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listTagIndexingRuleExemptions",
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
        new GenericType<TagIndexingRuleExemptionsResponse>() {});
  }

  /**
   * List tag indexing rule exemptions.
   *
   * <p>See {@link #listTagIndexingRuleExemptionsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRuleExemptionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRuleExemptionsResponse>>
      listTagIndexingRuleExemptionsWithHttpInfoAsync(
          ListTagIndexingRuleExemptionsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listTagIndexingRuleExemptions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String filterMetricPrefix = parameters.filterMetricPrefix;
    Boolean filterSafe = parameters.filterSafe;
    UUID filterTagIndexingRuleId = parameters.filterTagIndexingRuleId;
    TagIndexingRuleExemptionSort sort = parameters.sort;
    Integer pageSize = parameters.pageSize;
    String pageCursor = parameters.pageCursor;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/list-tag-indexing-rule-exemptions";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[metric_prefix]", filterMetricPrefix));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[safe]", filterSafe));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[tag_indexing_rule_id]", filterTagIndexingRuleId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[cursor]", pageCursor));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listTagIndexingRuleExemptions",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionsResponse>> result =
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
        new GenericType<TagIndexingRuleExemptionsResponse>() {});
  }

  /** Manage optional parameters to listTagIndexingRules. */
  public static class ListTagIndexingRulesOptionalParameters {
    private Long pageLimit;
    private Long pageOffset;
    private String search;

    /**
     * Set pageLimit.
     *
     * @param pageLimit Page size (1–1000, default 100). (optional)
     * @return ListTagIndexingRulesOptionalParameters
     */
    public ListTagIndexingRulesOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Page offset from the start of the list (default 0). (optional)
     * @return ListTagIndexingRulesOptionalParameters
     */
    public ListTagIndexingRulesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set search.
     *
     * @param search Substring filter on rule name. (optional)
     * @return ListTagIndexingRulesOptionalParameters
     */
    public ListTagIndexingRulesOptionalParameters search(String search) {
      this.search = search;
      return this;
    }
  }

  /**
   * List tag indexing rules.
   *
   * <p>See {@link #listTagIndexingRulesWithHttpInfo}.
   *
   * @return TagIndexingRulesResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRulesResponse listTagIndexingRules() throws ApiException {
    return listTagIndexingRulesWithHttpInfo(new ListTagIndexingRulesOptionalParameters()).getData();
  }

  /**
   * List tag indexing rules.
   *
   * <p>See {@link #listTagIndexingRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;TagIndexingRulesResponse&gt;
   */
  public CompletableFuture<TagIndexingRulesResponse> listTagIndexingRulesAsync() {
    return listTagIndexingRulesWithHttpInfoAsync(new ListTagIndexingRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tag indexing rules.
   *
   * <p>See {@link #listTagIndexingRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return TagIndexingRulesResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRulesResponse listTagIndexingRules(
      ListTagIndexingRulesOptionalParameters parameters) throws ApiException {
    return listTagIndexingRulesWithHttpInfo(parameters).getData();
  }

  /**
   * List tag indexing rules.
   *
   * <p>See {@link #listTagIndexingRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;TagIndexingRulesResponse&gt;
   */
  public CompletableFuture<TagIndexingRulesResponse> listTagIndexingRulesAsync(
      ListTagIndexingRulesOptionalParameters parameters) {
    return listTagIndexingRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tag indexing rules for an org, sorted by <code>rule_order</code>, with offset/limit
   * pagination.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;TagIndexingRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRulesResponse> listTagIndexingRulesWithHttpInfo(
      ListTagIndexingRulesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    String search = parameters.search;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-indexing-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search", search));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listTagIndexingRules",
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
        new GenericType<TagIndexingRulesResponse>() {});
  }

  /**
   * List tag indexing rules.
   *
   * <p>See {@link #listTagIndexingRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRulesResponse>>
      listTagIndexingRulesWithHttpInfoAsync(ListTagIndexingRulesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    String search = parameters.search;
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-indexing-rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "search", search));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listTagIndexingRules",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRulesResponse>> result = new CompletableFuture<>();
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
        new GenericType<TagIndexingRulesResponse>() {});
  }

  /**
   * List tag indexing rules for a metric.
   *
   * <p>See {@link #listTagIndexingRulesForMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return TagIndexingRulesResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRulesResponse listTagIndexingRulesForMetric(String metricName)
      throws ApiException {
    return listTagIndexingRulesForMetricWithHttpInfo(metricName).getData();
  }

  /**
   * List tag indexing rules for a metric.
   *
   * <p>See {@link #listTagIndexingRulesForMetricWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;TagIndexingRulesResponse&gt;
   */
  public CompletableFuture<TagIndexingRulesResponse> listTagIndexingRulesForMetricAsync(
      String metricName) {
    return listTagIndexingRulesForMetricWithHttpInfoAsync(metricName)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the tag indexing rules that apply to a given metric, sorted by <code>rule_order</code>.
   * Matching is performed server-side using each rule's <code>metric_name_matches</code> glob
   * patterns.
   *
   * @param metricName The name of the metric. (required)
   * @return ApiResponse&lt;TagIndexingRulesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRulesResponse> listTagIndexingRulesForMetricWithHttpInfo(
      String metricName) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling listTagIndexingRulesForMetric");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rules"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listTagIndexingRulesForMetric",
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
        new GenericType<TagIndexingRulesResponse>() {});
  }

  /**
   * List tag indexing rules for a metric.
   *
   * <p>See {@link #listTagIndexingRulesForMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRulesResponse>>
      listTagIndexingRulesForMetricWithHttpInfoAsync(String metricName) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<TagIndexingRulesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " listTagIndexingRulesForMetric"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rules"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listTagIndexingRulesForMetric",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRulesResponse>> result = new CompletableFuture<>();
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
        new GenericType<TagIndexingRulesResponse>() {});
  }

  /** Manage optional parameters to listTagsByMetricName. */
  public static class ListTagsByMetricNameOptionalParameters {
    private Long windowSeconds;
    private String filterTags;
    private String filterMatch;
    private Boolean filterIncludeTagValues;
    private Boolean filterAllowPartial;
    private Integer pageLimit;

    /**
     * Set windowSeconds.
     *
     * @param windowSeconds The number of seconds of look back (from now) to query for tag data.
     *     Default value is 14400 (4 hours), minimum value is 14400 (4 hours). If you send a value
     *     below 14400, the request still succeeds, but the API uses 14400 (4 hours) instead of your
     *     value. (optional)
     * @return ListTagsByMetricNameOptionalParameters
     */
    public ListTagsByMetricNameOptionalParameters windowSeconds(Long windowSeconds) {
      this.windowSeconds = windowSeconds;
      return this;
    }

    /**
     * Set filterTags.
     *
     * @param filterTags Filter results to tags from data points that have the specified tags. For
     *     example, <code>filter[tags]=env:staging,host:123</code> returns tags only from data
     *     points with both <code>env:staging</code> and <code>host:123</code>. (optional)
     * @return ListTagsByMetricNameOptionalParameters
     */
    public ListTagsByMetricNameOptionalParameters filterTags(String filterTags) {
      this.filterTags = filterTags;
      return this;
    }

    /**
     * Set filterMatch.
     *
     * @param filterMatch Filter returned tags to those matching a substring. For example, <code>
     *     filter[match]=env</code> returns tags like <code>env:prod</code>, <code>
     *     environment:staging</code>, etc. (optional)
     * @return ListTagsByMetricNameOptionalParameters
     */
    public ListTagsByMetricNameOptionalParameters filterMatch(String filterMatch) {
      this.filterMatch = filterMatch;
      return this;
    }

    /**
     * Set filterIncludeTagValues.
     *
     * @param filterIncludeTagValues Whether to include tag values in the response. Defaults to
     *     true. (optional)
     * @return ListTagsByMetricNameOptionalParameters
     */
    public ListTagsByMetricNameOptionalParameters filterIncludeTagValues(
        Boolean filterIncludeTagValues) {
      this.filterIncludeTagValues = filterIncludeTagValues;
      return this;
    }

    /**
     * Set filterAllowPartial.
     *
     * @param filterAllowPartial Whether to allow partial results. Defaults to false. (optional)
     * @return ListTagsByMetricNameOptionalParameters
     */
    public ListTagsByMetricNameOptionalParameters filterAllowPartial(Boolean filterAllowPartial) {
      this.filterAllowPartial = filterAllowPartial;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of results to return. (optional, default to 1000000)
     * @return ListTagsByMetricNameOptionalParameters
     */
    public ListTagsByMetricNameOptionalParameters pageLimit(Integer pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * List tags by metric name.
   *
   * <p>See {@link #listTagsByMetricNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricAllTagsResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAllTagsResponse listTagsByMetricName(String metricName) throws ApiException {
    return listTagsByMetricNameWithHttpInfo(
            metricName, new ListTagsByMetricNameOptionalParameters())
        .getData();
  }

  /**
   * List tags by metric name.
   *
   * <p>See {@link #listTagsByMetricNameWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricAllTagsResponse&gt;
   */
  public CompletableFuture<MetricAllTagsResponse> listTagsByMetricNameAsync(String metricName) {
    return listTagsByMetricNameWithHttpInfoAsync(
            metricName, new ListTagsByMetricNameOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List tags by metric name.
   *
   * <p>See {@link #listTagsByMetricNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return MetricAllTagsResponse
   * @throws ApiException if fails to make API call
   */
  public MetricAllTagsResponse listTagsByMetricName(
      String metricName, ListTagsByMetricNameOptionalParameters parameters) throws ApiException {
    return listTagsByMetricNameWithHttpInfo(metricName, parameters).getData();
  }

  /**
   * List tags by metric name.
   *
   * <p>See {@link #listTagsByMetricNameWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricAllTagsResponse&gt;
   */
  public CompletableFuture<MetricAllTagsResponse> listTagsByMetricNameAsync(
      String metricName, ListTagsByMetricNameOptionalParameters parameters) {
    return listTagsByMetricNameWithHttpInfoAsync(metricName, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * View indexed and ingested tags for a given metric name. Results are filtered by the <code>
   * window[seconds]</code> parameter, which defaults to 14400 (4 hours). This window only limits
   * which tags are returned; it does not affect whether the metric is found.
   *
   * <p>A <code>404 Not Found</code> response means that no metric with this exact name exists in
   * your organization. Metric names must match exactly. Distribution metrics do not have suffixes
   * such as <code>.avg</code> or <code>.count</code>, so use the base metric name.
   *
   * <p>For high-cardinality metrics, keep responses small with <code>
   * filter[include_tag_values]=false</code>, <code>page[limit]</code>, and <code>filter[match]
   * </code>.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricAllTagsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricAllTagsResponse> listTagsByMetricNameWithHttpInfo(
      String metricName, ListTagsByMetricNameOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling listTagsByMetricName");
    }
    Long windowSeconds = parameters.windowSeconds;
    String filterTags = parameters.filterTags;
    String filterMatch = parameters.filterMatch;
    Boolean filterIncludeTagValues = parameters.filterIncludeTagValues;
    Boolean filterAllowPartial = parameters.filterAllowPartial;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/all-tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[match]", filterMatch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_tag_values]", filterIncludeTagValues));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[allow_partial]", filterAllowPartial));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listTagsByMetricName",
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
        new GenericType<MetricAllTagsResponse>() {});
  }

  /**
   * List tags by metric name.
   *
   * <p>See {@link #listTagsByMetricNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricAllTagsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricAllTagsResponse>>
      listTagsByMetricNameWithHttpInfoAsync(
          String metricName, ListTagsByMetricNameOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricAllTagsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling listTagsByMetricName"));
      return result;
    }
    Long windowSeconds = parameters.windowSeconds;
    String filterTags = parameters.filterTags;
    String filterMatch = parameters.filterMatch;
    Boolean filterIncludeTagValues = parameters.filterIncludeTagValues;
    Boolean filterAllowPartial = parameters.filterAllowPartial;
    Integer pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/all-tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tags]", filterTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[match]", filterMatch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[include_tag_values]", filterIncludeTagValues));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[allow_partial]", filterAllowPartial));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listTagsByMetricName",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricAllTagsResponse>> result = new CompletableFuture<>();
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
        new GenericType<MetricAllTagsResponse>() {});
  }

  /** Manage optional parameters to listVolumesByMetricName. */
  public static class ListVolumesByMetricNameOptionalParameters {
    private Long windowSeconds;

    /**
     * Set windowSeconds.
     *
     * @param windowSeconds The number of seconds of look back (from now). Default value is 3,600 (1
     *     hour), maximum value is 2,592,000 (1 month). (optional)
     * @return ListVolumesByMetricNameOptionalParameters
     */
    public ListVolumesByMetricNameOptionalParameters windowSeconds(Long windowSeconds) {
      this.windowSeconds = windowSeconds;
      return this;
    }
  }

  /**
   * List distinct metric volumes by metric name.
   *
   * <p>See {@link #listVolumesByMetricNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @return MetricVolumesResponse
   * @throws ApiException if fails to make API call
   */
  public MetricVolumesResponse listVolumesByMetricName(String metricName) throws ApiException {
    return listVolumesByMetricNameWithHttpInfo(
            metricName, new ListVolumesByMetricNameOptionalParameters())
        .getData();
  }

  /**
   * List distinct metric volumes by metric name.
   *
   * <p>See {@link #listVolumesByMetricNameWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @return CompletableFuture&lt;MetricVolumesResponse&gt;
   */
  public CompletableFuture<MetricVolumesResponse> listVolumesByMetricNameAsync(String metricName) {
    return listVolumesByMetricNameWithHttpInfoAsync(
            metricName, new ListVolumesByMetricNameOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List distinct metric volumes by metric name.
   *
   * <p>See {@link #listVolumesByMetricNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return MetricVolumesResponse
   * @throws ApiException if fails to make API call
   */
  public MetricVolumesResponse listVolumesByMetricName(
      String metricName, ListVolumesByMetricNameOptionalParameters parameters) throws ApiException {
    return listVolumesByMetricNameWithHttpInfo(metricName, parameters).getData();
  }

  /**
   * List distinct metric volumes by metric name.
   *
   * <p>See {@link #listVolumesByMetricNameWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;MetricVolumesResponse&gt;
   */
  public CompletableFuture<MetricVolumesResponse> listVolumesByMetricNameAsync(
      String metricName, ListVolumesByMetricNameOptionalParameters parameters) {
    return listVolumesByMetricNameWithHttpInfoAsync(metricName, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * View hourly average cardinality for the given metric name over the look back period. For Metric
   * Name Pricing customers, view total point volume for the given metric name over the look back
   * period.
   *
   * <p>To get the last hour's indexed and ingested volumes for many metrics, use <code>
   * GET /api/v2/metrics</code> with <code>include=metric_volumes</code> instead of calling this
   * endpoint for each metric. Use this endpoint when you need a longer look-back for a single
   * metric.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;MetricVolumesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Success </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricVolumesResponse> listVolumesByMetricNameWithHttpInfo(
      String metricName, ListVolumesByMetricNameOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling listVolumesByMetricName");
    }
    Long windowSeconds = parameters.windowSeconds;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/volumes"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.listVolumesByMetricName",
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
        new GenericType<MetricVolumesResponse>() {});
  }

  /**
   * List distinct metric volumes by metric name.
   *
   * <p>See {@link #listVolumesByMetricNameWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;MetricVolumesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricVolumesResponse>>
      listVolumesByMetricNameWithHttpInfoAsync(
          String metricName, ListVolumesByMetricNameOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricVolumesResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling listVolumesByMetricName"));
      return result;
    }
    Long windowSeconds = parameters.windowSeconds;
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/volumes"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "window[seconds]", windowSeconds));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.listVolumesByMetricName",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricVolumesResponse>> result = new CompletableFuture<>();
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
        new GenericType<MetricVolumesResponse>() {});
  }

  /**
   * Query scalar data across multiple products.
   *
   * <p>See {@link #queryScalarDataWithHttpInfo}.
   *
   * @param body (required)
   * @return ScalarFormulaQueryResponse
   * @throws ApiException if fails to make API call
   */
  public ScalarFormulaQueryResponse queryScalarData(ScalarFormulaQueryRequest body)
      throws ApiException {
    return queryScalarDataWithHttpInfo(body).getData();
  }

  /**
   * Query scalar data across multiple products.
   *
   * <p>See {@link #queryScalarDataWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ScalarFormulaQueryResponse&gt;
   */
  public CompletableFuture<ScalarFormulaQueryResponse> queryScalarDataAsync(
      ScalarFormulaQueryRequest body) {
    return queryScalarDataWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Query scalar values (as seen on Query Value, Table, and Toplist widgets). Multiple data sources
   * are supported with the ability to process the data using formulas and functions.
   *
   * @param body (required)
   * @return ApiResponse&lt;ScalarFormulaQueryResponse&gt;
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
  public ApiResponse<ScalarFormulaQueryResponse> queryScalarDataWithHttpInfo(
      ScalarFormulaQueryRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling queryScalarData");
    }
    // create path and map variables
    String localVarPath = "/api/v2/query/scalar";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.queryScalarData",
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
        new GenericType<ScalarFormulaQueryResponse>() {});
  }

  /**
   * Query scalar data across multiple products.
   *
   * <p>See {@link #queryScalarDataWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ScalarFormulaQueryResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ScalarFormulaQueryResponse>>
      queryScalarDataWithHttpInfoAsync(ScalarFormulaQueryRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ScalarFormulaQueryResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling queryScalarData"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/query/scalar";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.queryScalarData",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ScalarFormulaQueryResponse>> result = new CompletableFuture<>();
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
        new GenericType<ScalarFormulaQueryResponse>() {});
  }

  /**
   * Query timeseries data across multiple products.
   *
   * <p>See {@link #queryTimeseriesDataWithHttpInfo}.
   *
   * @param body (required)
   * @return TimeseriesFormulaQueryResponse
   * @throws ApiException if fails to make API call
   */
  public TimeseriesFormulaQueryResponse queryTimeseriesData(TimeseriesFormulaQueryRequest body)
      throws ApiException {
    return queryTimeseriesDataWithHttpInfo(body).getData();
  }

  /**
   * Query timeseries data across multiple products.
   *
   * <p>See {@link #queryTimeseriesDataWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;TimeseriesFormulaQueryResponse&gt;
   */
  public CompletableFuture<TimeseriesFormulaQueryResponse> queryTimeseriesDataAsync(
      TimeseriesFormulaQueryRequest body) {
    return queryTimeseriesDataWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Query timeseries data across various data sources and process the data by applying formulas and
   * functions. Datadog recommends using this endpoint over the v1 <code>/api/v1/query</code>
   * endpoint for querying timeseries data.
   *
   * @param body (required)
   * @return ApiResponse&lt;TimeseriesFormulaQueryResponse&gt;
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
  public ApiResponse<TimeseriesFormulaQueryResponse> queryTimeseriesDataWithHttpInfo(
      TimeseriesFormulaQueryRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling queryTimeseriesData");
    }
    // create path and map variables
    String localVarPath = "/api/v2/query/timeseries";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.queryTimeseriesData",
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
        new GenericType<TimeseriesFormulaQueryResponse>() {});
  }

  /**
   * Query timeseries data across multiple products.
   *
   * <p>See {@link #queryTimeseriesDataWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TimeseriesFormulaQueryResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TimeseriesFormulaQueryResponse>>
      queryTimeseriesDataWithHttpInfoAsync(TimeseriesFormulaQueryRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TimeseriesFormulaQueryResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling queryTimeseriesData"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/query/timeseries";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.queryTimeseriesData",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TimeseriesFormulaQueryResponse>> result =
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
        new GenericType<TimeseriesFormulaQueryResponse>() {});
  }

  /**
   * Reorder tag indexing rules.
   *
   * <p>See {@link #reorderTagIndexingRulesWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void reorderTagIndexingRules(TagIndexingRuleOrderRequest body) throws ApiException {
    reorderTagIndexingRulesWithHttpInfo(body);
  }

  /**
   * Reorder tag indexing rules.
   *
   * <p>See {@link #reorderTagIndexingRulesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> reorderTagIndexingRulesAsync(TagIndexingRuleOrderRequest body) {
    return reorderTagIndexingRulesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Atomically re-sequence the tag indexing rules for an org to match the supplied list of rule
   * UUIDs. The server assigns <code>rule_order</code> 1, 2, … matching each rule UUID by position
   * in the list. The UUIDs of all active rules (at most 1,000) must be provided; omitting any
   * active rule UUID returns a 400 error. Requires the <code>Manage Tags for Metrics</code>
   * permission.
   *
   * @param body (required)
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
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> reorderTagIndexingRulesWithHttpInfo(TagIndexingRuleOrderRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling reorderTagIndexingRules");
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-indexing-rules/order";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.reorderTagIndexingRules",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Reorder tag indexing rules.
   *
   * <p>See {@link #reorderTagIndexingRulesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> reorderTagIndexingRulesWithHttpInfoAsync(
      TagIndexingRuleOrderRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling reorderTagIndexingRules"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/metrics/tag-indexing-rules/order";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.reorderTagIndexingRules",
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
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /** Manage optional parameters to submitMetrics. */
  public static class SubmitMetricsOptionalParameters {
    private MetricContentEncoding contentEncoding;

    /**
     * Set contentEncoding.
     *
     * @param contentEncoding HTTP header used to compress the media-type. (optional, default to
     *     "deflate")
     * @return SubmitMetricsOptionalParameters
     */
    public SubmitMetricsOptionalParameters contentEncoding(MetricContentEncoding contentEncoding) {
      this.contentEncoding = contentEncoding;
      return this;
    }
  }

  /**
   * Submit metrics.
   *
   * <p>See {@link #submitMetricsWithHttpInfo}.
   *
   * @param body (required)
   * @return IntakePayloadAccepted
   * @throws ApiException if fails to make API call
   */
  public IntakePayloadAccepted submitMetrics(MetricPayload body) throws ApiException {
    return submitMetricsWithHttpInfo(body, new SubmitMetricsOptionalParameters()).getData();
  }

  /**
   * Submit metrics.
   *
   * <p>See {@link #submitMetricsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;IntakePayloadAccepted&gt;
   */
  public CompletableFuture<IntakePayloadAccepted> submitMetricsAsync(MetricPayload body) {
    return submitMetricsWithHttpInfoAsync(body, new SubmitMetricsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Submit metrics.
   *
   * <p>See {@link #submitMetricsWithHttpInfo}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return IntakePayloadAccepted
   * @throws ApiException if fails to make API call
   */
  public IntakePayloadAccepted submitMetrics(
      MetricPayload body, SubmitMetricsOptionalParameters parameters) throws ApiException {
    return submitMetricsWithHttpInfo(body, parameters).getData();
  }

  /**
   * Submit metrics.
   *
   * <p>See {@link #submitMetricsWithHttpInfoAsync}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;IntakePayloadAccepted&gt;
   */
  public CompletableFuture<IntakePayloadAccepted> submitMetricsAsync(
      MetricPayload body, SubmitMetricsOptionalParameters parameters) {
    return submitMetricsWithHttpInfoAsync(body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * The metrics end-point allows you to post time-series data that can be graphed on Datadog’s
   * dashboards. The maximum payload size is 500 kilobytes (512000 bytes). Compressed payloads must
   * have a decompressed size of less than 5 megabytes (5242880 bytes).
   *
   * <p>If you’re submitting metrics directly to the Datadog API without using DogStatsD, expect:
   *
   * <ul>
   *   <li>64 bits for the timestamp
   *   <li>64 bits for the value
   *   <li>20 bytes for the metric names
   *   <li>50 bytes for the timeseries
   *   <li>The full payload is approximately 100 bytes.
   * </ul>
   *
   * <p>Host name is one of the resources in the Resources field.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;IntakePayloadAccepted&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Payload accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Authentication error </td><td>  -  </td></tr>
   *       <tr><td> 408 </td><td> Request timeout </td><td>  -  </td></tr>
   *       <tr><td> 413 </td><td> Payload too large </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<IntakePayloadAccepted> submitMetricsWithHttpInfo(
      MetricPayload body, SubmitMetricsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling submitMetrics");
    }
    MetricContentEncoding contentEncoding = parameters.contentEncoding;
    // create path and map variables
    String localVarPath = "/api/v2/series";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    if (contentEncoding != null) {
      localVarHeaderParams.put("Content-Encoding", apiClient.parameterToString(contentEncoding));
    }

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.submitMetrics",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {"apiKeyAuth"});
    return apiClient.invokeAPI(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<IntakePayloadAccepted>() {});
  }

  /**
   * Submit metrics.
   *
   * <p>See {@link #submitMetricsWithHttpInfo}.
   *
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;IntakePayloadAccepted&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IntakePayloadAccepted>> submitMetricsWithHttpInfoAsync(
      MetricPayload body, SubmitMetricsOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<IntakePayloadAccepted>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling submitMetrics"));
      return result;
    }
    MetricContentEncoding contentEncoding = parameters.contentEncoding;
    // create path and map variables
    String localVarPath = "/api/v2/series";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    if (contentEncoding != null) {
      localVarHeaderParams.put("Content-Encoding", apiClient.parameterToString(contentEncoding));
    }

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.submitMetrics",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IntakePayloadAccepted>> result = new CompletableFuture<>();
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
        new GenericType<IntakePayloadAccepted>() {});
  }

  /**
   * Update a derived metric.
   *
   * <p>See {@link #updateDerivedMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return DerivedMetricResponse
   * @throws ApiException if fails to make API call
   */
  public DerivedMetricResponse updateDerivedMetric(
      String metricName, DerivedMetricCreateRequest body) throws ApiException {
    return updateDerivedMetricWithHttpInfo(metricName, body).getData();
  }

  /**
   * Update a derived metric.
   *
   * <p>See {@link #updateDerivedMetricWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;DerivedMetricResponse&gt;
   */
  public CompletableFuture<DerivedMetricResponse> updateDerivedMetricAsync(
      String metricName, DerivedMetricCreateRequest body) {
    return updateDerivedMetricWithHttpInfoAsync(metricName, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the definition of an existing derived metric. The <code>id</code> in the request body
   * must match the <code>metric_name</code> path parameter. Requires the <code>
   * Manage Tags for Metrics</code> permission.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return ApiResponse&lt;DerivedMetricResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<DerivedMetricResponse> updateDerivedMetricWithHttpInfo(
      String metricName, DerivedMetricCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling updateDerivedMetric");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateDerivedMetric");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/derived-metrics/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.updateDerivedMetric",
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
        new GenericType<DerivedMetricResponse>() {});
  }

  /**
   * Update a derived metric.
   *
   * <p>See {@link #updateDerivedMetricWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;DerivedMetricResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<DerivedMetricResponse>> updateDerivedMetricWithHttpInfoAsync(
      String metricName, DerivedMetricCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<DerivedMetricResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'metricName' when calling updateDerivedMetric"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<DerivedMetricResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateDerivedMetric"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/derived-metrics/{metric_name}"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.updateDerivedMetric",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<DerivedMetricResponse>> result = new CompletableFuture<>();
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
        new GenericType<DerivedMetricResponse>() {});
  }

  /**
   * Update percentile aggregations.
   *
   * <p>See {@link #updateMetricPercentileAggregationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return MetricPercentileAggregationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricPercentileAggregationResponse updateMetricPercentileAggregations(
      String metricName, MetricPercentileAggregationRequest body) throws ApiException {
    return updateMetricPercentileAggregationsWithHttpInfo(metricName, body).getData();
  }

  /**
   * Update percentile aggregations.
   *
   * <p>See {@link #updateMetricPercentileAggregationsWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricPercentileAggregationResponse&gt;
   */
  public CompletableFuture<MetricPercentileAggregationResponse>
      updateMetricPercentileAggregationsAsync(
          String metricName, MetricPercentileAggregationRequest body) {
    return updateMetricPercentileAggregationsWithHttpInfoAsync(metricName, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Enable or disable percentile aggregations for one existing distribution metric. Set the
   * required <code>enabled</code> attribute to <code>true</code> to enable them or <code>false
   * </code> to disable them. A tag configuration is not required or created. Existing tag keys,
   * allow-list or deny-list mode, and tag indexing rule ownership are preserved.
   *
   * <p>Standard and integration distribution metrics are supported. Non-distribution metrics,
   * derived metrics, and other metrics ineligible for percentile configuration are rejected with
   * <code>400 Bad Request</code>. A missing metric or distribution aggregation configuration
   * returns <code>404 Not Found</code>. These checks also apply when <code>enabled</code> is <code>
   * false</code>; use DELETE for idempotent cleanup.
   *
   * <p>A successful response contains the committed setting. Subsequent GET requests are eventually
   * consistent and can temporarily contain the previous setting. Errors use an <code>errors</code>
   * array of strings. Requires either the <code>metric_percentiles_write</code> or <code>
   * metric_tags_write</code> permission. Grant <code>metric_percentiles_write</code> alone for
   * least-privilege percentile management without metric tag write access.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricPercentileAggregationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request  The request body cannot be decoded, the required enabled attribute is missing, or the metric is not a distribution metric or is ineligible for percentile configuration. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricPercentileAggregationResponse>
      updateMetricPercentileAggregationsWithHttpInfo(
          String metricName, MetricPercentileAggregationRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " updateMetricPercentileAggregations");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateMetricPercentileAggregations");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/percentile-aggregations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.updateMetricPercentileAggregations",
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
        new GenericType<MetricPercentileAggregationResponse>() {});
  }

  /**
   * Update percentile aggregations.
   *
   * <p>See {@link #updateMetricPercentileAggregationsWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricPercentileAggregationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricPercentileAggregationResponse>>
      updateMetricPercentileAggregationsWithHttpInfoAsync(
          String metricName, MetricPercentileAggregationRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricPercentileAggregationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " updateMetricPercentileAggregations"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricPercentileAggregationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateMetricPercentileAggregations"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/percentile-aggregations"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.updateMetricPercentileAggregations",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricPercentileAggregationResponse>> result =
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
        new GenericType<MetricPercentileAggregationResponse>() {});
  }

  /**
   * Update a tag aggregation rule.
   *
   * <p>See {@link #updateTagAggregationRuleWithHttpInfo}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param body (required)
   * @return MetricTagAggregationRuleMutationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagAggregationRuleMutationResponse updateTagAggregationRule(
      String id, MetricTagAggregationRuleUpdateRequest body) throws ApiException {
    return updateTagAggregationRuleWithHttpInfo(id, body).getData();
  }

  /**
   * Update a tag aggregation rule.
   *
   * <p>See {@link #updateTagAggregationRuleWithHttpInfoAsync}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricTagAggregationRuleMutationResponse&gt;
   */
  public CompletableFuture<MetricTagAggregationRuleMutationResponse> updateTagAggregationRuleAsync(
      String id, MetricTagAggregationRuleUpdateRequest body) {
    return updateTagAggregationRuleWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Rename a tag aggregation rule, or add or remove its metrics. Each added metric's tags are
   * copied from its tag configuration. Metrics that can't be added are skipped and counted in the
   * response, as on create.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricTagAggregationRuleMutationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict: the request body &#x60;data.id&#x60; does not match the &#x60;id&#x60; path parameter. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricTagAggregationRuleMutationResponse> updateTagAggregationRuleWithHttpInfo(
      String id, MetricTagAggregationRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateTagAggregationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateTagAggregationRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateTagAggregationRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-aggregation-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.updateTagAggregationRule",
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
        new GenericType<MetricTagAggregationRuleMutationResponse>() {});
  }

  /**
   * Update a tag aggregation rule.
   *
   * <p>See {@link #updateTagAggregationRuleWithHttpInfo}.
   *
   * @param id Tag aggregation rule ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagAggregationRuleMutationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>>
      updateTagAggregationRuleWithHttpInfoAsync(
          String id, MetricTagAggregationRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateTagAggregationRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling updateTagAggregationRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateTagAggregationRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-aggregation-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.updateTagAggregationRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagAggregationRuleMutationResponse>> result =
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
        new GenericType<MetricTagAggregationRuleMutationResponse>() {});
  }

  /**
   * Update a tag configuration.
   *
   * <p>See {@link #updateTagConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return MetricTagConfigurationResponse
   * @throws ApiException if fails to make API call
   */
  public MetricTagConfigurationResponse updateTagConfiguration(
      String metricName, MetricTagConfigurationUpdateRequest body) throws ApiException {
    return updateTagConfigurationWithHttpInfo(metricName, body).getData();
  }

  /**
   * Update a tag configuration.
   *
   * <p>See {@link #updateTagConfigurationWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;MetricTagConfigurationResponse&gt;
   */
  public CompletableFuture<MetricTagConfigurationResponse> updateTagConfigurationAsync(
      String metricName, MetricTagConfigurationUpdateRequest body) {
    return updateTagConfigurationWithHttpInfoAsync(metricName, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the tag configuration of a metric, percentile aggregations of a distribution or native
   * histogram metric, or custom aggregations of a count, rate, or gauge metric. By setting <code>
   * exclude_tags_mode</code> to true, the behavior changes from an allow-list to a deny-list, and
   * tags in the defined list will not be queryable. Can only be used with application keys from
   * users with the <code>Manage Tags for Metrics</code> permission. This endpoint requires a tag
   * configuration to be created first.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return ApiResponse&lt;MetricTagConfigurationResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request  If the tag configuration is too large to be stored, the error message is &#x60;Tag configuration is too large to be stored. The limit applies to the total encoded size of the tags list, not to a fixed number of tags. Retrying the same request will fail. Remove tags that are not needed for querying, or use shorter tag keys, then resubmit.&#x60; </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 422 </td><td> Unprocessable Entity </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<MetricTagConfigurationResponse> updateTagConfigurationWithHttpInfo(
      String metricName, MetricTagConfigurationUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'metricName' when calling updateTagConfiguration");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateTagConfiguration");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.updateTagConfiguration",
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
        new GenericType<MetricTagConfigurationResponse>() {});
  }

  /**
   * Update a tag configuration.
   *
   * <p>See {@link #updateTagConfigurationWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;MetricTagConfigurationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<MetricTagConfigurationResponse>>
      updateTagConfigurationWithHttpInfoAsync(
          String metricName, MetricTagConfigurationUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling updateTagConfiguration"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateTagConfiguration"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tags"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.updateTagConfiguration",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<MetricTagConfigurationResponse>> result =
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
        new GenericType<MetricTagConfigurationResponse>() {});
  }

  /**
   * Update a tag indexing rule.
   *
   * <p>See {@link #updateTagIndexingRuleWithHttpInfo}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @param body (required)
   * @return TagIndexingRuleResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleResponse updateTagIndexingRule(String id, TagIndexingRuleUpdateRequest body)
      throws ApiException {
    return updateTagIndexingRuleWithHttpInfo(id, body).getData();
  }

  /**
   * Update a tag indexing rule.
   *
   * <p>See {@link #updateTagIndexingRuleWithHttpInfoAsync}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @param body (required)
   * @return CompletableFuture&lt;TagIndexingRuleResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleResponse> updateTagIndexingRuleAsync(
      String id, TagIndexingRuleUpdateRequest body) {
    return updateTagIndexingRuleWithHttpInfoAsync(id, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Partially update a tag indexing rule. Fields omitted from the request body are left unchanged.
   * Setting <code>rule_order</code> to a value already used by another rule returns 409; use the
   * reorder endpoint for atomic re-sequencing. <code>name</code> can be at most 200 characters, and
   * <code>metric_name_matches</code> can contain at most 50 patterns of at most 200 characters
   * each; requests that exceed these limits return a 400 error. Requires the <code>
   * Manage Tags for Metrics</code> permission.
   *
   * @param id ID of the tag indexing rule. (required)
   * @param body (required)
   * @return ApiResponse&lt;TagIndexingRuleResponse&gt;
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
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRuleResponse> updateTagIndexingRuleWithHttpInfo(
      String id, TagIndexingRuleUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(
          400, "Missing the required parameter 'id' when calling updateTagIndexingRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateTagIndexingRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-indexing-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.updateTagIndexingRule",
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
        new GenericType<TagIndexingRuleResponse>() {});
  }

  /**
   * Update a tag indexing rule.
   *
   * <p>See {@link #updateTagIndexingRuleWithHttpInfo}.
   *
   * @param id ID of the tag indexing rule. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRuleResponse>>
      updateTagIndexingRuleWithHttpInfoAsync(String id, TagIndexingRuleUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'id' is set
    if (id == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'id' when calling updateTagIndexingRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateTagIndexingRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/tag-indexing-rules/{id}"
            .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(id.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.updateTagIndexingRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<TagIndexingRuleResponse>() {});
  }

  /**
   * Update a tag indexing rule exemption.
   *
   * <p>See {@link #updateTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return TagIndexingRuleExemptionResponse
   * @throws ApiException if fails to make API call
   */
  public TagIndexingRuleExemptionResponse updateTagIndexingRuleExemption(
      String metricName, TagIndexingRuleExemptionUpdateRequest body) throws ApiException {
    return updateTagIndexingRuleExemptionWithHttpInfo(metricName, body).getData();
  }

  /**
   * Update a tag indexing rule exemption.
   *
   * <p>See {@link #updateTagIndexingRuleExemptionWithHttpInfoAsync}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;TagIndexingRuleExemptionResponse&gt;
   */
  public CompletableFuture<TagIndexingRuleExemptionResponse> updateTagIndexingRuleExemptionAsync(
      String metricName, TagIndexingRuleExemptionUpdateRequest body) {
    return updateTagIndexingRuleExemptionWithHttpInfoAsync(metricName, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update the reason for an explicit tag indexing rule exemption. The exemption's <code>created_at
   * </code> and <code>created_by_handle</code> values remain unchanged. Returns 404 when the metric
   * has no explicit exemption or has only a legacy tag configuration. Requires the <code>
   * Manage Tags for Metrics</code> permission.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return ApiResponse&lt;TagIndexingRuleExemptionResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too Many Requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<TagIndexingRuleExemptionResponse> updateTagIndexingRuleExemptionWithHttpInfo(
      String metricName, TagIndexingRuleExemptionUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'metricName' when calling"
              + " updateTagIndexingRuleExemption");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateTagIndexingRuleExemption");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.MetricsApi.updateTagIndexingRuleExemption",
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
        new GenericType<TagIndexingRuleExemptionResponse>() {});
  }

  /**
   * Update a tag indexing rule exemption.
   *
   * <p>See {@link #updateTagIndexingRuleExemptionWithHttpInfo}.
   *
   * @param metricName The name of the metric. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;TagIndexingRuleExemptionResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>>
      updateTagIndexingRuleExemptionWithHttpInfoAsync(
          String metricName, TagIndexingRuleExemptionUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateTagIndexingRuleExemption";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'metricName' is set
    if (metricName == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'metricName' when calling"
                  + " updateTagIndexingRuleExemption"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateTagIndexingRuleExemption"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/metrics/{metric_name}/tag-indexing-rule-exemptions"
            .replaceAll(
                "\\{" + "metric_name" + "\\}", apiClient.escapeString(metricName.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.MetricsApi.updateTagIndexingRuleExemption",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<TagIndexingRuleExemptionResponse>> result =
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
        new GenericType<TagIndexingRuleExemptionResponse>() {});
  }
}
