package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.RestrictionPolicyResponse;
import com.datadog.api.client.v2.model.RestrictionPolicyUpdateRequest;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RestrictionPoliciesApi {
  private ApiClient apiClient;

  public RestrictionPoliciesApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public RestrictionPoliciesApi(ApiClient apiClient) {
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
   * Delete a restriction policy.
   *
   * <p>See {@link #deleteRestrictionPolicyWithHttpInfo}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteRestrictionPolicy(String resourceId) throws ApiException {
    deleteRestrictionPolicyWithHttpInfo(resourceId);
  }

  /**
   * Delete a restriction policy.
   *
   * <p>See {@link #deleteRestrictionPolicyWithHttpInfoAsync}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteRestrictionPolicyAsync(String resourceId) {
    return deleteRestrictionPolicyWithHttpInfoAsync(resourceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deletes the restriction policy associated with a specified resource. For AI Gateway provider,
   * route, capture override, budget, rate limit, and guardrail binding policies, requires <code>
   * ai_gateway_config_write</code> and standard restriction-policy authorization. Deleting a
   * provider, route, capture override, budget, rate limit, or guardrail binding policy restores
   * normal unrestricted defaults.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteRestrictionPolicyWithHttpInfo(String resourceId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'resourceId' when calling deleteRestrictionPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/restriction_policy/{resource_id}"
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.RestrictionPoliciesApi.deleteRestrictionPolicy",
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
   * Delete a restriction policy.
   *
   * <p>See {@link #deleteRestrictionPolicyWithHttpInfo}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteRestrictionPolicyWithHttpInfoAsync(
      String resourceId) {
    Object localVarPostBody = null;

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceId' when calling deleteRestrictionPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/restriction_policy/{resource_id}"
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.RestrictionPoliciesApi.deleteRestrictionPolicy",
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
   * Get a restriction policy.
   *
   * <p>See {@link #getRestrictionPolicyWithHttpInfo}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @return RestrictionPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public RestrictionPolicyResponse getRestrictionPolicy(String resourceId) throws ApiException {
    return getRestrictionPolicyWithHttpInfo(resourceId).getData();
  }

  /**
   * Get a restriction policy.
   *
   * <p>See {@link #getRestrictionPolicyWithHttpInfoAsync}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @return CompletableFuture&lt;RestrictionPolicyResponse&gt;
   */
  public CompletableFuture<RestrictionPolicyResponse> getRestrictionPolicyAsync(String resourceId) {
    return getRestrictionPolicyWithHttpInfoAsync(resourceId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieves the restriction policy associated with a specified resource. For AI Gateway provider,
   * route, capture override, budget, rate limit, and guardrail binding policies, requires <code>
   * ai_gateway_config_read</code>.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @return ApiResponse&lt;RestrictionPolicyResponse&gt;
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
  public ApiResponse<RestrictionPolicyResponse> getRestrictionPolicyWithHttpInfo(String resourceId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'resourceId' when calling getRestrictionPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/restriction_policy/{resource_id}"
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.RestrictionPoliciesApi.getRestrictionPolicy",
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
        new GenericType<RestrictionPolicyResponse>() {});
  }

  /**
   * Get a restriction policy.
   *
   * <p>See {@link #getRestrictionPolicyWithHttpInfo}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @return CompletableFuture&lt;ApiResponse&lt;RestrictionPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RestrictionPolicyResponse>>
      getRestrictionPolicyWithHttpInfoAsync(String resourceId) {
    Object localVarPostBody = null;

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      CompletableFuture<ApiResponse<RestrictionPolicyResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceId' when calling getRestrictionPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/restriction_policy/{resource_id}"
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.RestrictionPoliciesApi.getRestrictionPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RestrictionPolicyResponse>> result = new CompletableFuture<>();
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
        new GenericType<RestrictionPolicyResponse>() {});
  }

  /** Manage optional parameters to updateRestrictionPolicy. */
  public static class UpdateRestrictionPolicyOptionalParameters {
    private Boolean allowSelfLockout;

    /**
     * Set allowSelfLockout.
     *
     * @param allowSelfLockout Allows admins (users with the <code>user_access_manage</code>
     *     permission) to remove their own access from the resource if set to <code>true</code>. By
     *     default, this is set to <code>false</code>, preventing admins from locking themselves
     *     out. (optional)
     * @return UpdateRestrictionPolicyOptionalParameters
     */
    public UpdateRestrictionPolicyOptionalParameters allowSelfLockout(Boolean allowSelfLockout) {
      this.allowSelfLockout = allowSelfLockout;
      return this;
    }
  }

  /**
   * Update a restriction policy.
   *
   * <p>See {@link #updateRestrictionPolicyWithHttpInfo}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @param body Restriction policy payload (required)
   * @return RestrictionPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public RestrictionPolicyResponse updateRestrictionPolicy(
      String resourceId, RestrictionPolicyUpdateRequest body) throws ApiException {
    return updateRestrictionPolicyWithHttpInfo(
            resourceId, body, new UpdateRestrictionPolicyOptionalParameters())
        .getData();
  }

  /**
   * Update a restriction policy.
   *
   * <p>See {@link #updateRestrictionPolicyWithHttpInfoAsync}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @param body Restriction policy payload (required)
   * @return CompletableFuture&lt;RestrictionPolicyResponse&gt;
   */
  public CompletableFuture<RestrictionPolicyResponse> updateRestrictionPolicyAsync(
      String resourceId, RestrictionPolicyUpdateRequest body) {
    return updateRestrictionPolicyWithHttpInfoAsync(
            resourceId, body, new UpdateRestrictionPolicyOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a restriction policy.
   *
   * <p>See {@link #updateRestrictionPolicyWithHttpInfo}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @param body Restriction policy payload (required)
   * @param parameters Optional parameters for the request.
   * @return RestrictionPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public RestrictionPolicyResponse updateRestrictionPolicy(
      String resourceId,
      RestrictionPolicyUpdateRequest body,
      UpdateRestrictionPolicyOptionalParameters parameters)
      throws ApiException {
    return updateRestrictionPolicyWithHttpInfo(resourceId, body, parameters).getData();
  }

  /**
   * Update a restriction policy.
   *
   * <p>See {@link #updateRestrictionPolicyWithHttpInfoAsync}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @param body Restriction policy payload (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;RestrictionPolicyResponse&gt;
   */
  public CompletableFuture<RestrictionPolicyResponse> updateRestrictionPolicyAsync(
      String resourceId,
      RestrictionPolicyUpdateRequest body,
      UpdateRestrictionPolicyOptionalParameters parameters) {
    return updateRestrictionPolicyWithHttpInfoAsync(resourceId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Updates the restriction policy associated with a resource.
   *
   * <h3>Supported resources</h3>
   *
   * <p>Restriction policies can be applied to the following resources: - AI Gateway Providers:
   * <code>ai-gateway-provider</code> - AI Gateway Routes: <code>ai-gateway-route</code> - AI
   * Gateway Capture Overrides: <code>ai-gateway-capture-override</code> - AI Gateway Budgets:
   * <code>ai-gateway-budget</code> - AI Gateway Rate Limits: <code>ai-gateway-rate-limit</code> -
   * AI Gateway Guardrail Bindings: <code>ai-gateway-guardrail-binding</code> - Dashboards: <code>
   * dashboard</code> - Integration Services: <code>integration-service</code> - Integration
   * Webhooks: <code>integration-webhook</code> - Notebooks: <code>notebook</code> - Powerpacks:
   * <code>powerpack</code> - Reference Tables: <code>reference-table</code> - Security Rules:
   * <code>security-rule</code> - Service Level Objectives: <code>slo</code> - Synthetic Global
   * Variables: <code>synthetics-global-variable</code> - Synthetic Tests: <code>synthetics-test
   * </code> - Synthetic Private Locations: <code>synthetics-private-location</code> - Synthetic
   * Downtimes: <code>synthetics-downtime</code> - Monitors: <code>monitor</code> - Workflows:
   * <code>workflow</code> - App Builder Apps: <code>app-builder-app</code> - Connections: <code>
   * connection</code> - Connection Groups: <code>connection-group</code> - RUM Applications: <code>
   * rum-application</code> - Cross Org Connections: <code>cross-org-connection</code> -
   * Spreadsheets: <code>spreadsheet</code> - On-Call Schedules: <code>on-call-schedule</code> -
   * On-Call Escalation Policies: <code>on-call-escalation-policy</code> - On-Call Team Routing
   * Rules: <code>on-call-team-routing-rules</code> - Logs Pipelines: <code>logs-pipeline</code> -
   * Case Management Projects: <code>case-management-project</code> - Monitor Notification Rules:
   * <code>monitor-notification-rule</code> - Status Pages: <code>status-page</code> - Feature
   * Flags: <code>feature-flag</code> - Feature Flag Environments: <code>feature-flag-environment
   * </code> - Fleet Automation Scopes: <code>fleet-scope</code> - Network Path Configs: <code>
   * network-path-config</code>
   *
   * <p>AI Gateway provider policies control configuration and inherited model/catalog/pricing
   * visibility. Route policies control route configuration and identifying nested references. Rate
   * limit policies use the rate limit UUID as the resource ID. Viewers can read the rate limit and
   * its counters. Editors can also update or archive it. Rate limits apply to matching inference
   * traffic regardless of management access. Guardrail binding policies use the stable binding ID
   * as the resource ID and control access to individual bindings. Binding editors can change
   * enforcement settings even if the attached route or AI Guard policy is restricted. Capture
   * override policies control who can view and edit override configuration. Hidden overrides remain
   * effective for traffic. Budget policies control management visibility and mutations, including
   * inherited current-period and instance actions. Hidden budgets still limit requests and
   * contribute to complete organization spend. Archiving retains their restriction policies. The
   * editor relation includes View. Providers, routes, capture overrides, budgets, rate limits, and
   * guardrail bindings have no Run relation; restriction policies don't affect inference. Reading
   * provider, route, capture override, budget, rate limit, or guardrail binding policies requires
   * <code>ai_gateway_config_read</code>. Updating or deleting them requires <code>
   * ai_gateway_config_write</code> and follows standard restriction-policy authorization, including
   * administrator recovery and self-lockout checks. Providers, routes, capture overrides, budgets,
   * rate limits, and guardrail bindings without a restriction policy retain the normal unrestricted
   * defaults.
   *
   * <h3>Supported relations for resources</h3>
   *
   * <p>Resource Type | Supported Relations ----------------------------|--------------------------
   * AI Gateway Providers | <code>viewer</code>, <code>editor</code> AI Gateway Routes | <code>
   * viewer</code>, <code>editor</code> AI Gateway Capture Overrides | <code>viewer</code>, <code>
   * editor</code> AI Gateway Budgets | <code>viewer</code>, <code>editor</code> AI Gateway Rate
   * Limits | <code>viewer</code>, <code>editor</code> AI Gateway Guardrail Bindings | <code>viewer
   * </code>, <code>editor</code> Dashboards | <code>viewer</code>, <code>editor</code> Integration
   * Services | <code>viewer</code>, <code>editor</code> Integration Webhooks | <code>viewer</code>,
   * <code>editor</code> Notebooks | <code>viewer</code>, <code>editor</code> Powerpacks | <code>
   * viewer</code>, <code>editor</code> Security Rules | <code>viewer</code>, <code>editor</code>
   * Service Level Objectives | <code>viewer</code>, <code>editor</code> Synthetic Global Variables
   * | <code>viewer</code>, <code>editor</code> Synthetic Tests | <code>viewer</code>, <code>editor
   * </code> Synthetic Private Locations | <code>viewer</code>, <code>editor</code> Synthetic
   * Downtimes | <code>viewer</code>, <code>editor</code> Monitors | <code>viewer</code>, <code>
   * editor</code> Reference Tables | <code>viewer</code>, <code>editor</code> Workflows | <code>
   * viewer</code>, <code>runner</code>, <code>editor</code> App Builder Apps | <code>viewer</code>,
   * <code>editor</code> Connections | <code>viewer</code>, <code>resolver</code>, <code>editor
   * </code> Connection Groups | <code>viewer</code>, <code>editor</code> RUM Application | <code>
   * viewer</code>, <code>editor</code> Cross Org Connections | <code>viewer</code>, <code>editor
   * </code> Spreadsheets | <code>viewer</code>, <code>editor</code> On-Call Schedules | <code>
   * viewer</code>, <code>overrider</code>, <code>editor</code> On-Call Escalation Policies | <code>
   * viewer</code>, <code>editor</code> On-Call Team Routing Rules | <code>viewer</code>, <code>
   * editor</code> Logs Pipelines | <code>viewer</code>, <code>processors_editor</code>, <code>
   * editor</code> Case Management Projects | <code>viewer</code>, <code>contributor</code>, <code>
   * manager</code> Monitor Notification Rules | <code>viewer</code>, <code>editor</code> Status
   * Pages | <code>viewer</code>, <code>responder</code>, <code>manager</code> Feature Flags |
   * <code>viewer</code>, <code>contributor</code>, <code>editor</code> Feature Flag Environments |
   * <code>viewer</code>, <code>contributor</code>, <code>editor</code> Fleet Automation Scopes |
   * <code>viewer</code>, <code>editor</code> Network Path Configs | <code>viewer</code>, <code>
   * editor</code>
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @param body Restriction policy payload (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;RestrictionPolicyResponse&gt;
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
  public ApiResponse<RestrictionPolicyResponse> updateRestrictionPolicyWithHttpInfo(
      String resourceId,
      RestrictionPolicyUpdateRequest body,
      UpdateRestrictionPolicyOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'resourceId' when calling updateRestrictionPolicy");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateRestrictionPolicy");
    }
    Boolean allowSelfLockout = parameters.allowSelfLockout;
    // create path and map variables
    String localVarPath =
        "/api/v2/restriction_policy/{resource_id}"
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "allow_self_lockout", allowSelfLockout));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.RestrictionPoliciesApi.updateRestrictionPolicy",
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
        new GenericType<RestrictionPolicyResponse>() {});
  }

  /**
   * Update a restriction policy.
   *
   * <p>See {@link #updateRestrictionPolicyWithHttpInfo}.
   *
   * @param resourceId Identifier, formatted as <code>type:id</code>. Supported types: <code>
   *     ai-gateway-provider</code>, <code>ai-gateway-route</code>, <code>
   *     ai-gateway-capture-override</code>, <code>ai-gateway-budget</code>, <code>
   *     ai-gateway-rate-limit</code>, <code>ai-gateway-guardrail-binding</code>, <code>dashboard
   *     </code>, <code>integration-service</code>, <code>integration-webhook</code>, <code>notebook
   *     </code>, <code>powerpack</code>, <code>reference-table</code>, <code>security-rule</code>,
   *     <code>slo</code>, <code>synthetics-global-variable</code>, <code>synthetics-test</code>,
   *     <code>synthetics-private-location</code>, <code>synthetics-downtime</code>, <code>monitor
   *     </code>, <code>workflow</code>, <code>app-builder-app</code>, <code>connection</code>,
   *     <code>connection-group</code>, <code>rum-application</code>, <code>cross-org-connection
   *     </code>, <code>spreadsheet</code>, <code>on-call-schedule</code>, <code>
   *     on-call-escalation-policy</code>, <code>on-call-team-routing-rules</code>, <code>
   *     logs-pipeline</code>, <code>case-management-project</code>, <code>monitor-notification-rule
   *     </code>, <code>status-page</code>, <code>feature-flag</code>, <code>
   *     feature-flag-environment</code>, <code>fleet-scope</code>, <code>network-path-config</code>
   *     . (required)
   * @param body Restriction policy payload (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;RestrictionPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<RestrictionPolicyResponse>>
      updateRestrictionPolicyWithHttpInfoAsync(
          String resourceId,
          RestrictionPolicyUpdateRequest body,
          UpdateRestrictionPolicyOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'resourceId' is set
    if (resourceId == null) {
      CompletableFuture<ApiResponse<RestrictionPolicyResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'resourceId' when calling updateRestrictionPolicy"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<RestrictionPolicyResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateRestrictionPolicy"));
      return result;
    }
    Boolean allowSelfLockout = parameters.allowSelfLockout;
    // create path and map variables
    String localVarPath =
        "/api/v2/restriction_policy/{resource_id}"
            .replaceAll(
                "\\{" + "resource_id" + "\\}", apiClient.escapeString(resourceId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "allow_self_lockout", allowSelfLockout));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.RestrictionPoliciesApi.updateRestrictionPolicy",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<RestrictionPolicyResponse>> result = new CompletableFuture<>();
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
        new GenericType<RestrictionPolicyResponse>() {});
  }
}
