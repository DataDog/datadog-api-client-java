package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.CampaignResponse;
import com.datadog.api.client.v2.model.CreateCampaignRequest;
import com.datadog.api.client.v2.model.CreateRuleRequest;
import com.datadog.api.client.v2.model.CreateRuleResponse;
import com.datadog.api.client.v2.model.ListCampaignsResponse;
import com.datadog.api.client.v2.model.ListRulesResponse;
import com.datadog.api.client.v2.model.ListRulesResponseDataItem;
import com.datadog.api.client.v2.model.ListScorecardScoresResponse;
import com.datadog.api.client.v2.model.ListScorecardsResponse;
import com.datadog.api.client.v2.model.OutcomesBatchRequest;
import com.datadog.api.client.v2.model.OutcomesBatchResponse;
import com.datadog.api.client.v2.model.OutcomesResponse;
import com.datadog.api.client.v2.model.OutcomesResponseDataItem;
import com.datadog.api.client.v2.model.ScorecardScoresAggregation;
import com.datadog.api.client.v2.model.UpdateCampaignRequest;
import com.datadog.api.client.v2.model.UpdateOutcomesAsyncRequest;
import com.datadog.api.client.v2.model.UpdateRuleRequest;
import com.datadog.api.client.v2.model.UpdateRuleResponse;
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
public class ScorecardsApi {
  private ApiClient apiClient;

