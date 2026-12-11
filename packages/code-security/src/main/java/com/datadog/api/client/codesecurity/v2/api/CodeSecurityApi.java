package com.datadog.api.client.codesecurity.v2.api;

import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRuleCreateRequest;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRulePlatform;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRulePublishRequest;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRuleResponse;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRuleRevisionsResponse;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRuleUpdateRequest;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRuleValidationRequest;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRuleValidationResponse;
import com.datadog.api.client.codesecurity.v2.model.SecurityIaCCustomRulesResponse;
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
public class CodeSecurityApi {
  private ApiClient apiClient;

  public CodeSecurityApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public CodeSecurityApi(ApiClient apiClient) {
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
   * Create an IaC custom rule.
   *
   * <p>See {@link #createSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityIaCCustomRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRuleResponse createSecurityIaCCustomRule(
      SecurityIaCCustomRuleCreateRequest body) throws ApiException {
    return createSecurityIaCCustomRuleWithHttpInfo(body).getData();
  }

  /**
   * Create an IaC custom rule.
   *
   * <p>See {@link #createSecurityIaCCustomRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityIaCCustomRuleResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRuleResponse> createSecurityIaCCustomRuleAsync(
      SecurityIaCCustomRuleCreateRequest body) {
    return createSecurityIaCCustomRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a custom IaC (Infrastructure as Code) rule written in Rego, and store its first
   * revision. The rule is created as a draft, which scans skip. Publish it with <code>
   * PATCH /api/v2/security/code_security/iac_custom_rules/{rule_id}/publish</code>. A request that
   * sets <code>is_published</code> returns <code>400</code>. Check the Rego with <code>
   * POST /api/v2/security/code_security/iac_custom_rules/validate</code> before you create the
   * rule. The request returns <code>409</code> when a rule with the same ID exists.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;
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
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<SecurityIaCCustomRuleResponse> createSecurityIaCCustomRuleWithHttpInfo(
      SecurityIaCCustomRuleCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling createSecurityIaCCustomRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/code_security/iac_custom_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.createSecurityIaCCustomRule",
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /**
   * Create an IaC custom rule.
   *
   * <p>See {@link #createSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>>
      createSecurityIaCCustomRuleWithHttpInfoAsync(SecurityIaCCustomRuleCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling createSecurityIaCCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/code_security/iac_custom_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.createSecurityIaCCustomRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /**
   * Delete an IaC custom rule.
   *
   * <p>See {@link #deleteSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteSecurityIaCCustomRule(String ruleId) throws ApiException {
    deleteSecurityIaCCustomRuleWithHttpInfo(ruleId);
  }

  /**
   * Delete an IaC custom rule.
   *
   * <p>See {@link #deleteSecurityIaCCustomRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteSecurityIaCCustomRuleAsync(String ruleId) {
    return deleteSecurityIaCCustomRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a custom IaC (Infrastructure as Code) rule and all its revisions. Scans stop running the
   * rule. The deletion is permanent. To stop a rule and keep it, unpublish it with <code>
   * PATCH /api/v2/security/code_security/iac_custom_rules/{rule_id}/publish</code>.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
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
  public ApiResponse<Void> deleteSecurityIaCCustomRuleWithHttpInfo(String ruleId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling deleteSecurityIaCCustomRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.deleteSecurityIaCCustomRule",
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
   * Delete an IaC custom rule.
   *
   * <p>See {@link #deleteSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteSecurityIaCCustomRuleWithHttpInfoAsync(
      String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "deleteSecurityIaCCustomRule";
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
              "Missing the required parameter 'ruleId' when calling deleteSecurityIaCCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.deleteSecurityIaCCustomRule",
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

  /**
   * Get an IaC custom rule.
   *
   * <p>See {@link #getSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return SecurityIaCCustomRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRuleResponse getSecurityIaCCustomRule(String ruleId) throws ApiException {
    return getSecurityIaCCustomRuleWithHttpInfo(ruleId).getData();
  }

  /**
   * Get an IaC custom rule.
   *
   * <p>See {@link #getSecurityIaCCustomRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return CompletableFuture&lt;SecurityIaCCustomRuleResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRuleResponse> getSecurityIaCCustomRuleAsync(
      String ruleId) {
    return getSecurityIaCCustomRuleWithHttpInfoAsync(ruleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a custom IaC (Infrastructure as Code) rule and its current revision. Use <code>
   * GET /api/v2/security/code_security/iac_custom_rules</code> to search rules. Use <code>
   * GET /api/v2/security/code_security/iac_custom_rules/{rule_id}/revisions</code> to get the
   * previous revisions.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;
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
  public ApiResponse<SecurityIaCCustomRuleResponse> getSecurityIaCCustomRuleWithHttpInfo(
      String ruleId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling getSecurityIaCCustomRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.getSecurityIaCCustomRule",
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /**
   * Get an IaC custom rule.
   *
   * <p>See {@link #getSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>>
      getSecurityIaCCustomRuleWithHttpInfoAsync(String ruleId) {
    // Check if unstable operation is enabled
    String operationId = "getSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling getSecurityIaCCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.getSecurityIaCCustomRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /** Manage optional parameters to listSecurityIaCCustomRuleRevisions. */
  public static class ListSecurityIaCCustomRuleRevisionsOptionalParameters {
    private Long pageSize;
    private Long pageNumber;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of revisions per page, between 1 and 100. (optional, default to
     *     10)
     * @return ListSecurityIaCCustomRuleRevisionsOptionalParameters
     */
    public ListSecurityIaCCustomRuleRevisionsOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page to return, starting at <code>0</code>. (optional, default to 0)
     * @return ListSecurityIaCCustomRuleRevisionsOptionalParameters
     */
    public ListSecurityIaCCustomRuleRevisionsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }
  }

