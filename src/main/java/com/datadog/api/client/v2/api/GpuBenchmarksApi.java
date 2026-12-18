package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.GpuBenchmarkConnectionTestRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkConnectionTestResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkCreateRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCompleteRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCreateRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetPartResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetsResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkDeploymentSource;
import com.datadog.api.client.v2.model.GpuBenchmarkDeploymentTagKey;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkRunComparisonResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkRunResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkRunsResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepComparisonResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepCreateRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepsResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkUpdateRequest;
import com.datadog.api.client.v2.model.GpuBenchmarksResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarksApi {
  private ApiClient apiClient;

  public GpuBenchmarksApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public GpuBenchmarksApi(ApiClient apiClient) {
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
   * Cancel a GPU benchmark run.
   *
   * <p>See {@link #cancelGPUBenchmarkRunWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @return GpuBenchmarkRunResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunResponse cancelGPUBenchmarkRun(UUID runId) throws ApiException {
    return cancelGPUBenchmarkRunWithHttpInfo(runId).getData();
  }

  /**
   * Cancel a GPU benchmark run.
   *
   * <p>See {@link #cancelGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param runId ID of the run. (required)
   * @return CompletableFuture&lt;GpuBenchmarkRunResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunResponse> cancelGPUBenchmarkRunAsync(UUID runId) {
    return cancelGPUBenchmarkRunWithHttpInfoAsync(runId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Cancel a GPU inference benchmark run. The run stops asynchronously: its status becomes <code>
   * cancelled</code> once traffic has stopped.
   *
   * @param runId ID of the run. (required)
   * @return ApiResponse&lt;GpuBenchmarkRunResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkRunResponse> cancelGPUBenchmarkRunWithHttpInfo(UUID runId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "cancelGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'runId' when calling cancelGPUBenchmarkRun");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}/cancel"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.cancelGPUBenchmarkRun",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Cancel a GPU benchmark run.
   *
   * <p>See {@link #cancelGPUBenchmarkRunWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkRunResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>>
      cancelGPUBenchmarkRunWithHttpInfoAsync(UUID runId) {
    // Check if unstable operation is enabled
    String operationId = "cancelGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'runId' when calling cancelGPUBenchmarkRun"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}/cancel"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.cancelGPUBenchmarkRun",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Cancel a GPU benchmark sweep.
   *
   * <p>See {@link #cancelGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return GpuBenchmarkSweepResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepResponse cancelGPUBenchmarkSweep(UUID sweepId) throws ApiException {
    return cancelGPUBenchmarkSweepWithHttpInfo(sweepId).getData();
  }

  /**
   * Cancel a GPU benchmark sweep.
   *
   * <p>See {@link #cancelGPUBenchmarkSweepWithHttpInfoAsync}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return CompletableFuture&lt;GpuBenchmarkSweepResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepResponse> cancelGPUBenchmarkSweepAsync(UUID sweepId) {
    return cancelGPUBenchmarkSweepWithHttpInfoAsync(sweepId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Cancel a load sweep. The step in progress stops asynchronously; the sweep's status becomes
   * <code>cancelled</code> once it has.
   *
   * @param sweepId ID of the sweep. (required)
   * @return ApiResponse&lt;GpuBenchmarkSweepResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkSweepResponse> cancelGPUBenchmarkSweepWithHttpInfo(UUID sweepId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "cancelGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sweepId' is set
    if (sweepId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'sweepId' when calling cancelGPUBenchmarkSweep");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/sweeps/{sweep_id}/cancel"
            .replaceAll("\\{" + "sweep_id" + "\\}", apiClient.escapeString(sweepId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.cancelGPUBenchmarkSweep",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GpuBenchmarkSweepResponse>() {});
  }

  /**
   * Cancel a GPU benchmark sweep.
   *
   * <p>See {@link #cancelGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkSweepResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>>
      cancelGPUBenchmarkSweepWithHttpInfoAsync(UUID sweepId) {
    // Check if unstable operation is enabled
    String operationId = "cancelGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sweepId' is set
    if (sweepId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'sweepId' when calling cancelGPUBenchmarkSweep"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/sweeps/{sweep_id}/cancel"
            .replaceAll("\\{" + "sweep_id" + "\\}", apiClient.escapeString(sweepId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.cancelGPUBenchmarkSweep",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GpuBenchmarkSweepResponse>() {});
  }

  /** Manage optional parameters to compareGPUBenchmarkRun. */
  public static class CompareGPUBenchmarkRunOptionalParameters {
    private UUID with;

    /**
     * Set with.
     *
     * @param with The run to compare with. (optional)
     * @return CompareGPUBenchmarkRunOptionalParameters
     */
    public CompareGPUBenchmarkRunOptionalParameters with(UUID with) {
      this.with = with;
      return this;
    }
  }

  /**
   * Compare a GPU benchmark run.
   *
   * <p>See {@link #compareGPUBenchmarkRunWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @return GpuBenchmarkRunComparisonResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunComparisonResponse compareGPUBenchmarkRun(UUID runId) throws ApiException {
    return compareGPUBenchmarkRunWithHttpInfo(runId, new CompareGPUBenchmarkRunOptionalParameters())
        .getData();
  }

  /**
   * Compare a GPU benchmark run.
   *
   * <p>See {@link #compareGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param runId ID of the run. (required)
   * @return CompletableFuture&lt;GpuBenchmarkRunComparisonResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunComparisonResponse> compareGPUBenchmarkRunAsync(
      UUID runId) {
    return compareGPUBenchmarkRunWithHttpInfoAsync(
            runId, new CompareGPUBenchmarkRunOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Compare a GPU benchmark run.
   *
   * <p>See {@link #compareGPUBenchmarkRunWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkRunComparisonResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunComparisonResponse compareGPUBenchmarkRun(
      UUID runId, CompareGPUBenchmarkRunOptionalParameters parameters) throws ApiException {
    return compareGPUBenchmarkRunWithHttpInfo(runId, parameters).getData();
  }

  /**
   * Compare a GPU benchmark run.
   *
   * <p>See {@link #compareGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param runId ID of the run. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkRunComparisonResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunComparisonResponse> compareGPUBenchmarkRunAsync(
      UUID runId, CompareGPUBenchmarkRunOptionalParameters parameters) {
    return compareGPUBenchmarkRunWithHttpInfoAsync(runId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Compare a GPU inference benchmark run with another run: the settings that differ, whether they
   * are comparable, the deltas of the headline numbers with noise markers, and a verdict. Without
   * <code>with</code>, the run is compared with its benchmark's baseline run, or the previous
   * completed run of the benchmark with the same definition. The other run may belong to another
   * benchmark of the organization, for example a hosted API: their endpoints then differ by design.
   *
   * @param runId ID of the run. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkRunComparisonResponse&gt;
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
  public ApiResponse<GpuBenchmarkRunComparisonResponse> compareGPUBenchmarkRunWithHttpInfo(
      UUID runId, CompareGPUBenchmarkRunOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "compareGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'runId' when calling compareGPUBenchmarkRun");
    }
    UUID with = parameters.with;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}/compare"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "with", with));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.compareGPUBenchmarkRun",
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
        new GenericType<GpuBenchmarkRunComparisonResponse>() {});
  }

  /**
   * Compare a GPU benchmark run.
   *
   * <p>See {@link #compareGPUBenchmarkRunWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkRunComparisonResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkRunComparisonResponse>>
      compareGPUBenchmarkRunWithHttpInfoAsync(
          UUID runId, CompareGPUBenchmarkRunOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "compareGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkRunComparisonResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunComparisonResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'runId' when calling compareGPUBenchmarkRun"));
      return result;
    }
    UUID with = parameters.with;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}/compare"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "with", with));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.compareGPUBenchmarkRun",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunComparisonResponse>> result =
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
        new GenericType<GpuBenchmarkRunComparisonResponse>() {});
  }

  /** Manage optional parameters to compareGPUBenchmarkSweep. */
  public static class CompareGPUBenchmarkSweepOptionalParameters {
    private UUID with;

    /**
     * Set with.
     *
     * @param with The sweep to compare with. (optional)
     * @return CompareGPUBenchmarkSweepOptionalParameters
     */
    public CompareGPUBenchmarkSweepOptionalParameters with(UUID with) {
      this.with = with;
      return this;
    }
  }

  /**
   * Compare a GPU benchmark sweep.
   *
   * <p>See {@link #compareGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return GpuBenchmarkSweepComparisonResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepComparisonResponse compareGPUBenchmarkSweep(UUID sweepId)
      throws ApiException {
    return compareGPUBenchmarkSweepWithHttpInfo(
            sweepId, new CompareGPUBenchmarkSweepOptionalParameters())
        .getData();
  }

  /**
   * Compare a GPU benchmark sweep.
   *
   * <p>See {@link #compareGPUBenchmarkSweepWithHttpInfoAsync}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return CompletableFuture&lt;GpuBenchmarkSweepComparisonResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepComparisonResponse> compareGPUBenchmarkSweepAsync(
      UUID sweepId) {
    return compareGPUBenchmarkSweepWithHttpInfoAsync(
            sweepId, new CompareGPUBenchmarkSweepOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Compare a GPU benchmark sweep.
   *
   * <p>See {@link #compareGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param sweepId ID of the sweep. (required)
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkSweepComparisonResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepComparisonResponse compareGPUBenchmarkSweep(
      UUID sweepId, CompareGPUBenchmarkSweepOptionalParameters parameters) throws ApiException {
    return compareGPUBenchmarkSweepWithHttpInfo(sweepId, parameters).getData();
  }

  /**
   * Compare a GPU benchmark sweep.
   *
   * <p>See {@link #compareGPUBenchmarkSweepWithHttpInfoAsync}.
   *
   * @param sweepId ID of the sweep. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkSweepComparisonResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepComparisonResponse> compareGPUBenchmarkSweepAsync(
      UUID sweepId, CompareGPUBenchmarkSweepOptionalParameters parameters) {
    return compareGPUBenchmarkSweepWithHttpInfoAsync(sweepId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Compare each completed step of a GPU inference benchmark sweep with the step of another sweep
   * at the same concurrency. Without <code>with</code>, each step is compared with its benchmark's
   * baseline (or the baseline sweep's step at the same concurrency) or its previous completed run.
   *
   * @param sweepId ID of the sweep. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkSweepComparisonResponse&gt;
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
  public ApiResponse<GpuBenchmarkSweepComparisonResponse> compareGPUBenchmarkSweepWithHttpInfo(
      UUID sweepId, CompareGPUBenchmarkSweepOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "compareGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sweepId' is set
    if (sweepId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'sweepId' when calling compareGPUBenchmarkSweep");
    }
    UUID with = parameters.with;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/sweeps/{sweep_id}/compare"
            .replaceAll("\\{" + "sweep_id" + "\\}", apiClient.escapeString(sweepId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "with", with));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.compareGPUBenchmarkSweep",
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
        new GenericType<GpuBenchmarkSweepComparisonResponse>() {});
  }

  /**
   * Compare a GPU benchmark sweep.
   *
   * <p>See {@link #compareGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param sweepId ID of the sweep. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkSweepComparisonResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkSweepComparisonResponse>>
      compareGPUBenchmarkSweepWithHttpInfoAsync(
          UUID sweepId, CompareGPUBenchmarkSweepOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "compareGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepComparisonResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sweepId' is set
    if (sweepId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepComparisonResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'sweepId' when calling compareGPUBenchmarkSweep"));
      return result;
    }
    UUID with = parameters.with;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/sweeps/{sweep_id}/compare"
            .replaceAll("\\{" + "sweep_id" + "\\}", apiClient.escapeString(sweepId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "with", with));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.compareGPUBenchmarkSweep",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepComparisonResponse>> result =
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
        new GenericType<GpuBenchmarkSweepComparisonResponse>() {});
  }

  /**
   * Complete a GPU benchmark dataset upload.
   *
   * <p>See {@link #completeGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @param body (required)
   * @return GpuBenchmarkDatasetResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkDatasetResponse completeGPUBenchmarkDataset(
      UUID datasetId, GpuBenchmarkDatasetCompleteRequest body) throws ApiException {
    return completeGPUBenchmarkDatasetWithHttpInfo(datasetId, body).getData();
  }

  /**
   * Complete a GPU benchmark dataset upload.
   *
   * <p>See {@link #completeGPUBenchmarkDatasetWithHttpInfoAsync}.
   *
   * @param datasetId The dataset ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;GpuBenchmarkDatasetResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkDatasetResponse> completeGPUBenchmarkDatasetAsync(
      UUID datasetId, GpuBenchmarkDatasetCompleteRequest body) {
    return completeGPUBenchmarkDatasetWithHttpInfoAsync(datasetId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Complete a dataset's upload: every part from 1 to <code>part_count</code> must be uploaded. The
   * dataset becomes ready and can no longer change. A dataset in a cluster has nothing to complete,
   * so the request returns 409 for it.
   *
   * @param datasetId The dataset ID. (required)
   * @param body (required)
   * @return ApiResponse&lt;GpuBenchmarkDatasetResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkDatasetResponse> completeGPUBenchmarkDatasetWithHttpInfo(
      UUID datasetId, GpuBenchmarkDatasetCompleteRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "completeGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'datasetId' when calling completeGPUBenchmarkDataset");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling completeGPUBenchmarkDataset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}/complete"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.completeGPUBenchmarkDataset",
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
        new GenericType<GpuBenchmarkDatasetResponse>() {});
  }

  /**
   * Complete a GPU benchmark dataset upload.
   *
   * <p>See {@link #completeGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkDatasetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>>
      completeGPUBenchmarkDatasetWithHttpInfoAsync(
          UUID datasetId, GpuBenchmarkDatasetCompleteRequest body) {
    // Check if unstable operation is enabled
    String operationId = "completeGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling"
                  + " completeGPUBenchmarkDataset"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling completeGPUBenchmarkDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}/complete"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.completeGPUBenchmarkDataset",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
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
        new GenericType<GpuBenchmarkDatasetResponse>() {});
  }

  /**
   * Create a GPU benchmark.
   *
   * <p>See {@link #createGPUBenchmarkWithHttpInfo}.
   *
   * @param body (required)
   * @return GpuBenchmarkResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkResponse createGPUBenchmark(GpuBenchmarkCreateRequest body)
      throws ApiException {
    return createGPUBenchmarkWithHttpInfo(body).getData();
  }

  /**
   * Create a GPU benchmark.
   *
   * <p>See {@link #createGPUBenchmarkWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;GpuBenchmarkResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkResponse> createGPUBenchmarkAsync(
      GpuBenchmarkCreateRequest body) {
    return createGPUBenchmarkWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a GPU inference benchmark. Runs execute from Datadog against a public endpoint, or, with
   * the <code>cluster</code> location, in your Kubernetes cluster against any endpoint it can
   * reach. Header values are write-only: responses only include header names.
   *
   * @param body (required)
   * @return ApiResponse&lt;GpuBenchmarkResponse&gt;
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
  public ApiResponse<GpuBenchmarkResponse> createGPUBenchmarkWithHttpInfo(
      GpuBenchmarkCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createGPUBenchmark");
    }
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.createGPUBenchmark",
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
        new GenericType<GpuBenchmarkResponse>() {});
  }

  /**
   * Create a GPU benchmark.
   *
   * <p>See {@link #createGPUBenchmarkWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkResponse>> createGPUBenchmarkWithHttpInfoAsync(
      GpuBenchmarkCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createGPUBenchmark"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.createGPUBenchmark",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkResponse>() {});
  }

  /**
   * Create a GPU benchmark dataset.
   *
   * <p>See {@link #createGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param body (required)
   * @return GpuBenchmarkDatasetResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkDatasetResponse createGPUBenchmarkDataset(
      GpuBenchmarkDatasetCreateRequest body) throws ApiException {
    return createGPUBenchmarkDatasetWithHttpInfo(body).getData();
  }

  /**
   * Create a GPU benchmark dataset.
   *
   * <p>See {@link #createGPUBenchmarkDatasetWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;GpuBenchmarkDatasetResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkDatasetResponse> createGPUBenchmarkDatasetAsync(
      GpuBenchmarkDatasetCreateRequest body) {
    return createGPUBenchmarkDatasetWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a dataset, for benchmarks that replay the organization's own traffic (Mooncake or Weka
   * traces). By default the dataset is uploaded: upload its parts, then complete it. With a <code>
   * cluster</code> location, the dataset stays on a volume of that cluster, which only benchmarks
   * that run there can replay: it is ready once created and has no parts. An organization can have
   * at most 20 datasets.
   *
   * @param body (required)
   * @return ApiResponse&lt;GpuBenchmarkDatasetResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkDatasetResponse> createGPUBenchmarkDatasetWithHttpInfo(
      GpuBenchmarkDatasetCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createGPUBenchmarkDataset");
    }
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks/datasets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.createGPUBenchmarkDataset",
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
        new GenericType<GpuBenchmarkDatasetResponse>() {});
  }

  /**
   * Create a GPU benchmark dataset.
   *
   * <p>See {@link #createGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkDatasetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>>
      createGPUBenchmarkDatasetWithHttpInfoAsync(GpuBenchmarkDatasetCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createGPUBenchmarkDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks/datasets";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.createGPUBenchmarkDataset",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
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
        new GenericType<GpuBenchmarkDatasetResponse>() {});
  }

  /** Manage optional parameters to createGPUBenchmarkRun. */
  public static class CreateGPUBenchmarkRunOptionalParameters {
    private String idempotencyKey;

    /**
     * Set idempotencyKey.
     *
     * @param idempotencyKey A request with the same key as an earlier one for this benchmark
     *     returns the outcome of that request instead of starting another. (optional)
     * @return CreateGPUBenchmarkRunOptionalParameters
     */
    public CreateGPUBenchmarkRunOptionalParameters idempotencyKey(String idempotencyKey) {
      this.idempotencyKey = idempotencyKey;
      return this;
    }
  }

  /**
   * Start a GPU benchmark run.
   *
   * <p>See {@link #createGPUBenchmarkRunWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return GpuBenchmarkRunResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunResponse createGPUBenchmarkRun(UUID benchmarkId) throws ApiException {
    return createGPUBenchmarkRunWithHttpInfo(
            benchmarkId, new CreateGPUBenchmarkRunOptionalParameters())
        .getData();
  }

  /**
   * Start a GPU benchmark run.
   *
   * <p>See {@link #createGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture&lt;GpuBenchmarkRunResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunResponse> createGPUBenchmarkRunAsync(UUID benchmarkId) {
    return createGPUBenchmarkRunWithHttpInfoAsync(
            benchmarkId, new CreateGPUBenchmarkRunOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Start a GPU benchmark run.
   *
   * <p>See {@link #createGPUBenchmarkRunWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkRunResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunResponse createGPUBenchmarkRun(
      UUID benchmarkId, CreateGPUBenchmarkRunOptionalParameters parameters) throws ApiException {
    return createGPUBenchmarkRunWithHttpInfo(benchmarkId, parameters).getData();
  }

  /**
   * Start a GPU benchmark run.
   *
   * <p>See {@link #createGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkRunResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunResponse> createGPUBenchmarkRunAsync(
      UUID benchmarkId, CreateGPUBenchmarkRunOptionalParameters parameters) {
    return createGPUBenchmarkRunWithHttpInfoAsync(benchmarkId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Start a run of a GPU inference benchmark on its current definition. The run executes
   * asynchronously: poll it until its status is final. A benchmark runs one run or sweep at a time.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkRunResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkRunResponse> createGPUBenchmarkRunWithHttpInfo(
      UUID benchmarkId, CreateGPUBenchmarkRunOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling createGPUBenchmarkRun");
    }
    String idempotencyKey = parameters.idempotencyKey;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/runs"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    if (idempotencyKey != null) {
      localVarHeaderParams.put("Idempotency-Key", apiClient.parameterToString(idempotencyKey));
    }

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.createGPUBenchmarkRun",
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
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Start a GPU benchmark run.
   *
   * <p>See {@link #createGPUBenchmarkRunWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkRunResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>>
      createGPUBenchmarkRunWithHttpInfoAsync(
          UUID benchmarkId, CreateGPUBenchmarkRunOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'benchmarkId' when calling createGPUBenchmarkRun"));
      return result;
    }
    String idempotencyKey = parameters.idempotencyKey;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/runs"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    if (idempotencyKey != null) {
      localVarHeaderParams.put("Idempotency-Key", apiClient.parameterToString(idempotencyKey));
    }

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.createGPUBenchmarkRun",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /** Manage optional parameters to createGPUBenchmarkSweep. */
  public static class CreateGPUBenchmarkSweepOptionalParameters {
    private String idempotencyKey;

    /**
     * Set idempotencyKey.
     *
     * @param idempotencyKey A request with the same key as an earlier one for this benchmark
     *     returns the outcome of that request instead of starting another. (optional)
     * @return CreateGPUBenchmarkSweepOptionalParameters
     */
    public CreateGPUBenchmarkSweepOptionalParameters idempotencyKey(String idempotencyKey) {
      this.idempotencyKey = idempotencyKey;
      return this;
    }
  }

  /**
   * Start a GPU benchmark sweep.
   *
   * <p>See {@link #createGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @return GpuBenchmarkSweepResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepResponse createGPUBenchmarkSweep(
      UUID benchmarkId, GpuBenchmarkSweepCreateRequest body) throws ApiException {
    return createGPUBenchmarkSweepWithHttpInfo(
            benchmarkId, body, new CreateGPUBenchmarkSweepOptionalParameters())
        .getData();
  }

  /**
   * Start a GPU benchmark sweep.
   *
   * <p>See {@link #createGPUBenchmarkSweepWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @return CompletableFuture&lt;GpuBenchmarkSweepResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepResponse> createGPUBenchmarkSweepAsync(
      UUID benchmarkId, GpuBenchmarkSweepCreateRequest body) {
    return createGPUBenchmarkSweepWithHttpInfoAsync(
            benchmarkId, body, new CreateGPUBenchmarkSweepOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Start a GPU benchmark sweep.
   *
   * <p>See {@link #createGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkSweepResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepResponse createGPUBenchmarkSweep(
      UUID benchmarkId,
      GpuBenchmarkSweepCreateRequest body,
      CreateGPUBenchmarkSweepOptionalParameters parameters)
      throws ApiException {
    return createGPUBenchmarkSweepWithHttpInfo(benchmarkId, body, parameters).getData();
  }

  /**
   * Start a GPU benchmark sweep.
   *
   * <p>See {@link #createGPUBenchmarkSweepWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkSweepResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepResponse> createGPUBenchmarkSweepAsync(
      UUID benchmarkId,
      GpuBenchmarkSweepCreateRequest body,
      CreateGPUBenchmarkSweepOptionalParameters parameters) {
    return createGPUBenchmarkSweepWithHttpInfoAsync(benchmarkId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Start a load sweep of a GPU inference benchmark: runs at several concurrency levels, one after
   * another, on the benchmark's current definition and targets. A <code>search</code> finds the
   * highest concurrency whose share of requests within the targets reaches <code>goodput_threshold
   * </code>, and needs targets; a <code>curve</code> runs every level of <code>concurrency_levels
   * </code>. A benchmark runs one run or sweep at a time.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkSweepResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkSweepResponse> createGPUBenchmarkSweepWithHttpInfo(
      UUID benchmarkId,
      GpuBenchmarkSweepCreateRequest body,
      CreateGPUBenchmarkSweepOptionalParameters parameters)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling createGPUBenchmarkSweep");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createGPUBenchmarkSweep");
    }
    String idempotencyKey = parameters.idempotencyKey;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/sweeps"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    if (idempotencyKey != null) {
      localVarHeaderParams.put("Idempotency-Key", apiClient.parameterToString(idempotencyKey));
    }

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.createGPUBenchmarkSweep",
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
        new GenericType<GpuBenchmarkSweepResponse>() {});
  }

  /**
   * Start a GPU benchmark sweep.
   *
   * <p>See {@link #createGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkSweepResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>>
      createGPUBenchmarkSweepWithHttpInfoAsync(
          UUID benchmarkId,
          GpuBenchmarkSweepCreateRequest body,
          CreateGPUBenchmarkSweepOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "createGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'benchmarkId' when calling createGPUBenchmarkSweep"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createGPUBenchmarkSweep"));
      return result;
    }
    String idempotencyKey = parameters.idempotencyKey;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/sweeps"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    if (idempotencyKey != null) {
      localVarHeaderParams.put("Idempotency-Key", apiClient.parameterToString(idempotencyKey));
    }

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.createGPUBenchmarkSweep",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkSweepResponse>() {});
  }

  /**
   * Declare a run&#39;s endpoint configuration.
   *
   * <p>See {@link #declareGPUBenchmarkRunEndpointConfigWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @param body (required)
   * @return GpuBenchmarkRunResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunResponse declareGPUBenchmarkRunEndpointConfig(
      UUID runId, GpuBenchmarkEndpointConfigRequest body) throws ApiException {
    return declareGPUBenchmarkRunEndpointConfigWithHttpInfo(runId, body).getData();
  }

  /**
   * Declare a run&#39;s endpoint configuration.
   *
   * <p>See {@link #declareGPUBenchmarkRunEndpointConfigWithHttpInfoAsync}.
   *
   * @param runId ID of the run. (required)
   * @param body (required)
   * @return CompletableFuture&lt;GpuBenchmarkRunResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunResponse> declareGPUBenchmarkRunEndpointConfigAsync(
      UUID runId, GpuBenchmarkEndpointConfigRequest body) {
    return declareGPUBenchmarkRunEndpointConfigWithHttpInfoAsync(runId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Declare how a hosted endpoint was configured during a run, for endpoints whose configuration
   * Datadog can't capture from the organization's data, such as a model provider's API. It is
   * stored as the run's <code>start</code> deployment configuration, each setting with the declared
   * <code>source</code>; sending it again replaces it. Runs of a benchmark linked to a deployment
   * are refused: their configuration is captured.
   *
   * @param runId ID of the run. (required)
   * @param body (required)
   * @return ApiResponse&lt;GpuBenchmarkRunResponse&gt;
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
  public ApiResponse<GpuBenchmarkRunResponse> declareGPUBenchmarkRunEndpointConfigWithHttpInfo(
      UUID runId, GpuBenchmarkEndpointConfigRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "declareGPUBenchmarkRunEndpointConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'runId' when calling"
              + " declareGPUBenchmarkRunEndpointConfig");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " declareGPUBenchmarkRunEndpointConfig");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}/endpoint_config"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.declareGPUBenchmarkRunEndpointConfig",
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
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Declare a run&#39;s endpoint configuration.
   *
   * <p>See {@link #declareGPUBenchmarkRunEndpointConfigWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkRunResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>>
      declareGPUBenchmarkRunEndpointConfigWithHttpInfoAsync(
          UUID runId, GpuBenchmarkEndpointConfigRequest body) {
    // Check if unstable operation is enabled
    String operationId = "declareGPUBenchmarkRunEndpointConfig";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'runId' when calling"
                  + " declareGPUBenchmarkRunEndpointConfig"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " declareGPUBenchmarkRunEndpointConfig"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}/endpoint_config"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.declareGPUBenchmarkRunEndpointConfig",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Delete a GPU benchmark.
   *
   * <p>See {@link #deleteGPUBenchmarkWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGPUBenchmark(UUID benchmarkId) throws ApiException {
    deleteGPUBenchmarkWithHttpInfo(benchmarkId);
  }

  /**
   * Delete a GPU benchmark.
   *
   * <p>See {@link #deleteGPUBenchmarkWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteGPUBenchmarkAsync(UUID benchmarkId) {
    return deleteGPUBenchmarkWithHttpInfoAsync(benchmarkId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a GPU inference benchmark and its runs. A benchmark with a run in progress cannot be
   * deleted.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteGPUBenchmarkWithHttpInfo(UUID benchmarkId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling deleteGPUBenchmark");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.deleteGPUBenchmark",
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
   * Delete a GPU benchmark.
   *
   * <p>See {@link #deleteGPUBenchmarkWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteGPUBenchmarkWithHttpInfoAsync(
      UUID benchmarkId) {
    // Check if unstable operation is enabled
    String operationId = "deleteGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'benchmarkId' when calling deleteGPUBenchmark"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.deleteGPUBenchmark",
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
   * Delete a GPU benchmark dataset.
   *
   * <p>See {@link #deleteGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGPUBenchmarkDataset(UUID datasetId) throws ApiException {
    deleteGPUBenchmarkDatasetWithHttpInfo(datasetId);
  }

  /**
   * Delete a GPU benchmark dataset.
   *
   * <p>See {@link #deleteGPUBenchmarkDatasetWithHttpInfoAsync}.
   *
   * @param datasetId The dataset ID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteGPUBenchmarkDatasetAsync(UUID datasetId) {
    return deleteGPUBenchmarkDatasetWithHttpInfoAsync(datasetId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a benchmark dataset and its content. A dataset that a benchmark or a run in progress
   * uses cannot be deleted.
   *
   * @param datasetId The dataset ID. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteGPUBenchmarkDatasetWithHttpInfo(UUID datasetId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'datasetId' when calling deleteGPUBenchmarkDataset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.deleteGPUBenchmarkDataset",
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
   * Delete a GPU benchmark dataset.
   *
   * <p>See {@link #deleteGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteGPUBenchmarkDatasetWithHttpInfoAsync(
      UUID datasetId) {
    // Check if unstable operation is enabled
    String operationId = "deleteGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling deleteGPUBenchmarkDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.deleteGPUBenchmarkDataset",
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
   * Get a GPU benchmark.
   *
   * <p>See {@link #getGPUBenchmarkWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return GpuBenchmarkResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkResponse getGPUBenchmark(UUID benchmarkId) throws ApiException {
    return getGPUBenchmarkWithHttpInfo(benchmarkId).getData();
  }

  /**
   * Get a GPU benchmark.
   *
   * <p>See {@link #getGPUBenchmarkWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture&lt;GpuBenchmarkResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkResponse> getGPUBenchmarkAsync(UUID benchmarkId) {
    return getGPUBenchmarkWithHttpInfoAsync(benchmarkId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a GPU inference benchmark.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return ApiResponse&lt;GpuBenchmarkResponse&gt;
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
  public ApiResponse<GpuBenchmarkResponse> getGPUBenchmarkWithHttpInfo(UUID benchmarkId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling getGPUBenchmark");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.getGPUBenchmark",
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
        new GenericType<GpuBenchmarkResponse>() {});
  }

  /**
   * Get a GPU benchmark.
   *
   * <p>See {@link #getGPUBenchmarkWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkResponse>> getGPUBenchmarkWithHttpInfoAsync(
      UUID benchmarkId) {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'benchmarkId' when calling getGPUBenchmark"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.getGPUBenchmark",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkResponse>() {});
  }

  /**
   * Get a GPU benchmark dataset.
   *
   * <p>See {@link #getGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @return GpuBenchmarkDatasetResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkDatasetResponse getGPUBenchmarkDataset(UUID datasetId) throws ApiException {
    return getGPUBenchmarkDatasetWithHttpInfo(datasetId).getData();
  }

  /**
   * Get a GPU benchmark dataset.
   *
   * <p>See {@link #getGPUBenchmarkDatasetWithHttpInfoAsync}.
   *
   * @param datasetId The dataset ID. (required)
   * @return CompletableFuture&lt;GpuBenchmarkDatasetResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkDatasetResponse> getGPUBenchmarkDatasetAsync(
      UUID datasetId) {
    return getGPUBenchmarkDatasetWithHttpInfoAsync(datasetId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a benchmark dataset. Its content is never returned.
   *
   * @param datasetId The dataset ID. (required)
   * @return ApiResponse&lt;GpuBenchmarkDatasetResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkDatasetResponse> getGPUBenchmarkDatasetWithHttpInfo(UUID datasetId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'datasetId' when calling getGPUBenchmarkDataset");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.getGPUBenchmarkDataset",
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
        new GenericType<GpuBenchmarkDatasetResponse>() {});
  }

  /**
   * Get a GPU benchmark dataset.
   *
   * <p>See {@link #getGPUBenchmarkDatasetWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkDatasetResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>>
      getGPUBenchmarkDatasetWithHttpInfoAsync(UUID datasetId) {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmarkDataset";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling getGPUBenchmarkDataset"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.getGPUBenchmarkDataset",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetResponse>> result =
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
        new GenericType<GpuBenchmarkDatasetResponse>() {});
  }

  /**
   * Get a GPU benchmark run.
   *
   * <p>See {@link #getGPUBenchmarkRunWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @return GpuBenchmarkRunResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunResponse getGPUBenchmarkRun(UUID runId) throws ApiException {
    return getGPUBenchmarkRunWithHttpInfo(runId).getData();
  }

  /**
   * Get a GPU benchmark run.
   *
   * <p>See {@link #getGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param runId ID of the run. (required)
   * @return CompletableFuture&lt;GpuBenchmarkRunResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunResponse> getGPUBenchmarkRunAsync(UUID runId) {
    return getGPUBenchmarkRunWithHttpInfoAsync(runId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a GPU inference benchmark run, with its results and the deployment's configuration.
   *
   * @param runId ID of the run. (required)
   * @return ApiResponse&lt;GpuBenchmarkRunResponse&gt;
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
  public ApiResponse<GpuBenchmarkRunResponse> getGPUBenchmarkRunWithHttpInfo(UUID runId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'runId' when calling getGPUBenchmarkRun");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.getGPUBenchmarkRun",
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
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Get a GPU benchmark run.
   *
   * <p>See {@link #getGPUBenchmarkRunWithHttpInfo}.
   *
   * @param runId ID of the run. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkRunResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>>
      getGPUBenchmarkRunWithHttpInfoAsync(UUID runId) {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'runId' is set
    if (runId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'runId' when calling getGPUBenchmarkRun"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/runs/{run_id}"
            .replaceAll("\\{" + "run_id" + "\\}", apiClient.escapeString(runId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.getGPUBenchmarkRun",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Get a GPU benchmark sweep.
   *
   * <p>See {@link #getGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return GpuBenchmarkSweepResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepResponse getGPUBenchmarkSweep(UUID sweepId) throws ApiException {
    return getGPUBenchmarkSweepWithHttpInfo(sweepId).getData();
  }

  /**
   * Get a GPU benchmark sweep.
   *
   * <p>See {@link #getGPUBenchmarkSweepWithHttpInfoAsync}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return CompletableFuture&lt;GpuBenchmarkSweepResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepResponse> getGPUBenchmarkSweepAsync(UUID sweepId) {
    return getGPUBenchmarkSweepWithHttpInfoAsync(sweepId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a load sweep with its steps: each step's run, status, results and whether it met the
   * targets.
   *
   * @param sweepId ID of the sweep. (required)
   * @return ApiResponse&lt;GpuBenchmarkSweepResponse&gt;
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
  public ApiResponse<GpuBenchmarkSweepResponse> getGPUBenchmarkSweepWithHttpInfo(UUID sweepId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sweepId' is set
    if (sweepId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'sweepId' when calling getGPUBenchmarkSweep");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/sweeps/{sweep_id}"
            .replaceAll("\\{" + "sweep_id" + "\\}", apiClient.escapeString(sweepId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.getGPUBenchmarkSweep",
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
        new GenericType<GpuBenchmarkSweepResponse>() {});
  }

  /**
   * Get a GPU benchmark sweep.
   *
   * <p>See {@link #getGPUBenchmarkSweepWithHttpInfo}.
   *
   * @param sweepId ID of the sweep. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkSweepResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>>
      getGPUBenchmarkSweepWithHttpInfoAsync(UUID sweepId) {
    // Check if unstable operation is enabled
    String operationId = "getGPUBenchmarkSweep";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'sweepId' is set
    if (sweepId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'sweepId' when calling getGPUBenchmarkSweep"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/sweeps/{sweep_id}"
            .replaceAll("\\{" + "sweep_id" + "\\}", apiClient.escapeString(sweepId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.getGPUBenchmarkSweep",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkSweepResponse>() {});
  }

  /** Manage optional parameters to importGPUBenchmarkRun. */
  public static class ImportGPUBenchmarkRunOptionalParameters {
    private File file;
    private String utcOffset;

    /**
     * Set file.
     *
     * @param file The run's AIPerf summary file, <code>profile_export_aiperf.json</code>, from
     *     AIPerf 0.13 or later. Required. (optional)
     * @return ImportGPUBenchmarkRunOptionalParameters
     */
    public ImportGPUBenchmarkRunOptionalParameters file(File file) {
      this.file = file;
      return this;
    }

    /**
     * Set utcOffset.
     *
     * @param utcOffset The UTC offset of the file's <code>start_time</code> and <code>end_time
     *     </code> when they have none, from <code>-12:00</code> to <code>+14:00</code>. Times with
     *     an offset keep it. Defaults to UTC. (optional)
     * @return ImportGPUBenchmarkRunOptionalParameters
     */
    public ImportGPUBenchmarkRunOptionalParameters utcOffset(String utcOffset) {
      this.utcOffset = utcOffset;
      return this;
    }
  }

  /**
   * Import a GPU benchmark run.
   *
   * <p>See {@link #importGPUBenchmarkRunWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return GpuBenchmarkRunResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunResponse importGPUBenchmarkRun(UUID benchmarkId) throws ApiException {
    return importGPUBenchmarkRunWithHttpInfo(
            benchmarkId, new ImportGPUBenchmarkRunOptionalParameters())
        .getData();
  }

  /**
   * Import a GPU benchmark run.
   *
   * <p>See {@link #importGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture&lt;GpuBenchmarkRunResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunResponse> importGPUBenchmarkRunAsync(UUID benchmarkId) {
    return importGPUBenchmarkRunWithHttpInfoAsync(
            benchmarkId, new ImportGPUBenchmarkRunOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Import a GPU benchmark run.
   *
   * <p>See {@link #importGPUBenchmarkRunWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkRunResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunResponse importGPUBenchmarkRun(
      UUID benchmarkId, ImportGPUBenchmarkRunOptionalParameters parameters) throws ApiException {
    return importGPUBenchmarkRunWithHttpInfo(benchmarkId, parameters).getData();
  }

  /**
   * Import a GPU benchmark run.
   *
   * <p>See {@link #importGPUBenchmarkRunWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkRunResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunResponse> importGPUBenchmarkRunAsync(
      UUID benchmarkId, ImportGPUBenchmarkRunOptionalParameters parameters) {
    return importGPUBenchmarkRunWithHttpInfoAsync(benchmarkId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Import a GPU inference benchmark that you ran yourself with NVIDIA AIPerf 0.13 or later. Send
   * its summary file, <code>profile_export_aiperf.json</code>, as the multipart field <code>file
   * </code>. It can be at most 16 MiB. The run is recorded as <code>completed</code> on the
   * benchmark's current definition, with <code>source</code> set to <code>imported</code>. Its
   * <code>created_at</code> and <code>finished_at</code> are the file's <code>start_time</code> and
   * <code>end_time</code>. Imported runs have the summary's numbers only: no metrics during the
   * run, request distributions or captured deployment configuration. When the run settings match,
   * comparing an imported run with a run that was not imported reports <code>source_changed</code>,
   * because they were measured from different networks.
   *
   * <p>AIPerf writes <code>start_time</code> and <code>end_time</code> in the time zone of the
   * machine that ran it, without an offset. Send that time zone's offset, like <code>+02:00</code>,
   * as the multipart field <code>utc_offset</code>, or the times are read as UTC.
   *
   * <p>The file is refused if it is not an AIPerf summary, comes from a cancelled run, has no
   * successful request, has a negative or out-of-range value, starts before 2025, or ends in the
   * future. An organization can import the same file only once: importing it again returns 409.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkRunResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 413 </td><td> Payload Too Large </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkRunResponse> importGPUBenchmarkRunWithHttpInfo(
      UUID benchmarkId, ImportGPUBenchmarkRunOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "importGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling importGPUBenchmarkRun");
    }
    File file = parameters.file;
    String utcOffset = parameters.utcOffset;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/runs/import"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    if (file != null) {
      localVarFormParams.put("file", file);
    }
    if (utcOffset != null) {
      localVarFormParams.put("utc_offset", utcOffset);
    }

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.importGPUBenchmarkRun",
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
        new String[] {"multipart/form-data"},
        localVarPostBody,
        localVarFormParams,
        false,
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /**
   * Import a GPU benchmark run.
   *
   * <p>See {@link #importGPUBenchmarkRunWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkRunResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>>
      importGPUBenchmarkRunWithHttpInfoAsync(
          UUID benchmarkId, ImportGPUBenchmarkRunOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "importGPUBenchmarkRun";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'benchmarkId' when calling importGPUBenchmarkRun"));
      return result;
    }
    File file = parameters.file;
    String utcOffset = parameters.utcOffset;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/runs/import"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    if (file != null) {
      localVarFormParams.put("file", file);
    }

    if (utcOffset != null) {
      localVarFormParams.put("utc_offset", utcOffset);
    }

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.importGPUBenchmarkRun",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"multipart/form-data"},
        localVarPostBody,
        localVarFormParams,
        false,
        new GenericType<GpuBenchmarkRunResponse>() {});
  }

  /** Manage optional parameters to listGPUBenchmarkDatasets. */
  public static class ListGPUBenchmarkDatasetsOptionalParameters {
    private Long pageLimit;
    private Long pageOffset;

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of datasets to return, up to 200. (optional, default to 50)
     * @return ListGPUBenchmarkDatasetsOptionalParameters
     */
    public ListGPUBenchmarkDatasetsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Number of datasets to skip. (optional, default to 0)
     * @return ListGPUBenchmarkDatasetsOptionalParameters
     */
    public ListGPUBenchmarkDatasetsOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }
  }

  /**
   * List GPU benchmark datasets.
   *
   * <p>See {@link #listGPUBenchmarkDatasetsWithHttpInfo}.
   *
   * @return GpuBenchmarkDatasetsResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkDatasetsResponse listGPUBenchmarkDatasets() throws ApiException {
    return listGPUBenchmarkDatasetsWithHttpInfo(new ListGPUBenchmarkDatasetsOptionalParameters())
        .getData();
  }

  /**
   * List GPU benchmark datasets.
   *
   * <p>See {@link #listGPUBenchmarkDatasetsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;GpuBenchmarkDatasetsResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkDatasetsResponse> listGPUBenchmarkDatasetsAsync() {
    return listGPUBenchmarkDatasetsWithHttpInfoAsync(
            new ListGPUBenchmarkDatasetsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List GPU benchmark datasets.
   *
   * <p>See {@link #listGPUBenchmarkDatasetsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkDatasetsResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkDatasetsResponse listGPUBenchmarkDatasets(
      ListGPUBenchmarkDatasetsOptionalParameters parameters) throws ApiException {
    return listGPUBenchmarkDatasetsWithHttpInfo(parameters).getData();
  }

  /**
   * List GPU benchmark datasets.
   *
   * <p>See {@link #listGPUBenchmarkDatasetsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkDatasetsResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkDatasetsResponse> listGPUBenchmarkDatasetsAsync(
      ListGPUBenchmarkDatasetsOptionalParameters parameters) {
    return listGPUBenchmarkDatasetsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the organization's benchmark datasets, newest first.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkDatasetsResponse&gt;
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
  public ApiResponse<GpuBenchmarkDatasetsResponse> listGPUBenchmarkDatasetsWithHttpInfo(
      ListGPUBenchmarkDatasetsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarkDatasets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks/datasets";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.listGPUBenchmarkDatasets",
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
        new GenericType<GpuBenchmarkDatasetsResponse>() {});
  }

  /**
   * List GPU benchmark datasets.
   *
   * <p>See {@link #listGPUBenchmarkDatasetsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkDatasetsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkDatasetsResponse>>
      listGPUBenchmarkDatasetsWithHttpInfoAsync(
          ListGPUBenchmarkDatasetsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarkDatasets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks/datasets";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.listGPUBenchmarkDatasets",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetsResponse>> result =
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
        new GenericType<GpuBenchmarkDatasetsResponse>() {});
  }

  /** Manage optional parameters to listGPUBenchmarkRuns. */
  public static class ListGPUBenchmarkRunsOptionalParameters {
    private UUID filterSweepId;
    private Long pageLimit;
    private Long pageOffset;

    /**
     * Set filterSweepId.
     *
     * @param filterSweepId Only return the runs of this sweep. (optional)
     * @return ListGPUBenchmarkRunsOptionalParameters
     */
    public ListGPUBenchmarkRunsOptionalParameters filterSweepId(UUID filterSweepId) {
      this.filterSweepId = filterSweepId;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of runs to return. (optional, default to 50)
     * @return ListGPUBenchmarkRunsOptionalParameters
     */
    public ListGPUBenchmarkRunsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Number of runs to skip. (optional, default to 0)
     * @return ListGPUBenchmarkRunsOptionalParameters
     */
    public ListGPUBenchmarkRunsOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }
  }

  /**
   * List the runs of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkRunsWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return GpuBenchmarkRunsResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunsResponse listGPUBenchmarkRuns(UUID benchmarkId) throws ApiException {
    return listGPUBenchmarkRunsWithHttpInfo(
            benchmarkId, new ListGPUBenchmarkRunsOptionalParameters())
        .getData();
  }

  /**
   * List the runs of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkRunsWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture&lt;GpuBenchmarkRunsResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunsResponse> listGPUBenchmarkRunsAsync(UUID benchmarkId) {
    return listGPUBenchmarkRunsWithHttpInfoAsync(
            benchmarkId, new ListGPUBenchmarkRunsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the runs of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkRunsWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkRunsResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkRunsResponse listGPUBenchmarkRuns(
      UUID benchmarkId, ListGPUBenchmarkRunsOptionalParameters parameters) throws ApiException {
    return listGPUBenchmarkRunsWithHttpInfo(benchmarkId, parameters).getData();
  }

  /**
   * List the runs of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkRunsWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkRunsResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkRunsResponse> listGPUBenchmarkRunsAsync(
      UUID benchmarkId, ListGPUBenchmarkRunsOptionalParameters parameters) {
    return listGPUBenchmarkRunsWithHttpInfoAsync(benchmarkId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the runs of a GPU inference benchmark, newest first.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkRunsResponse&gt;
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
  public ApiResponse<GpuBenchmarkRunsResponse> listGPUBenchmarkRunsWithHttpInfo(
      UUID benchmarkId, ListGPUBenchmarkRunsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarkRuns";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling listGPUBenchmarkRuns");
    }
    UUID filterSweepId = parameters.filterSweepId;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/runs"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[sweep_id]", filterSweepId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.listGPUBenchmarkRuns",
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
        new GenericType<GpuBenchmarkRunsResponse>() {});
  }

  /**
   * List the runs of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkRunsWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkRunsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkRunsResponse>>
      listGPUBenchmarkRunsWithHttpInfoAsync(
          UUID benchmarkId, ListGPUBenchmarkRunsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarkRuns";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkRunsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'benchmarkId' when calling listGPUBenchmarkRuns"));
      return result;
    }
    UUID filterSweepId = parameters.filterSweepId;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/runs"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[sweep_id]", filterSweepId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.listGPUBenchmarkRuns",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkRunsResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkRunsResponse>() {});
  }

  /** Manage optional parameters to listGPUBenchmarks. */
  public static class ListGPUBenchmarksOptionalParameters {
    private String filterName;
    private GpuBenchmarkDeploymentSource filterDeploymentSource;
    private GpuBenchmarkDeploymentTagKey filterDeploymentTagKey;
    private String filterDeploymentName;
    private String filterDeploymentEnv;
    private String filterDeploymentNamespace;
    private String filterDeploymentDatacenter;
    private Long pageLimit;
    private Long pageOffset;

    /**
     * Set filterName.
     *
     * @param filterName Only return benchmarks whose name contains this value, case-insensitive.
     *     (optional)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters filterName(String filterName) {
      this.filterName = filterName;
      return this;
    }

    /**
     * Set filterDeploymentSource.
     *
     * @param filterDeploymentSource Only return benchmarks linked to a model deployment read from
     *     this source (<code>dynamo</code>, <code>vllm</code> or <code>sglang</code>). (optional)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters filterDeploymentSource(
        GpuBenchmarkDeploymentSource filterDeploymentSource) {
      this.filterDeploymentSource = filterDeploymentSource;
      return this;
    }

    /**
     * Set filterDeploymentTagKey.
     *
     * @param filterDeploymentTagKey Only return benchmarks linked to a model deployment named by
     *     this tag (<code>dynamo_graph_deployment</code>, <code>app</code> or <code>service</code>
     *     ). (optional)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters filterDeploymentTagKey(
        GpuBenchmarkDeploymentTagKey filterDeploymentTagKey) {
      this.filterDeploymentTagKey = filterDeploymentTagKey;
      return this;
    }

    /**
     * Set filterDeploymentName.
     *
     * @param filterDeploymentName Only return benchmarks linked to a model deployment with this
     *     name, the value of its tag. (optional)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters filterDeploymentName(String filterDeploymentName) {
      this.filterDeploymentName = filterDeploymentName;
      return this;
    }

    /**
     * Set filterDeploymentEnv.
     *
     * @param filterDeploymentEnv Only return benchmarks linked to a model deployment in this env.
     *     (optional)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters filterDeploymentEnv(String filterDeploymentEnv) {
      this.filterDeploymentEnv = filterDeploymentEnv;
      return this;
    }

    /**
     * Set filterDeploymentNamespace.
     *
     * @param filterDeploymentNamespace Only return benchmarks linked to a model deployment in this
     *     Kubernetes namespace. (optional)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters filterDeploymentNamespace(
        String filterDeploymentNamespace) {
      this.filterDeploymentNamespace = filterDeploymentNamespace;
      return this;
    }

    /**
     * Set filterDeploymentDatacenter.
     *
     * @param filterDeploymentDatacenter Only return benchmarks linked to a model deployment in this
     *     datacenter. (optional)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters filterDeploymentDatacenter(
        String filterDeploymentDatacenter) {
      this.filterDeploymentDatacenter = filterDeploymentDatacenter;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of benchmarks to return. (optional, default to 50)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Number of benchmarks to skip. (optional, default to 0)
     * @return ListGPUBenchmarksOptionalParameters
     */
    public ListGPUBenchmarksOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }
  }

  /**
   * List GPU benchmarks.
   *
   * <p>See {@link #listGPUBenchmarksWithHttpInfo}.
   *
   * @return GpuBenchmarksResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarksResponse listGPUBenchmarks() throws ApiException {
    return listGPUBenchmarksWithHttpInfo(new ListGPUBenchmarksOptionalParameters()).getData();
  }

  /**
   * List GPU benchmarks.
   *
   * <p>See {@link #listGPUBenchmarksWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;GpuBenchmarksResponse&gt;
   */
  public CompletableFuture<GpuBenchmarksResponse> listGPUBenchmarksAsync() {
    return listGPUBenchmarksWithHttpInfoAsync(new ListGPUBenchmarksOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List GPU benchmarks.
   *
   * <p>See {@link #listGPUBenchmarksWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarksResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarksResponse listGPUBenchmarks(ListGPUBenchmarksOptionalParameters parameters)
      throws ApiException {
    return listGPUBenchmarksWithHttpInfo(parameters).getData();
  }

  /**
   * List GPU benchmarks.
   *
   * <p>See {@link #listGPUBenchmarksWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarksResponse&gt;
   */
  public CompletableFuture<GpuBenchmarksResponse> listGPUBenchmarksAsync(
      ListGPUBenchmarksOptionalParameters parameters) {
    return listGPUBenchmarksWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the GPU inference benchmarks of your organization, most recently updated first.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarksResponse&gt;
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
  public ApiResponse<GpuBenchmarksResponse> listGPUBenchmarksWithHttpInfo(
      ListGPUBenchmarksOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarks";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String filterName = parameters.filterName;
    GpuBenchmarkDeploymentSource filterDeploymentSource = parameters.filterDeploymentSource;
    GpuBenchmarkDeploymentTagKey filterDeploymentTagKey = parameters.filterDeploymentTagKey;
    String filterDeploymentName = parameters.filterDeploymentName;
    String filterDeploymentEnv = parameters.filterDeploymentEnv;
    String filterDeploymentNamespace = parameters.filterDeploymentNamespace;
    String filterDeploymentDatacenter = parameters.filterDeploymentDatacenter;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.source]", filterDeploymentSource));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.tag_key]", filterDeploymentTagKey));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.name]", filterDeploymentName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.env]", filterDeploymentEnv));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.namespace]", filterDeploymentNamespace));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[deployment.datacenter]", filterDeploymentDatacenter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.listGPUBenchmarks",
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
        new GenericType<GpuBenchmarksResponse>() {});
  }

  /**
   * List GPU benchmarks.
   *
   * <p>See {@link #listGPUBenchmarksWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarksResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarksResponse>> listGPUBenchmarksWithHttpInfoAsync(
      ListGPUBenchmarksOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarks";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarksResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String filterName = parameters.filterName;
    GpuBenchmarkDeploymentSource filterDeploymentSource = parameters.filterDeploymentSource;
    GpuBenchmarkDeploymentTagKey filterDeploymentTagKey = parameters.filterDeploymentTagKey;
    String filterDeploymentName = parameters.filterDeploymentName;
    String filterDeploymentEnv = parameters.filterDeploymentEnv;
    String filterDeploymentNamespace = parameters.filterDeploymentNamespace;
    String filterDeploymentDatacenter = parameters.filterDeploymentDatacenter;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.source]", filterDeploymentSource));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.tag_key]", filterDeploymentTagKey));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.name]", filterDeploymentName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.env]", filterDeploymentEnv));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[deployment.namespace]", filterDeploymentNamespace));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[deployment.datacenter]", filterDeploymentDatacenter));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.listGPUBenchmarks",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarksResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarksResponse>() {});
  }

  /** Manage optional parameters to listGPUBenchmarkSweeps. */
  public static class ListGPUBenchmarkSweepsOptionalParameters {
    private Long pageLimit;
    private Long pageOffset;

    /**
     * Set pageLimit.
     *
     * @param pageLimit Maximum number of sweeps to return. (optional, default to 50)
     * @return ListGPUBenchmarkSweepsOptionalParameters
     */
    public ListGPUBenchmarkSweepsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Number of sweeps to skip. (optional, default to 0)
     * @return ListGPUBenchmarkSweepsOptionalParameters
     */
    public ListGPUBenchmarkSweepsOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }
  }

  /**
   * List the sweeps of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkSweepsWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return GpuBenchmarkSweepsResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepsResponse listGPUBenchmarkSweeps(UUID benchmarkId) throws ApiException {
    return listGPUBenchmarkSweepsWithHttpInfo(
            benchmarkId, new ListGPUBenchmarkSweepsOptionalParameters())
        .getData();
  }

  /**
   * List the sweeps of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkSweepsWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @return CompletableFuture&lt;GpuBenchmarkSweepsResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepsResponse> listGPUBenchmarkSweepsAsync(
      UUID benchmarkId) {
    return listGPUBenchmarkSweepsWithHttpInfoAsync(
            benchmarkId, new ListGPUBenchmarkSweepsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the sweeps of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkSweepsWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return GpuBenchmarkSweepsResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkSweepsResponse listGPUBenchmarkSweeps(
      UUID benchmarkId, ListGPUBenchmarkSweepsOptionalParameters parameters) throws ApiException {
    return listGPUBenchmarkSweepsWithHttpInfo(benchmarkId, parameters).getData();
  }

  /**
   * List the sweeps of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkSweepsWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GpuBenchmarkSweepsResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkSweepsResponse> listGPUBenchmarkSweepsAsync(
      UUID benchmarkId, ListGPUBenchmarkSweepsOptionalParameters parameters) {
    return listGPUBenchmarkSweepsWithHttpInfoAsync(benchmarkId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the load sweeps of a GPU inference benchmark, newest first, without their steps.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GpuBenchmarkSweepsResponse&gt;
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
  public ApiResponse<GpuBenchmarkSweepsResponse> listGPUBenchmarkSweepsWithHttpInfo(
      UUID benchmarkId, ListGPUBenchmarkSweepsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarkSweeps";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling listGPUBenchmarkSweeps");
    }
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/sweeps"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.listGPUBenchmarkSweeps",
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
        new GenericType<GpuBenchmarkSweepsResponse>() {});
  }

  /**
   * List the sweeps of a GPU benchmark.
   *
   * <p>See {@link #listGPUBenchmarkSweepsWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkSweepsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkSweepsResponse>>
      listGPUBenchmarkSweepsWithHttpInfoAsync(
          UUID benchmarkId, ListGPUBenchmarkSweepsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listGPUBenchmarkSweeps";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepsResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'benchmarkId' when calling listGPUBenchmarkSweeps"));
      return result;
    }
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}/sweeps"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.listGPUBenchmarkSweeps",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkSweepsResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkSweepsResponse>() {});
  }

  /**
   * Test the connection to an endpoint.
   *
   * <p>See {@link #testGPUBenchmarkConnectionWithHttpInfo}.
   *
   * @param body (required)
   * @return GpuBenchmarkConnectionTestResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkConnectionTestResponse testGPUBenchmarkConnection(
      GpuBenchmarkConnectionTestRequest body) throws ApiException {
    return testGPUBenchmarkConnectionWithHttpInfo(body).getData();
  }

  /**
   * Test the connection to an endpoint.
   *
   * <p>See {@link #testGPUBenchmarkConnectionWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;GpuBenchmarkConnectionTestResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkConnectionTestResponse> testGPUBenchmarkConnectionAsync(
      GpuBenchmarkConnectionTestRequest body) {
    return testGPUBenchmarkConnectionWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Send one short chat completion to an endpoint, as a benchmark would define it, and report what
   * came back: status, latency, output tokens and whether <code>/v1/models</code> lists the model.
   * A failed request is a 200 with <code>ok</code> false. The test is sent from Datadog, whatever
   * the location.
   *
   * @param body (required)
   * @return ApiResponse&lt;GpuBenchmarkConnectionTestResponse&gt;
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
  public ApiResponse<GpuBenchmarkConnectionTestResponse> testGPUBenchmarkConnectionWithHttpInfo(
      GpuBenchmarkConnectionTestRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "testGPUBenchmarkConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling testGPUBenchmarkConnection");
    }
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks/test-connection";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.testGPUBenchmarkConnection",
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
        new GenericType<GpuBenchmarkConnectionTestResponse>() {});
  }

  /**
   * Test the connection to an endpoint.
   *
   * <p>See {@link #testGPUBenchmarkConnectionWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkConnectionTestResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkConnectionTestResponse>>
      testGPUBenchmarkConnectionWithHttpInfoAsync(GpuBenchmarkConnectionTestRequest body) {
    // Check if unstable operation is enabled
    String operationId = "testGPUBenchmarkConnection";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkConnectionTestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkConnectionTestResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling testGPUBenchmarkConnection"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/gpu/benchmarks/test-connection";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.testGPUBenchmarkConnection",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkConnectionTestResponse>> result =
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
        new GenericType<GpuBenchmarkConnectionTestResponse>() {});
  }

  /**
   * Update a GPU benchmark.
   *
   * <p>See {@link #updateGPUBenchmarkWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @return GpuBenchmarkResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkResponse updateGPUBenchmark(UUID benchmarkId, GpuBenchmarkUpdateRequest body)
      throws ApiException {
    return updateGPUBenchmarkWithHttpInfo(benchmarkId, body).getData();
  }

  /**
   * Update a GPU benchmark.
   *
   * <p>See {@link #updateGPUBenchmarkWithHttpInfoAsync}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @return CompletableFuture&lt;GpuBenchmarkResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkResponse> updateGPUBenchmarkAsync(
      UUID benchmarkId, GpuBenchmarkUpdateRequest body) {
    return updateGPUBenchmarkWithHttpInfoAsync(benchmarkId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a GPU inference benchmark. Omitted fields are left unchanged. Changing the endpoint, the
   * location or the workload increments <code>definition_version</code>.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @return ApiResponse&lt;GpuBenchmarkResponse&gt;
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
  public ApiResponse<GpuBenchmarkResponse> updateGPUBenchmarkWithHttpInfo(
      UUID benchmarkId, GpuBenchmarkUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'benchmarkId' when calling updateGPUBenchmark");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateGPUBenchmark");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.updateGPUBenchmark",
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
        new GenericType<GpuBenchmarkResponse>() {});
  }

  /**
   * Update a GPU benchmark.
   *
   * <p>See {@link #updateGPUBenchmarkWithHttpInfo}.
   *
   * @param benchmarkId ID of the benchmark. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkResponse>> updateGPUBenchmarkWithHttpInfoAsync(
      UUID benchmarkId, GpuBenchmarkUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateGPUBenchmark";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'benchmarkId' is set
    if (benchmarkId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'benchmarkId' when calling updateGPUBenchmark"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateGPUBenchmark"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/{benchmark_id}"
            .replaceAll(
                "\\{" + "benchmark_id" + "\\}", apiClient.escapeString(benchmarkId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.updateGPUBenchmark",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkResponse>> result = new CompletableFuture<>();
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
        new GenericType<GpuBenchmarkResponse>() {});
  }

  /**
   * Upload a GPU benchmark dataset part.
   *
   * <p>See {@link #uploadGPUBenchmarkDatasetPartWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @param part The part number, from 1 to 16. (required)
   * @param file The part, as JSONL records, optionally gzipped, ending with a newline. (required)
   * @return GpuBenchmarkDatasetPartResponse
   * @throws ApiException if fails to make API call
   */
  public GpuBenchmarkDatasetPartResponse uploadGPUBenchmarkDatasetPart(
      UUID datasetId, Long part, File file) throws ApiException {
    return uploadGPUBenchmarkDatasetPartWithHttpInfo(datasetId, part, file).getData();
  }

  /**
   * Upload a GPU benchmark dataset part.
   *
   * <p>See {@link #uploadGPUBenchmarkDatasetPartWithHttpInfoAsync}.
   *
   * @param datasetId The dataset ID. (required)
   * @param part The part number, from 1 to 16. (required)
   * @param file The part, as JSONL records, optionally gzipped, ending with a newline. (required)
   * @return CompletableFuture&lt;GpuBenchmarkDatasetPartResponse&gt;
   */
  public CompletableFuture<GpuBenchmarkDatasetPartResponse> uploadGPUBenchmarkDatasetPartAsync(
      UUID datasetId, Long part, File file) {
    return uploadGPUBenchmarkDatasetPartWithHttpInfoAsync(datasetId, part, file)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Upload one part of a dataset whose status is <code>uploading</code>, as the multipart field
   * <code>file</code>. The part holds JSONL records, optionally gzipped, and ends with a newline.
   * It can be at most 64 MiB as sent and 512 MiB decompressed. Datadog checks every record against
   * the dataset's format. Sending a part again replaces it. A dataset in a cluster has no parts, so
   * the request returns 409 for it.
   *
   * @param datasetId The dataset ID. (required)
   * @param part The part number, from 1 to 16. (required)
   * @param file The part, as JSONL records, optionally gzipped, ending with a newline. (required)
   * @return ApiResponse&lt;GpuBenchmarkDatasetPartResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Conflict </td><td>  -  </td></tr>
   *       <tr><td> 413 </td><td> Payload Too Large </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GpuBenchmarkDatasetPartResponse> uploadGPUBenchmarkDatasetPartWithHttpInfo(
      UUID datasetId, Long part, File file) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "uploadGPUBenchmarkDatasetPart";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'datasetId' when calling uploadGPUBenchmarkDatasetPart");
    }

    // verify the required parameter 'part' is set
    if (part == null) {
      throw new ApiException(
          400, "Missing the required parameter 'part' when calling uploadGPUBenchmarkDatasetPart");
    }

    // verify the required parameter 'file' is set
    if (file == null) {
      throw new ApiException(
          400, "Missing the required parameter 'file' when calling uploadGPUBenchmarkDatasetPart");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}/parts/{part}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()))
            .replaceAll("\\{" + "part" + "\\}", apiClient.escapeString(part.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    if (file != null) {
      localVarFormParams.put("file", file);
    }

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.GpuBenchmarksApi.uploadGPUBenchmarkDatasetPart",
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
        new String[] {"multipart/form-data"},
        localVarPostBody,
        localVarFormParams,
        false,
        new GenericType<GpuBenchmarkDatasetPartResponse>() {});
  }

  /**
   * Upload a GPU benchmark dataset part.
   *
   * <p>See {@link #uploadGPUBenchmarkDatasetPartWithHttpInfo}.
   *
   * @param datasetId The dataset ID. (required)
   * @param part The part number, from 1 to 16. (required)
   * @param file The part, as JSONL records, optionally gzipped, ending with a newline. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;GpuBenchmarkDatasetPartResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GpuBenchmarkDatasetPartResponse>>
      uploadGPUBenchmarkDatasetPartWithHttpInfoAsync(UUID datasetId, Long part, File file) {
    // Check if unstable operation is enabled
    String operationId = "uploadGPUBenchmarkDatasetPart";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetPartResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'datasetId' is set
    if (datasetId == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetPartResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'datasetId' when calling"
                  + " uploadGPUBenchmarkDatasetPart"));
      return result;
    }

    // verify the required parameter 'part' is set
    if (part == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetPartResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'part' when calling uploadGPUBenchmarkDatasetPart"));
      return result;
    }

    // verify the required parameter 'file' is set
    if (file == null) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetPartResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'file' when calling uploadGPUBenchmarkDatasetPart"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/gpu/benchmarks/datasets/{dataset_id}/parts/{part}"
            .replaceAll("\\{" + "dataset_id" + "\\}", apiClient.escapeString(datasetId.toString()))
            .replaceAll("\\{" + "part" + "\\}", apiClient.escapeString(part.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    if (file != null) {
      localVarFormParams.put("file", file);
    }

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.GpuBenchmarksApi.uploadGPUBenchmarkDatasetPart",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GpuBenchmarkDatasetPartResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(ex);
      return result;
    }
    return apiClient.invokeAPIAsync(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {"multipart/form-data"},
        localVarPostBody,
        localVarFormParams,
        false,
        new GenericType<GpuBenchmarkDatasetPartResponse>() {});
  }
}
