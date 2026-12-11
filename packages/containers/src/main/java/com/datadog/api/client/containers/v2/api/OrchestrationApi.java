package com.datadog.api.client.containers.v2.api;

import com.datadog.api.client.containers.v2.model.ClusterAutoscalingRecommendationsResponse;
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OrchestrationApi {
  private ApiClient apiClient;

  public OrchestrationApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public OrchestrationApi(ApiClient apiClient) {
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

  /** Manage optional parameters to getClusterAutoscalingPeriodicRecommendations. */
  public static class GetClusterAutoscalingPeriodicRecommendationsOptionalParameters {
    private String filterClusterId;

    /**
     * Set filterClusterId.
     *
     * @param filterClusterId Specify as <code>?filter[cluster_id]=&lt;cluster-id&gt;</code> to
     *     disambiguate clusters that share a name. (optional)
     * @return GetClusterAutoscalingPeriodicRecommendationsOptionalParameters
     */
    public GetClusterAutoscalingPeriodicRecommendationsOptionalParameters filterClusterId(
        String filterClusterId) {
      this.filterClusterId = filterClusterId;
      return this;
    }
  }

  /**
   * Get periodic cluster autoscaling recommendations.
   *
   * <p>See {@link #getClusterAutoscalingPeriodicRecommendationsWithHttpInfo}.
   *
   * @param clusterName The Kubernetes cluster name. (required)
   * @return ClusterAutoscalingRecommendationsResponse
   * @throws ApiException if fails to make API call
   */
  public ClusterAutoscalingRecommendationsResponse getClusterAutoscalingPeriodicRecommendations(
      String clusterName) throws ApiException {
    return getClusterAutoscalingPeriodicRecommendationsWithHttpInfo(
            clusterName, new GetClusterAutoscalingPeriodicRecommendationsOptionalParameters())
        .getData();
  }

  /**
   * Get periodic cluster autoscaling recommendations.
   *
   * <p>See {@link #getClusterAutoscalingPeriodicRecommendationsWithHttpInfoAsync}.
   *
   * @param clusterName The Kubernetes cluster name. (required)
   * @return CompletableFuture&lt;ClusterAutoscalingRecommendationsResponse&gt;
   */
  public CompletableFuture<ClusterAutoscalingRecommendationsResponse>
      getClusterAutoscalingPeriodicRecommendationsAsync(String clusterName) {
    return getClusterAutoscalingPeriodicRecommendationsWithHttpInfoAsync(
            clusterName, new GetClusterAutoscalingPeriodicRecommendationsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get periodic cluster autoscaling recommendations.
   *
   * <p>See {@link #getClusterAutoscalingPeriodicRecommendationsWithHttpInfo}.
   *
   * @param clusterName The Kubernetes cluster name. (required)
   * @param parameters Optional parameters for the request.
   * @return ClusterAutoscalingRecommendationsResponse
   * @throws ApiException if fails to make API call
   */
  public ClusterAutoscalingRecommendationsResponse getClusterAutoscalingPeriodicRecommendations(
      String clusterName, GetClusterAutoscalingPeriodicRecommendationsOptionalParameters parameters)
      throws ApiException {
    return getClusterAutoscalingPeriodicRecommendationsWithHttpInfo(clusterName, parameters)
        .getData();
  }

  /**
   * Get periodic cluster autoscaling recommendations.
   *
   * <p>See {@link #getClusterAutoscalingPeriodicRecommendationsWithHttpInfoAsync}.
   *
   * @param clusterName The Kubernetes cluster name. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ClusterAutoscalingRecommendationsResponse&gt;
   */
  public CompletableFuture<ClusterAutoscalingRecommendationsResponse>
      getClusterAutoscalingPeriodicRecommendationsAsync(
          String clusterName,
          GetClusterAutoscalingPeriodicRecommendationsOptionalParameters parameters) {
    return getClusterAutoscalingPeriodicRecommendationsWithHttpInfoAsync(clusterName, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns the latest periodic instance type recommendations for a Kubernetes cluster. If more
   * than one visible cluster has the requested name, the request returns a conflict response
   * listing the candidate cluster IDs. Repeat the request with the desired cluster's ID in the
   * <code>filter[cluster_id]</code> query parameter. A cluster that is not visible to the caller
   * returns an empty data array.
   *
   * @param clusterName The Kubernetes cluster name. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ClusterAutoscalingRecommendationsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> The latest recommendations, or an empty data array for a cluster that is not visible. </td><td>  -  </td></tr>
   *       <tr><td> 401 </td><td> Authentication credentials are missing or invalid. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> The caller is not allowed to read cluster autoscaling recommendations. </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> The cluster is unsupported or does not have a recommendation yet. </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> More than one visible cluster has the requested name. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests. </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ClusterAutoscalingRecommendationsResponse>
      getClusterAutoscalingPeriodicRecommendationsWithHttpInfo(
          String clusterName,
          GetClusterAutoscalingPeriodicRecommendationsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getClusterAutoscalingPeriodicRecommendations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'clusterName' is set
    if (clusterName == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'clusterName' when calling"
              + " getClusterAutoscalingPeriodicRecommendations");
    }
    String filterClusterId = parameters.filterClusterId;
    // create path and map variables
    String localVarPath =
        "/api/v2/kubernetes/autoscaling/clusters/{cluster_name}/recommendations/periodic"
            .replaceAll(
                "\\{" + "cluster_name" + "\\}", apiClient.escapeString(clusterName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cluster_id]", filterClusterId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "containers",
            com.datadog.api.client.containers.Version.VERSION,
            "v2.OrchestrationApi.getClusterAutoscalingPeriodicRecommendations",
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
        new GenericType<ClusterAutoscalingRecommendationsResponse>() {});
  }

  /**
   * Get periodic cluster autoscaling recommendations.
   *
   * <p>See {@link #getClusterAutoscalingPeriodicRecommendationsWithHttpInfo}.
   *
   * @param clusterName The Kubernetes cluster name. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ClusterAutoscalingRecommendationsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ClusterAutoscalingRecommendationsResponse>>
      getClusterAutoscalingPeriodicRecommendationsWithHttpInfoAsync(
          String clusterName,
          GetClusterAutoscalingPeriodicRecommendationsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "getClusterAutoscalingPeriodicRecommendations";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ClusterAutoscalingRecommendationsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'clusterName' is set
    if (clusterName == null) {
      CompletableFuture<ApiResponse<ClusterAutoscalingRecommendationsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'clusterName' when calling"
                  + " getClusterAutoscalingPeriodicRecommendations"));
      return result;
    }
    String filterClusterId = parameters.filterClusterId;
    // create path and map variables
    String localVarPath =
        "/api/v2/kubernetes/autoscaling/clusters/{cluster_name}/recommendations/periodic"
            .replaceAll(
                "\\{" + "cluster_name" + "\\}", apiClient.escapeString(clusterName.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cluster_id]", filterClusterId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "containers",
              com.datadog.api.client.containers.Version.VERSION,
              "v2.OrchestrationApi.getClusterAutoscalingPeriodicRecommendations",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ClusterAutoscalingRecommendationsResponse>> result =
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
        new GenericType<ClusterAutoscalingRecommendationsResponse>() {});
  }
}