  public ScorecardsApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ScorecardsApi(ApiClient apiClient) {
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
   * Create a new campaign.
   *
   * <p>See {@link #createScorecardCampaignWithHttpInfo}.
   *
   * @param body Campaign data. (required)
   * @return CampaignResponse
   * @throws ApiException if fails to make API call
   */
  public CampaignResponse createScorecardCampaign(CreateCampaignRequest body) throws ApiException {
    return createScorecardCampaignWithHttpInfo(body).getData();
  }

  /**
   * Create a new campaign.
   *
   * <p>See {@link #createScorecardCampaignWithHttpInfoAsync}.
   *
   * @param body Campaign data. (required)
   * @return CompletableFuture&lt;CampaignResponse&gt;
   */
  public CompletableFuture<CampaignResponse> createScorecardCampaignAsync(
      CreateCampaignRequest body) {
    return createScorecardCampaignWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Creates a new scorecard campaign. A key already used in the organization returns 409. The
   * response includes the campaign's <code>policy_scope</code> in <code>included</code> when the
   * campaign has a scope.
   *
   * @param body Campaign data. (required)
   * @return ApiResponse&lt;CampaignResponse&gt;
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
  public ApiResponse<CampaignResponse> createScorecardCampaignWithHttpInfo(
      CreateCampaignRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createScorecardCampaign");
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/campaigns";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.createScorecardCampaign",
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
        new GenericType<CampaignResponse>() {});
  }

  /**
   * Create a new campaign.
   *
   * <p>See {@link #createScorecardCampaignWithHttpInfo}.
   *
   * @param body Campaign data. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CampaignResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CampaignResponse>> createScorecardCampaignWithHttpInfoAsync(
      CreateCampaignRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CampaignResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createScorecardCampaign"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/campaigns";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.createScorecardCampaign",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CampaignResponse>> result = new CompletableFuture<>();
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
        new GenericType<CampaignResponse>() {});
  }

  /**
   * Create outcomes batch.
   *
   * <p>See {@link #createScorecardOutcomesBatchWithHttpInfo}.
   *
   * @param body Set of scorecard outcomes. (required)
   * @return OutcomesBatchResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public OutcomesBatchResponse createScorecardOutcomesBatch(OutcomesBatchRequest body)
      throws ApiException {
    return createScorecardOutcomesBatchWithHttpInfo(body).getData();
  }

  /**
   * Create outcomes batch.
   *
   * <p>See {@link #createScorecardOutcomesBatchWithHttpInfoAsync}.
   *
   * @param body Set of scorecard outcomes. (required)
   * @return CompletableFuture&lt;OutcomesBatchResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<OutcomesBatchResponse> createScorecardOutcomesBatchAsync(
      OutcomesBatchRequest body) {
    return createScorecardOutcomesBatchWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Sets multiple service-rule outcomes in a single batched request.
   *
   * @param body Set of scorecard outcomes. (required)
   * @return ApiResponse&lt;OutcomesBatchResponse&gt;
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
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<OutcomesBatchResponse> createScorecardOutcomesBatchWithHttpInfo(
      OutcomesBatchRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createScorecardOutcomesBatch";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createScorecardOutcomesBatch");
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/outcomes/batch";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.createScorecardOutcomesBatch",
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
        new GenericType<OutcomesBatchResponse>() {});
  }

  /**
   * Create outcomes batch.
   *
   * <p>See {@link #createScorecardOutcomesBatchWithHttpInfo}.
   *
   * @param body Set of scorecard outcomes. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;OutcomesBatchResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<OutcomesBatchResponse>>
      createScorecardOutcomesBatchWithHttpInfoAsync(OutcomesBatchRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createScorecardOutcomesBatch";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<OutcomesBatchResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<OutcomesBatchResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createScorecardOutcomesBatch"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/outcomes/batch";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.createScorecardOutcomesBatch",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OutcomesBatchResponse>> result = new CompletableFuture<>();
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
        new GenericType<OutcomesBatchResponse>() {});
  }

  /**
   * Create a new rule.
   *
   * <p>See {@link #createScorecardRuleWithHttpInfo}.
   *
   * @param body Rule attributes. (required)
   * @return CreateRuleResponse
   * @throws ApiException if fails to make API call
   */
  public CreateRuleResponse createScorecardRule(CreateRuleRequest body) throws ApiException {
    return createScorecardRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a new rule.
   *
   * <p>See {@link #createScorecardRuleWithHttpInfoAsync}.
   *
   * @param body Rule attributes. (required)
   * @return CompletableFuture&lt;CreateRuleResponse&gt;
   */
  public CompletableFuture<CreateRuleResponse> createScorecardRuleAsync(CreateRuleRequest body) {
    return createScorecardRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Creates a new rule. <code>enabled</code> defaults to <code>true</code> and <code>level</code>
   * defaults to <code>3</code>. To create a rule evaluated by Datadog, send <code>
   * policy_type: ddsql</code> with a DDSQL query in <code>policy_definition</code>; Datadog runs
   * the query before saving the rule. To create a manual rule, omit both and post its outcomes with
   * the outcomes API, or link a workflow that posts them. A rule name already used in the
   * organization, an unknown <code>scorecard_id</code>, or an invalid DDSQL query returns 400. For
   * an invalid query, the <code>code</code> field of the error in the raw response body is the
   * reason, such as <code>invalid_syntax</code> or <code>missing_columns</code>.
   *
   * @param body Rule attributes. (required)
   * @return ApiResponse&lt;CreateRuleResponse&gt;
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
  public ApiResponse<CreateRuleResponse> createScorecardRuleWithHttpInfo(CreateRuleRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createScorecardRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.createScorecardRule",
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
        new GenericType<CreateRuleResponse>() {});
  }

  /**
   * Create a new rule.
   *
   * <p>See {@link #createScorecardRuleWithHttpInfo}.
   *
   * @param body Rule attributes. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CreateRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CreateRuleResponse>> createScorecardRuleWithHttpInfoAsync(
      CreateRuleRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CreateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling createScorecardRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.createScorecardRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CreateRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<CreateRuleResponse>() {});
  }

  /**
   * Delete a campaign.
   *
   * <p>See {@link #deleteScorecardCampaignWithHttpInfo}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteScorecardCampaign(String campaignId) throws ApiException {
    deleteScorecardCampaignWithHttpInfo(campaignId);
  }

  /**
   * Delete a campaign.
   *
   * <p>See {@link #deleteScorecardCampaignWithHttpInfoAsync}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteScorecardCampaignAsync(String campaignId) {
    return deleteScorecardCampaignWithHttpInfoAsync(campaignId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deletes a single campaign by ID or key. A <code>campaign_id</code> that is a UUID is read as
   * the campaign ID; any other value is read as the campaign key.
   *
   * @param campaignId Campaign ID or key. (required)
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
  public ApiResponse<Void> deleteScorecardCampaignWithHttpInfo(String campaignId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'campaignId' is set
    if (campaignId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'campaignId' when calling deleteScorecardCampaign");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/campaigns/{campaign_id}"
            .replaceAll(
                "\\{" + "campaign_id" + "\\}", apiClient.escapeString(campaignId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.deleteScorecardCampaign",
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
   * Delete a campaign.
   *
   * <p>See {@link #deleteScorecardCampaignWithHttpInfo}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteScorecardCampaignWithHttpInfoAsync(
      String campaignId) {
    Object localVarPostBody = null;

    // verify the required parameter 'campaignId' is set
    if (campaignId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'campaignId' when calling deleteScorecardCampaign"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/campaigns/{campaign_id}"
            .replaceAll(
                "\\{" + "campaign_id" + "\\}", apiClient.escapeString(campaignId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.deleteScorecardCampaign",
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
   * Delete a rule.
   *
   * <p>See {@link #deleteScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteScorecardRule(String ruleId) throws ApiException {
    deleteScorecardRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete a rule.
   *
   * <p>See {@link #deleteScorecardRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteScorecardRuleAsync(String ruleId) {
    return deleteScorecardRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Deletes a single rule. When it is the last rule of its scorecard, the scorecard is deleted too,
   * and the response is 200 with the deleted rule in <code>data</code>. Otherwise, the response is
   * 204 with no body.
   *
   * @param ruleId The ID of the rule. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteScorecardRuleWithHttpInfo(String ruleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling deleteScorecardRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.deleteScorecardRule",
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
   * Delete a rule.
   *
   * <p>See {@link #deleteScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteScorecardRuleWithHttpInfoAsync(String ruleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'ruleId' when calling deleteScorecardRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.deleteScorecardRule",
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

  /** Manage optional parameters to getScorecardCampaign. */
  public static class GetScorecardCampaignOptionalParameters {
    private String include;
    private Boolean includeMeta;

    /**
     * Set include.
     *
     * @param include Set to <code>scores</code> to return the score of the campaign and of its
     *     rules in <code>included</code>. Other values return 400. (optional)
     * @return GetScorecardCampaignOptionalParameters
     */
    public GetScorecardCampaignOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set includeMeta.
     *
     * @param includeMeta Set to <code>true</code> to return the entity and rule counts of the
     *     campaign in its <code>meta</code>. (optional)
     * @return GetScorecardCampaignOptionalParameters
     */
    public GetScorecardCampaignOptionalParameters includeMeta(Boolean includeMeta) {
      this.includeMeta = includeMeta;
      return this;
    }
  }

  /**
   * Get a campaign.
   *
   * <p>See {@link #getScorecardCampaignWithHttpInfo}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @return CampaignResponse
   * @throws ApiException if fails to make API call
   */
  public CampaignResponse getScorecardCampaign(String campaignId) throws ApiException {
    return getScorecardCampaignWithHttpInfo(
            campaignId, new GetScorecardCampaignOptionalParameters())
        .getData();
  }

  /**
   * Get a campaign.
   *
   * <p>See {@link #getScorecardCampaignWithHttpInfoAsync}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @return CompletableFuture&lt;CampaignResponse&gt;
   */
  public CompletableFuture<CampaignResponse> getScorecardCampaignAsync(String campaignId) {
    return getScorecardCampaignWithHttpInfoAsync(
            campaignId, new GetScorecardCampaignOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a campaign.
   *
   * <p>See {@link #getScorecardCampaignWithHttpInfo}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param parameters Optional parameters for the request.
   * @return CampaignResponse
   * @throws ApiException if fails to make API call
   */
  public CampaignResponse getScorecardCampaign(
      String campaignId, GetScorecardCampaignOptionalParameters parameters) throws ApiException {
    return getScorecardCampaignWithHttpInfo(campaignId, parameters).getData();
  }

  /**
   * Get a campaign.
   *
   * <p>See {@link #getScorecardCampaignWithHttpInfoAsync}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;CampaignResponse&gt;
   */
  public CompletableFuture<CampaignResponse> getScorecardCampaignAsync(
      String campaignId, GetScorecardCampaignOptionalParameters parameters) {
    return getScorecardCampaignWithHttpInfoAsync(campaignId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Fetches a single campaign by ID or key. A <code>campaign_id</code> that is a UUID is read as
   * the campaign ID; any other value is read as the campaign key.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;CampaignResponse&gt;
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
  public ApiResponse<CampaignResponse> getScorecardCampaignWithHttpInfo(
      String campaignId, GetScorecardCampaignOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'campaignId' is set
    if (campaignId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'campaignId' when calling getScorecardCampaign");
    }
    String include = parameters.include;
    Boolean includeMeta = parameters.includeMeta;
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/campaigns/{campaign_id}"
            .replaceAll(
                "\\{" + "campaign_id" + "\\}", apiClient.escapeString(campaignId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include_meta", includeMeta));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.getScorecardCampaign",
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
        new GenericType<CampaignResponse>() {});
  }

  /**
   * Get a campaign.
   *
   * <p>See {@link #getScorecardCampaignWithHttpInfo}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;CampaignResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CampaignResponse>> getScorecardCampaignWithHttpInfoAsync(
      String campaignId, GetScorecardCampaignOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'campaignId' is set
    if (campaignId == null) {
      CompletableFuture<ApiResponse<CampaignResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'campaignId' when calling getScorecardCampaign"));
      return result;
    }
    String include = parameters.include;
    Boolean includeMeta = parameters.includeMeta;
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/campaigns/{campaign_id}"
            .replaceAll(
                "\\{" + "campaign_id" + "\\}", apiClient.escapeString(campaignId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include_meta", includeMeta));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.getScorecardCampaign",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CampaignResponse>> result = new CompletableFuture<>();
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
        new GenericType<CampaignResponse>() {});
  }

  /**
   * Link a workflow to a rule.
   *
   * <p>See {@link #linkWorkflowToScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param workflowId The ID of the workflow to link, a UUID. (required)
   * @throws ApiException if fails to make API call
   */
  public void linkWorkflowToScorecardRule(String ruleId, UUID workflowId) throws ApiException {
    linkWorkflowToScorecardRuleWithHttpInfo(ruleId, workflowId);
  }

  /**
   * Link a workflow to a rule.
   *
   * <p>See {@link #linkWorkflowToScorecardRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param workflowId The ID of the workflow to link, a UUID. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> linkWorkflowToScorecardRuleAsync(String ruleId, UUID workflowId) {
    return linkWorkflowToScorecardRuleWithHttpInfoAsync(ruleId, workflowId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Links a workflow to a rule, replacing any workflow already linked. Linking does not run the
   * workflow: the workflow runs on its own trigger, such as a schedule, and posts the rule's
   * outcomes with the outcomes API. The link lets the Scorecards UI show the workflow and its runs
   * on the rule. Datadog checks only that <code>workflow_id</code> is a UUID, not that the workflow
   * exists.
   *
   * @param ruleId The ID of the rule. (required)
   * @param workflowId The ID of the workflow to link, a UUID. (required)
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
  public ApiResponse<Void> linkWorkflowToScorecardRuleWithHttpInfo(String ruleId, UUID workflowId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "linkWorkflowToScorecardRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling linkWorkflowToScorecardRule");
    }

    // verify the required parameter 'workflowId' is set
    if (workflowId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'workflowId' when calling linkWorkflowToScorecardRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}/workflow/{workflow_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()))
            .replaceAll(
                "\\{" + "workflow_id" + "\\}", apiClient.escapeString(workflowId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.linkWorkflowToScorecardRule",
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"*/*"},
            new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    return apiClient.invokeAPI(
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /**
   * Link a workflow to a rule.
   *
   * <p>See {@link #linkWorkflowToScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param workflowId The ID of the workflow to link, a UUID. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> linkWorkflowToScorecardRuleWithHttpInfoAsync(
      String ruleId, UUID workflowId) {
    // Check if unstable operation is enabled
    String operationId = "linkWorkflowToScorecardRule";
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
              "Missing the required parameter 'ruleId' when calling linkWorkflowToScorecardRule"));
      return result;
    }

    // verify the required parameter 'workflowId' is set
    if (workflowId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'workflowId' when calling"
                  + " linkWorkflowToScorecardRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}/workflow/{workflow_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()))
            .replaceAll(
                "\\{" + "workflow_id" + "\\}", apiClient.escapeString(workflowId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.linkWorkflowToScorecardRule",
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
        "PUT",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /** Manage optional parameters to listScorecardCampaigns. */
  public static class ListScorecardCampaignsOptionalParameters {
    private Long pageSize;
    private Long pageLimit;
    private Long pageOffset;
    private String filterCampaignName;
    private String filterCampaignStatus;
    private String filterCampaignOwner;
    private String filterCampaignId;
    private String filterRuleId;
    private String filterRuleLevel;
    private String filterRuleName;
    private String filterRuleOwner;
    private String filterRuleScorecardId;
    private Boolean filterRuleEnabled;
    private Boolean filterRuleCustom;
    private String sort;
    private String include;
    private Boolean includeMeta;

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum number of campaigns to return, up to 25. Larger values are lowered to
     *     25. (optional, default to 10)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Deprecated. Maximum number of campaigns to return. Use <code>page[size]
     *     </code> instead. (optional, default to 10)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset for pagination. (optional, default to 0)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set filterCampaignName.
     *
     * @param filterCampaignName Filter campaigns by name (full-text search). (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterCampaignName(String filterCampaignName) {
      this.filterCampaignName = filterCampaignName;
      return this;
    }

    /**
     * Set filterCampaignStatus.
     *
     * @param filterCampaignStatus Filter campaigns by status, as a comma-separated list of <code>
     *     not_started</code>, <code>in_progress</code>, and <code>completed</code>. Other values
     *     return 400. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterCampaignStatus(
        String filterCampaignStatus) {
      this.filterCampaignStatus = filterCampaignStatus;
      return this;
    }

    /**
     * Set filterCampaignOwner.
     *
     * @param filterCampaignOwner Filter campaigns by owning team IDs, as a comma-separated list.
     *     (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterCampaignOwner(
        String filterCampaignOwner) {
      this.filterCampaignOwner = filterCampaignOwner;
      return this;
    }

    /**
     * Set filterCampaignId.
     *
     * @param filterCampaignId Filter campaigns by IDs, as a comma-separated list of UUIDs. Other
     *     values return 400. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterCampaignId(String filterCampaignId) {
      this.filterCampaignId = filterCampaignId;
      return this;
    }

    /**
     * Set filterRuleId.
     *
     * @param filterRuleId Return campaigns that contain one of these rules, as a comma-separated
     *     list of rule IDs. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterRuleId(String filterRuleId) {
      this.filterRuleId = filterRuleId;
      return this;
    }

    /**
     * Set filterRuleLevel.
     *
     * @param filterRuleLevel Return campaigns that contain a rule of one of these levels, as a
     *     comma-separated list. Values that are not numbers return 400. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterRuleLevel(String filterRuleLevel) {
      this.filterRuleLevel = filterRuleLevel;
      return this;
    }

    /**
     * Set filterRuleName.
     *
     * @param filterRuleName Return campaigns that contain a rule with this name. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterRuleName(String filterRuleName) {
      this.filterRuleName = filterRuleName;
      return this;
    }

    /**
     * Set filterRuleOwner.
     *
     * @param filterRuleOwner Return campaigns that contain a rule owned by one of these team
     *     handles, as a comma-separated list. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterRuleOwner(String filterRuleOwner) {
      this.filterRuleOwner = filterRuleOwner;
      return this;
    }

    /**
     * Set filterRuleScorecardId.
     *
     * @param filterRuleScorecardId Return campaigns that contain a rule of one of these scorecards,
     *     as a comma-separated list of scorecard IDs. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterRuleScorecardId(
        String filterRuleScorecardId) {
      this.filterRuleScorecardId = filterRuleScorecardId;
      return this;
    }

    /**
     * Set filterRuleEnabled.
     *
     * @param filterRuleEnabled Return campaigns that contain an enabled (<code>true</code>) or
     *     disabled (<code>false</code>) rule. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterRuleEnabled(Boolean filterRuleEnabled) {
      this.filterRuleEnabled = filterRuleEnabled;
      return this;
    }

    /**
     * Set filterRuleCustom.
     *
     * @param filterRuleCustom Return campaigns that contain a custom (<code>true</code>) or
     *     built-in (<code>false</code>) rule. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters filterRuleCustom(Boolean filterRuleCustom) {
      this.filterRuleCustom = filterRuleCustom;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Comma-separated list of fields to sort by: <code>name</code>, <code>key</code>,
     *     <code>urgency</code>, <code>due_date</code>, <code>status</code>, <code>priority</code>,
     *     <code>created_at</code>, or <code>modified_at</code>. Prefix a field with <code>-</code>
     *     to sort in descending order. Unknown fields are ignored. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Set to <code>scores</code> to return the score of each campaign and of its
     *     rules in <code>included</code>. Other values return 400. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set includeMeta.
     *
     * @param includeMeta Set to <code>true</code> to return the entity and rule counts of each
     *     campaign in its <code>meta</code>. (optional)
     * @return ListScorecardCampaignsOptionalParameters
     */
    public ListScorecardCampaignsOptionalParameters includeMeta(Boolean includeMeta) {
      this.includeMeta = includeMeta;
      return this;
    }
  }

  /**
   * List all campaigns.
   *
   * <p>See {@link #listScorecardCampaignsWithHttpInfo}.
   *
   * @return ListCampaignsResponse
   * @throws ApiException if fails to make API call
   */
  public ListCampaignsResponse listScorecardCampaigns() throws ApiException {
    return listScorecardCampaignsWithHttpInfo(new ListScorecardCampaignsOptionalParameters())
        .getData();
  }

  /**
   * List all campaigns.
   *
   * <p>See {@link #listScorecardCampaignsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListCampaignsResponse&gt;
   */
  public CompletableFuture<ListCampaignsResponse> listScorecardCampaignsAsync() {
    return listScorecardCampaignsWithHttpInfoAsync(new ListScorecardCampaignsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all campaigns.
   *
   * <p>See {@link #listScorecardCampaignsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListCampaignsResponse
   * @throws ApiException if fails to make API call
   */
  public ListCampaignsResponse listScorecardCampaigns(
      ListScorecardCampaignsOptionalParameters parameters) throws ApiException {
    return listScorecardCampaignsWithHttpInfo(parameters).getData();
  }

  /**
   * List all campaigns.
   *
   * <p>See {@link #listScorecardCampaignsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListCampaignsResponse&gt;
   */
  public CompletableFuture<ListCampaignsResponse> listScorecardCampaignsAsync(
      ListScorecardCampaignsOptionalParameters parameters) {
    return listScorecardCampaignsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Fetches all scorecard campaigns. Filters on campaign attributes and on rules combine: a
   * campaign is returned when it matches the campaign filters and contains at least one rule that
   * matches the rule filters.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListCampaignsResponse&gt;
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
  public ApiResponse<ListCampaignsResponse> listScorecardCampaignsWithHttpInfo(
      ListScorecardCampaignsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    String filterCampaignName = parameters.filterCampaignName;
    String filterCampaignStatus = parameters.filterCampaignStatus;
    String filterCampaignOwner = parameters.filterCampaignOwner;
    String filterCampaignId = parameters.filterCampaignId;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleLevel = parameters.filterRuleLevel;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleOwner = parameters.filterRuleOwner;
    String filterRuleScorecardId = parameters.filterRuleScorecardId;
    Boolean filterRuleEnabled = parameters.filterRuleEnabled;
    Boolean filterRuleCustom = parameters.filterRuleCustom;
    String sort = parameters.sort;
    String include = parameters.include;
    Boolean includeMeta = parameters.includeMeta;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/campaigns";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][name]", filterCampaignName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][status]", filterCampaignStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][owner]", filterCampaignOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][id]", filterCampaignId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][level]", filterRuleLevel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][owner]", filterRuleOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][scorecard_id]", filterRuleScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][enabled]", filterRuleEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][custom]", filterRuleCustom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include_meta", includeMeta));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.listScorecardCampaigns",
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
        new GenericType<ListCampaignsResponse>() {});
  }

  /**
   * List all campaigns.
   *
   * <p>See {@link #listScorecardCampaignsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListCampaignsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListCampaignsResponse>>
      listScorecardCampaignsWithHttpInfoAsync(ListScorecardCampaignsOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageLimit = parameters.pageLimit;
    Long pageOffset = parameters.pageOffset;
    String filterCampaignName = parameters.filterCampaignName;
    String filterCampaignStatus = parameters.filterCampaignStatus;
    String filterCampaignOwner = parameters.filterCampaignOwner;
    String filterCampaignId = parameters.filterCampaignId;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleLevel = parameters.filterRuleLevel;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleOwner = parameters.filterRuleOwner;
    String filterRuleScorecardId = parameters.filterRuleScorecardId;
    Boolean filterRuleEnabled = parameters.filterRuleEnabled;
    Boolean filterRuleCustom = parameters.filterRuleCustom;
    String sort = parameters.sort;
    String include = parameters.include;
    Boolean includeMeta = parameters.includeMeta;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/campaigns";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][name]", filterCampaignName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][status]", filterCampaignStatus));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][owner]", filterCampaignOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][id]", filterCampaignId));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][level]", filterRuleLevel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][owner]", filterRuleOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][scorecard_id]", filterRuleScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][enabled]", filterRuleEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][custom]", filterRuleCustom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include_meta", includeMeta));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.listScorecardCampaigns",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListCampaignsResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListCampaignsResponse>() {});
  }

  /** Manage optional parameters to listScorecardOutcomes. */
  public static class ListScorecardOutcomesOptionalParameters {
    private Long pageSize;
    private Long pageOffset;
    private String include;
    private String sort;
    private String fieldsOutcome;
    private String fieldsRule;
    private String filterOutcomeServiceName;
    private String filterOutcomeState;
    private Boolean filterRuleEnabled;
    private Boolean filterRuleIsEnabled;
    private Boolean filterRuleIsCustom;
    private String filterRuleId;
    private String filterRuleName;
    private String filterRuleLevel;
    private String filterRuleOwner;
    private String filterRuleScorecardId;
    private String filterCampaignId;
    private String filterEntityReference;
    private String filterEntityQuery;
    private String filterEntityTags;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of outcomes to return, up to 1000. (optional, default to 1000)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Specific offset to use as the beginning of the returned page. (optional,
     *     default to 0)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Comma-separated list of related resources to return in <code>included</code>:
     *     <code>rule</code>, <code>entity</code>, <code>scorecard</code>, and <code>execution_state
     *     </code> (with <code>rule</code>, the latest evaluation and indexing of each rule).
     *     Unknown values are ignored. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Comma-separated list of fields to sort by: <code>entity</code>, <code>entity.kind
     *     </code>, <code>entity.name</code>, <code>rule</code>, <code>rule.name</code>, <code>
     *     source</code>, <code>state</code>, <code>created_at</code>, <code>modified_at</code>, or
     *     <code>modified_by</code>. Prefix a field with <code>-</code> to sort in descending order.
     *     Unknown fields are ignored. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set fieldsOutcome.
     *
     * @param fieldsOutcome Deprecated. Return only specified values in the outcome attributes.
     *     (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters fieldsOutcome(String fieldsOutcome) {
      this.fieldsOutcome = fieldsOutcome;
      return this;
    }

    /**
     * Set fieldsRule.
     *
     * @param fieldsRule Return only specified values in the included rule details. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters fieldsRule(String fieldsRule) {
      this.fieldsRule = fieldsRule;
      return this;
    }

    /**
     * Set filterOutcomeServiceName.
     *
     * @param filterOutcomeServiceName Deprecated. Filter outcomes on a specific service name. Use
     *     <code>filter[entity][reference]=service:NAME</code> or <code>filter[entity][query]</code>
     *     instead. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterOutcomeServiceName(
        String filterOutcomeServiceName) {
      this.filterOutcomeServiceName = filterOutcomeServiceName;
      return this;
    }

    /**
     * Set filterOutcomeState.
     *
     * @param filterOutcomeState Filter outcomes by state, as a comma-separated list of <code>pass
     *     </code>, <code>fail</code>, <code>skip</code>, and <code>n/a</code> (no data). Other
     *     values return 400. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterOutcomeState(String filterOutcomeState) {
      this.filterOutcomeState = filterOutcomeState;
      return this;
    }

    /**
     * Set filterRuleEnabled.
     *
     * @param filterRuleEnabled Deprecated. Filter outcomes based on whether a rule is enabled or
     *     disabled. Use <code>filter[rule][is_enabled]</code> instead. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleEnabled(Boolean filterRuleEnabled) {
      this.filterRuleEnabled = filterRuleEnabled;
      return this;
    }

    /**
     * Set filterRuleIsEnabled.
     *
     * @param filterRuleIsEnabled Filter outcomes on whether their rule is enabled (<code>true
     *     </code>) or disabled (<code>false</code>). (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleIsEnabled(
        Boolean filterRuleIsEnabled) {
      this.filterRuleIsEnabled = filterRuleIsEnabled;
      return this;
    }

    /**
     * Set filterRuleIsCustom.
     *
     * @param filterRuleIsCustom Filter outcomes on whether their rule is a custom rule (<code>true
     *     </code>) or a built-in rule (<code>false</code>). (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleIsCustom(Boolean filterRuleIsCustom) {
      this.filterRuleIsCustom = filterRuleIsCustom;
      return this;
    }

    /**
     * Set filterRuleId.
     *
     * @param filterRuleId Filter outcomes on rule IDs, as a comma-separated list. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleId(String filterRuleId) {
      this.filterRuleId = filterRuleId;
      return this;
    }

    /**
     * Set filterRuleName.
     *
     * @param filterRuleName Filter outcomes based on rule name. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleName(String filterRuleName) {
      this.filterRuleName = filterRuleName;
      return this;
    }

    /**
     * Set filterRuleLevel.
     *
     * @param filterRuleLevel Filter outcomes on rule levels, as a comma-separated list. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleLevel(String filterRuleLevel) {
      this.filterRuleLevel = filterRuleLevel;
      return this;
    }

    /**
     * Set filterRuleOwner.
     *
     * @param filterRuleOwner Filter outcomes on the team handles that own their rule, as a
     *     comma-separated list. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleOwner(String filterRuleOwner) {
      this.filterRuleOwner = filterRuleOwner;
      return this;
    }

    /**
     * Set filterRuleScorecardId.
     *
     * @param filterRuleScorecardId Filter outcomes on the scorecards of their rule, as a
     *     comma-separated list of scorecard IDs. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterRuleScorecardId(
        String filterRuleScorecardId) {
      this.filterRuleScorecardId = filterRuleScorecardId;
      return this;
    }

    /**
     * Set filterCampaignId.
     *
     * @param filterCampaignId Filter outcomes on the campaigns that contain their entity and rule,
     *     as a comma-separated list of campaign IDs. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterCampaignId(String filterCampaignId) {
      this.filterCampaignId = filterCampaignId;
      return this;
    }

    /**
     * Set filterEntityReference.
     *
     * @param filterEntityReference Filter outcomes on one entity, as an entity reference such as
     *     <code>service:my-service</code>. An invalid reference returns 400. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterEntityReference(
        String filterEntityReference) {
      this.filterEntityReference = filterEntityReference;
      return this;
    }

    /**
     * Set filterEntityQuery.
     *
     * @param filterEntityQuery Filter outcomes with an entity query, such as <code>
     *     kind:service AND team:my-team</code>. An invalid query returns 400. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterEntityQuery(String filterEntityQuery) {
      this.filterEntityQuery = filterEntityQuery;
      return this;
    }

    /**
     * Set filterEntityTags.
     *
     * @param filterEntityTags Filter outcomes on entity tags, as a comma-separated list. An outcome
     *     matches when its entity has any of the tags. (optional)
     * @return ListScorecardOutcomesOptionalParameters
     */
    public ListScorecardOutcomesOptionalParameters filterEntityTags(String filterEntityTags) {
      this.filterEntityTags = filterEntityTags;
      return this;
    }
  }

  /**
   * List all rule outcomes.
   *
   * <p>See {@link #listScorecardOutcomesWithHttpInfo}.
   *
   * @return OutcomesResponse
   * @throws ApiException if fails to make API call
   */
  public OutcomesResponse listScorecardOutcomes() throws ApiException {
    return listScorecardOutcomesWithHttpInfo(new ListScorecardOutcomesOptionalParameters())
        .getData();
  }

  /**
   * List all rule outcomes.
   *
   * <p>See {@link #listScorecardOutcomesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;OutcomesResponse&gt;
   */
  public CompletableFuture<OutcomesResponse> listScorecardOutcomesAsync() {
    return listScorecardOutcomesWithHttpInfoAsync(new ListScorecardOutcomesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all rule outcomes.
   *
   * <p>See {@link #listScorecardOutcomesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return OutcomesResponse
   * @throws ApiException if fails to make API call
   */
  public OutcomesResponse listScorecardOutcomes(ListScorecardOutcomesOptionalParameters parameters)
      throws ApiException {
    return listScorecardOutcomesWithHttpInfo(parameters).getData();
  }

  /**
   * List all rule outcomes.
   *
   * <p>See {@link #listScorecardOutcomesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;OutcomesResponse&gt;
   */
  public CompletableFuture<OutcomesResponse> listScorecardOutcomesAsync(
      ListScorecardOutcomesOptionalParameters parameters) {
    return listScorecardOutcomesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all rule outcomes.
   *
   * <p>See {@link #listScorecardOutcomesWithHttpInfo}.
   *
   * @return PaginationIterable&lt;OutcomesResponseDataItem&gt;
   */
  public PaginationIterable<OutcomesResponseDataItem> listScorecardOutcomesWithPagination() {
    ListScorecardOutcomesOptionalParameters parameters =
        new ListScorecardOutcomesOptionalParameters();
    return listScorecardOutcomesWithPagination(parameters);
  }

  /**
   * List all rule outcomes.
   *
   * <p>See {@link #listScorecardOutcomesWithHttpInfo}.
   *
   * @return OutcomesResponse
   */
  public PaginationIterable<OutcomesResponseDataItem> listScorecardOutcomesWithPagination(
      ListScorecardOutcomesOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageOffset";
    Boolean valueSetterParamOptional = true;
    Long limit;

    if (parameters.pageSize == null) {
      limit = 1000l;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listScorecardOutcomes",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Fetches rule outcomes. The request must have at least one of these filters, or it returns 400:
   * <code>filter[rule][id]</code>, <code>filter[rule][scorecard_id]</code>, <code>
   * filter[rule][name]</code>, <code>filter[rule][level]</code>, <code>filter[rule][owner]</code>,
   * <code>filter[rule][is_enabled]</code>, <code>filter[rule][is_custom]</code>, <code>
   * filter[campaign][id]</code>, <code>filter[entity][tags]</code>, <code>filter[entity][query]
   * </code>, <code>filter[entity][reference]</code>, or the deprecated <code>
   * filter[outcome][service_name]</code>. To list the outcomes of every enabled rule, add <code>
   * filter[rule][is_enabled]=true</code>. Outcomes written through the API show up after
   * asynchronous processing, usually within a few minutes.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;OutcomesResponse&gt;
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
  public ApiResponse<OutcomesResponse> listScorecardOutcomesWithHttpInfo(
      ListScorecardOutcomesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageOffset = parameters.pageOffset;
    String include = parameters.include;
    String sort = parameters.sort;
    String fieldsOutcome = parameters.fieldsOutcome;
    String fieldsRule = parameters.fieldsRule;
    String filterOutcomeServiceName = parameters.filterOutcomeServiceName;
    String filterOutcomeState = parameters.filterOutcomeState;
    Boolean filterRuleEnabled = parameters.filterRuleEnabled;
    Boolean filterRuleIsEnabled = parameters.filterRuleIsEnabled;
    Boolean filterRuleIsCustom = parameters.filterRuleIsCustom;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleLevel = parameters.filterRuleLevel;
    String filterRuleOwner = parameters.filterRuleOwner;
    String filterRuleScorecardId = parameters.filterRuleScorecardId;
    String filterCampaignId = parameters.filterCampaignId;
    String filterEntityReference = parameters.filterEntityReference;
    String filterEntityQuery = parameters.filterEntityQuery;
    String filterEntityTags = parameters.filterEntityTags;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/outcomes";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[outcome]", fieldsOutcome));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[rule]", fieldsRule));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[outcome][service_name]", filterOutcomeServiceName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[outcome][state]", filterOutcomeState));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][enabled]", filterRuleEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_enabled]", filterRuleIsEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_custom]", filterRuleIsCustom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][level]", filterRuleLevel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][owner]", filterRuleOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][scorecard_id]", filterRuleScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][id]", filterCampaignId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][reference]", filterEntityReference));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][query]", filterEntityQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][tags]", filterEntityTags));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.listScorecardOutcomes",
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
        new GenericType<OutcomesResponse>() {});
  }

  /**
   * List all rule outcomes.
   *
   * <p>See {@link #listScorecardOutcomesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;OutcomesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<OutcomesResponse>> listScorecardOutcomesWithHttpInfoAsync(
      ListScorecardOutcomesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageOffset = parameters.pageOffset;
    String include = parameters.include;
    String sort = parameters.sort;
    String fieldsOutcome = parameters.fieldsOutcome;
    String fieldsRule = parameters.fieldsRule;
    String filterOutcomeServiceName = parameters.filterOutcomeServiceName;
    String filterOutcomeState = parameters.filterOutcomeState;
    Boolean filterRuleEnabled = parameters.filterRuleEnabled;
    Boolean filterRuleIsEnabled = parameters.filterRuleIsEnabled;
    Boolean filterRuleIsCustom = parameters.filterRuleIsCustom;
    String filterRuleId = parameters.filterRuleId;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleLevel = parameters.filterRuleLevel;
    String filterRuleOwner = parameters.filterRuleOwner;
    String filterRuleScorecardId = parameters.filterRuleScorecardId;
    String filterCampaignId = parameters.filterCampaignId;
    String filterEntityReference = parameters.filterEntityReference;
    String filterEntityQuery = parameters.filterEntityQuery;
    String filterEntityTags = parameters.filterEntityTags;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/outcomes";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[outcome]", fieldsOutcome));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[rule]", fieldsRule));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[outcome][service_name]", filterOutcomeServiceName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[outcome][state]", filterOutcomeState));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][enabled]", filterRuleEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_enabled]", filterRuleIsEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_custom]", filterRuleIsCustom));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][level]", filterRuleLevel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][owner]", filterRuleOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][scorecard_id]", filterRuleScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][id]", filterCampaignId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][reference]", filterEntityReference));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][query]", filterEntityQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][tags]", filterEntityTags));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.listScorecardOutcomes",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<OutcomesResponse>> result = new CompletableFuture<>();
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
        new GenericType<OutcomesResponse>() {});
  }

  /** Manage optional parameters to listScorecardRules. */
  public static class ListScorecardRulesOptionalParameters {
    private Long pageSize;
    private Long pageOffset;
    private String include;
    private String filterRuleId;
    private Boolean filterRuleEnabled;
    private Boolean filterRuleCustom;
    private String filterRuleName;
    private String filterRuleDescription;
    private String fieldsRule;
    private String fieldsScorecard;

    /**
     * Set pageSize.
     *
     * @param pageSize Number of items to return per page. The maximum allowed value is 100.
     *     (optional, default to 10)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Specific offset to use as the beginning of the returned page. (optional,
     *     default to 0)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set include.
     *
     * @param include Comma-separated list of related resources to return in <code>included</code>.
     *     Unknown values are ignored. - <code>scorecard</code>: the scorecard of each rule. -
     *     <code>policy_scope</code>: the entities each rule applies to. - <code>
     *     policy_scope_diagnostics</code>: the parts of a legacy <code>scope_query</code> that the
     *     policy scope cannot express. - <code>scope</code>: the legacy scope of each rule. Use
     *     <code>policy_scope</code> instead. - <code>template</code>: the default DDSQL query of
     *     built-in rules. - <code>execution_state</code>: the latest evaluation and indexing of
     *     each rule, to know when its outcomes are up to date. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters include(String include) {
      this.include = include;
      return this;
    }

    /**
     * Set filterRuleId.
     *
     * @param filterRuleId Filter the rules on rule IDs, as a comma-separated list. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters filterRuleId(String filterRuleId) {
      this.filterRuleId = filterRuleId;
      return this;
    }

    /**
     * Set filterRuleEnabled.
     *
     * @param filterRuleEnabled Filter for enabled rules only. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters filterRuleEnabled(Boolean filterRuleEnabled) {
      this.filterRuleEnabled = filterRuleEnabled;
      return this;
    }

    /**
     * Set filterRuleCustom.
     *
     * @param filterRuleCustom Filter for custom rules only. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters filterRuleCustom(Boolean filterRuleCustom) {
      this.filterRuleCustom = filterRuleCustom;
      return this;
    }

    /**
     * Set filterRuleName.
     *
     * @param filterRuleName Filter rules on the rule name. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters filterRuleName(String filterRuleName) {
      this.filterRuleName = filterRuleName;
      return this;
    }

    /**
     * Set filterRuleDescription.
     *
     * @param filterRuleDescription Filter rules on the rule description. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters filterRuleDescription(
        String filterRuleDescription) {
      this.filterRuleDescription = filterRuleDescription;
      return this;
    }

    /**
     * Set fieldsRule.
     *
     * @param fieldsRule Return only specific fields in the response for rule attributes. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters fieldsRule(String fieldsRule) {
      this.fieldsRule = fieldsRule;
      return this;
    }

    /**
     * Set fieldsScorecard.
     *
     * @param fieldsScorecard Return only specific fields in the included response for scorecard
     *     attributes. (optional)
     * @return ListScorecardRulesOptionalParameters
     */
    public ListScorecardRulesOptionalParameters fieldsScorecard(String fieldsScorecard) {
      this.fieldsScorecard = fieldsScorecard;
      return this;
    }
  }

  /**
   * List all rules.
   *
   * <p>See {@link #listScorecardRulesWithHttpInfo}.
   *
   * @return ListRulesResponse
   * @throws ApiException if fails to make API call
   */
  public ListRulesResponse listScorecardRules() throws ApiException {
    return listScorecardRulesWithHttpInfo(new ListScorecardRulesOptionalParameters()).getData();
  }

  /**
   * List all rules.
   *
   * <p>See {@link #listScorecardRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListRulesResponse&gt;
   */
  public CompletableFuture<ListRulesResponse> listScorecardRulesAsync() {
    return listScorecardRulesWithHttpInfoAsync(new ListScorecardRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all rules.
   *
   * <p>See {@link #listScorecardRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListRulesResponse
   * @throws ApiException if fails to make API call
   */
  public ListRulesResponse listScorecardRules(ListScorecardRulesOptionalParameters parameters)
      throws ApiException {
    return listScorecardRulesWithHttpInfo(parameters).getData();
  }

  /**
   * List all rules.
   *
   * <p>See {@link #listScorecardRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListRulesResponse&gt;
   */
  public CompletableFuture<ListRulesResponse> listScorecardRulesAsync(
      ListScorecardRulesOptionalParameters parameters) {
    return listScorecardRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all rules.
   *
   * <p>See {@link #listScorecardRulesWithHttpInfo}.
   *
   * @return PaginationIterable&lt;ListRulesResponseDataItem&gt;
   */
  public PaginationIterable<ListRulesResponseDataItem> listScorecardRulesWithPagination() {
    ListScorecardRulesOptionalParameters parameters = new ListScorecardRulesOptionalParameters();
    return listScorecardRulesWithPagination(parameters);
  }

  /**
   * List all rules.
   *
   * <p>See {@link #listScorecardRulesWithHttpInfo}.
   *
   * @return ListRulesResponse
   */
  public PaginationIterable<ListRulesResponseDataItem> listScorecardRulesWithPagination(
      ListScorecardRulesOptionalParameters parameters) {
    String resultsPath = "getData";
    String valueGetterPath = "";
    String valueSetterPath = "pageOffset";
    Boolean valueSetterParamOptional = true;
    Long limit;

    if (parameters.pageSize == null) {
      limit = 10l;
      parameters.pageSize(limit);
    } else {
      limit = parameters.pageSize;
    }

    LinkedHashMap<String, Object> args = new LinkedHashMap<String, Object>();
    args.put("optionalParams", parameters);

    PaginationIterable iterator =
        new PaginationIterable(
            this,
            "listScorecardRules",
            resultsPath,
            valueGetterPath,
            valueSetterPath,
            valueSetterParamOptional,
            true,
            false,
            limit,
            args,
            0);

    return iterator;
  }

  /**
   * Fetch all rules.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListRulesResponse&gt;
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
  public ApiResponse<ListRulesResponse> listScorecardRulesWithHttpInfo(
      ListScorecardRulesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageOffset = parameters.pageOffset;
    String include = parameters.include;
    String filterRuleId = parameters.filterRuleId;
    Boolean filterRuleEnabled = parameters.filterRuleEnabled;
    Boolean filterRuleCustom = parameters.filterRuleCustom;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleDescription = parameters.filterRuleDescription;
    String fieldsRule = parameters.fieldsRule;
    String fieldsScorecard = parameters.fieldsScorecard;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][enabled]", filterRuleEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][custom]", filterRuleCustom));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][description]", filterRuleDescription));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[rule]", fieldsRule));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "fields[scorecard]", fieldsScorecard));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.listScorecardRules",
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
        new GenericType<ListRulesResponse>() {});
  }

  /**
   * List all rules.
   *
   * <p>See {@link #listScorecardRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListRulesResponse>> listScorecardRulesWithHttpInfoAsync(
      ListScorecardRulesOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageOffset = parameters.pageOffset;
    String include = parameters.include;
    String filterRuleId = parameters.filterRuleId;
    Boolean filterRuleEnabled = parameters.filterRuleEnabled;
    Boolean filterRuleCustom = parameters.filterRuleCustom;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleDescription = parameters.filterRuleDescription;
    String fieldsRule = parameters.fieldsRule;
    String fieldsScorecard = parameters.fieldsScorecard;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "include", include));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][enabled]", filterRuleEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][custom]", filterRuleCustom));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][description]", filterRuleDescription));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[rule]", fieldsRule));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "fields[scorecard]", fieldsScorecard));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.listScorecardRules",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListRulesResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListRulesResponse>() {});
  }

  /** Manage optional parameters to listScorecards. */
  public static class ListScorecardsOptionalParameters {
    private Long pageOffset;
    private Long pageSize;
    private String filterScorecardId;
    private String filterScorecardName;
    private String filterScorecardDescription;

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset for pagination. (optional, default to 0)
     * @return ListScorecardsOptionalParameters
     */
    public ListScorecardsOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Maximum number of scorecards to return. (optional, default to 100)
     * @return ListScorecardsOptionalParameters
     */
    public ListScorecardsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set filterScorecardId.
     *
     * @param filterScorecardId Filter by scorecard ID. (optional)
     * @return ListScorecardsOptionalParameters
     */
    public ListScorecardsOptionalParameters filterScorecardId(String filterScorecardId) {
      this.filterScorecardId = filterScorecardId;
      return this;
    }

    /**
     * Set filterScorecardName.
     *
     * @param filterScorecardName Filter by scorecard name (partial match). (optional)
     * @return ListScorecardsOptionalParameters
     */
    public ListScorecardsOptionalParameters filterScorecardName(String filterScorecardName) {
      this.filterScorecardName = filterScorecardName;
      return this;
    }

    /**
     * Set filterScorecardDescription.
     *
     * @param filterScorecardDescription Filter by scorecard description (partial match). (optional)
     * @return ListScorecardsOptionalParameters
     */
    public ListScorecardsOptionalParameters filterScorecardDescription(
        String filterScorecardDescription) {
      this.filterScorecardDescription = filterScorecardDescription;
      return this;
    }
  }

  /**
   * List all scorecards.
   *
   * <p>See {@link #listScorecardsWithHttpInfo}.
   *
   * @return ListScorecardsResponse
   * @throws ApiException if fails to make API call
   */
  public ListScorecardsResponse listScorecards() throws ApiException {
    return listScorecardsWithHttpInfo(new ListScorecardsOptionalParameters()).getData();
  }

  /**
   * List all scorecards.
   *
   * <p>See {@link #listScorecardsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListScorecardsResponse&gt;
   */
  public CompletableFuture<ListScorecardsResponse> listScorecardsAsync() {
    return listScorecardsWithHttpInfoAsync(new ListScorecardsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all scorecards.
   *
   * <p>See {@link #listScorecardsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListScorecardsResponse
   * @throws ApiException if fails to make API call
   */
  public ListScorecardsResponse listScorecards(ListScorecardsOptionalParameters parameters)
      throws ApiException {
    return listScorecardsWithHttpInfo(parameters).getData();
  }

  /**
   * List all scorecards.
   *
   * <p>See {@link #listScorecardsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListScorecardsResponse&gt;
   */
  public CompletableFuture<ListScorecardsResponse> listScorecardsAsync(
      ListScorecardsOptionalParameters parameters) {
    return listScorecardsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Fetches all scorecards.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListScorecardsResponse&gt;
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
  public ApiResponse<ListScorecardsResponse> listScorecardsWithHttpInfo(
      ListScorecardsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageSize = parameters.pageSize;
    String filterScorecardId = parameters.filterScorecardId;
    String filterScorecardName = parameters.filterScorecardName;
    String filterScorecardDescription = parameters.filterScorecardDescription;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/scorecards";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[scorecard][id]", filterScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[scorecard][name]", filterScorecardName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[scorecard][description]", filterScorecardDescription));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.listScorecards",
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
        new GenericType<ListScorecardsResponse>() {});
  }

  /**
   * List all scorecards.
   *
   * <p>See {@link #listScorecardsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListScorecardsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListScorecardsResponse>> listScorecardsWithHttpInfoAsync(
      ListScorecardsOptionalParameters parameters) {
    Object localVarPostBody = null;
    Long pageOffset = parameters.pageOffset;
    Long pageSize = parameters.pageSize;
    String filterScorecardId = parameters.filterScorecardId;
    String filterScorecardName = parameters.filterScorecardName;
    String filterScorecardDescription = parameters.filterScorecardDescription;
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/scorecards";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[scorecard][id]", filterScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[scorecard][name]", filterScorecardName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[scorecard][description]", filterScorecardDescription));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.listScorecards",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListScorecardsResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListScorecardsResponse>() {});
  }

  /** Manage optional parameters to listScorecardScores. */
  public static class ListScorecardScoresOptionalParameters {
    private String filterRuleId;
    private String filterRuleName;
    private String filterRuleLevel;
    private String filterRuleScorecardId;
    private Boolean filterRuleIsCustom;
    private Boolean filterRuleIsEnabled;
    private String filterRuleOwner;
    private String filterCampaignId;
    private String filterEntityReference;
    private String filterEntityQuery;
    private String filterEntityTags;
    private String fieldsScore;
    private String sort;
    private Long pageOffset;
    private Long pageSize;
    private Long pageLimit;

    /**
     * Set filterRuleId.
     *
     * @param filterRuleId Filter scores by rule ID(s), comma-separated. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterRuleId(String filterRuleId) {
      this.filterRuleId = filterRuleId;
      return this;
    }

    /**
     * Set filterRuleName.
     *
     * @param filterRuleName Filter scores by rule name. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterRuleName(String filterRuleName) {
      this.filterRuleName = filterRuleName;
      return this;
    }

    /**
     * Set filterRuleLevel.
     *
     * @param filterRuleLevel Filter scores by rule level(s), comma-separated. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterRuleLevel(String filterRuleLevel) {
      this.filterRuleLevel = filterRuleLevel;
      return this;
    }

    /**
     * Set filterRuleScorecardId.
     *
     * @param filterRuleScorecardId Filter scores by scorecard ID(s), comma-separated. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterRuleScorecardId(
        String filterRuleScorecardId) {
      this.filterRuleScorecardId = filterRuleScorecardId;
      return this;
    }

    /**
     * Set filterRuleIsCustom.
     *
     * @param filterRuleIsCustom Filter scores to show only custom rules. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterRuleIsCustom(Boolean filterRuleIsCustom) {
      this.filterRuleIsCustom = filterRuleIsCustom;
      return this;
    }

    /**
     * Set filterRuleIsEnabled.
     *
     * @param filterRuleIsEnabled Filter scores to show only enabled rules. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterRuleIsEnabled(Boolean filterRuleIsEnabled) {
      this.filterRuleIsEnabled = filterRuleIsEnabled;
      return this;
    }

    /**
     * Set filterRuleOwner.
     *
     * @param filterRuleOwner Filter scores by the team handles that own the rules, comma-separated.
     *     (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterRuleOwner(String filterRuleOwner) {
      this.filterRuleOwner = filterRuleOwner;
      return this;
    }

    /**
     * Set filterCampaignId.
     *
     * @param filterCampaignId Filter scores to the entities and rules of these campaigns, as a
     *     comma-separated list of campaign IDs. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterCampaignId(String filterCampaignId) {
      this.filterCampaignId = filterCampaignId;
      return this;
    }

    /**
     * Set filterEntityReference.
     *
     * @param filterEntityReference Filter scores to one entity, as an entity reference such as
     *     <code>service:my-service</code>. An invalid reference returns 400. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterEntityReference(
        String filterEntityReference) {
      this.filterEntityReference = filterEntityReference;
      return this;
    }

    /**
     * Set filterEntityQuery.
     *
     * @param filterEntityQuery Filter scores with an entity query, such as <code>
     *     kind:service AND team:my-team</code>. Use it for entity tags, facets, negations, and
     *     wildcards. An invalid query returns 400. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterEntityQuery(String filterEntityQuery) {
      this.filterEntityQuery = filterEntityQuery;
      return this;
    }

    /**
     * Set filterEntityTags.
     *
     * @param filterEntityTags Filter scores on entity tags, as a comma-separated list. An entity
     *     matches when it has any of the tags. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters filterEntityTags(String filterEntityTags) {
      this.filterEntityTags = filterEntityTags;
      return this;
    }

    /**
     * Set fieldsScore.
     *
     * @param fieldsScore Sparse fieldset for scores: return only these score attributes. <code>
     *     level</code> (with <code>by-entity</code>) adds the rule level, and <code>total_entities
     *     </code> (with <code>by-team</code>) adds the number of entities. Requesting both returns
     *     400. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters fieldsScore(String fieldsScore) {
      this.fieldsScore = fieldsScore;
      return this;
    }

    /**
     * Set sort.
     *
     * @param sort Comma-separated list of fields to sort by: <code>score</code>, <code>id</code>,
     *     <code>count</code> (the denominator), <code>total_fail</code>, or <code>entity_name
     *     </code> (with <code>by-entity</code> only). Prefix a field with <code>-</code> to sort in
     *     descending order. Other fields are ignored. (optional)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters sort(String sort) {
      this.sort = sort;
      return this;
    }

    /**
     * Set pageOffset.
     *
     * @param pageOffset Offset for pagination. (optional, default to 0)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters pageOffset(Long pageOffset) {
      this.pageOffset = pageOffset;
      return this;
    }

    /**
     * Set pageSize.
     *
     * @param pageSize Number of scores to return, up to 10,000. Larger values are lowered to
     *     10,000. (optional, default to 1000)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageLimit.
     *
     * @param pageLimit Deprecated. Number of scores to return, up to 10,000. Use <code>page[size]
     *     </code> instead. (optional, default to 1000)
     * @return ListScorecardScoresOptionalParameters
     */
    public ListScorecardScoresOptionalParameters pageLimit(Long pageLimit) {
      this.pageLimit = pageLimit;
      return this;
    }
  }

  /**
   * List all scores.
   *
   * <p>See {@link #listScorecardScoresWithHttpInfo}.
   *
   * @param aggregation The type of scores being requested. (required)
   * @return ListScorecardScoresResponse
   * @throws ApiException if fails to make API call
   */
  public ListScorecardScoresResponse listScorecardScores(ScorecardScoresAggregation aggregation)
      throws ApiException {
    return listScorecardScoresWithHttpInfo(aggregation, new ListScorecardScoresOptionalParameters())
        .getData();
  }

  /**
   * List all scores.
   *
   * <p>See {@link #listScorecardScoresWithHttpInfoAsync}.
   *
   * @param aggregation The type of scores being requested. (required)
   * @return CompletableFuture&lt;ListScorecardScoresResponse&gt;
   */
  public CompletableFuture<ListScorecardScoresResponse> listScorecardScoresAsync(
      ScorecardScoresAggregation aggregation) {
    return listScorecardScoresWithHttpInfoAsync(
            aggregation, new ListScorecardScoresOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all scores.
   *
   * <p>See {@link #listScorecardScoresWithHttpInfo}.
   *
   * @param aggregation The type of scores being requested. (required)
   * @param parameters Optional parameters for the request.
   * @return ListScorecardScoresResponse
   * @throws ApiException if fails to make API call
   */
  public ListScorecardScoresResponse listScorecardScores(
      ScorecardScoresAggregation aggregation, ListScorecardScoresOptionalParameters parameters)
      throws ApiException {
    return listScorecardScoresWithHttpInfo(aggregation, parameters).getData();
  }

  /**
   * List all scores.
   *
   * <p>See {@link #listScorecardScoresWithHttpInfoAsync}.
   *
   * @param aggregation The type of scores being requested. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListScorecardScoresResponse&gt;
   */
  public CompletableFuture<ListScorecardScoresResponse> listScorecardScoresAsync(
      ScorecardScoresAggregation aggregation, ListScorecardScoresOptionalParameters parameters) {
    return listScorecardScoresWithHttpInfoAsync(aggregation, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Returns a list of scorecard scores for each aggregation type, with score breakdowns.
   *
   * @param aggregation The type of scores being requested. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListScorecardScoresResponse&gt;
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
  public ApiResponse<ListScorecardScoresResponse> listScorecardScoresWithHttpInfo(
      ScorecardScoresAggregation aggregation, ListScorecardScoresOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'aggregation' is set
    if (aggregation == null) {
      throw new ApiException(
          400, "Missing the required parameter 'aggregation' when calling listScorecardScores");
    }
    String filterRuleId = parameters.filterRuleId;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleLevel = parameters.filterRuleLevel;
    String filterRuleScorecardId = parameters.filterRuleScorecardId;
    Boolean filterRuleIsCustom = parameters.filterRuleIsCustom;
    Boolean filterRuleIsEnabled = parameters.filterRuleIsEnabled;
    String filterRuleOwner = parameters.filterRuleOwner;
    String filterCampaignId = parameters.filterCampaignId;
    String filterEntityReference = parameters.filterEntityReference;
    String filterEntityQuery = parameters.filterEntityQuery;
    String filterEntityTags = parameters.filterEntityTags;
    String fieldsScore = parameters.fieldsScore;
    String sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageSize = parameters.pageSize;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/scores/{aggregation}"
            .replaceAll(
                "\\{" + "aggregation" + "\\}", apiClient.escapeString(aggregation.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][level]", filterRuleLevel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][scorecard_id]", filterRuleScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_custom]", filterRuleIsCustom));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_enabled]", filterRuleIsEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][owner]", filterRuleOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][id]", filterCampaignId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][reference]", filterEntityReference));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][query]", filterEntityQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][tags]", filterEntityTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[score]", fieldsScore));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.listScorecardScores",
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
        new GenericType<ListScorecardScoresResponse>() {});
  }

  /**
   * List all scores.
   *
   * <p>See {@link #listScorecardScoresWithHttpInfo}.
   *
   * @param aggregation The type of scores being requested. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListScorecardScoresResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListScorecardScoresResponse>>
      listScorecardScoresWithHttpInfoAsync(
          ScorecardScoresAggregation aggregation,
          ListScorecardScoresOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'aggregation' is set
    if (aggregation == null) {
      CompletableFuture<ApiResponse<ListScorecardScoresResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'aggregation' when calling listScorecardScores"));
      return result;
    }
    String filterRuleId = parameters.filterRuleId;
    String filterRuleName = parameters.filterRuleName;
    String filterRuleLevel = parameters.filterRuleLevel;
    String filterRuleScorecardId = parameters.filterRuleScorecardId;
    Boolean filterRuleIsCustom = parameters.filterRuleIsCustom;
    Boolean filterRuleIsEnabled = parameters.filterRuleIsEnabled;
    String filterRuleOwner = parameters.filterRuleOwner;
    String filterCampaignId = parameters.filterCampaignId;
    String filterEntityReference = parameters.filterEntityReference;
    String filterEntityQuery = parameters.filterEntityQuery;
    String filterEntityTags = parameters.filterEntityTags;
    String fieldsScore = parameters.fieldsScore;
    String sort = parameters.sort;
    Long pageOffset = parameters.pageOffset;
    Long pageSize = parameters.pageSize;
    Long pageLimit = parameters.pageLimit;
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/scores/{aggregation}"
            .replaceAll(
                "\\{" + "aggregation" + "\\}", apiClient.escapeString(aggregation.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[rule][id]", filterRuleId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][name]", filterRuleName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][level]", filterRuleLevel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][scorecard_id]", filterRuleScorecardId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_custom]", filterRuleIsCustom));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][is_enabled]", filterRuleIsEnabled));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[rule][owner]", filterRuleOwner));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[campaign][id]", filterCampaignId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][reference]", filterEntityReference));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][query]", filterEntityQuery));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[entity][tags]", filterEntityTags));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "fields[score]", fieldsScore));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "sort", sort));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[offset]", pageOffset));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[limit]", pageLimit));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.listScorecardScores",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListScorecardScoresResponse>> result =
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
        new GenericType<ListScorecardScoresResponse>() {});
  }

  /**
   * Unlink the workflow from a rule.
   *
   * <p>See {@link #unlinkWorkflowFromScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @throws ApiException if fails to make API call
   */
  public void unlinkWorkflowFromScorecardRule(String ruleId) throws ApiException {
    unlinkWorkflowFromScorecardRuleWithHttpInfo(ruleId);
  }

  /**
   * Unlink the workflow from a rule.
   *
   * <p>See {@link #unlinkWorkflowFromScorecardRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> unlinkWorkflowFromScorecardRuleAsync(String ruleId) {
    return unlinkWorkflowFromScorecardRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Removes the link between a rule and its workflow. The workflow itself is not changed and keeps
   * running on its own trigger. Returns 204 also when no workflow is linked.
   *
   * @param ruleId The ID of the rule. (required)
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
  public ApiResponse<Void> unlinkWorkflowFromScorecardRuleWithHttpInfo(String ruleId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "unlinkWorkflowFromScorecardRule";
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
          "Missing the required parameter 'ruleId' when calling unlinkWorkflowFromScorecardRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}/workflow"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.unlinkWorkflowFromScorecardRule",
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
   * Unlink the workflow from a rule.
   *
   * <p>See {@link #unlinkWorkflowFromScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> unlinkWorkflowFromScorecardRuleWithHttpInfoAsync(
      String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "unlinkWorkflowFromScorecardRule";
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
                  + " unlinkWorkflowFromScorecardRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}/workflow"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.unlinkWorkflowFromScorecardRule",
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
   * Update a campaign.
   *
   * <p>See {@link #updateScorecardCampaignWithHttpInfo}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param body Campaign data. (required)
   * @return CampaignResponse
   * @throws ApiException if fails to make API call
   */
  public CampaignResponse updateScorecardCampaign(String campaignId, UpdateCampaignRequest body)
      throws ApiException {
    return updateScorecardCampaignWithHttpInfo(campaignId, body).getData();
  }

  /**
   * Update a campaign.
   *
   * <p>See {@link #updateScorecardCampaignWithHttpInfoAsync}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param body Campaign data. (required)
   * @return CompletableFuture&lt;CampaignResponse&gt;
   */
  public CompletableFuture<CampaignResponse> updateScorecardCampaignAsync(
      String campaignId, UpdateCampaignRequest body) {
    return updateScorecardCampaignWithHttpInfoAsync(campaignId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Updates an existing campaign, selected by ID or key: a <code>campaign_id</code> that is a UUID
   * is read as the campaign ID; any other value is read as the campaign key. The update replaces
   * the campaign; see the request attributes for the fields that are required or cleared. The ID
   * and the key of a campaign cannot be changed.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param body Campaign data. (required)
   * @return ApiResponse&lt;CampaignResponse&gt;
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
  public ApiResponse<CampaignResponse> updateScorecardCampaignWithHttpInfo(
      String campaignId, UpdateCampaignRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'campaignId' is set
    if (campaignId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'campaignId' when calling updateScorecardCampaign");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateScorecardCampaign");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/campaigns/{campaign_id}"
            .replaceAll(
                "\\{" + "campaign_id" + "\\}", apiClient.escapeString(campaignId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.updateScorecardCampaign",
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
        new GenericType<CampaignResponse>() {});
  }

  /**
   * Update a campaign.
   *
   * <p>See {@link #updateScorecardCampaignWithHttpInfo}.
   *
   * @param campaignId Campaign ID or key. (required)
   * @param body Campaign data. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;CampaignResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<CampaignResponse>> updateScorecardCampaignWithHttpInfoAsync(
      String campaignId, UpdateCampaignRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'campaignId' is set
    if (campaignId == null) {
      CompletableFuture<ApiResponse<CampaignResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'campaignId' when calling updateScorecardCampaign"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<CampaignResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateScorecardCampaign"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/campaigns/{campaign_id}"
            .replaceAll(
                "\\{" + "campaign_id" + "\\}", apiClient.escapeString(campaignId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.updateScorecardCampaign",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<CampaignResponse>> result = new CompletableFuture<>();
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
        new GenericType<CampaignResponse>() {});
  }

  /**
   * Update Scorecard outcomes.
   *
   * <p>See {@link #updateScorecardOutcomesWithHttpInfo}.
   *
   * @param body Set of scorecard outcomes. (required)
   * @throws ApiException if fails to make API call
   */
  public void updateScorecardOutcomes(UpdateOutcomesAsyncRequest body) throws ApiException {
    updateScorecardOutcomesWithHttpInfo(body);
  }

  /**
   * Update Scorecard outcomes.
   *
   * <p>See {@link #updateScorecardOutcomesWithHttpInfoAsync}.
   *
   * @param body Set of scorecard outcomes. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> updateScorecardOutcomesAsync(UpdateOutcomesAsyncRequest body) {
    return updateScorecardOutcomesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Updates multiple scorecard rule outcomes in a single batched request.
   *
   * @param body Set of scorecard outcomes. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 202 </td><td> Accepted </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> updateScorecardOutcomesWithHttpInfo(UpdateOutcomesAsyncRequest body)
      throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateScorecardOutcomes");
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/outcomes";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.updateScorecardOutcomes",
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
   * Update Scorecard outcomes.
   *
   * <p>See {@link #updateScorecardOutcomesWithHttpInfo}.
   *
   * @param body Set of scorecard outcomes. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> updateScorecardOutcomesWithHttpInfoAsync(
      UpdateOutcomesAsyncRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateScorecardOutcomes"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/scorecard/outcomes";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.updateScorecardOutcomes",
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

  /**
   * Update an existing scorecard rule.
   *
   * <p>See {@link #updateScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body Rule attributes. (required)
   * @return UpdateRuleResponse
   * @throws ApiException if fails to make API call
   */
  public UpdateRuleResponse updateScorecardRule(String ruleId, UpdateRuleRequest body)
      throws ApiException {
    return updateScorecardRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update an existing scorecard rule.
   *
   * <p>See {@link #updateScorecardRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body Rule attributes. (required)
   * @return CompletableFuture&lt;UpdateRuleResponse&gt;
   */
  public CompletableFuture<UpdateRuleResponse> updateScorecardRuleAsync(
      String ruleId, UpdateRuleRequest body) {
    return updateScorecardRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Updates an existing rule. The update replaces the rule: an omitted <code>description</code>,
   * <code>owner</code>, or scope is cleared, and an omitted <code>enabled</code> becomes <code>true
   * </code>. An omitted <code>level</code> is kept, and omitting both <code>policy_type</code> and
   * <code>policy_definition</code> keeps the stored policy. For a rule defined in a Git repository,
   * the policy and scope in the request are ignored. A rule name already used in the organization,
   * an unknown <code>scorecard_id</code>, or an invalid DDSQL query returns 400. For an invalid
   * query, the <code>code</code> field of the error in the raw response body is the reason, such as
   * <code>invalid_syntax</code> or <code>missing_columns</code>.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body Rule attributes. (required)
   * @return ApiResponse&lt;UpdateRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Rule updated successfully </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<UpdateRuleResponse> updateScorecardRuleWithHttpInfo(
      String ruleId, UpdateRuleRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling updateScorecardRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateScorecardRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ScorecardsApi.updateScorecardRule",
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
        new GenericType<UpdateRuleResponse>() {});
  }

  /**
   * Update an existing scorecard rule.
   *
   * <p>See {@link #updateScorecardRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the rule. (required)
   * @param body Rule attributes. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;UpdateRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<UpdateRuleResponse>> updateScorecardRuleWithHttpInfoAsync(
      String ruleId, UpdateRuleRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<UpdateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'ruleId' when calling updateScorecardRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<UpdateRuleResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'body' when calling updateScorecardRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/scorecard/rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ScorecardsApi.updateScorecardRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<UpdateRuleResponse>> result = new CompletableFuture<>();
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
        new GenericType<UpdateRuleResponse>() {});
  }
}