  /**
   * List the revisions of an IaC custom rule.
   *
   * <p>See {@link #listSecurityIaCCustomRuleRevisionsWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return SecurityIaCCustomRuleRevisionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRuleRevisionsResponse listSecurityIaCCustomRuleRevisions(String ruleId)
      throws ApiException {
    return listSecurityIaCCustomRuleRevisionsWithHttpInfo(
            ruleId, new ListSecurityIaCCustomRuleRevisionsOptionalParameters())
        .getData();
  }

  /**
   * List the revisions of an IaC custom rule.
   *
   * <p>See {@link #listSecurityIaCCustomRuleRevisionsWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @return CompletableFuture&lt;SecurityIaCCustomRuleRevisionsResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRuleRevisionsResponse>
      listSecurityIaCCustomRuleRevisionsAsync(String ruleId) {
    return listSecurityIaCCustomRuleRevisionsWithHttpInfoAsync(
            ruleId, new ListSecurityIaCCustomRuleRevisionsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the revisions of an IaC custom rule.
   *
   * <p>See {@link #listSecurityIaCCustomRuleRevisionsWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return SecurityIaCCustomRuleRevisionsResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRuleRevisionsResponse listSecurityIaCCustomRuleRevisions(
      String ruleId, ListSecurityIaCCustomRuleRevisionsOptionalParameters parameters)
      throws ApiException {
    return listSecurityIaCCustomRuleRevisionsWithHttpInfo(ruleId, parameters).getData();
  }

  /**
   * List the revisions of an IaC custom rule.
   *
   * <p>See {@link #listSecurityIaCCustomRuleRevisionsWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityIaCCustomRuleRevisionsResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRuleRevisionsResponse>
      listSecurityIaCCustomRuleRevisionsAsync(
          String ruleId, ListSecurityIaCCustomRuleRevisionsOptionalParameters parameters) {
    return listSecurityIaCCustomRuleRevisionsWithHttpInfoAsync(ruleId, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the stored revisions of a custom IaC (Infrastructure as Code) rule, newest first. Each
   * create, update, and publication change stores one revision. Results are paginated with <code>
   * page[size]</code> and <code>page[number]</code>. <code>meta.page.total_filtered_count</code> is
   * the number of revisions of the rule, across all pages. Revisions show only the fields that the
   * API exposes. To restore the exposed fields of a revision, send them to <code>
   * PATCH /api/v2/security/code_security/iac_custom_rules/{rule_id}</code>: the fields that the API
   * doesn't expose (overrides, framework associations, aggregation, and test files) keep their
   * current values, and a <code>sample_file</code> replaces all the test files of the rule. There
   * is no operation that restores a whole revision.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityIaCCustomRuleRevisionsResponse&gt;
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
  public ApiResponse<SecurityIaCCustomRuleRevisionsResponse>
      listSecurityIaCCustomRuleRevisionsWithHttpInfo(
          String ruleId, ListSecurityIaCCustomRuleRevisionsOptionalParameters parameters)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityIaCCustomRuleRevisions";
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
          "Missing the required parameter 'ruleId' when calling"
              + " listSecurityIaCCustomRuleRevisions");
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}/revisions"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.listSecurityIaCCustomRuleRevisions",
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
        new GenericType<SecurityIaCCustomRuleRevisionsResponse>() {});
  }

  /**
   * List the revisions of an IaC custom rule.
   *
   * <p>See {@link #listSecurityIaCCustomRuleRevisionsWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityIaCCustomRuleRevisionsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityIaCCustomRuleRevisionsResponse>>
      listSecurityIaCCustomRuleRevisionsWithHttpInfoAsync(
          String ruleId, ListSecurityIaCCustomRuleRevisionsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityIaCCustomRuleRevisions";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleRevisionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleRevisionsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling"
                  + " listSecurityIaCCustomRuleRevisions"));
      return result;
    }
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}/revisions"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.listSecurityIaCCustomRuleRevisions",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleRevisionsResponse>> result =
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
        new GenericType<SecurityIaCCustomRuleRevisionsResponse>() {});
  }

  /** Manage optional parameters to listSecurityIaCCustomRules. */
  public static class ListSecurityIaCCustomRulesOptionalParameters {
    private Long pageSize;
    private Long pageNumber;
    private SecurityIaCCustomRulePlatform filterPlatform;
    private String filterProvider;
    private Boolean filterIsPublished;
    private String filterQuery;

