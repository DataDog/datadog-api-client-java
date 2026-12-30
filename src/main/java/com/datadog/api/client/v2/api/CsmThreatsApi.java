package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.CSMThreatsAgentEvent;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsQueryPageOptions;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsResponse;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsSearchRequest;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentPoliciesListResponse;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentPolicyCreateRequest;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentPolicyResponse;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentPolicyUpdateRequest;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentRuleCreateRequest;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentRuleResponse;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentRuleUpdateRequest;
import com.datadog.api.client.v2.model.CloudWorkloadSecurityAgentRulesListResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CsmThreatsApi {
  private ApiClient apiClient;

  public CsmThreatsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public CsmThreatsApi(ApiClient apiClient) {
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
   * Create a Workload Protection policy.
   *
   * <p>See {@link #createCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param body The definition of the new Agent policy (required)
   * @return CloudWorkloadSecurityAgentPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentPolicyResponse createCSMThreatsAgentPolicy(
      CloudWorkloadSecurityAgentPolicyCreateRequest body) throws ApiException {
    return createCSMThreatsAgentPolicyWithHttpInfo(body).getData();
  }

  /**
   * Create a Workload Protection policy.
   *
   * <p>See {@link #createCSMThreatsAgentPolicyWithHttpInfoAsync}.
   *
   * @param body The definition of the new Agent policy (required)
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentPolicyResponse>
      createCSMThreatsAgentPolicyAsync(CloudWorkloadSecurityAgentPolicyCreateRequest body) {
    return createCSMThreatsAgentPolicyWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new Workload Protection policy with the given parameters.
   *
   * <p>The policy name must be unique: a name already used by another policy returns a <code>400
   * </code> error. A <code>409</code> error means the policies were changed by another request at
   * the same time; retry the request.
   *
   * @param body The definition of the new Agent policy (required)
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>
      createCSMThreatsAgentPolicyWithHttpInfo(CloudWorkloadSecurityAgentPolicyCreateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createCSMThreatsAgentPolicy");
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/policy";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.createCSMThreatsAgentPolicy",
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
        new GenericType<CloudWorkloadSecurityAgentPolicyResponse>() {});
  }

  /**
   * Create a Workload Protection policy.
   *
   * <p>See {@link #createCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param body The definition of the new Agent policy (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>>
      createCSMThreatsAgentPolicyWithHttpInfoAsync(
          CloudWorkloadSecurityAgentPolicyCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createCSMThreatsAgentPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/policy";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.createCSMThreatsAgentPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentPolicyResponse>() {});
  }

  /**
   * Create a Workload Protection agent rule.
   *
   * <p>See {@link #createCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param body The definition of the new agent rule (required)
   * @return CloudWorkloadSecurityAgentRuleResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentRuleResponse createCSMThreatsAgentRule(
      CloudWorkloadSecurityAgentRuleCreateRequest body) throws ApiException {
    return createCSMThreatsAgentRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a Workload Protection agent rule.
   *
   * <p>See {@link #createCSMThreatsAgentRuleWithHttpInfoAsync}.
   *
   * @param body The definition of the new agent rule (required)
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentRuleResponse> createCSMThreatsAgentRuleAsync(
      CloudWorkloadSecurityAgentRuleCreateRequest body) {
    return createCSMThreatsAgentRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new Workload Protection agent rule with the given parameters.
   *
   * <p>The <code>expression</code> attribute is written in the Security Agent Expression Language
   * (SECL), for example <code>exec.file.name == "sh"</code>. See <a
   * href="https://docs.datadoghq.com/security/workload_protection/agent_expressions/">Agent
   * expressions</a> for the syntax and the list of available event types and fields.
   *
   * <p>If <code>policy_id</code> is not set, the rule is added to the <code>CWS_CUSTOM-canary
   * </code> policy. This policy is created if it does not exist yet. To add the rule to another
   * policy, set <code>policy_id</code> to the ID of that policy, as returned by <code>
   * ListCSMThreatsAgentPolicies</code>. An unknown <code>policy_id</code> returns a <code>404
   * </code> error. Instead of <code>policy_id</code>, <code>monitoring</code> and <code>disabled
   * </code> can list the policies where the rule is enabled or disabled; they cannot be combined
   * with <code>policy_id</code>. Without <code>monitoring</code> or <code>disabled</code>, the rule
   * is created disabled unless <code>enabled</code> is <code>true</code>, or <code>enabled</code>
   * is not set and the rule has a <code>kill</code> or <code>network_filter</code> action that is
   * not disabled. With them, the rule is enabled in the <code>monitoring</code> policies even when
   * <code>enabled</code> is not set; set <code>enabled</code> to <code>false</code> to create the
   * rule disabled in every listed policy.
   *
   * <p>The rule name must be unique: a name already used by another rule returns a <code>400</code>
   * error. A <code>409</code> error means the policies were changed by another request at the same
   * time; retry the request.
   *
   * <p>To add <code>kill</code> or <code>network_filter</code> actions, you need the <code>
   * security_monitoring_cws_agent_rules_actions</code> permission. Without it, a request that
   * contains these actions returns a <code>403</code> error, even if the actions are disabled.
   *
   * @param body The definition of the new agent rule (required)
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudWorkloadSecurityAgentRuleResponse> createCSMThreatsAgentRuleWithHttpInfo(
      CloudWorkloadSecurityAgentRuleCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createCSMThreatsAgentRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/agent_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.createCSMThreatsAgentRule",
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
        new GenericType<CloudWorkloadSecurityAgentRuleResponse>() {});
  }

  /**
   * Create a Workload Protection agent rule.
   *
   * <p>See {@link #createCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param body The definition of the new agent rule (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>>
      createCSMThreatsAgentRuleWithHttpInfoAsync(CloudWorkloadSecurityAgentRuleCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createCSMThreatsAgentRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/agent_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.createCSMThreatsAgentRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentRuleResponse>() {});
  }

  /**
   * Delete a Workload Protection policy.
   *
   * <p>See {@link #deleteCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteCSMThreatsAgentPolicy(String policyId) throws ApiException {
    deleteCSMThreatsAgentPolicyWithHttpInfo(policyId);
  }

  /**
   * Delete a Workload Protection policy.
   *
   * <p>See {@link #deleteCSMThreatsAgentPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCSMThreatsAgentPolicyAsync(String policyId) {
    return deleteCSMThreatsAgentPolicyWithHttpInfoAsync(policyId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific Workload Protection policy.
   *
   * <p>Datadog-managed policies cannot be deleted: the request returns a <code>400</code> error.
   * This action cannot be undone. While a deployment impacting the policy is ongoing, the request
   * returns a <code>423</code> error.
   *
   * @param policyId The ID of the Agent policy (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 423 </td><td> Locked </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteCSMThreatsAgentPolicyWithHttpInfo(String policyId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'policyId' when calling deleteCSMThreatsAgentPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/policy/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.deleteCSMThreatsAgentPolicy",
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
   * Delete a Workload Protection policy.
   *
   * <p>See {@link #deleteCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteCSMThreatsAgentPolicyWithHttpInfoAsync(
      String policyId) {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling"
                  + " deleteCSMThreatsAgentPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/policy/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.deleteCSMThreatsAgentPolicy",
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

  /** Manage optional parameters to deleteCSMThreatsAgentRule. */
  public static class DeleteCSMThreatsAgentRuleOptionalParameters {
    private String policyId;

    /**
     * Set policyId.
     *
     * @param policyId Deprecated and ignored. The rule is deleted from every policy that contains
     *     it. (optional)
     * @return DeleteCSMThreatsAgentRuleOptionalParameters
     */
    public DeleteCSMThreatsAgentRuleOptionalParameters policyId(String policyId) {
      this.policyId = policyId;
      return this;
    }
  }

  /**
   * Delete a Workload Protection agent rule.
   *
   * <p>See {@link #deleteCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteCSMThreatsAgentRule(String agentRuleId) throws ApiException {
    deleteCSMThreatsAgentRuleWithHttpInfo(
        agentRuleId, new DeleteCSMThreatsAgentRuleOptionalParameters());
  }

  /**
   * Delete a Workload Protection agent rule.
   *
   * <p>See {@link #deleteCSMThreatsAgentRuleWithHttpInfoAsync}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCSMThreatsAgentRuleAsync(String agentRuleId) {
    return deleteCSMThreatsAgentRuleWithHttpInfoAsync(
            agentRuleId, new DeleteCSMThreatsAgentRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a Workload Protection agent rule.
   *
   * <p>See {@link #deleteCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @throws ApiException if fails to make API call
   */
  public void deleteCSMThreatsAgentRule(
      String agentRuleId, DeleteCSMThreatsAgentRuleOptionalParameters parameters)
      throws ApiException {
    deleteCSMThreatsAgentRuleWithHttpInfo(agentRuleId, parameters);
  }

  /**
   * Delete a Workload Protection agent rule.
   *
   * <p>See {@link #deleteCSMThreatsAgentRuleWithHttpInfoAsync}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteCSMThreatsAgentRuleAsync(
      String agentRuleId, DeleteCSMThreatsAgentRuleOptionalParameters parameters) {
    return deleteCSMThreatsAgentRuleWithHttpInfoAsync(agentRuleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific Workload Protection agent rule.
   *
   * <p>The rule is removed from every policy that contains it. Datadog-managed rules cannot be
   * deleted: the request returns a <code>400</code> error. This action cannot be undone.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteCSMThreatsAgentRuleWithHttpInfo(
      String agentRuleId, DeleteCSMThreatsAgentRuleOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'agentRuleId' is set
    if (agentRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'agentRuleId' when calling deleteCSMThreatsAgentRule");
    }
    String policyId = parameters.policyId;
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/agent_rules/{agent_rule_id}"
            .replaceAll(
                "\\{" + "agent_rule_id" + "\\}", apiClient.escapeString(agentRuleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.deleteCSMThreatsAgentRule",
            localVarPath,
            localVarQueryParams,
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
   * Delete a Workload Protection agent rule.
   *
   * <p>See {@link #deleteCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteCSMThreatsAgentRuleWithHttpInfoAsync(
      String agentRuleId, DeleteCSMThreatsAgentRuleOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'agentRuleId' is set
    if (agentRuleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'agentRuleId' when calling"
                  + " deleteCSMThreatsAgentRule"));
      return result;
    }
    String policyId = parameters.policyId;
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/agent_rules/{agent_rule_id}"
            .replaceAll(
                "\\{" + "agent_rule_id" + "\\}", apiClient.escapeString(agentRuleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.deleteCSMThreatsAgentRule",
              localVarPath,
              localVarQueryParams,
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

  /** Manage optional parameters to downloadCSMThreatsPolicy. */
  public static class DownloadCSMThreatsPolicyOptionalParameters {
    private List<String> policyIds;

    /**
     * Set policyIds.
     *
     * @param policyIds The IDs of the policies to download. Repeat the parameter to download
     *     several policies. Without it, the <code>CWS_CUSTOM-canary</code> policy (or, if it does
     *     not exist, the legacy custom policy) and the Datadog-managed policies are downloaded. An
     *     unknown policy ID returns a <code>404</code> error. (optional)
     * @return DownloadCSMThreatsPolicyOptionalParameters
     */
    public DownloadCSMThreatsPolicyOptionalParameters policyIds(List<String> policyIds) {
      this.policyIds = policyIds;
      return this;
    }
  }

  /**
   * Download the Workload Protection policy.
   *
   * <p>See {@link #downloadCSMThreatsPolicyWithHttpInfo}.
   *
   * @return File
   * @throws ApiException if fails to make API call
   */
  public File downloadCSMThreatsPolicy() throws ApiException {
    return downloadCSMThreatsPolicyWithHttpInfo(new DownloadCSMThreatsPolicyOptionalParameters())
        .getData();
  }

  /**
   * Download the Workload Protection policy.
   *
   * <p>See {@link #downloadCSMThreatsPolicyWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;File&gt;
   */
  public CompletableFuture<File> downloadCSMThreatsPolicyAsync() {
    return downloadCSMThreatsPolicyWithHttpInfoAsync(
            new DownloadCSMThreatsPolicyOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Download the Workload Protection policy.
   *
   * <p>See {@link #downloadCSMThreatsPolicyWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return File
   * @throws ApiException if fails to make API call
   */
  public File downloadCSMThreatsPolicy(DownloadCSMThreatsPolicyOptionalParameters parameters)
      throws ApiException {
    return downloadCSMThreatsPolicyWithHttpInfo(parameters).getData();
  }

  /**
   * Download the Workload Protection policy.
   *
   * <p>See {@link #downloadCSMThreatsPolicyWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;File&gt;
   */
  public CompletableFuture<File> downloadCSMThreatsPolicyAsync(
      DownloadCSMThreatsPolicyOptionalParameters parameters) {
    return downloadCSMThreatsPolicyWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * The download endpoint generates Workload Protection policy files from your currently active
   * Workload Protection agent rules, and downloads them as a ZIP archive of <code>.policy</code>
   * files. These files can then be deployed to your agents to update the policy running in your
   * environment.
   *
   * <p>Set <code>policy_ids</code> to choose the policies to download.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;File&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<File> downloadCSMThreatsPolicyWithHttpInfo(
      DownloadCSMThreatsPolicyOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    List<String> policyIds = parameters.policyIds;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/policy/download";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "policy_ids", policyIds));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.downloadCSMThreatsPolicy",
            localVarPath,
            localVarQueryParams,
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/zip", "application/json"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<File>() {});
  }

  /**
   * Download the Workload Protection policy.
   *
   * <p>See {@link #downloadCSMThreatsPolicyWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;File&gt;&gt;
   */
  public CompletableFuture<ApiResponse<File>> downloadCSMThreatsPolicyWithHttpInfoAsync(
      DownloadCSMThreatsPolicyOptionalParameters parameters) {
    Object localVarPostBody = null;
    List<String> policyIds = parameters.policyIds;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/policy/download";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("multi", "policy_ids", policyIds));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.downloadCSMThreatsPolicy",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/zip", "application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<File>> result = new CompletableFuture<>();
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
        new GenericType<File>() {});
  }

  /**
   * Get a Workload Protection policy.
   *
   * <p>See {@link #getCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @return CloudWorkloadSecurityAgentPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentPolicyResponse getCSMThreatsAgentPolicy(String policyId)
      throws ApiException {
    return getCSMThreatsAgentPolicyWithHttpInfo(policyId).getData();
  }

  /**
   * Get a Workload Protection policy.
   *
   * <p>See {@link #getCSMThreatsAgentPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentPolicyResponse> getCSMThreatsAgentPolicyAsync(
      String policyId) {
    return getCSMThreatsAgentPolicyWithHttpInfoAsync(policyId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a specific Workload Protection policy.
   *
   * @param policyId The ID of the Agent policy (required)
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudWorkloadSecurityAgentPolicyResponse> getCSMThreatsAgentPolicyWithHttpInfo(
      String policyId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'policyId' when calling getCSMThreatsAgentPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/policy/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.getCSMThreatsAgentPolicy",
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
        new GenericType<CloudWorkloadSecurityAgentPolicyResponse>() {});
  }

  /**
   * Get a Workload Protection policy.
   *
   * <p>See {@link #getCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>>
      getCSMThreatsAgentPolicyWithHttpInfoAsync(String policyId) {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling getCSMThreatsAgentPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/policy/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.getCSMThreatsAgentPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentPolicyResponse>() {});
  }

  /** Manage optional parameters to getCSMThreatsAgentRule. */
  public static class GetCSMThreatsAgentRuleOptionalParameters {
    private String policyId;

    /**
     * Set policyId.
     *
     * @param policyId The ID of the Agent policy (optional)
     * @return GetCSMThreatsAgentRuleOptionalParameters
     */
    public GetCSMThreatsAgentRuleOptionalParameters policyId(String policyId) {
      this.policyId = policyId;
      return this;
    }
  }

  /**
   * Get a Workload Protection agent rule.
   *
   * <p>See {@link #getCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @return CloudWorkloadSecurityAgentRuleResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentRuleResponse getCSMThreatsAgentRule(String agentRuleId)
      throws ApiException {
    return getCSMThreatsAgentRuleWithHttpInfo(
            agentRuleId, new GetCSMThreatsAgentRuleOptionalParameters())
        .getData();
  }

  /**
   * Get a Workload Protection agent rule.
   *
   * <p>See {@link #getCSMThreatsAgentRuleWithHttpInfoAsync}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentRuleResponse> getCSMThreatsAgentRuleAsync(
      String agentRuleId) {
    return getCSMThreatsAgentRuleWithHttpInfoAsync(
            agentRuleId, new GetCSMThreatsAgentRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a Workload Protection agent rule.
   *
   * <p>See {@link #getCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CloudWorkloadSecurityAgentRuleResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentRuleResponse getCSMThreatsAgentRule(
      String agentRuleId, GetCSMThreatsAgentRuleOptionalParameters parameters) throws ApiException {
    return getCSMThreatsAgentRuleWithHttpInfo(agentRuleId, parameters).getData();
  }

  /**
   * Get a Workload Protection agent rule.
   *
   * <p>See {@link #getCSMThreatsAgentRuleWithHttpInfoAsync}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentRuleResponse> getCSMThreatsAgentRuleAsync(
      String agentRuleId, GetCSMThreatsAgentRuleOptionalParameters parameters) {
    return getCSMThreatsAgentRuleWithHttpInfoAsync(agentRuleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the details of a specific Workload Protection agent rule.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudWorkloadSecurityAgentRuleResponse> getCSMThreatsAgentRuleWithHttpInfo(
      String agentRuleId, GetCSMThreatsAgentRuleOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'agentRuleId' is set
    if (agentRuleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'agentRuleId' when calling getCSMThreatsAgentRule");
    }
    String policyId = parameters.policyId;
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/agent_rules/{agent_rule_id}"
            .replaceAll(
                "\\{" + "agent_rule_id" + "\\}", apiClient.escapeString(agentRuleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.getCSMThreatsAgentRule",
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
        new GenericType<CloudWorkloadSecurityAgentRuleResponse>() {});
  }

  /**
   * Get a Workload Protection agent rule.
   *
   * <p>See {@link #getCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>>
      getCSMThreatsAgentRuleWithHttpInfoAsync(
          String agentRuleId, GetCSMThreatsAgentRuleOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'agentRuleId' is set
    if (agentRuleId == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'agentRuleId' when calling getCSMThreatsAgentRule"));
      return result;
    }
    String policyId = parameters.policyId;
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/agent_rules/{agent_rule_id}"
            .replaceAll(
                "\\{" + "agent_rule_id" + "\\}", apiClient.escapeString(agentRuleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.getCSMThreatsAgentRule",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentRuleResponse>() {});
  }

  /** Manage optional parameters to listCSMThreatsAgentPolicies. */
  public static class ListCSMThreatsAgentPoliciesOptionalParameters {
    private String query;

    /**
     * Set query.
     *
     * @param query A search query to filter the Agent policies: free text, <code>attribute:value
     *     </code> terms such as <code>enabled:true</code> (negated with <code>-</code>, several
     *     values with <code>attribute:(a OR b)</code>), or both. Supported attributes are <code>
     *     enabled</code>, <code>datadogManaged</code>, <code>policyId</code>, <code>name</code>,
     *     <code>creator</code>, <code>policyType</code>, and <code>automatedResponse</code>. An
     *     unknown attribute or an invalid value returns a <code>400</code> error. (optional)
     * @return ListCSMThreatsAgentPoliciesOptionalParameters
     */
    public ListCSMThreatsAgentPoliciesOptionalParameters query(String query) {
      this.query = query;
      return this;
    }
  }

  /**
   * Get all Workload Protection policies.
   *
   * <p>See {@link #listCSMThreatsAgentPoliciesWithHttpInfo}.
   *
   * @return CloudWorkloadSecurityAgentPoliciesListResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentPoliciesListResponse listCSMThreatsAgentPolicies()
      throws ApiException {
    return listCSMThreatsAgentPoliciesWithHttpInfo(
            new ListCSMThreatsAgentPoliciesOptionalParameters())
        .getData();
  }

  /**
   * Get all Workload Protection policies.
   *
   * <p>See {@link #listCSMThreatsAgentPoliciesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentPoliciesListResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentPoliciesListResponse>
      listCSMThreatsAgentPoliciesAsync() {
    return listCSMThreatsAgentPoliciesWithHttpInfoAsync(
            new ListCSMThreatsAgentPoliciesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all Workload Protection policies.
   *
   * <p>See {@link #listCSMThreatsAgentPoliciesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CloudWorkloadSecurityAgentPoliciesListResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentPoliciesListResponse listCSMThreatsAgentPolicies(
      ListCSMThreatsAgentPoliciesOptionalParameters parameters) throws ApiException {
    return listCSMThreatsAgentPoliciesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all Workload Protection policies.
   *
   * <p>See {@link #listCSMThreatsAgentPoliciesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentPoliciesListResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentPoliciesListResponse>
      listCSMThreatsAgentPoliciesAsync(ListCSMThreatsAgentPoliciesOptionalParameters parameters) {
    return listCSMThreatsAgentPoliciesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of Workload Protection policies.
   *
   * <p>Set <code>query</code> to only return the policies that match a search query.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentPoliciesListResponse&gt;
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
  public ApiResponse<CloudWorkloadSecurityAgentPoliciesListResponse>
      listCSMThreatsAgentPoliciesWithHttpInfo(
          ListCSMThreatsAgentPoliciesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/policy";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.listCSMThreatsAgentPolicies",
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
        new GenericType<CloudWorkloadSecurityAgentPoliciesListResponse>() {});
  }

  /**
   * Get all Workload Protection policies.
   *
   * <p>See {@link #listCSMThreatsAgentPoliciesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentPoliciesListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPoliciesListResponse>>
      listCSMThreatsAgentPoliciesWithHttpInfoAsync(
          ListCSMThreatsAgentPoliciesOptionalParameters parameters) {
    Object localVarPostBody = null;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/policy";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.listCSMThreatsAgentPolicies",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPoliciesListResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentPoliciesListResponse>() {});
  }

  /** Manage optional parameters to listCSMThreatsAgentRules. */
  public static class ListCSMThreatsAgentRulesOptionalParameters {
    private String policyId;
    private String query;

    /**
     * Set policyId.
     *
     * @param policyId The ID of the Agent policy (optional)
     * @return ListCSMThreatsAgentRulesOptionalParameters
     */
    public ListCSMThreatsAgentRulesOptionalParameters policyId(String policyId) {
      this.policyId = policyId;
      return this;
    }

    /**
     * Set query.
     *
     * @param query A search query to filter the Agent rules: free text, <code>attribute:value
     *     </code> terms such as <code>name:my_agent_rule</code> (negated with <code>-</code>,
     *     several values with <code>attribute:(a OR b)</code>), or both. Supported attributes are
     *     <code>agentRuleId</code>, <code>name</code>, <code>description</code>, <code>category
     *     </code>, <code>defaultRule</code>, <code>automatedResponse</code>, <code>agentPlatform
     *     </code>, <code>policyName</code>, <code>policyId</code>, <code>creator</code>, <code>tag
     *     </code>, <code>tactic</code>, and <code>technique</code>. An unknown attribute or an
     *     invalid value returns a <code>400</code> error. (optional)
     * @return ListCSMThreatsAgentRulesOptionalParameters
     */
    public ListCSMThreatsAgentRulesOptionalParameters query(String query) {
      this.query = query;
      return this;
    }
  }

  /**
   * Get all Workload Protection agent rules.
   *
   * <p>See {@link #listCSMThreatsAgentRulesWithHttpInfo}.
   *
   * @return CloudWorkloadSecurityAgentRulesListResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentRulesListResponse listCSMThreatsAgentRules()
      throws ApiException {
    return listCSMThreatsAgentRulesWithHttpInfo(new ListCSMThreatsAgentRulesOptionalParameters())
        .getData();
  }

  /**
   * Get all Workload Protection agent rules.
   *
   * <p>See {@link #listCSMThreatsAgentRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentRulesListResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentRulesListResponse>
      listCSMThreatsAgentRulesAsync() {
    return listCSMThreatsAgentRulesWithHttpInfoAsync(
            new ListCSMThreatsAgentRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get all Workload Protection agent rules.
   *
   * <p>See {@link #listCSMThreatsAgentRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CloudWorkloadSecurityAgentRulesListResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentRulesListResponse listCSMThreatsAgentRules(
      ListCSMThreatsAgentRulesOptionalParameters parameters) throws ApiException {
    return listCSMThreatsAgentRulesWithHttpInfo(parameters).getData();
  }

  /**
   * Get all Workload Protection agent rules.
   *
   * <p>See {@link #listCSMThreatsAgentRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentRulesListResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentRulesListResponse>
      listCSMThreatsAgentRulesAsync(ListCSMThreatsAgentRulesOptionalParameters parameters) {
    return listCSMThreatsAgentRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get the list of Workload Protection agent rules.
   *
   * <p>Set <code>policy_id</code> to only return the rules of one policy. Without it, the rules of
   * all policies are returned. An unknown <code>policy_id</code> returns a <code>404</code> error.
   * Set <code>query</code> to only return the rules that match a search query.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentRulesListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudWorkloadSecurityAgentRulesListResponse>
      listCSMThreatsAgentRulesWithHttpInfo(ListCSMThreatsAgentRulesOptionalParameters parameters)
          throws ApiException {
    Object localVarPostBody = null;
    String policyId = parameters.policyId;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/agent_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.listCSMThreatsAgentRules",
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
        new GenericType<CloudWorkloadSecurityAgentRulesListResponse>() {});
  }

  /**
   * Get all Workload Protection agent rules.
   *
   * <p>See {@link #listCSMThreatsAgentRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentRulesListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRulesListResponse>>
      listCSMThreatsAgentRulesWithHttpInfoAsync(
          ListCSMThreatsAgentRulesOptionalParameters parameters) {
    Object localVarPostBody = null;
    String policyId = parameters.policyId;
    String query = parameters.query;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/cws/agent_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "query", query));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.listCSMThreatsAgentRules",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRulesListResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentRulesListResponse>() {});
  }

  /** Manage optional parameters to searchCSMThreatsAgentEvents. */
  public static class SearchCSMThreatsAgentEventsOptionalParameters {
    private CSMThreatsAgentEventsSearchRequest body;

    /**
     * Set body.
     *
     * @param body (optional)
     * @return SearchCSMThreatsAgentEventsOptionalParameters
     */
    public SearchCSMThreatsAgentEventsOptionalParameters body(
        CSMThreatsAgentEventsSearchRequest body) {
      this.body = body;
      return this;
    }
  }

  /**
   * Search Workload Protection agent events.
   *
   * <p>See {@link #searchCSMThreatsAgentEventsWithHttpInfo}.
   *
   * @return CSMThreatsAgentEventsResponse
   * @throws ApiException if fails to make API call
   */
  public CSMThreatsAgentEventsResponse searchCSMThreatsAgentEvents() throws ApiException {
    return searchCSMThreatsAgentEventsWithHttpInfo(
            new SearchCSMThreatsAgentEventsOptionalParameters())
        .getData();
  }

  /**
   * Search Workload Protection agent events.
   *
   * <p>See {@link #searchCSMThreatsAgentEventsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;CSMThreatsAgentEventsResponse&gt;
   */
  public CompletableFuture<CSMThreatsAgentEventsResponse> searchCSMThreatsAgentEventsAsync() {
    return searchCSMThreatsAgentEventsWithHttpInfoAsync(
            new SearchCSMThreatsAgentEventsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search Workload Protection agent events.
   *
   * <p>See {@link #searchCSMThreatsAgentEventsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CSMThreatsAgentEventsResponse
   * @throws ApiException if fails to make API call
   */
  public CSMThreatsAgentEventsResponse searchCSMThreatsAgentEvents(
      SearchCSMThreatsAgentEventsOptionalParameters parameters) throws ApiException {
    return searchCSMThreatsAgentEventsWithHttpInfo(parameters).getData();
  }

  /**
   * Search Workload Protection agent events.
   *
   * <p>See {@link #searchCSMThreatsAgentEventsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CSMThreatsAgentEventsResponse&gt;
   */
  public CompletableFuture<CSMThreatsAgentEventsResponse> searchCSMThreatsAgentEventsAsync(
      SearchCSMThreatsAgentEventsOptionalParameters parameters) {
    return searchCSMThreatsAgentEventsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Search Workload Protection agent events.
   *
   * <p>See {@link #searchCSMThreatsAgentEventsWithHttpInfo}.
   *
   * @return PaginationIterable&lt;CSMThreatsAgentEvent&gt;
   */
  public PaginationIterable<CSMThreatsAgentEvent> searchCSMThreatsAgentEventsWithPagination() {
    SearchCSMThreatsAgentEventsOptionalParameters parameters =
        new SearchCSMThreatsAgentEventsOptionalParameters();
    return searchCSMThreatsAgentEventsWithPagination(parameters);
  }

  /**
   * Search Workload Protection agent events.
   *
   * <p>See {@link #searchCSMThreatsAgentEventsWithHttpInfo}.
   *
   * @return CSMThreatsAgentEventsResponse
   */
  public PaginationIterable<CSMThreatsAgentEvent> searchCSMThreatsAgentEventsWithPagination(
      SearchCSMThreatsAgentEventsOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "getMeta.getPage.getAfter";
    String valueSetterPath = "body.getPage.setCursor";
    Boolean valueSetterParamOptional = true;
    Integer limit;

    if (parameters.body == null) {
      parameters.body(new CSMThreatsAgentEventsSearchRequest());
    }

    if (parameters.body.getPage() == null) {
      parameters.body.setPage(new CSMThreatsAgentEventsQueryPageOptions());
    }

    if (parameters.body.getPage().getLimit() == null) {
      limit = 10;
      parameters.body.getPage().setLimit(limit);
    } else {
      limit = parameters.body.getPage().getLimit();
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "searchCSMThreatsAgentEvents",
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
   * Search the events sent by the Workload Protection agent, as shown in the Agent Events explorer.
   * Results are paginated <a
   * href="https://docs.datadoghq.com/logs/guide/collect-multiple-logs-with-pagination">similarly to
   * logs</a>: pass <code>meta.page.after</code> from a response as <code>page.cursor</code> to get
   * the next page.
   *
   * <p>The query is always scoped to Workload Protection agent events. Internal agent events are
   * excluded unless <code>filter.include_internal_events</code> is <code>true</code>. Results
   * respect the caller's data access restrictions.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CSMThreatsAgentEventsResponse&gt;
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
  public ApiResponse<CSMThreatsAgentEventsResponse> searchCSMThreatsAgentEventsWithHttpInfo(
      SearchCSMThreatsAgentEventsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = parameters.body;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/cloud_workload_security/agent_events/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.searchCSMThreatsAgentEvents",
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
        new GenericType<CSMThreatsAgentEventsResponse>() {});
  }

  /**
   * Search Workload Protection agent events.
   *
   * <p>See {@link #searchCSMThreatsAgentEventsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CSMThreatsAgentEventsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CSMThreatsAgentEventsResponse>>
      searchCSMThreatsAgentEventsWithHttpInfoAsync(
          SearchCSMThreatsAgentEventsOptionalParameters parameters) {
    Object localVarPostBody = parameters.body;
    // create path and map variables
    String localVarPath = "/api/v2/security_monitoring/cloud_workload_security/agent_events/search";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.searchCSMThreatsAgentEvents",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CSMThreatsAgentEventsResponse>> result =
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
        new GenericType<CSMThreatsAgentEventsResponse>() {});
  }

  /**
   * Update a Workload Protection policy.
   *
   * <p>See {@link #updateCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @param body New definition of the Agent policy (required)
   * @return CloudWorkloadSecurityAgentPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentPolicyResponse updateCSMThreatsAgentPolicy(
      String policyId, CloudWorkloadSecurityAgentPolicyUpdateRequest body) throws ApiException {
    return updateCSMThreatsAgentPolicyWithHttpInfo(policyId, body).getData();
  }

  /**
   * Update a Workload Protection policy.
   *
   * <p>See {@link #updateCSMThreatsAgentPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @param body New definition of the Agent policy (required)
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentPolicyResponse>
      updateCSMThreatsAgentPolicyAsync(
          String policyId, CloudWorkloadSecurityAgentPolicyUpdateRequest body) {
    return updateCSMThreatsAgentPolicyWithHttpInfoAsync(policyId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific Workload Protection policy. Returns the policy object when the request is
   * successful.
   *
   * <p>Datadog-managed policies cannot be updated: the request returns a <code>400</code> error.
   * The policy name must be unique: a name already used by another policy returns a <code>400
   * </code> error. Use <code>rules</code> to change the status of rules in the policy. Making a
   * rule <code>blocking</code> without the <code>security_monitoring_cws_agent_rules_actions</code>
   * permission returns a <code>403</code> error. While a deployment impacting the policy is
   * ongoing, the request returns a <code>423</code> error. A <code>409</code> error means the
   * policies were changed by another request at the same time; retry the request.
   *
   * @param policyId The ID of the Agent policy (required)
   * @param body New definition of the Agent policy (required)
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 423 </td><td> Locked </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>
      updateCSMThreatsAgentPolicyWithHttpInfo(
          String policyId, CloudWorkloadSecurityAgentPolicyUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'policyId' when calling updateCSMThreatsAgentPolicy");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateCSMThreatsAgentPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/policy/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.updateCSMThreatsAgentPolicy",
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
        new GenericType<CloudWorkloadSecurityAgentPolicyResponse>() {});
  }

  /**
   * Update a Workload Protection policy.
   *
   * <p>See {@link #updateCSMThreatsAgentPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the Agent policy (required)
   * @param body New definition of the Agent policy (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>>
      updateCSMThreatsAgentPolicyWithHttpInfoAsync(
          String policyId, CloudWorkloadSecurityAgentPolicyUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling"
                  + " updateCSMThreatsAgentPolicy"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateCSMThreatsAgentPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/policy/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.updateCSMThreatsAgentPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentPolicyResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentPolicyResponse>() {});
  }

  /** Manage optional parameters to updateCSMThreatsAgentRule. */
  public static class UpdateCSMThreatsAgentRuleOptionalParameters {
    private String policyId;

    /**
     * Set policyId.
     *
     * @param policyId Deprecated and ignored. To choose the policies to update, set the <code>
     *     policy_id</code>, <code>monitoring</code>, or <code>disabled</code> attributes of the
     *     request body instead. (optional)
     * @return UpdateCSMThreatsAgentRuleOptionalParameters
     */
    public UpdateCSMThreatsAgentRuleOptionalParameters policyId(String policyId) {
      this.policyId = policyId;
      return this;
    }
  }

  /**
   * Update a Workload Protection agent rule.
   *
   * <p>See {@link #updateCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param body New definition of the agent rule (required)
   * @return CloudWorkloadSecurityAgentRuleResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentRuleResponse updateCSMThreatsAgentRule(
      String agentRuleId, CloudWorkloadSecurityAgentRuleUpdateRequest body) throws ApiException {
    return updateCSMThreatsAgentRuleWithHttpInfo(
            agentRuleId, body, new UpdateCSMThreatsAgentRuleOptionalParameters())
        .getData();
  }

  /**
   * Update a Workload Protection agent rule.
   *
   * <p>See {@link #updateCSMThreatsAgentRuleWithHttpInfoAsync}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param body New definition of the agent rule (required)
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentRuleResponse> updateCSMThreatsAgentRuleAsync(
      String agentRuleId, CloudWorkloadSecurityAgentRuleUpdateRequest body) {
    return updateCSMThreatsAgentRuleWithHttpInfoAsync(
            agentRuleId, body, new UpdateCSMThreatsAgentRuleOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a Workload Protection agent rule.
   *
   * <p>See {@link #updateCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param body New definition of the agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CloudWorkloadSecurityAgentRuleResponse
   * @throws ApiException if fails to make API call
   */
  public CloudWorkloadSecurityAgentRuleResponse updateCSMThreatsAgentRule(
      String agentRuleId,
      CloudWorkloadSecurityAgentRuleUpdateRequest body,
      UpdateCSMThreatsAgentRuleOptionalParameters parameters)
      throws ApiException {
    return updateCSMThreatsAgentRuleWithHttpInfo(agentRuleId, body, parameters).getData();
  }

  /**
   * Update a Workload Protection agent rule.
   *
   * <p>See {@link #updateCSMThreatsAgentRuleWithHttpInfoAsync}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param body New definition of the agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   */
  public CompletableFuture<CloudWorkloadSecurityAgentRuleResponse> updateCSMThreatsAgentRuleAsync(
      String agentRuleId,
      CloudWorkloadSecurityAgentRuleUpdateRequest body,
      UpdateCSMThreatsAgentRuleOptionalParameters parameters) {
    return updateCSMThreatsAgentRuleWithHttpInfoAsync(agentRuleId, body, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific Workload Protection Agent rule. Returns the agent rule object when the
   * request is successful.
   *
   * <p>The <code>expression</code> attribute is written in the Security Agent Expression Language
   * (SECL). See <a
   * href="https://docs.datadoghq.com/security/workload_protection/agent_expressions/">Agent
   * expressions</a> for the syntax.
   *
   * <p>To add <code>kill</code> or <code>network_filter</code> actions, you need the <code>
   * security_monitoring_cws_agent_rules_actions</code> permission. Without it, a request that
   * contains these actions returns a <code>403</code> error, even if the actions are disabled.
   *
   * <p>The request body <code>data.id</code> is required and must match the <code>agent_rule_id
   * </code> path parameter, otherwise the request returns a <code>400</code> error. The <code>
   * policy_id</code> attribute cannot be combined with <code>monitoring</code> or <code>disabled
   * </code>. While a deployment impacting the rule's policies is ongoing, the request returns a
   * <code>423</code> error. A <code>409</code> error means the policies were changed by another
   * request at the same time; retry the request.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param body New definition of the agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CloudWorkloadSecurityAgentRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 423 </td><td> Locked </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<CloudWorkloadSecurityAgentRuleResponse> updateCSMThreatsAgentRuleWithHttpInfo(
      String agentRuleId,
      CloudWorkloadSecurityAgentRuleUpdateRequest body,
      UpdateCSMThreatsAgentRuleOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'agentRuleId' is set
    if (agentRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'agentRuleId' when calling updateCSMThreatsAgentRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateCSMThreatsAgentRule");
    }
    String policyId = parameters.policyId;
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/agent_rules/{agent_rule_id}"
            .replaceAll(
                "\\{" + "agent_rule_id" + "\\}", apiClient.escapeString(agentRuleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.CsmThreatsApi.updateCSMThreatsAgentRule",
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
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<CloudWorkloadSecurityAgentRuleResponse>() {});
  }

  /**
   * Update a Workload Protection agent rule.
   *
   * <p>See {@link #updateCSMThreatsAgentRuleWithHttpInfo}.
   *
   * @param agentRuleId The ID of the Agent rule (required)
   * @param body New definition of the agent rule (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CloudWorkloadSecurityAgentRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>>
      updateCSMThreatsAgentRuleWithHttpInfoAsync(
          String agentRuleId,
          CloudWorkloadSecurityAgentRuleUpdateRequest body,
          UpdateCSMThreatsAgentRuleOptionalParameters parameters) {
    Object localVarPostBody = body;

    // verify the required parameter 'agentRuleId' is set
    if (agentRuleId == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'agentRuleId' when calling"
                  + " updateCSMThreatsAgentRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateCSMThreatsAgentRule"));
      return result;
    }
    String policyId = parameters.policyId;
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/cws/agent_rules/{agent_rule_id}"
            .replaceAll(
                "\\{" + "agent_rule_id" + "\\}", apiClient.escapeString(agentRuleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "policy_id", policyId));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.CsmThreatsApi.updateCSMThreatsAgentRule",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CloudWorkloadSecurityAgentRuleResponse>> result =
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
        new GenericType<CloudWorkloadSecurityAgentRuleResponse>() {});
  }
}
