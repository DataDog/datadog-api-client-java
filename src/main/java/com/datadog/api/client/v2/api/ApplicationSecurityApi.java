package com.datadog.api.client.v2.api;

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.ApiResponse;
import com.datadog.api.client.Pair;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerCreateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerUpdateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannersResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityPolicyCreateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityPolicyListResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityPolicyResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityPolicyUpdateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityServicesResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityWafCustomRuleCreateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityWafCustomRuleListResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityWafCustomRuleResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityWafCustomRuleUpdateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityWafExclusionFilterCreateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityWafExclusionFilterResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityWafExclusionFilterUpdateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityWafExclusionFiltersResponse;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityApi {
  private ApiClient apiClient;

  public ApplicationSecurityApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public ApplicationSecurityApi(ApiClient apiClient) {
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
   * Create an API data scanner.
   *
   * <p>See {@link #createApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param body The definition of the new custom API data scanner. (required)
   * @return ApplicationSecurityDataScannerResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityDataScannerResponse createApplicationSecurityDataScanner(
      ApplicationSecurityDataScannerCreateRequest body) throws ApiException {
    return createApplicationSecurityDataScannerWithHttpInfo(body).getData();
  }

  /**
   * Create an API data scanner.
   *
   * <p>See {@link #createApplicationSecurityDataScannerWithHttpInfoAsync}.
   *
   * @param body The definition of the new custom API data scanner. (required)
   * @return CompletableFuture&lt;ApplicationSecurityDataScannerResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityDataScannerResponse>
      createApplicationSecurityDataScannerAsync(ApplicationSecurityDataScannerCreateRequest body) {
    return createApplicationSecurityDataScannerWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a custom sensitive data scanner for the API endpoints of the organization. The server
   * generates the scanner ID. New scanners start enabled. The scanner needs a <code>name</code>,
   * <code>tags</code> with <code>category</code> and <code>type</code>, and at least one of <code>
   * key</code> or <code>value</code>.
   *
   * @param body The definition of the new custom API data scanner. (required)
   * @return ApiResponse&lt;ApplicationSecurityDataScannerResponse&gt;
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
  public ApiResponse<ApplicationSecurityDataScannerResponse>
      createApplicationSecurityDataScannerWithHttpInfo(
          ApplicationSecurityDataScannerCreateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "createApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createApplicationSecurityDataScanner");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/application_security/data_scanners";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.createApplicationSecurityDataScanner",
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
        new GenericType<ApplicationSecurityDataScannerResponse>() {});
  }

  /**
   * Create an API data scanner.
   *
   * <p>See {@link #createApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param body The definition of the new custom API data scanner. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityDataScannerResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>>
      createApplicationSecurityDataScannerWithHttpInfoAsync(
          ApplicationSecurityDataScannerCreateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "createApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createApplicationSecurityDataScanner"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/application_security/data_scanners";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.createApplicationSecurityDataScanner",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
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
        new GenericType<ApplicationSecurityDataScannerResponse>() {});
  }

  /**
   * Create a WAF custom rule.
   *
   * <p>See {@link #createApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param body The definition of the new WAF Custom Rule. (required)
   * @return ApplicationSecurityWafCustomRuleResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafCustomRuleResponse createApplicationSecurityWafCustomRule(
      ApplicationSecurityWafCustomRuleCreateRequest body) throws ApiException {
    return createApplicationSecurityWafCustomRuleWithHttpInfo(body).getData();
  }

  /**
   * Create a WAF custom rule.
   *
   * <p>See {@link #createApplicationSecurityWafCustomRuleWithHttpInfoAsync}.
   *
   * @param body The definition of the new WAF Custom Rule. (required)
   * @return CompletableFuture&lt;ApplicationSecurityWafCustomRuleResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafCustomRuleResponse>
      createApplicationSecurityWafCustomRuleAsync(
          ApplicationSecurityWafCustomRuleCreateRequest body) {
    return createApplicationSecurityWafCustomRuleWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new WAF custom rule with the given parameters. The server generates the rule ID; any
   * <code>id</code> sent in the request is ignored. If another rule has the same name, the new rule
   * is renamed to <code>&lt;name&gt; - N</code>. Making a <code>business_logic</code> rule blocking
   * returns a 403.
   *
   * @param body The definition of the new WAF Custom Rule. (required)
   * @return ApiResponse&lt;ApplicationSecurityWafCustomRuleResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityWafCustomRuleResponse>
      createApplicationSecurityWafCustomRuleWithHttpInfo(
          ApplicationSecurityWafCustomRuleCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createApplicationSecurityWafCustomRule");
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/custom_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.createApplicationSecurityWafCustomRule",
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
        new GenericType<ApplicationSecurityWafCustomRuleResponse>() {});
  }

  /**
   * Create a WAF custom rule.
   *
   * <p>See {@link #createApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param body The definition of the new WAF Custom Rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafCustomRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>>
      createApplicationSecurityWafCustomRuleWithHttpInfoAsync(
          ApplicationSecurityWafCustomRuleCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createApplicationSecurityWafCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/custom_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.createApplicationSecurityWafCustomRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>> result =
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
        new GenericType<ApplicationSecurityWafCustomRuleResponse>() {});
  }

  /**
   * Create a WAF exclusion filter.
   *
   * <p>See {@link #createApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param body The definition of the new WAF exclusion filter. (required)
   * @return ApplicationSecurityWafExclusionFilterResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafExclusionFilterResponse createApplicationSecurityWafExclusionFilter(
      ApplicationSecurityWafExclusionFilterCreateRequest body) throws ApiException {
    return createApplicationSecurityWafExclusionFilterWithHttpInfo(body).getData();
  }

  /**
   * Create a WAF exclusion filter.
   *
   * <p>See {@link #createApplicationSecurityWafExclusionFilterWithHttpInfoAsync}.
   *
   * @param body The definition of the new WAF exclusion filter. (required)
   * @return CompletableFuture&lt;ApplicationSecurityWafExclusionFilterResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafExclusionFilterResponse>
      createApplicationSecurityWafExclusionFilterAsync(
          ApplicationSecurityWafExclusionFilterCreateRequest body) {
    return createApplicationSecurityWafExclusionFilterWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new WAF exclusion filter with the given parameters. The server generates the exclusion
   * filter ID; any <code>id</code> sent in the request is ignored.
   *
   * <p>A request matched by an exclusion filter will be ignored by the Application Security WAF
   * product. Go to https://app.datadoghq.com/security/appsec/passlist to review existing exclusion
   * filters (also called passlist entries).
   *
   * @param body The definition of the new WAF exclusion filter. (required)
   * @return ApiResponse&lt;ApplicationSecurityWafExclusionFilterResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityWafExclusionFilterResponse>
      createApplicationSecurityWafExclusionFilterWithHttpInfo(
          ApplicationSecurityWafExclusionFilterCreateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " createApplicationSecurityWafExclusionFilter");
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/exclusion_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.createApplicationSecurityWafExclusionFilter",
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
        new GenericType<ApplicationSecurityWafExclusionFilterResponse>() {});
  }

  /**
   * Create a WAF exclusion filter.
   *
   * <p>See {@link #createApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param body The definition of the new WAF exclusion filter. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafExclusionFilterResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>>
      createApplicationSecurityWafExclusionFilterWithHttpInfoAsync(
          ApplicationSecurityWafExclusionFilterCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createApplicationSecurityWafExclusionFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/exclusion_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.createApplicationSecurityWafExclusionFilter",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>> result =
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
        new GenericType<ApplicationSecurityWafExclusionFilterResponse>() {});
  }

  /**
   * Create a WAF Policy.
   *
   * <p>See {@link #createApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param body The new WAF policy. (required)
   * @return ApplicationSecurityPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityPolicyResponse createApplicationSecurityWafPolicy(
      ApplicationSecurityPolicyCreateRequest body) throws ApiException {
    return createApplicationSecurityWafPolicyWithHttpInfo(body).getData();
  }

  /**
   * Create a WAF Policy.
   *
   * <p>See {@link #createApplicationSecurityWafPolicyWithHttpInfoAsync}.
   *
   * @param body The new WAF policy. (required)
   * @return CompletableFuture&lt;ApplicationSecurityPolicyResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityPolicyResponse>
      createApplicationSecurityWafPolicyAsync(ApplicationSecurityPolicyCreateRequest body) {
    return createApplicationSecurityWafPolicyWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Create a new WAF policy. The server generates the policy ID; any <code>id</code> sent in the
   * request is ignored. Set <code>basedOn</code> to clone an existing policy.
   *
   * @param body The new WAF policy. (required)
   * @return ApiResponse&lt;ApplicationSecurityPolicyResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 201 </td><td> Created </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityPolicyResponse>
      createApplicationSecurityWafPolicyWithHttpInfo(ApplicationSecurityPolicyCreateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling createApplicationSecurityWafPolicy");
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/policies";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.createApplicationSecurityWafPolicy",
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
        new GenericType<ApplicationSecurityPolicyResponse>() {});
  }

  /**
   * Create a WAF Policy.
   *
   * <p>See {@link #createApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param body The new WAF policy. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>>
      createApplicationSecurityWafPolicyWithHttpInfoAsync(
          ApplicationSecurityPolicyCreateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " createApplicationSecurityWafPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/policies";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.createApplicationSecurityWafPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>> result =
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
        new GenericType<ApplicationSecurityPolicyResponse>() {});
  }

  /**
   * Delete an API data scanner.
   *
   * <p>See {@link #deleteApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteApplicationSecurityDataScanner(String scannerId) throws ApiException {
    deleteApplicationSecurityDataScannerWithHttpInfo(scannerId);
  }

  /**
   * Delete an API data scanner.
   *
   * <p>See {@link #deleteApplicationSecurityDataScannerWithHttpInfoAsync}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteApplicationSecurityDataScannerAsync(String scannerId) {
    return deleteApplicationSecurityDataScannerWithHttpInfoAsync(scannerId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a custom API data scanner by its identifier. Datadog default scanners can't be deleted:
   * the request returns <code>400</code>. Turn a default scanner off with <code>
   * UpdateApplicationSecurityDataScanner</code> and <code>is_enabled</code> set to <code>false
   * </code> instead. An unknown identifier returns <code>404</code>.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteApplicationSecurityDataScannerWithHttpInfo(String scannerId)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "deleteApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'scannerId' is set
    if (scannerId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'scannerId' when calling"
              + " deleteApplicationSecurityDataScanner");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/application_security/data_scanners/{scanner_id}"
            .replaceAll("\\{" + "scanner_id" + "\\}", apiClient.escapeString(scannerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.deleteApplicationSecurityDataScanner",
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
   * Delete an API data scanner.
   *
   * <p>See {@link #deleteApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteApplicationSecurityDataScannerWithHttpInfoAsync(
      String scannerId) {
    // Check if unstable operation is enabled
    String operationId = "deleteApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'scannerId' is set
    if (scannerId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scannerId' when calling"
                  + " deleteApplicationSecurityDataScanner"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/application_security/data_scanners/{scanner_id}"
            .replaceAll("\\{" + "scanner_id" + "\\}", apiClient.escapeString(scannerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.deleteApplicationSecurityDataScanner",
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
   * Delete a WAF Custom Rule.
   *
   * <p>See {@link #deleteApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteApplicationSecurityWafCustomRule(String customRuleId) throws ApiException {
    deleteApplicationSecurityWafCustomRuleWithHttpInfo(customRuleId);
  }

  /**
   * Delete a WAF Custom Rule.
   *
   * <p>See {@link #deleteApplicationSecurityWafCustomRuleWithHttpInfoAsync}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteApplicationSecurityWafCustomRuleAsync(String customRuleId) {
    return deleteApplicationSecurityWafCustomRuleWithHttpInfoAsync(customRuleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific WAF custom rule.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteApplicationSecurityWafCustomRuleWithHttpInfo(String customRuleId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'customRuleId' is set
    if (customRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'customRuleId' when calling"
              + " deleteApplicationSecurityWafCustomRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/custom_rules/{custom_rule_id}"
            .replaceAll(
                "\\{" + "custom_rule_id" + "\\}", apiClient.escapeString(customRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.deleteApplicationSecurityWafCustomRule",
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
   * Delete a WAF Custom Rule.
   *
   * <p>See {@link #deleteApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteApplicationSecurityWafCustomRuleWithHttpInfoAsync(String customRuleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'customRuleId' is set
    if (customRuleId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'customRuleId' when calling"
                  + " deleteApplicationSecurityWafCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/custom_rules/{custom_rule_id}"
            .replaceAll(
                "\\{" + "custom_rule_id" + "\\}", apiClient.escapeString(customRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.deleteApplicationSecurityWafCustomRule",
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
   * Delete a WAF exclusion filter.
   *
   * <p>See {@link #deleteApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteApplicationSecurityWafExclusionFilter(String exclusionFilterId)
      throws ApiException {
    deleteApplicationSecurityWafExclusionFilterWithHttpInfo(exclusionFilterId);
  }

  /**
   * Delete a WAF exclusion filter.
   *
   * <p>See {@link #deleteApplicationSecurityWafExclusionFilterWithHttpInfoAsync}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteApplicationSecurityWafExclusionFilterAsync(
      String exclusionFilterId) {
    return deleteApplicationSecurityWafExclusionFilterWithHttpInfoAsync(exclusionFilterId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific WAF exclusion filter using its identifier.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteApplicationSecurityWafExclusionFilterWithHttpInfo(
      String exclusionFilterId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'exclusionFilterId' is set
    if (exclusionFilterId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'exclusionFilterId' when calling"
              + " deleteApplicationSecurityWafExclusionFilter");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/exclusion_filters/{exclusion_filter_id}"
            .replaceAll(
                "\\{" + "exclusion_filter_id" + "\\}",
                apiClient.escapeString(exclusionFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.deleteApplicationSecurityWafExclusionFilter",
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
   * Delete a WAF exclusion filter.
   *
   * <p>See {@link #deleteApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>>
      deleteApplicationSecurityWafExclusionFilterWithHttpInfoAsync(String exclusionFilterId) {
    Object localVarPostBody = null;

    // verify the required parameter 'exclusionFilterId' is set
    if (exclusionFilterId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'exclusionFilterId' when calling"
                  + " deleteApplicationSecurityWafExclusionFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/exclusion_filters/{exclusion_filter_id}"
            .replaceAll(
                "\\{" + "exclusion_filter_id" + "\\}",
                apiClient.escapeString(exclusionFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.deleteApplicationSecurityWafExclusionFilter",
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
   * Delete a WAF Policy.
   *
   * <p>See {@link #deleteApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the policy. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteApplicationSecurityWafPolicy(String policyId) throws ApiException {
    deleteApplicationSecurityWafPolicyWithHttpInfo(policyId);
  }

  /**
   * Delete a WAF Policy.
   *
   * <p>See {@link #deleteApplicationSecurityWafPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the policy. (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> deleteApplicationSecurityWafPolicyAsync(String policyId) {
    return deleteApplicationSecurityWafPolicyWithHttpInfoAsync(policyId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Delete a specific WAF policy.
   *
   * @param policyId The ID of the policy. (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 204 </td><td> No Content </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not Found </td><td>  -  </td></tr>
   *       <tr><td> 409 </td><td> Concurrent Modification </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> deleteApplicationSecurityWafPolicyWithHttpInfo(String policyId)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'policyId' when calling"
              + " deleteApplicationSecurityWafPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.deleteApplicationSecurityWafPolicy",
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
   * Delete a WAF Policy.
   *
   * <p>See {@link #deleteApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the policy. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> deleteApplicationSecurityWafPolicyWithHttpInfoAsync(
      String policyId) {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling"
                  + " deleteApplicationSecurityWafPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.deleteApplicationSecurityWafPolicy",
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
   * Get an API data scanner.
   *
   * <p>See {@link #getApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @return ApplicationSecurityDataScannerResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityDataScannerResponse getApplicationSecurityDataScanner(String scannerId)
      throws ApiException {
    return getApplicationSecurityDataScannerWithHttpInfo(scannerId).getData();
  }

  /**
   * Get an API data scanner.
   *
   * <p>See {@link #getApplicationSecurityDataScannerWithHttpInfoAsync}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @return CompletableFuture&lt;ApplicationSecurityDataScannerResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityDataScannerResponse>
      getApplicationSecurityDataScannerAsync(String scannerId) {
    return getApplicationSecurityDataScannerWithHttpInfoAsync(scannerId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get one API data scanner, default or custom, by its identifier. An unknown identifier returns
   * <code>404</code>.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @return ApiResponse&lt;ApplicationSecurityDataScannerResponse&gt;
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
  public ApiResponse<ApplicationSecurityDataScannerResponse>
      getApplicationSecurityDataScannerWithHttpInfo(String scannerId) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'scannerId' is set
    if (scannerId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'scannerId' when calling"
              + " getApplicationSecurityDataScanner");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/application_security/data_scanners/{scanner_id}"
            .replaceAll("\\{" + "scanner_id" + "\\}", apiClient.escapeString(scannerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.getApplicationSecurityDataScanner",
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
        new GenericType<ApplicationSecurityDataScannerResponse>() {});
  }

  /**
   * Get an API data scanner.
   *
   * <p>See {@link #getApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityDataScannerResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>>
      getApplicationSecurityDataScannerWithHttpInfoAsync(String scannerId) {
    // Check if unstable operation is enabled
    String operationId = "getApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'scannerId' is set
    if (scannerId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scannerId' when calling"
                  + " getApplicationSecurityDataScanner"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/application_security/data_scanners/{scanner_id}"
            .replaceAll("\\{" + "scanner_id" + "\\}", apiClient.escapeString(scannerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.getApplicationSecurityDataScanner",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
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
        new GenericType<ApplicationSecurityDataScannerResponse>() {});
  }

  /**
   * Get a WAF custom rule.
   *
   * <p>See {@link #getApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @return ApplicationSecurityWafCustomRuleResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafCustomRuleResponse getApplicationSecurityWafCustomRule(
      String customRuleId) throws ApiException {
    return getApplicationSecurityWafCustomRuleWithHttpInfo(customRuleId).getData();
  }

  /**
   * Get a WAF custom rule.
   *
   * <p>See {@link #getApplicationSecurityWafCustomRuleWithHttpInfoAsync}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @return CompletableFuture&lt;ApplicationSecurityWafCustomRuleResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafCustomRuleResponse>
      getApplicationSecurityWafCustomRuleAsync(String customRuleId) {
    return getApplicationSecurityWafCustomRuleWithHttpInfoAsync(customRuleId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve a WAF custom rule by ID.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @return ApiResponse&lt;ApplicationSecurityWafCustomRuleResponse&gt;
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
  public ApiResponse<ApplicationSecurityWafCustomRuleResponse>
      getApplicationSecurityWafCustomRuleWithHttpInfo(String customRuleId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'customRuleId' is set
    if (customRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'customRuleId' when calling"
              + " getApplicationSecurityWafCustomRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/custom_rules/{custom_rule_id}"
            .replaceAll(
                "\\{" + "custom_rule_id" + "\\}", apiClient.escapeString(customRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.getApplicationSecurityWafCustomRule",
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
        new GenericType<ApplicationSecurityWafCustomRuleResponse>() {});
  }

  /**
   * Get a WAF custom rule.
   *
   * <p>See {@link #getApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafCustomRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>>
      getApplicationSecurityWafCustomRuleWithHttpInfoAsync(String customRuleId) {
    Object localVarPostBody = null;

    // verify the required parameter 'customRuleId' is set
    if (customRuleId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'customRuleId' when calling"
                  + " getApplicationSecurityWafCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/custom_rules/{custom_rule_id}"
            .replaceAll(
                "\\{" + "custom_rule_id" + "\\}", apiClient.escapeString(customRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.getApplicationSecurityWafCustomRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>> result =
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
        new GenericType<ApplicationSecurityWafCustomRuleResponse>() {});
  }

  /**
   * Get a WAF exclusion filter.
   *
   * <p>See {@link #getApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @return ApplicationSecurityWafExclusionFilterResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafExclusionFilterResponse getApplicationSecurityWafExclusionFilter(
      String exclusionFilterId) throws ApiException {
    return getApplicationSecurityWafExclusionFilterWithHttpInfo(exclusionFilterId).getData();
  }

  /**
   * Get a WAF exclusion filter.
   *
   * <p>See {@link #getApplicationSecurityWafExclusionFilterWithHttpInfoAsync}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @return CompletableFuture&lt;ApplicationSecurityWafExclusionFilterResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafExclusionFilterResponse>
      getApplicationSecurityWafExclusionFilterAsync(String exclusionFilterId) {
    return getApplicationSecurityWafExclusionFilterWithHttpInfoAsync(exclusionFilterId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve a specific WAF exclusion filter using its identifier.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @return ApiResponse&lt;ApplicationSecurityWafExclusionFilterResponse&gt;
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
  public ApiResponse<ApplicationSecurityWafExclusionFilterResponse>
      getApplicationSecurityWafExclusionFilterWithHttpInfo(String exclusionFilterId)
          throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'exclusionFilterId' is set
    if (exclusionFilterId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'exclusionFilterId' when calling"
              + " getApplicationSecurityWafExclusionFilter");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/exclusion_filters/{exclusion_filter_id}"
            .replaceAll(
                "\\{" + "exclusion_filter_id" + "\\}",
                apiClient.escapeString(exclusionFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.getApplicationSecurityWafExclusionFilter",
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
        new GenericType<ApplicationSecurityWafExclusionFilterResponse>() {});
  }

  /**
   * Get a WAF exclusion filter.
   *
   * <p>See {@link #getApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafExclusionFilterResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>>
      getApplicationSecurityWafExclusionFilterWithHttpInfoAsync(String exclusionFilterId) {
    Object localVarPostBody = null;

    // verify the required parameter 'exclusionFilterId' is set
    if (exclusionFilterId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'exclusionFilterId' when calling"
                  + " getApplicationSecurityWafExclusionFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/exclusion_filters/{exclusion_filter_id}"
            .replaceAll(
                "\\{" + "exclusion_filter_id" + "\\}",
                apiClient.escapeString(exclusionFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.getApplicationSecurityWafExclusionFilter",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>> result =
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
        new GenericType<ApplicationSecurityWafExclusionFilterResponse>() {});
  }

  /**
   * Get a WAF Policy.
   *
   * <p>See {@link #getApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the policy. (required)
   * @return ApplicationSecurityPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityPolicyResponse getApplicationSecurityWafPolicy(String policyId)
      throws ApiException {
    return getApplicationSecurityWafPolicyWithHttpInfo(policyId).getData();
  }

  /**
   * Get a WAF Policy.
   *
   * <p>See {@link #getApplicationSecurityWafPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the policy. (required)
   * @return CompletableFuture&lt;ApplicationSecurityPolicyResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityPolicyResponse> getApplicationSecurityWafPolicyAsync(
      String policyId) {
    return getApplicationSecurityWafPolicyWithHttpInfoAsync(policyId)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve a WAF policy by ID.
   *
   * @param policyId The ID of the policy. (required)
   * @return ApiResponse&lt;ApplicationSecurityPolicyResponse&gt;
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
  public ApiResponse<ApplicationSecurityPolicyResponse> getApplicationSecurityWafPolicyWithHttpInfo(
      String policyId) throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'policyId' when calling getApplicationSecurityWafPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.getApplicationSecurityWafPolicy",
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
        new GenericType<ApplicationSecurityPolicyResponse>() {});
  }

  /**
   * Get a WAF Policy.
   *
   * <p>See {@link #getApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the policy. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>>
      getApplicationSecurityWafPolicyWithHttpInfoAsync(String policyId) {
    Object localVarPostBody = null;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling"
                  + " getApplicationSecurityWafPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.getApplicationSecurityWafPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>> result =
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
        new GenericType<ApplicationSecurityPolicyResponse>() {});
  }

  /**
   * Get Application Security details for a service.
   *
   * <p>See {@link #getAsmServiceByNameWithHttpInfo}.
   *
   * @param serviceFilter The name of the service to retrieve Application Security details for.
   *     Returns all matching services across environments. (required)
   * @return ApplicationSecurityServicesResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityServicesResponse getAsmServiceByName(String serviceFilter)
      throws ApiException {
    return getAsmServiceByNameWithHttpInfo(serviceFilter).getData();
  }

  /**
   * Get Application Security details for a service.
   *
   * <p>See {@link #getAsmServiceByNameWithHttpInfoAsync}.
   *
   * @param serviceFilter The name of the service to retrieve Application Security details for.
   *     Returns all matching services across environments. (required)
   * @return CompletableFuture&lt;ApplicationSecurityServicesResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityServicesResponse> getAsmServiceByNameAsync(
      String serviceFilter) {
    return getAsmServiceByNameWithHttpInfoAsync(serviceFilter)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve Application Security details for services matching the given name. Returns Application
   * Security activation, compatibility, and product enablement information for each matching <code>
   * (service, environment)</code> pair, along with a count of services that have Application
   * Security Management (Threats) enabled.
   *
   * @param serviceFilter The name of the service to retrieve Application Security details for.
   *     Returns all matching services across environments. (required)
   * @return ApiResponse&lt;ApplicationSecurityServicesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityServicesResponse> getAsmServiceByNameWithHttpInfo(
      String serviceFilter) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "getAsmServiceByName";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;

    // verify the required parameter 'serviceFilter' is set
    if (serviceFilter == null) {
      throw new ApiException(
          400, "Missing the required parameter 'serviceFilter' when calling getAsmServiceByName");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/asm/services/{service_filter}"
            .replaceAll(
                "\\{" + "service_filter" + "\\}", apiClient.escapeString(serviceFilter.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.getAsmServiceByName",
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
        new GenericType<ApplicationSecurityServicesResponse>() {});
  }

  /**
   * Get Application Security details for a service.
   *
   * <p>See {@link #getAsmServiceByNameWithHttpInfo}.
   *
   * @param serviceFilter The name of the service to retrieve Application Security details for.
   *     Returns all matching services across environments. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityServicesResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityServicesResponse>>
      getAsmServiceByNameWithHttpInfoAsync(String serviceFilter) {
    // Check if unstable operation is enabled
    String operationId = "getAsmServiceByName";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ApplicationSecurityServicesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;

    // verify the required parameter 'serviceFilter' is set
    if (serviceFilter == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityServicesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'serviceFilter' when calling getAsmServiceByName"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/asm/services/{service_filter}"
            .replaceAll(
                "\\{" + "service_filter" + "\\}", apiClient.escapeString(serviceFilter.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.getAsmServiceByName",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityServicesResponse>> result =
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
        new GenericType<ApplicationSecurityServicesResponse>() {});
  }

  /**
   * List all API data scanners.
   *
   * <p>See {@link #listApplicationSecurityDataScannersWithHttpInfo}.
   *
   * @return ApplicationSecurityDataScannersResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityDataScannersResponse listApplicationSecurityDataScanners()
      throws ApiException {
    return listApplicationSecurityDataScannersWithHttpInfo().getData();
  }

  /**
   * List all API data scanners.
   *
   * <p>See {@link #listApplicationSecurityDataScannersWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ApplicationSecurityDataScannersResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityDataScannersResponse>
      listApplicationSecurityDataScannersAsync() {
    return listApplicationSecurityDataScannersWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List every sensitive data scanner applied to the API endpoints of the organization: the Datadog
   * default scanners, with the organization's changes, then the organization's custom scanners.
   *
   * <p>The list is complete. It is not paginated and accepts no pagination parameters: one response
   * always holds every scanner of the organization.
   *
   * @return ApiResponse&lt;ApplicationSecurityDataScannersResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityDataScannersResponse>
      listApplicationSecurityDataScannersWithHttpInfo() throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listApplicationSecurityDataScanners";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/application_security/data_scanners";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.listApplicationSecurityDataScanners",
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
        new GenericType<ApplicationSecurityDataScannersResponse>() {});
  }

  /**
   * List all API data scanners.
   *
   * <p>See {@link #listApplicationSecurityDataScannersWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityDataScannersResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityDataScannersResponse>>
      listApplicationSecurityDataScannersWithHttpInfoAsync() {
    // Check if unstable operation is enabled
    String operationId = "listApplicationSecurityDataScanners";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannersResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/security/application_security/data_scanners";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.listApplicationSecurityDataScanners",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannersResponse>> result =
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
        new GenericType<ApplicationSecurityDataScannersResponse>() {});
  }

  /**
   * List all WAF custom rules.
   *
   * <p>See {@link #listApplicationSecurityWAFCustomRulesWithHttpInfo}.
   *
   * @return ApplicationSecurityWafCustomRuleListResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafCustomRuleListResponse listApplicationSecurityWAFCustomRules()
      throws ApiException {
    return listApplicationSecurityWAFCustomRulesWithHttpInfo().getData();
  }

  /**
   * List all WAF custom rules.
   *
   * <p>See {@link #listApplicationSecurityWAFCustomRulesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ApplicationSecurityWafCustomRuleListResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafCustomRuleListResponse>
      listApplicationSecurityWAFCustomRulesAsync() {
    return listApplicationSecurityWAFCustomRulesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve a list of WAF custom rule.
   *
   * @return ApiResponse&lt;ApplicationSecurityWafCustomRuleListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityWafCustomRuleListResponse>
      listApplicationSecurityWAFCustomRulesWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/custom_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.listApplicationSecurityWAFCustomRules",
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
        new GenericType<ApplicationSecurityWafCustomRuleListResponse>() {});
  }

  /**
   * List all WAF custom rules.
   *
   * <p>See {@link #listApplicationSecurityWAFCustomRulesWithHttpInfo}.
   *
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafCustomRuleListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleListResponse>>
      listApplicationSecurityWAFCustomRulesWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/custom_rules";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.listApplicationSecurityWAFCustomRules",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleListResponse>> result =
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
        new GenericType<ApplicationSecurityWafCustomRuleListResponse>() {});
  }

  /**
   * List all WAF exclusion filters.
   *
   * <p>See {@link #listApplicationSecurityWafExclusionFiltersWithHttpInfo}.
   *
   * @return ApplicationSecurityWafExclusionFiltersResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafExclusionFiltersResponse listApplicationSecurityWafExclusionFilters()
      throws ApiException {
    return listApplicationSecurityWafExclusionFiltersWithHttpInfo().getData();
  }

  /**
   * List all WAF exclusion filters.
   *
   * <p>See {@link #listApplicationSecurityWafExclusionFiltersWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ApplicationSecurityWafExclusionFiltersResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafExclusionFiltersResponse>
      listApplicationSecurityWafExclusionFiltersAsync() {
    return listApplicationSecurityWafExclusionFiltersWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve a list of WAF exclusion filters.
   *
   * @return ApiResponse&lt;ApplicationSecurityWafExclusionFiltersResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityWafExclusionFiltersResponse>
      listApplicationSecurityWafExclusionFiltersWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/exclusion_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.listApplicationSecurityWafExclusionFilters",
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
        new GenericType<ApplicationSecurityWafExclusionFiltersResponse>() {});
  }

  /**
   * List all WAF exclusion filters.
   *
   * <p>See {@link #listApplicationSecurityWafExclusionFiltersWithHttpInfo}.
   *
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafExclusionFiltersResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFiltersResponse>>
      listApplicationSecurityWafExclusionFiltersWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/exclusion_filters";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.listApplicationSecurityWafExclusionFilters",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFiltersResponse>> result =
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
        new GenericType<ApplicationSecurityWafExclusionFiltersResponse>() {});
  }

  /** Manage optional parameters to listApplicationSecurityWAFPolicies. */
  public static class ListApplicationSecurityWAFPoliciesOptionalParameters {
    private String filterEnv;
    private String filterService;

    /**
     * Set filterEnv.
     *
     * @param filterEnv Return only the WAF policy applied to this environment and service. Ignored
     *     unless <code>filter[service]</code> is also set. (optional)
     * @return ListApplicationSecurityWAFPoliciesOptionalParameters
     */
    public ListApplicationSecurityWAFPoliciesOptionalParameters filterEnv(String filterEnv) {
      this.filterEnv = filterEnv;
      return this;
    }

    /**
     * Set filterService.
     *
     * @param filterService Return only the WAF policy applied to this environment and service.
     *     Ignored unless <code>filter[env]</code> is also set. (optional)
     * @return ListApplicationSecurityWAFPoliciesOptionalParameters
     */
    public ListApplicationSecurityWAFPoliciesOptionalParameters filterService(
        String filterService) {
      this.filterService = filterService;
      return this;
    }
  }

  /**
   * List all WAF policies.
   *
   * <p>See {@link #listApplicationSecurityWAFPoliciesWithHttpInfo}.
   *
   * @return ApplicationSecurityPolicyListResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityPolicyListResponse listApplicationSecurityWAFPolicies()
      throws ApiException {
    return listApplicationSecurityWAFPoliciesWithHttpInfo(
            new ListApplicationSecurityWAFPoliciesOptionalParameters())
        .getData();
  }

  /**
   * List all WAF policies.
   *
   * <p>See {@link #listApplicationSecurityWAFPoliciesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ApplicationSecurityPolicyListResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityPolicyListResponse>
      listApplicationSecurityWAFPoliciesAsync() {
    return listApplicationSecurityWAFPoliciesWithHttpInfoAsync(
            new ListApplicationSecurityWAFPoliciesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List all WAF policies.
   *
   * <p>See {@link #listApplicationSecurityWAFPoliciesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ApplicationSecurityPolicyListResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityPolicyListResponse listApplicationSecurityWAFPolicies(
      ListApplicationSecurityWAFPoliciesOptionalParameters parameters) throws ApiException {
    return listApplicationSecurityWAFPoliciesWithHttpInfo(parameters).getData();
  }

  /**
   * List all WAF policies.
   *
   * <p>See {@link #listApplicationSecurityWAFPoliciesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApplicationSecurityPolicyListResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityPolicyListResponse>
      listApplicationSecurityWAFPoliciesAsync(
          ListApplicationSecurityWAFPoliciesOptionalParameters parameters) {
    return listApplicationSecurityWAFPoliciesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Retrieve a list of WAF policies.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ApplicationSecurityPolicyListResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Not Authorized </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ApplicationSecurityPolicyListResponse>
      listApplicationSecurityWAFPoliciesWithHttpInfo(
          ListApplicationSecurityWAFPoliciesOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String filterEnv = parameters.filterEnv;
    String filterService = parameters.filterService;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/policies";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[env]", filterEnv));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[service]", filterService));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.listApplicationSecurityWAFPolicies",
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
        new GenericType<ApplicationSecurityPolicyListResponse>() {});
  }

  /**
   * List all WAF policies.
   *
   * <p>See {@link #listApplicationSecurityWAFPoliciesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityPolicyListResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityPolicyListResponse>>
      listApplicationSecurityWAFPoliciesWithHttpInfoAsync(
          ListApplicationSecurityWAFPoliciesOptionalParameters parameters) {
    Object localVarPostBody = null;
    String filterEnv = parameters.filterEnv;
    String filterService = parameters.filterService;
    // create path and map variables
    String localVarPath = "/api/v2/remote_config/products/asm/waf/policies";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[env]", filterEnv));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[service]", filterService));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.listApplicationSecurityWAFPolicies",
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyListResponse>> result =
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
        new GenericType<ApplicationSecurityPolicyListResponse>() {});
  }

  /**
   * Update an API data scanner.
   *
   * <p>See {@link #updateApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @param body The API data scanner attributes that replace the current ones. (required)
   * @return ApplicationSecurityDataScannerResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityDataScannerResponse updateApplicationSecurityDataScanner(
      String scannerId, ApplicationSecurityDataScannerUpdateRequest body) throws ApiException {
    return updateApplicationSecurityDataScannerWithHttpInfo(scannerId, body).getData();
  }

  /**
   * Update an API data scanner.
   *
   * <p>See {@link #updateApplicationSecurityDataScannerWithHttpInfoAsync}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @param body The API data scanner attributes that replace the current ones. (required)
   * @return CompletableFuture&lt;ApplicationSecurityDataScannerResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityDataScannerResponse>
      updateApplicationSecurityDataScannerAsync(
          String scannerId, ApplicationSecurityDataScannerUpdateRequest body) {
    return updateApplicationSecurityDataScannerWithHttpInfoAsync(scannerId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Replace an API data scanner by its identifier.
   *
   * <p>For a custom scanner, every attribute is replaced, so send the full scanner: <code>name
   * </code>, <code>tags</code> with <code>category</code> and <code>type</code>, at least one of
   * <code>key</code> or <code>value</code>, and <code>is_enabled</code>. For a Datadog default
   * scanner, only <code>is_enabled</code> is applied: use it to turn the scanner on or off. The
   * other attributes are ignored.
   *
   * <p><code>is_enabled</code> is always required, so a missing field never turns a scanner off. An
   * unknown identifier returns <code>404</code>.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @param body The API data scanner attributes that replace the current ones. (required)
   * @return ApiResponse&lt;ApplicationSecurityDataScannerResponse&gt;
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
  public ApiResponse<ApplicationSecurityDataScannerResponse>
      updateApplicationSecurityDataScannerWithHttpInfo(
          String scannerId, ApplicationSecurityDataScannerUpdateRequest body) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "updateApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'scannerId' is set
    if (scannerId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'scannerId' when calling"
              + " updateApplicationSecurityDataScanner");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateApplicationSecurityDataScanner");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/application_security/data_scanners/{scanner_id}"
            .replaceAll("\\{" + "scanner_id" + "\\}", apiClient.escapeString(scannerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.updateApplicationSecurityDataScanner",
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
        new GenericType<ApplicationSecurityDataScannerResponse>() {});
  }

  /**
   * Update an API data scanner.
   *
   * <p>See {@link #updateApplicationSecurityDataScannerWithHttpInfo}.
   *
   * @param scannerId The identifier of the API data scanner. (required)
   * @param body The API data scanner attributes that replace the current ones. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityDataScannerResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>>
      updateApplicationSecurityDataScannerWithHttpInfoAsync(
          String scannerId, ApplicationSecurityDataScannerUpdateRequest body) {
    // Check if unstable operation is enabled
    String operationId = "updateApplicationSecurityDataScanner";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'scannerId' is set
    if (scannerId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'scannerId' when calling"
                  + " updateApplicationSecurityDataScanner"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateApplicationSecurityDataScanner"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/security/application_security/data_scanners/{scanner_id}"
            .replaceAll("\\{" + "scanner_id" + "\\}", apiClient.escapeString(scannerId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.updateApplicationSecurityDataScanner",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityDataScannerResponse>> result =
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
        new GenericType<ApplicationSecurityDataScannerResponse>() {});
  }

  /**
   * Update a WAF Custom Rule.
   *
   * <p>See {@link #updateApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @param body New definition of the WAF Custom Rule. (required)
   * @return ApplicationSecurityWafCustomRuleResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafCustomRuleResponse updateApplicationSecurityWafCustomRule(
      String customRuleId, ApplicationSecurityWafCustomRuleUpdateRequest body) throws ApiException {
    return updateApplicationSecurityWafCustomRuleWithHttpInfo(customRuleId, body).getData();
  }

  /**
   * Update a WAF Custom Rule.
   *
   * <p>See {@link #updateApplicationSecurityWafCustomRuleWithHttpInfoAsync}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @param body New definition of the WAF Custom Rule. (required)
   * @return CompletableFuture&lt;ApplicationSecurityWafCustomRuleResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafCustomRuleResponse>
      updateApplicationSecurityWafCustomRuleAsync(
          String customRuleId, ApplicationSecurityWafCustomRuleUpdateRequest body) {
    return updateApplicationSecurityWafCustomRuleWithHttpInfoAsync(customRuleId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific WAF custom Rule. Returns the Custom Rule object when the request is
   * successful. If no custom rule has the given ID, the rule is created with that ID. Creating it
   * this way with an unknown policy identifier returns a 404. Making a <code>business_logic</code>
   * rule blocking returns a 403.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @param body New definition of the WAF Custom Rule. (required)
   * @return ApiResponse&lt;ApplicationSecurityWafCustomRuleResponse&gt;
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
  public ApiResponse<ApplicationSecurityWafCustomRuleResponse>
      updateApplicationSecurityWafCustomRuleWithHttpInfo(
          String customRuleId, ApplicationSecurityWafCustomRuleUpdateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'customRuleId' is set
    if (customRuleId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'customRuleId' when calling"
              + " updateApplicationSecurityWafCustomRule");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateApplicationSecurityWafCustomRule");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/custom_rules/{custom_rule_id}"
            .replaceAll(
                "\\{" + "custom_rule_id" + "\\}", apiClient.escapeString(customRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.updateApplicationSecurityWafCustomRule",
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
        new GenericType<ApplicationSecurityWafCustomRuleResponse>() {});
  }

  /**
   * Update a WAF Custom Rule.
   *
   * <p>See {@link #updateApplicationSecurityWafCustomRuleWithHttpInfo}.
   *
   * @param customRuleId The ID of the custom rule. (required)
   * @param body New definition of the WAF Custom Rule. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafCustomRuleResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>>
      updateApplicationSecurityWafCustomRuleWithHttpInfoAsync(
          String customRuleId, ApplicationSecurityWafCustomRuleUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'customRuleId' is set
    if (customRuleId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'customRuleId' when calling"
                  + " updateApplicationSecurityWafCustomRule"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateApplicationSecurityWafCustomRule"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/custom_rules/{custom_rule_id}"
            .replaceAll(
                "\\{" + "custom_rule_id" + "\\}", apiClient.escapeString(customRuleId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.updateApplicationSecurityWafCustomRule",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafCustomRuleResponse>> result =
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
        new GenericType<ApplicationSecurityWafCustomRuleResponse>() {});
  }

  /**
   * Update a WAF exclusion filter.
   *
   * <p>See {@link #updateApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @param body The exclusion filter to update. (required)
   * @return ApplicationSecurityWafExclusionFilterResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityWafExclusionFilterResponse updateApplicationSecurityWafExclusionFilter(
      String exclusionFilterId, ApplicationSecurityWafExclusionFilterUpdateRequest body)
      throws ApiException {
    return updateApplicationSecurityWafExclusionFilterWithHttpInfo(exclusionFilterId, body)
        .getData();
  }

  /**
   * Update a WAF exclusion filter.
   *
   * <p>See {@link #updateApplicationSecurityWafExclusionFilterWithHttpInfoAsync}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @param body The exclusion filter to update. (required)
   * @return CompletableFuture&lt;ApplicationSecurityWafExclusionFilterResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityWafExclusionFilterResponse>
      updateApplicationSecurityWafExclusionFilterAsync(
          String exclusionFilterId, ApplicationSecurityWafExclusionFilterUpdateRequest body) {
    return updateApplicationSecurityWafExclusionFilterWithHttpInfoAsync(exclusionFilterId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific WAF exclusion filter using its identifier. The request body replaces the
   * whole exclusion filter: attributes left out are cleared, and the identifier in the path is used
   * instead of <code>data.id</code>. The creation metadata is kept. Returns the exclusion filter
   * object when the request is successful.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @param body The exclusion filter to update. (required)
   * @return ApiResponse&lt;ApplicationSecurityWafExclusionFilterResponse&gt;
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
  public ApiResponse<ApplicationSecurityWafExclusionFilterResponse>
      updateApplicationSecurityWafExclusionFilterWithHttpInfo(
          String exclusionFilterId, ApplicationSecurityWafExclusionFilterUpdateRequest body)
          throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'exclusionFilterId' is set
    if (exclusionFilterId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'exclusionFilterId' when calling"
              + " updateApplicationSecurityWafExclusionFilter");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling"
              + " updateApplicationSecurityWafExclusionFilter");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/exclusion_filters/{exclusion_filter_id}"
            .replaceAll(
                "\\{" + "exclusion_filter_id" + "\\}",
                apiClient.escapeString(exclusionFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.updateApplicationSecurityWafExclusionFilter",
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
        new GenericType<ApplicationSecurityWafExclusionFilterResponse>() {});
  }

  /**
   * Update a WAF exclusion filter.
   *
   * <p>See {@link #updateApplicationSecurityWafExclusionFilterWithHttpInfo}.
   *
   * @param exclusionFilterId The identifier of the WAF exclusion filter. (required)
   * @param body The exclusion filter to update. (required)
   * @return
   *     CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityWafExclusionFilterResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>>
      updateApplicationSecurityWafExclusionFilterWithHttpInfoAsync(
          String exclusionFilterId, ApplicationSecurityWafExclusionFilterUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'exclusionFilterId' is set
    if (exclusionFilterId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'exclusionFilterId' when calling"
                  + " updateApplicationSecurityWafExclusionFilter"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateApplicationSecurityWafExclusionFilter"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/exclusion_filters/{exclusion_filter_id}"
            .replaceAll(
                "\\{" + "exclusion_filter_id" + "\\}",
                apiClient.escapeString(exclusionFilterId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.updateApplicationSecurityWafExclusionFilter",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityWafExclusionFilterResponse>> result =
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
        new GenericType<ApplicationSecurityWafExclusionFilterResponse>() {});
  }

  /**
   * Update a WAF Policy.
   *
   * <p>See {@link #updateApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the policy. (required)
   * @param body New WAF policy. (required)
   * @return ApplicationSecurityPolicyResponse
   * @throws ApiException if fails to make API call
   */
  public ApplicationSecurityPolicyResponse updateApplicationSecurityWafPolicy(
      String policyId, ApplicationSecurityPolicyUpdateRequest body) throws ApiException {
    return updateApplicationSecurityWafPolicyWithHttpInfo(policyId, body).getData();
  }

  /**
   * Update a WAF Policy.
   *
   * <p>See {@link #updateApplicationSecurityWafPolicyWithHttpInfoAsync}.
   *
   * @param policyId The ID of the policy. (required)
   * @param body New WAF policy. (required)
   * @return CompletableFuture&lt;ApplicationSecurityPolicyResponse&gt;
   */
  public CompletableFuture<ApplicationSecurityPolicyResponse>
      updateApplicationSecurityWafPolicyAsync(
          String policyId, ApplicationSecurityPolicyUpdateRequest body) {
    return updateApplicationSecurityWafPolicyWithHttpInfoAsync(policyId, body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Update a specific WAF policy. Returns the policy object when the request is successful.
   *
   * @param policyId The ID of the policy. (required)
   * @param body New WAF policy. (required)
   * @return ApiResponse&lt;ApplicationSecurityPolicyResponse&gt;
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
  public ApiResponse<ApplicationSecurityPolicyResponse>
      updateApplicationSecurityWafPolicyWithHttpInfo(
          String policyId, ApplicationSecurityPolicyUpdateRequest body) throws ApiException {
    Object localVarPostBody = body;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'policyId' when calling"
              + " updateApplicationSecurityWafPolicy");
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400,
          "Missing the required parameter 'body' when calling updateApplicationSecurityWafPolicy");
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "v2.ApplicationSecurityApi.updateApplicationSecurityWafPolicy",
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
        new GenericType<ApplicationSecurityPolicyResponse>() {});
  }

  /**
   * Update a WAF Policy.
   *
   * <p>See {@link #updateApplicationSecurityWafPolicyWithHttpInfo}.
   *
   * @param policyId The ID of the policy. (required)
   * @param body New WAF policy. (required)
   * @return CompletableFuture&lt;ApiResponse&lt;ApplicationSecurityPolicyResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>>
      updateApplicationSecurityWafPolicyWithHttpInfoAsync(
          String policyId, ApplicationSecurityPolicyUpdateRequest body) {
    Object localVarPostBody = body;

    // verify the required parameter 'policyId' is set
    if (policyId == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'policyId' when calling"
                  + " updateApplicationSecurityWafPolicy"));
      return result;
    }

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling"
                  + " updateApplicationSecurityWafPolicy"));
      return result;
    }
    // create path and map variables
    String localVarPath =
        "/api/v2/remote_config/products/asm/waf/policies/{policy_id}"
            .replaceAll("\\{" + "policy_id" + "\\}", apiClient.escapeString(policyId.toString()));

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "v2.ApplicationSecurityApi.updateApplicationSecurityWafPolicy",
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ApplicationSecurityPolicyResponse>> result =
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
        new GenericType<ApplicationSecurityPolicyResponse>() {});
  }
}