    /**
     * Set pageSize.
     *
     * @param pageSize The number of rules per page, between 1 and 1000. (optional, default to 100)
     * @return ListSecurityIaCCustomRulesOptionalParameters
     */
    public ListSecurityIaCCustomRulesOptionalParameters pageSize(Long pageSize) {
      this.pageSize = pageSize;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page to return, starting at <code>0</code>. (optional, default to 0)
     * @return ListSecurityIaCCustomRulesOptionalParameters
     */
    public ListSecurityIaCCustomRulesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterPlatform.
     *
     * @param filterPlatform Return only the rules of this platform. (optional)
     * @return ListSecurityIaCCustomRulesOptionalParameters
     */
    public ListSecurityIaCCustomRulesOptionalParameters filterPlatform(
        SecurityIaCCustomRulePlatform filterPlatform) {
      this.filterPlatform = filterPlatform;
      return this;
    }

    /**
     * Set filterProvider.
     *
     * @param filterProvider Return only the rules of this provider, for example <code>aws</code>.
     *     The match ignores case. (optional)
     * @return ListSecurityIaCCustomRulesOptionalParameters
     */
    public ListSecurityIaCCustomRulesOptionalParameters filterProvider(String filterProvider) {
      this.filterProvider = filterProvider;
      return this;
    }

    /**
     * Set filterIsPublished.
     *
     * @param filterIsPublished Set to <code>true</code> to return only published rules, or <code>
     *     false</code> to return only drafts. (optional)
     * @return ListSecurityIaCCustomRulesOptionalParameters
     */
    public ListSecurityIaCCustomRulesOptionalParameters filterIsPublished(
        Boolean filterIsPublished) {
      this.filterIsPublished = filterIsPublished;
      return this;
    }

    /**
     * Set filterQuery.
     *
     * @param filterQuery Return only the rules whose ID, name, description, or provider contains
     *     this text. The match ignores case. (optional)
     * @return ListSecurityIaCCustomRulesOptionalParameters
     */
    public ListSecurityIaCCustomRulesOptionalParameters filterQuery(String filterQuery) {
      this.filterQuery = filterQuery;
      return this;
    }
  }

  /**
   * List IaC custom rules.
   *
   * <p>See {@link #listSecurityIaCCustomRulesWithHttpInfo}.
   *
   * @return SecurityIaCCustomRulesResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRulesResponse listSecurityIaCCustomRules() throws ApiException {
    return listSecurityIaCCustomRulesWithHttpInfo(
            new ListSecurityIaCCustomRulesOptionalParameters())
        .getData();
  }

  /**
   * List IaC custom rules.
   *
   * <p>See {@link #listSecurityIaCCustomRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;SecurityIaCCustomRulesResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRulesResponse> listSecurityIaCCustomRulesAsync() {
    return listSecurityIaCCustomRulesWithHttpInfoAsync(
            new ListSecurityIaCCustomRulesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List IaC custom rules.
   *
   * <p>See {@link #listSecurityIaCCustomRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return SecurityIaCCustomRulesResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRulesResponse listSecurityIaCCustomRules(
      ListSecurityIaCCustomRulesOptionalParameters parameters) throws ApiException {
    return listSecurityIaCCustomRulesWithHttpInfo(parameters).getData();
  }

  /**
   * List IaC custom rules.
   *
   * <p>See {@link #listSecurityIaCCustomRulesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;SecurityIaCCustomRulesResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRulesResponse> listSecurityIaCCustomRulesAsync(
      ListSecurityIaCCustomRulesOptionalParameters parameters) {
    return listSecurityIaCCustomRulesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List the custom IaC (Infrastructure as Code) rules of your organization, with the current
   * revision of each rule. The list doesn't include the Datadog default rules. Use this operation
   * to search rules, and <code>GET /api/v2/security/code_security/iac_custom_rules/{rule_id}</code>
   * to get a rule by ID. Results are sorted by rule ID and paginated with <code>page[size]</code>
   * and <code>page[number]</code>. <code>meta.page.total_filtered_count</code> is the number of
   * rules that match the filters, across all pages.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;SecurityIaCCustomRulesResponse&gt;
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
  public ApiResponse<SecurityIaCCustomRulesResponse> listSecurityIaCCustomRulesWithHttpInfo(
      ListSecurityIaCCustomRulesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listSecurityIaCCustomRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    SecurityIaCCustomRulePlatform filterPlatform = parameters.filterPlatform;
    String filterProvider = parameters.filterProvider;
    Boolean filterIsPublished = parameters.filterIsPublished;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/security/code_security/iac_custom_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[provider]", filterProvider));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[is_published]", filterIsPublished));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.listSecurityIaCCustomRules",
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
        new GenericType<SecurityIaCCustomRulesResponse>() {});
  }

  /**
   * List IaC custom rules.
   *
   * <p>See {@link #listSecurityIaCCustomRulesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityIaCCustomRulesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityIaCCustomRulesResponse>>
      listSecurityIaCCustomRulesWithHttpInfoAsync(
          ListSecurityIaCCustomRulesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listSecurityIaCCustomRules";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityIaCCustomRulesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    Long pageSize = parameters.pageSize;
    Long pageNumber = parameters.pageNumber;
    SecurityIaCCustomRulePlatform filterPlatform = parameters.filterPlatform;
    String filterProvider = parameters.filterProvider;
    Boolean filterIsPublished = parameters.filterIsPublished;
    String filterQuery = parameters.filterQuery;
    // create path and map variables
    String localVarPath = "/api/v2/security/code_security/iac_custom_rules";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[size]", pageSize));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[platform]", filterPlatform));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[provider]", filterProvider));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[is_published]", filterIsPublished));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[query]", filterQuery));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.listSecurityIaCCustomRules",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRulesResponse>> result =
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
        new GenericType<SecurityIaCCustomRulesResponse>() {});
  }

  /**
   * Publish or unpublish an IaC custom rule.
   *
   * <p>See {@link #publishSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return SecurityIaCCustomRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRuleResponse publishSecurityIaCCustomRule(
      String ruleId, SecurityIaCCustomRulePublishRequest body) throws ApiException {
    return publishSecurityIaCCustomRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Publish or unpublish an IaC custom rule.
   *
   * <p>See {@link #publishSecurityIaCCustomRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityIaCCustomRuleResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRuleResponse> publishSecurityIaCCustomRuleAsync(
      String ruleId, SecurityIaCCustomRulePublishRequest body) {
    return publishSecurityIaCCustomRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Publish a custom IaC (Infrastructure as Code) rule so that scans run it, or unpublish it so
   * that scans skip it. Set <code>is_published</code> to <code>true</code> to publish, and to
   * <code>false</code> to unpublish. Before it publishes the rule, the API compiles its Rego. If
   * compilation fails, the request returns <code>400</code> with the errors in <code>detail</code>
   * and stores nothing. A rule whose <code>platform</code> doesn't support custom rules can't be
   * published. First, set a supported <code>platform</code> with <code>
   * PATCH /api/v2/security/code_security/iac_custom_rules/{rule_id}</code>. The operation stores a
   * new revision only when the publication state changes. A request that doesn't change the state
   * returns the rule unchanged. The request returns <code>409</code> when the body <code>id</code>
   * doesn't match the <code>rule_id</code> path parameter, or when another request changes the rule
   * at the same time. In that case, get the rule again and retry.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;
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
  public ApiResponse<SecurityIaCCustomRuleResponse> publishSecurityIaCCustomRuleWithHttpInfo(
      String ruleId, SecurityIaCCustomRulePublishRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "publishSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling publishSecurityIaCCustomRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling publishSecurityIaCCustomRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}/publish"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.publishSecurityIaCCustomRule",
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /**
   * Publish or unpublish an IaC custom rule.
   *
   * <p>See {@link #publishSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>>
      publishSecurityIaCCustomRuleWithHttpInfoAsync(
          String ruleId, SecurityIaCCustomRulePublishRequest body) {
    // Check if unstable operation is enabled
    String operationId = "publishSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling publishSecurityIaCCustomRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling publishSecurityIaCCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}/publish"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.publishSecurityIaCCustomRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /**
   * Update an IaC custom rule.
   *
   * <p>See {@link #updateSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return SecurityIaCCustomRuleResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRuleResponse updateSecurityIaCCustomRule(
      String ruleId, SecurityIaCCustomRuleUpdateRequest body) throws ApiException {
    return updateSecurityIaCCustomRuleWithHttpInfo(ruleId, body).getData();
  }

  /**
   * Update an IaC custom rule.
   *
   * <p>See {@link #updateSecurityIaCCustomRuleWithHttpInfoAsync}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;SecurityIaCCustomRuleResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRuleResponse> updateSecurityIaCCustomRuleAsync(
      String ruleId, SecurityIaCCustomRuleUpdateRequest body) {
    return updateSecurityIaCCustomRuleWithHttpInfoAsync(ruleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a custom IaC (Infrastructure as Code) rule by storing a new revision. The request sets
   * only the fields that the API exposes. Attributes that the request omits keep their current
   * values, and so do the fields that the API doesn't expose: overrides, framework associations,
   * aggregation, and test files. A <code>sample_file</code> replaces all the test files of the rule
   * with that one sample. Set <code>provider</code>, <code>cwe_id</code>, or <code>sample_file
   * </code> to an empty string to remove it. The new revision runs in scans when the rule is
   * published. When the new revision is published, the API compiles its Rego first. If compilation
   * fails, the request returns <code>400</code> with the errors in <code>detail</code> and stores
   * nothing. A published rule whose <code>platform</code> doesn't support custom rules can't be
   * updated or published. Unpublish it first, or set a supported <code>platform</code> in the same
   * request. To change only the publication state, use <code>
   * PATCH /api/v2/security/code_security/iac_custom_rules/{rule_id}/publish</code>. The request
   * returns <code>409</code> when the body <code>id</code> doesn't match the <code>rule_id</code>
   * path parameter, or when another request changes the rule at the same time. In that case, get
   * the rule again and retry.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;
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
  public ApiResponse<SecurityIaCCustomRuleResponse> updateSecurityIaCCustomRuleWithHttpInfo(
      String ruleId, SecurityIaCCustomRuleUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      throw new ApiException(
          400, "Missing the required parameter 'ruleId' when calling updateSecurityIaCCustomRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling updateSecurityIaCCustomRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.updateSecurityIaCCustomRule",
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /**
   * Update an IaC custom rule.
   *
   * <p>See {@link #updateSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param ruleId The ID of the IaC custom rule, for example <code>
   *     custom-terraform-aws-s3-bucket-without-encryption</code>. (required)
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityIaCCustomRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>>
      updateSecurityIaCCustomRuleWithHttpInfoAsync(
          String ruleId, SecurityIaCCustomRuleUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'ruleId' is set
    if (ruleId == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'ruleId' when calling updateSecurityIaCCustomRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling updateSecurityIaCCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/code_security/iac_custom_rules/{rule_id}"
            .replaceAll("\\{" + "rule_id" + "\\}", apiClient.escapeString(ruleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.updateSecurityIaCCustomRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleResponse>> result =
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
        new GenericType<SecurityIaCCustomRuleResponse>() {});
  }

  /**
   * Validate an IaC custom rule.
   *
   * <p>See {@link #validateSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return SecurityIaCCustomRuleValidationResponse
   * @throws ApiException if fails to make API call
   */
  public SecurityIaCCustomRuleValidationResponse validateSecurityIaCCustomRule(
      SecurityIaCCustomRuleValidationRequest body) throws ApiException {
    return validateSecurityIaCCustomRuleWithHttpInfo(body).getData();
  }

  /**
   * Validate an IaC custom rule.
   *
   * <p>See {@link #validateSecurityIaCCustomRuleWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;SecurityIaCCustomRuleValidationResponse&gt;
   */
  public CompletableFuture<SecurityIaCCustomRuleValidationResponse>
      validateSecurityIaCCustomRuleAsync(SecurityIaCCustomRuleValidationRequest body) {
    return validateSecurityIaCCustomRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Compile a Rego rule for an IaC (Infrastructure as Code) platform. When the request has a <code>
   * sample_file</code>, the operation also runs the rule on that file and returns what it detects.
   * This operation doesn't store anything, so use it to check a rule before you create or update
   * it. <code>is_valid</code> is <code>true</code> when the rule compiles and runs without errors.
   * An empty <code>findings</code> list with a <code>sample_file</code> means that the rule matches
   * nothing in that file. When the scanner doesn't finish within 30 seconds, the operation returns
   * <code>200</code> with <code>is_valid</code> set to <code>false</code> and an entry in <code>
   * errors</code> whose <code>code</code> is <code>scanner_timeout</code>.
   *
   * @param body (required)
   * @return ApiResponse&lt;SecurityIaCCustomRuleValidationResponse&gt;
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
  public ApiResponse<SecurityIaCCustomRuleValidationResponse>
      validateSecurityIaCCustomRuleWithHttpInfo(SecurityIaCCustomRuleValidationRequest body)
          throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "validateSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling validateSecurityIaCCustomRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/code_security/iac_custom_rules/validate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "code-security",
            com.datadog.api.client.codesecurity.Version.VERSION,
            "v2.CodeSecurityApi.validateSecurityIaCCustomRule",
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
        new GenericType<SecurityIaCCustomRuleValidationResponse>() {});
  }

  /**
   * Validate an IaC custom rule.
   *
   * <p>See {@link #validateSecurityIaCCustomRuleWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;SecurityIaCCustomRuleValidationResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<SecurityIaCCustomRuleValidationResponse>>
      validateSecurityIaCCustomRuleWithHttpInfoAsync(SecurityIaCCustomRuleValidationRequest body) {
    // Check if unstable operation is enabled
    String operationId = "validateSecurityIaCCustomRule";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleValidationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleValidationResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling validateSecurityIaCCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/code_security/iac_custom_rules/validate";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "code-security",
              com.datadog.api.client.codesecurity.Version.VERSION,
              "v2.CodeSecurityApi.validateSecurityIaCCustomRule",
              null,
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<SecurityIaCCustomRuleValidationResponse>> result =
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
        new GenericType<SecurityIaCCustomRuleValidationResponse>() {});
  }
}
