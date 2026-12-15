package com.datadog.api.client.securityfindings.v2.api;

import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.securityfindings.v2.model.AssetType;
import com.datadog.api.client.securityfindings.v2.model.CloudAssetType;
import com.datadog.api.client.securityfindings.v2.model.CycloneDXBom;
import com.datadog.api.client.securityfindings.v2.model.GetSBOMResponse;
import com.datadog.api.client.securityfindings.v2.model.ListAssetsSBOMsResponse;
import com.datadog.api.client.securityfindings.v2.model.ListVulnerabilitiesResponse;
import com.datadog.api.client.securityfindings.v2.model.ListVulnerableAssetsResponse;
import com.datadog.api.client.securityfindings.v2.model.SBOMComponentLicenseType;
import com.datadog.api.client.securityfindings.v2.model.SBOMFormat;
import com.datadog.api.client.securityfindings.v2.model.ScannedAssetsMetadata;
import com.datadog.api.client.securityfindings.v2.model.VulnerabilityEcosystem;
import com.datadog.api.client.securityfindings.v2.model.VulnerabilitySeverity;
import com.datadog.api.client.securityfindings.v2.model.VulnerabilityStatus;
import com.datadog.api.client.securityfindings.v2.model.VulnerabilityTool;
import com.datadog.api.client.securityfindings.v2.model.VulnerabilityType;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class VulnerabilitiesApi {
  private ApiClient apiClient;

  public VulnerabilitiesApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public VulnerabilitiesApi(ApiClient apiClient) {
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

  /** Manage optional parameters to getSBOM. */
  public static class GetSBOMOptionalParameters {
    private String filterRepoDigest;
    private SBOMFormat extFormat;

    /**
     * Set filterRepoDigest.
     *
     * @param filterRepoDigest The container image <code>repo_digest</code> for the SBOM request.
     *     When the requested asset type is 'Image', this filter is mandatory. (optional)
     * @return GetSBOMOptionalParameters
     */
    public GetSBOMOptionalParameters filterRepoDigest(String filterRepoDigest) {
      this.filterRepoDigest = filterRepoDigest;
      return this;
    }

    /**
     * Set extFormat.
     *
     * @param extFormat The standard of the SBOM. (optional)
     * @return GetSBOMOptionalParameters
     */
    public GetSBOMOptionalParameters extFormat(SBOMFormat extFormat) {
      this.extFormat = extFormat;
      return this;
    }
  }

  /**
   * Get SBOM.
   *
   * <p>See {@link #getSBOMWithHttpInfo}.
   *
   * @param assetType The type of the asset for the SBOM request. (required)
   * @param filterAssetName The name of the asset for the SBOM request. (required)
   * @return GetSBOMResponse
   * @throws ApiException if fails to make API call
   */
  public GetSBOMResponse getSBOM(AssetType assetType, String filterAssetName) throws ApiException {
    return getSBOMWithHttpInfo(assetType, filterAssetName, new GetSBOMOptionalParameters())
        .getData();
  }

  /**
   * Get SBOM.
   *
   * <p>See {@link #getSBOMWithHttpInfoAsync}.
   *
   * @param assetType The type of the asset for the SBOM request. (required)
   * @param filterAssetName The name of the asset for the SBOM request. (required)
   * @return CompletableFuture&lt;GetSBOMResponse&gt;
   */
  public CompletableFuture<GetSBOMResponse> getSBOMAsync(
      AssetType assetType, String filterAssetName) {
    return getSBOMWithHttpInfoAsync(assetType, filterAssetName, new GetSBOMOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get SBOM.
   *
   * <p>See {@link #getSBOMWithHttpInfo}.
   *
   * @param assetType The type of the asset for the SBOM request. (required)
   * @param filterAssetName The name of the asset for the SBOM request. (required)
   * @param parameters Optional parameters for the request.
   * @return GetSBOMResponse
   * @throws ApiException if fails to make API call
   */
  public GetSBOMResponse getSBOM(
      AssetType assetType, String filterAssetName, GetSBOMOptionalParameters parameters)
      throws ApiException {
    return getSBOMWithHttpInfo(assetType, filterAssetName, parameters).getData();
  }

  /**
   * Get SBOM.
   *
   * <p>See {@link #getSBOMWithHttpInfoAsync}.
   *
   * @param assetType The type of the asset for the SBOM request. (required)
   * @param filterAssetName The name of the asset for the SBOM request. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;GetSBOMResponse&gt;
   */
  public CompletableFuture<GetSBOMResponse> getSBOMAsync(
      AssetType assetType, String filterAssetName, GetSBOMOptionalParameters parameters) {
    return getSBOMWithHttpInfoAsync(assetType, filterAssetName, parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a single SBOM related to an asset by its type and name.
   *
   * @param assetType The type of the asset for the SBOM request. (required)
   * @param filterAssetName The name of the asset for the SBOM request. (required)
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;GetSBOMResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad request: The server cannot process the request due to invalid syntax in the request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not found: asset not found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<GetSBOMResponse> getSBOMWithHttpInfo(
      AssetType assetType, String filterAssetName, GetSBOMOptionalParameters parameters)
      throws ApiException {
    Object localVarPostBody = null;

    // verify the required parameter 'assetType' is set
    if (assetType == null) {
      throw new ApiException(
          400, "Missing the required parameter 'assetType' when calling getSBOM");
    }

    // verify the required parameter 'filterAssetName' is set
    if (filterAssetName == null) {
      throw new ApiException(
          400, "Missing the required parameter 'filterAssetName' when calling getSBOM");
    }
    String filterRepoDigest = parameters.filterRepoDigest;
    SBOMFormat extFormat = parameters.extFormat;
    // create path and map variables
    String localVarPath =
        "/api/v2/security/sboms/{asset_type}"
            .replaceAll("\\{" + "asset_type" + "\\}", apiClient.escapeString(assetType.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset_name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[repo_digest]", filterRepoDigest));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "ext:format", extFormat));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.getSBOM",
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
        new GenericType<GetSBOMResponse>() {});
  }

  /**
   * Get SBOM.
   *
   * <p>See {@link #getSBOMWithHttpInfo}.
   *
   * @param assetType The type of the asset for the SBOM request. (required)
   * @param filterAssetName The name of the asset for the SBOM request. (required)
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;GetSBOMResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<GetSBOMResponse>> getSBOMWithHttpInfoAsync(
      AssetType assetType, String filterAssetName, GetSBOMOptionalParameters parameters) {
    Object localVarPostBody = null;

    // verify the required parameter 'assetType' is set
    if (assetType == null) {
      CompletableFuture<ApiResponse<GetSBOMResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(400, "Missing the required parameter 'assetType' when calling getSBOM"));
      return result;
    }

    // verify the required parameter 'filterAssetName' is set
    if (filterAssetName == null) {
      CompletableFuture<ApiResponse<GetSBOMResponse>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400, "Missing the required parameter 'filterAssetName' when calling getSBOM"));
      return result;
    }
    String filterRepoDigest = parameters.filterRepoDigest;
    SBOMFormat extFormat = parameters.extFormat;
    // create path and map variables
    String localVarPath =
        "/api/v2/security/sboms/{asset_type}"
            .replaceAll("\\{" + "asset_type" + "\\}", apiClient.escapeString(assetType.toString()));

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset_name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[repo_digest]", filterRepoDigest));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "ext:format", extFormat));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.getSBOM",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<GetSBOMResponse>> result = new CompletableFuture<>();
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
        new GenericType<GetSBOMResponse>() {});
  }

  /**
   * Import security vulnerabilities.
   *
   * <p>See {@link #importSecurityVulnerabilitiesWithHttpInfo}.
   *
   * @param body (required)
   * @throws ApiException if fails to make API call
   */
  public void importSecurityVulnerabilities(CycloneDXBom body) throws ApiException {
    importSecurityVulnerabilitiesWithHttpInfo(body);
  }

  /**
   * Import security vulnerabilities.
   *
   * <p>See {@link #importSecurityVulnerabilitiesWithHttpInfoAsync}.
   *
   * @param body (required)
   * @return CompletableFuture
   */
  public CompletableFuture<Void> importSecurityVulnerabilitiesAsync(CycloneDXBom body) {
    return importSecurityVulnerabilitiesWithHttpInfoAsync(body)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Import security vulnerabilities from an external scanner in CycloneDX 1.5 format.
   *
   * <p>The payload is validated against the CycloneDX 1.5 JSON schema and the following additional
   * constraints:
   *
   * <ul>
   *   <li><code>metadata</code>, <code>metadata.component</code>, and <code>metadata.component.name
   *       </code> are required.
   *   <li><code>metadata.tools.components</code> must contain exactly one element with a <code>name
   *       </code> field.
   *   <li><code>components</code> cannot be empty. Each component requires <code>bom-ref</code>,
   *       <code>type</code>, <code>name</code>, and <code>version</code>.
   *   <li>When <code>type</code> is <code>library</code>, <code>purl</code> is required and must be
   *       a valid PURL.
   *   <li>When <code>type</code> is <code>operating-system</code>, <code>name</code> must be one of
   *       the supported OS values: <code>alma</code>, <code>alpine</code>, <code>amazon</code>,
   *       <code>azurelinux</code>, <code>bottlerocket</code>, <code>cbl-mariner</code>, <code>
   *       chainguard</code>, <code>centos</code>, <code>debian</code>, <code>fedora</code>, <code>
   *       opensuse</code>, <code>opensuse-leap</code>, <code>opensuse-tumbleweed</code>, <code>
   *       oracle</code>, <code>photon</code>, <code>redhat</code>, <code>rocky</code>, <code>slem
   *       </code>, <code>sles</code>, <code>ubuntu</code>, <code>wolfi</code>, <code>windows</code>
   *       , <code>macos</code>.
   *   <li><code>vulnerabilities</code> cannot be empty. Each vulnerability requires <code>id</code>
   *       , exactly one <code>ratings</code> entry, and at least one <code>affects</code> entry.
   *   <li>Each <code>affects[].ref</code> must match a <code>bom-ref</code> value in <code>
   *       components</code>.
   * </ul>
   *
   * @param body (required)
   * @return ApiResponse&lt;Void&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> Vulnerabilities accepted successfully. </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad Request </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *       <tr><td> 500 </td><td> Internal Server Error </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<Void> importSecurityVulnerabilitiesWithHttpInfo(CycloneDXBom body)
      throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "importSecurityVulnerabilities";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      throw new ApiException(
          400, "Missing the required parameter 'body' when calling importSecurityVulnerabilities");
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.importSecurityVulnerabilities",
            null,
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
   * Import security vulnerabilities.
   *
   * <p>See {@link #importSecurityVulnerabilitiesWithHttpInfo}.
   *
   * @param body (required)
   * @return CompletableFuture&lt;ApiResponse&lt;Void&gt;&gt;
   */
  public CompletableFuture<ApiResponse<Void>> importSecurityVulnerabilitiesWithHttpInfoAsync(
      CycloneDXBom body) {
    // Check if unstable operation is enabled
    String operationId = "importSecurityVulnerabilities";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = body;

    // verify the required parameter 'body' is set
    if (body == null) {
      CompletableFuture<ApiResponse<Void>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(
              400,
              "Missing the required parameter 'body' when calling importSecurityVulnerabilities"));
      return result;
    }
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.importSecurityVulnerabilities",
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
        "POST",
        builder,
        localVarHeaderParams,
        new String[] {"application/json"},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        null);
  }

  /** Manage optional parameters to listAssetsSBOMs. */
  public static class ListAssetsSBOMsOptionalParameters {
    private String pageToken;
    private Long pageNumber;
    private AssetType filterAssetType;
    private String filterAssetName;
    private String filterPackageName;
    private String filterPackageVersion;
    private String filterLicenseName;
    private SBOMComponentLicenseType filterLicenseType;

    /**
     * Set pageToken.
     *
     * @param pageToken Its value must come from the <code>links</code> section of the response of
     *     the first request. Do not manually edit it. (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters pageToken(String pageToken) {
      this.pageToken = pageToken;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to be retrieved. It should be equal to or greater than 1.
     *     (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterAssetType.
     *
     * @param filterAssetType The type of the assets for the SBOM request. Required for initial
     *     requests (when no <code>page[token]</code> is provided). Infrastructure types (<code>Host
     *     </code>, <code>HostImage</code>, <code>Image</code>, <code>ServerlessFunctionCode</code>)
     *     and code types (<code>Repository</code>, <code>Service</code>) cannot be mixed in the
     *     same request. (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters filterAssetType(AssetType filterAssetType) {
      this.filterAssetType = filterAssetType;
      return this;
    }

    /**
     * Set filterAssetName.
     *
     * @param filterAssetName The name of the asset for the SBOM request. (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters filterAssetName(String filterAssetName) {
      this.filterAssetName = filterAssetName;
      return this;
    }

    /**
     * Set filterPackageName.
     *
     * @param filterPackageName The name of the component that is a dependency of an asset.
     *     (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters filterPackageName(String filterPackageName) {
      this.filterPackageName = filterPackageName;
      return this;
    }

    /**
     * Set filterPackageVersion.
     *
     * @param filterPackageVersion The version of the component that is a dependency of an asset.
     *     (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters filterPackageVersion(String filterPackageVersion) {
      this.filterPackageVersion = filterPackageVersion;
      return this;
    }

    /**
     * Set filterLicenseName.
     *
     * @param filterLicenseName The software license name of the component that is a dependency of
     *     an asset. (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters filterLicenseName(String filterLicenseName) {
      this.filterLicenseName = filterLicenseName;
      return this;
    }

    /**
     * Set filterLicenseType.
     *
     * @param filterLicenseType The software license type of the component that is a dependency of
     *     an asset. (optional)
     * @return ListAssetsSBOMsOptionalParameters
     */
    public ListAssetsSBOMsOptionalParameters filterLicenseType(
        SBOMComponentLicenseType filterLicenseType) {
      this.filterLicenseType = filterLicenseType;
      return this;
    }
  }

  /**
   * List assets SBOMs.
   *
   * <p>See {@link #listAssetsSBOMsWithHttpInfo}.
   *
   * @return ListAssetsSBOMsResponse
   * @throws ApiException if fails to make API call
   */
  public ListAssetsSBOMsResponse listAssetsSBOMs() throws ApiException {
    return listAssetsSBOMsWithHttpInfo(new ListAssetsSBOMsOptionalParameters()).getData();
  }

  /**
   * List assets SBOMs.
   *
   * <p>See {@link #listAssetsSBOMsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListAssetsSBOMsResponse&gt;
   */
  public CompletableFuture<ListAssetsSBOMsResponse> listAssetsSBOMsAsync() {
    return listAssetsSBOMsWithHttpInfoAsync(new ListAssetsSBOMsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List assets SBOMs.
   *
   * <p>See {@link #listAssetsSBOMsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListAssetsSBOMsResponse
   * @throws ApiException if fails to make API call
   */
  public ListAssetsSBOMsResponse listAssetsSBOMs(ListAssetsSBOMsOptionalParameters parameters)
      throws ApiException {
    return listAssetsSBOMsWithHttpInfo(parameters).getData();
  }

  /**
   * List assets SBOMs.
   *
   * <p>See {@link #listAssetsSBOMsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListAssetsSBOMsResponse&gt;
   */
  public CompletableFuture<ListAssetsSBOMsResponse> listAssetsSBOMsAsync(
      ListAssetsSBOMsOptionalParameters parameters) {
    return listAssetsSBOMsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of assets SBOMs for an organization.
   *
   * <p>The <code>filter[asset_type]</code> parameter is required for initial requests (when no
   * <code>page[token]</code> is provided). Subsequent pages encode the asset type in the pagination
   * token, so <code>filter[asset_type]</code> is not required for paginated requests. Mixing
   * infrastructure asset types (<code>Host</code>, <code>HostImage</code>, <code>Image</code>,
   * <code>ServerlessFunctionCode</code>) with code asset types (<code>Repository</code>, <code>
   * Service</code>) in the same request is not supported and returns a 400 error.
   *
   * <h3>Pagination</h3>
   *
   * <p>Please review the <a href="#pagination">Pagination section</a> for the "List
   * Vulnerabilities" endpoint.
   *
   * <h3>Filtering</h3>
   *
   * <p>Please review the <a href="#filtering">Filtering section</a> for the "List Vulnerabilities"
   * endpoint.
   *
   * <h3>Metadata</h3>
   *
   * <p>Please review the <a href="#metadata">Metadata section</a> for the "List Vulnerabilities"
   * endpoint.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListAssetsSBOMsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad request: The server cannot process the request due to invalid syntax in the request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not found: asset not found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ListAssetsSBOMsResponse> listAssetsSBOMsWithHttpInfo(
      ListAssetsSBOMsOptionalParameters parameters) throws ApiException {
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    AssetType filterAssetType = parameters.filterAssetType;
    String filterAssetName = parameters.filterAssetName;
    String filterPackageName = parameters.filterPackageName;
    String filterPackageVersion = parameters.filterPackageVersion;
    String filterLicenseName = parameters.filterLicenseName;
    SBOMComponentLicenseType filterLicenseType = parameters.filterLicenseType;
    // create path and map variables
    String localVarPath = "/api/v2/security/sboms";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset_type]", filterAssetType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset_name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[package_name]", filterPackageName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[package_version]", filterPackageVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[license_name]", filterLicenseName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[license_type]", filterLicenseType));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listAssetsSBOMs",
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
        new GenericType<ListAssetsSBOMsResponse>() {});
  }

  /**
   * List assets SBOMs.
   *
   * <p>See {@link #listAssetsSBOMsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListAssetsSBOMsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListAssetsSBOMsResponse>> listAssetsSBOMsWithHttpInfoAsync(
      ListAssetsSBOMsOptionalParameters parameters) {
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    AssetType filterAssetType = parameters.filterAssetType;
    String filterAssetName = parameters.filterAssetName;
    String filterPackageName = parameters.filterPackageName;
    String filterPackageVersion = parameters.filterPackageVersion;
    String filterLicenseName = parameters.filterLicenseName;
    SBOMComponentLicenseType filterLicenseType = parameters.filterLicenseType;
    // create path and map variables
    String localVarPath = "/api/v2/security/sboms";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset_type]", filterAssetType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset_name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[package_name]", filterPackageName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[package_version]", filterPackageVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[license_name]", filterLicenseName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[license_type]", filterLicenseType));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listAssetsSBOMs",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListAssetsSBOMsResponse>> result = new CompletableFuture<>();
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
        new GenericType<ListAssetsSBOMsResponse>() {});
  }

  /** Manage optional parameters to listScannedAssetsMetadata. */
  public static class ListScannedAssetsMetadataOptionalParameters {
    private String pageToken;
    private Long pageNumber;
    private CloudAssetType filterAssetType;
    private String filterAssetName;
    private String filterLastSuccessOrigin;
    private String filterLastSuccessEnv;

    /**
     * Set pageToken.
     *
     * @param pageToken Its value must come from the <code>links</code> section of the response of
     *     the first request. Do not manually edit it. (optional)
     * @return ListScannedAssetsMetadataOptionalParameters
     */
    public ListScannedAssetsMetadataOptionalParameters pageToken(String pageToken) {
      this.pageToken = pageToken;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to be retrieved. It should be equal to or greater than 1.
     *     (optional)
     * @return ListScannedAssetsMetadataOptionalParameters
     */
    public ListScannedAssetsMetadataOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterAssetType.
     *
     * @param filterAssetType The type of the scanned asset. (optional)
     * @return ListScannedAssetsMetadataOptionalParameters
     */
    public ListScannedAssetsMetadataOptionalParameters filterAssetType(
        CloudAssetType filterAssetType) {
      this.filterAssetType = filterAssetType;
      return this;
    }

    /**
     * Set filterAssetName.
     *
     * @param filterAssetName The name of the scanned asset. (optional)
     * @return ListScannedAssetsMetadataOptionalParameters
     */
    public ListScannedAssetsMetadataOptionalParameters filterAssetName(String filterAssetName) {
      this.filterAssetName = filterAssetName;
      return this;
    }

    /**
     * Set filterLastSuccessOrigin.
     *
     * @param filterLastSuccessOrigin The origin of last success scan. (optional)
     * @return ListScannedAssetsMetadataOptionalParameters
     */
    public ListScannedAssetsMetadataOptionalParameters filterLastSuccessOrigin(
        String filterLastSuccessOrigin) {
      this.filterLastSuccessOrigin = filterLastSuccessOrigin;
      return this;
    }

    /**
     * Set filterLastSuccessEnv.
     *
     * @param filterLastSuccessEnv The environment of last success scan. (optional)
     * @return ListScannedAssetsMetadataOptionalParameters
     */
    public ListScannedAssetsMetadataOptionalParameters filterLastSuccessEnv(
        String filterLastSuccessEnv) {
      this.filterLastSuccessEnv = filterLastSuccessEnv;
      return this;
    }
  }

  /**
   * List scanned assets metadata.
   *
   * <p>See {@link #listScannedAssetsMetadataWithHttpInfo}.
   *
   * @return ScannedAssetsMetadata
   * @throws ApiException if fails to make API call
   */
  public ScannedAssetsMetadata listScannedAssetsMetadata() throws ApiException {
    return listScannedAssetsMetadataWithHttpInfo(new ListScannedAssetsMetadataOptionalParameters())
        .getData();
  }

  /**
   * List scanned assets metadata.
   *
   * <p>See {@link #listScannedAssetsMetadataWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ScannedAssetsMetadata&gt;
   */
  public CompletableFuture<ScannedAssetsMetadata> listScannedAssetsMetadataAsync() {
    return listScannedAssetsMetadataWithHttpInfoAsync(
            new ListScannedAssetsMetadataOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List scanned assets metadata.
   *
   * <p>See {@link #listScannedAssetsMetadataWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ScannedAssetsMetadata
   * @throws ApiException if fails to make API call
   */
  public ScannedAssetsMetadata listScannedAssetsMetadata(
      ListScannedAssetsMetadataOptionalParameters parameters) throws ApiException {
    return listScannedAssetsMetadataWithHttpInfo(parameters).getData();
  }

  /**
   * List scanned assets metadata.
   *
   * <p>See {@link #listScannedAssetsMetadataWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ScannedAssetsMetadata&gt;
   */
  public CompletableFuture<ScannedAssetsMetadata> listScannedAssetsMetadataAsync(
      ListScannedAssetsMetadataOptionalParameters parameters) {
    return listScannedAssetsMetadataWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of security scanned assets metadata for an organization.
   *
   * <h3>Pagination</h3>
   *
   * <p>For the "List Vulnerabilities" endpoint, see the <a href="#pagination">Pagination
   * section</a>.
   *
   * <h3>Filtering</h3>
   *
   * <p>For the "List Vulnerabilities" endpoint, see the <a href="#filtering">Filtering section</a>.
   *
   * <h3>Metadata</h3>
   *
   * <p>For the "List Vulnerabilities" endpoint, see the <a href="#metadata">Metadata section</a>.
   *
   * <h3>Related endpoints</h3>
   *
   * <p>This endpoint returns additional metadata for cloud resources that is not available from the
   * standard resource endpoints. To access a richer dataset, call this endpoint together with the
   * relevant resource endpoint(s) and merge (join) their results using the resource identifier.
   *
   * <p><strong>Hosts</strong>
   *
   * <p>To enrich host data, join the response from the <a
   * href="https://docs.datadoghq.com/api/latest/hosts/">Hosts</a> endpoint with the response from
   * the scanned-assets-metadata endpoint on the following key fields:
   *
   * <p>| ENDPOINT | JOIN KEY | TYPE | | --- | --- | --- | | <a
   * href="https://docs.datadoghq.com/api/latest/hosts/">/api/v1/hosts</a> | host_list.host_name |
   * string | | /api/v2/security/scanned-assets-metadata | data.attributes.asset.name | string |
   *
   * <p><strong>Host Images</strong>
   *
   * <p>To enrich host image data, join the response from the <a
   * href="https://docs.datadoghq.com/api/latest/hosts/">Hosts</a> endpoint with the response from
   * the scanned-assets-metadata endpoint on the following key fields:
   *
   * <p>| ENDPOINT | JOIN KEY | TYPE | | --- | --- | --- | | <a
   * href="https://docs.datadoghq.com/api/latest/hosts/">/api/v1/hosts</a> |
   * host_list.tags_by_source["Amazon Web Services"]["image"] | string | |
   * /api/v2/security/scanned-assets-metadata | data.attributes.asset.name | string |
   *
   * <p><strong>Container Images</strong>
   *
   * <p>To enrich container image data, join the response from the <a
   * href="https://docs.datadoghq.com/api/latest/container-images/">Container Images</a> endpoint
   * with the response from the scanned-assets-metadata endpoint on the following key fields:
   *
   * <p>| ENDPOINT | JOIN KEY | TYPE | | --- | --- | --- | | <a
   * href="https://docs.datadoghq.com/api/latest/container-images/">/api/v2/container_images</a> |
   * <code>data.attributes.name</code>@<code>data.attributes.repo_digest</code> | string | |
   * /api/v2/security/scanned-assets-metadata | data.attributes.asset.name | string |
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ScannedAssetsMetadata&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad request: The server cannot process the request due to invalid syntax in the request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not found: asset not found </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ScannedAssetsMetadata> listScannedAssetsMetadataWithHttpInfo(
      ListScannedAssetsMetadataOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listScannedAssetsMetadata";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    CloudAssetType filterAssetType = parameters.filterAssetType;
    String filterAssetName = parameters.filterAssetName;
    String filterLastSuccessOrigin = parameters.filterLastSuccessOrigin;
    String filterLastSuccessEnv = parameters.filterLastSuccessEnv;
    // create path and map variables
    String localVarPath = "/api/v2/security/scanned-assets-metadata";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.type]", filterAssetType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[last_success.origin]", filterLastSuccessOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[last_success.env]", filterLastSuccessEnv));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listScannedAssetsMetadata",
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
        new GenericType<ScannedAssetsMetadata>() {});
  }

  /**
   * List scanned assets metadata.
   *
   * <p>See {@link #listScannedAssetsMetadataWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ScannedAssetsMetadata&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ScannedAssetsMetadata>>
      listScannedAssetsMetadataWithHttpInfoAsync(
          ListScannedAssetsMetadataOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listScannedAssetsMetadata";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ScannedAssetsMetadata>> result = new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    CloudAssetType filterAssetType = parameters.filterAssetType;
    String filterAssetName = parameters.filterAssetName;
    String filterLastSuccessOrigin = parameters.filterLastSuccessOrigin;
    String filterLastSuccessEnv = parameters.filterLastSuccessEnv;
    // create path and map variables
    String localVarPath = "/api/v2/security/scanned-assets-metadata";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.type]", filterAssetType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[last_success.origin]", filterLastSuccessOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[last_success.env]", filterLastSuccessEnv));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listScannedAssetsMetadata",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ScannedAssetsMetadata>> result = new CompletableFuture<>();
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
        new GenericType<ScannedAssetsMetadata>() {});
  }

  /** Manage optional parameters to listVulnerabilities. */
  public static class ListVulnerabilitiesOptionalParameters {
    private String pageToken;
    private Long pageNumber;
    private VulnerabilityType filterType;
    private Double filterCvssBaseScoreOp;
    private VulnerabilitySeverity filterCvssBaseSeverity;
    private String filterCvssBaseVector;
    private Double filterCvssDatadogScoreOp;
    private VulnerabilitySeverity filterCvssDatadogSeverity;
    private String filterCvssDatadogVector;
    private VulnerabilityStatus filterStatus;
    private VulnerabilityTool filterTool;
    private String filterLibraryName;
    private String filterLibraryVersion;
    private String filterAdvisoryId;
    private Boolean filterRisksExploitationProbability;
    private Boolean filterRisksPocExploitAvailable;
    private Boolean filterRisksExploitAvailable;
    private Double filterRisksEpssScoreOp;
    private VulnerabilitySeverity filterRisksEpssSeverity;
    private String filterLanguage;
    private VulnerabilityEcosystem filterEcosystem;
    private String filterCodeLocationLocation;
    private String filterCodeLocationFilePath;
    private String filterCodeLocationMethod;
    private Boolean filterFixAvailable;
    private String filterRepoDigests;
    private String filterOrigin;
    private Boolean filterRunningKernel;
    private String filterAssetName;
    private AssetType filterAssetType;
    private String filterAssetVersionFirst;
    private String filterAssetVersionLast;
    private String filterAssetRepositoryUrl;
    private Boolean filterAssetRisksInProduction;
    private Boolean filterAssetRisksUnderAttack;
    private Boolean filterAssetRisksIsPubliclyAccessible;
    private Boolean filterAssetRisksHasPrivilegedAccess;
    private Boolean filterAssetRisksHasAccessToSensitiveData;
    private String filterAssetEnvironments;
    private String filterAssetTeams;
    private String filterAssetArch;
    private String filterAssetOperatingSystemName;
    private String filterAssetOperatingSystemVersion;

    /**
     * Set pageToken.
     *
     * @param pageToken Its value must come from the <code>links</code> section of the response of
     *     the first request. Do not manually edit it. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters pageToken(String pageToken) {
      this.pageToken = pageToken;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to be retrieved. It should be equal or greater than <code>1
     *     </code> (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Filter by vulnerability type. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterType(VulnerabilityType filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set filterCvssBaseScoreOp.
     *
     * @param filterCvssBaseScoreOp Filter by vulnerability base (i.e. from the original advisory)
     *     severity score. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCvssBaseScoreOp(
        Double filterCvssBaseScoreOp) {
      this.filterCvssBaseScoreOp = filterCvssBaseScoreOp;
      return this;
    }

    /**
     * Set filterCvssBaseSeverity.
     *
     * @param filterCvssBaseSeverity Filter by vulnerability base severity. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCvssBaseSeverity(
        VulnerabilitySeverity filterCvssBaseSeverity) {
      this.filterCvssBaseSeverity = filterCvssBaseSeverity;
      return this;
    }

    /**
     * Set filterCvssBaseVector.
     *
     * @param filterCvssBaseVector Filter by vulnerability base CVSS vector. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCvssBaseVector(String filterCvssBaseVector) {
      this.filterCvssBaseVector = filterCvssBaseVector;
      return this;
    }

    /**
     * Set filterCvssDatadogScoreOp.
     *
     * @param filterCvssDatadogScoreOp Filter by vulnerability Datadog severity score. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCvssDatadogScoreOp(
        Double filterCvssDatadogScoreOp) {
      this.filterCvssDatadogScoreOp = filterCvssDatadogScoreOp;
      return this;
    }

    /**
     * Set filterCvssDatadogSeverity.
     *
     * @param filterCvssDatadogSeverity Filter by vulnerability Datadog severity. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCvssDatadogSeverity(
        VulnerabilitySeverity filterCvssDatadogSeverity) {
      this.filterCvssDatadogSeverity = filterCvssDatadogSeverity;
      return this;
    }

    /**
     * Set filterCvssDatadogVector.
     *
     * @param filterCvssDatadogVector Filter by vulnerability Datadog CVSS vector. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCvssDatadogVector(
        String filterCvssDatadogVector) {
      this.filterCvssDatadogVector = filterCvssDatadogVector;
      return this;
    }

    /**
     * Set filterStatus.
     *
     * @param filterStatus Filter by the status of the vulnerability. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterStatus(VulnerabilityStatus filterStatus) {
      this.filterStatus = filterStatus;
      return this;
    }

    /**
     * Set filterTool.
     *
     * @param filterTool Filter by the tool of the vulnerability. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterTool(VulnerabilityTool filterTool) {
      this.filterTool = filterTool;
      return this;
    }

    /**
     * Set filterLibraryName.
     *
     * @param filterLibraryName Filter by library name. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterLibraryName(String filterLibraryName) {
      this.filterLibraryName = filterLibraryName;
      return this;
    }

    /**
     * Set filterLibraryVersion.
     *
     * @param filterLibraryVersion Filter by library version. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterLibraryVersion(String filterLibraryVersion) {
      this.filterLibraryVersion = filterLibraryVersion;
      return this;
    }

    /**
     * Set filterAdvisoryId.
     *
     * @param filterAdvisoryId Filter by advisory ID. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAdvisoryId(String filterAdvisoryId) {
      this.filterAdvisoryId = filterAdvisoryId;
      return this;
    }

    /**
     * Set filterRisksExploitationProbability.
     *
     * @param filterRisksExploitationProbability Filter by exploitation probability. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterRisksExploitationProbability(
        Boolean filterRisksExploitationProbability) {
      this.filterRisksExploitationProbability = filterRisksExploitationProbability;
      return this;
    }

    /**
     * Set filterRisksPocExploitAvailable.
     *
     * @param filterRisksPocExploitAvailable Filter by POC exploit availability. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterRisksPocExploitAvailable(
        Boolean filterRisksPocExploitAvailable) {
      this.filterRisksPocExploitAvailable = filterRisksPocExploitAvailable;
      return this;
    }

    /**
     * Set filterRisksExploitAvailable.
     *
     * @param filterRisksExploitAvailable Filter by public exploit availability. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterRisksExploitAvailable(
        Boolean filterRisksExploitAvailable) {
      this.filterRisksExploitAvailable = filterRisksExploitAvailable;
      return this;
    }

    /**
     * Set filterRisksEpssScoreOp.
     *
     * @param filterRisksEpssScoreOp Filter by vulnerability <a
     *     href="https://www.first.org/epss/">EPSS</a> severity score. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterRisksEpssScoreOp(
        Double filterRisksEpssScoreOp) {
      this.filterRisksEpssScoreOp = filterRisksEpssScoreOp;
      return this;
    }

    /**
     * Set filterRisksEpssSeverity.
     *
     * @param filterRisksEpssSeverity Filter by vulnerability <a
     *     href="https://www.first.org/epss/">EPSS</a> severity. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterRisksEpssSeverity(
        VulnerabilitySeverity filterRisksEpssSeverity) {
      this.filterRisksEpssSeverity = filterRisksEpssSeverity;
      return this;
    }

    /**
     * Set filterLanguage.
     *
     * @param filterLanguage Filter by language. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterLanguage(String filterLanguage) {
      this.filterLanguage = filterLanguage;
      return this;
    }

    /**
     * Set filterEcosystem.
     *
     * @param filterEcosystem Filter by ecosystem. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterEcosystem(
        VulnerabilityEcosystem filterEcosystem) {
      this.filterEcosystem = filterEcosystem;
      return this;
    }

    /**
     * Set filterCodeLocationLocation.
     *
     * @param filterCodeLocationLocation Filter by vulnerability location. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCodeLocationLocation(
        String filterCodeLocationLocation) {
      this.filterCodeLocationLocation = filterCodeLocationLocation;
      return this;
    }

    /**
     * Set filterCodeLocationFilePath.
     *
     * @param filterCodeLocationFilePath Filter by vulnerability file path. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCodeLocationFilePath(
        String filterCodeLocationFilePath) {
      this.filterCodeLocationFilePath = filterCodeLocationFilePath;
      return this;
    }

    /**
     * Set filterCodeLocationMethod.
     *
     * @param filterCodeLocationMethod Filter by method. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterCodeLocationMethod(
        String filterCodeLocationMethod) {
      this.filterCodeLocationMethod = filterCodeLocationMethod;
      return this;
    }

    /**
     * Set filterFixAvailable.
     *
     * @param filterFixAvailable Filter by fix availability. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterFixAvailable(Boolean filterFixAvailable) {
      this.filterFixAvailable = filterFixAvailable;
      return this;
    }

    /**
     * Set filterRepoDigests.
     *
     * @param filterRepoDigests Filter by vulnerability <code>repo_digest</code> (when the
     *     vulnerability is related to <code>Image</code> asset). (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterRepoDigests(String filterRepoDigests) {
      this.filterRepoDigests = filterRepoDigests;
      return this;
    }

    /**
     * Set filterOrigin.
     *
     * @param filterOrigin Filter by origin. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterOrigin(String filterOrigin) {
      this.filterOrigin = filterOrigin;
      return this;
    }

    /**
     * Set filterRunningKernel.
     *
     * @param filterRunningKernel Filter for whether the vulnerability affects a running kernel (for
     *     vulnerabilities related to a <code>Host</code> asset). (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterRunningKernel(Boolean filterRunningKernel) {
      this.filterRunningKernel = filterRunningKernel;
      return this;
    }

    /**
     * Set filterAssetName.
     *
     * @param filterAssetName Filter by asset name. This field supports the usage of wildcards (*).
     *     (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetName(String filterAssetName) {
      this.filterAssetName = filterAssetName;
      return this;
    }

    /**
     * Set filterAssetType.
     *
     * @param filterAssetType Filter by asset type. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetType(AssetType filterAssetType) {
      this.filterAssetType = filterAssetType;
      return this;
    }

    /**
     * Set filterAssetVersionFirst.
     *
     * @param filterAssetVersionFirst Filter by the first version of the asset this vulnerability
     *     has been detected on. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetVersionFirst(
        String filterAssetVersionFirst) {
      this.filterAssetVersionFirst = filterAssetVersionFirst;
      return this;
    }

    /**
     * Set filterAssetVersionLast.
     *
     * @param filterAssetVersionLast Filter by the last version of the asset this vulnerability has
     *     been detected on. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetVersionLast(
        String filterAssetVersionLast) {
      this.filterAssetVersionLast = filterAssetVersionLast;
      return this;
    }

    /**
     * Set filterAssetRepositoryUrl.
     *
     * @param filterAssetRepositoryUrl Filter by the repository url associated to the asset.
     *     (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetRepositoryUrl(
        String filterAssetRepositoryUrl) {
      this.filterAssetRepositoryUrl = filterAssetRepositoryUrl;
      return this;
    }

    /**
     * Set filterAssetRisksInProduction.
     *
     * @param filterAssetRisksInProduction Filter whether the asset is in production or not.
     *     (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetRisksInProduction(
        Boolean filterAssetRisksInProduction) {
      this.filterAssetRisksInProduction = filterAssetRisksInProduction;
      return this;
    }

    /**
     * Set filterAssetRisksUnderAttack.
     *
     * @param filterAssetRisksUnderAttack Filter whether the asset is under attack or not.
     *     (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetRisksUnderAttack(
        Boolean filterAssetRisksUnderAttack) {
      this.filterAssetRisksUnderAttack = filterAssetRisksUnderAttack;
      return this;
    }

    /**
     * Set filterAssetRisksIsPubliclyAccessible.
     *
     * @param filterAssetRisksIsPubliclyAccessible Filter whether the asset is publicly accessible
     *     or not. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetRisksIsPubliclyAccessible(
        Boolean filterAssetRisksIsPubliclyAccessible) {
      this.filterAssetRisksIsPubliclyAccessible = filterAssetRisksIsPubliclyAccessible;
      return this;
    }

    /**
     * Set filterAssetRisksHasPrivilegedAccess.
     *
     * @param filterAssetRisksHasPrivilegedAccess Filter whether the asset is publicly accessible or
     *     not. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetRisksHasPrivilegedAccess(
        Boolean filterAssetRisksHasPrivilegedAccess) {
      this.filterAssetRisksHasPrivilegedAccess = filterAssetRisksHasPrivilegedAccess;
      return this;
    }

    /**
     * Set filterAssetRisksHasAccessToSensitiveData.
     *
     * @param filterAssetRisksHasAccessToSensitiveData Filter whether the asset has access to
     *     sensitive data or not. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetRisksHasAccessToSensitiveData(
        Boolean filterAssetRisksHasAccessToSensitiveData) {
      this.filterAssetRisksHasAccessToSensitiveData = filterAssetRisksHasAccessToSensitiveData;
      return this;
    }

    /**
     * Set filterAssetEnvironments.
     *
     * @param filterAssetEnvironments Filter by asset environments. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetEnvironments(
        String filterAssetEnvironments) {
      this.filterAssetEnvironments = filterAssetEnvironments;
      return this;
    }

    /**
     * Set filterAssetTeams.
     *
     * @param filterAssetTeams Filter by asset teams. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetTeams(String filterAssetTeams) {
      this.filterAssetTeams = filterAssetTeams;
      return this;
    }

    /**
     * Set filterAssetArch.
     *
     * @param filterAssetArch Filter by asset architecture. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetArch(String filterAssetArch) {
      this.filterAssetArch = filterAssetArch;
      return this;
    }

    /**
     * Set filterAssetOperatingSystemName.
     *
     * @param filterAssetOperatingSystemName Filter by asset operating system name. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetOperatingSystemName(
        String filterAssetOperatingSystemName) {
      this.filterAssetOperatingSystemName = filterAssetOperatingSystemName;
      return this;
    }

    /**
     * Set filterAssetOperatingSystemVersion.
     *
     * @param filterAssetOperatingSystemVersion Filter by asset operating system version. (optional)
     * @return ListVulnerabilitiesOptionalParameters
     */
    public ListVulnerabilitiesOptionalParameters filterAssetOperatingSystemVersion(
        String filterAssetOperatingSystemVersion) {
      this.filterAssetOperatingSystemVersion = filterAssetOperatingSystemVersion;
      return this;
    }
  }

  /**
   * List vulnerabilities.
   *
   * <p>See {@link #listVulnerabilitiesWithHttpInfo}.
   *
   * @return ListVulnerabilitiesResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public ListVulnerabilitiesResponse listVulnerabilities() throws ApiException {
    return listVulnerabilitiesWithHttpInfo(new ListVulnerabilitiesOptionalParameters()).getData();
  }

  /**
   * List vulnerabilities.
   *
   * <p>See {@link #listVulnerabilitiesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListVulnerabilitiesResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ListVulnerabilitiesResponse> listVulnerabilitiesAsync() {
    return listVulnerabilitiesWithHttpInfoAsync(new ListVulnerabilitiesOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List vulnerabilities.
   *
   * <p>See {@link #listVulnerabilitiesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListVulnerabilitiesResponse
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public ListVulnerabilitiesResponse listVulnerabilities(
      ListVulnerabilitiesOptionalParameters parameters) throws ApiException {
    return listVulnerabilitiesWithHttpInfo(parameters).getData();
  }

  /**
   * List vulnerabilities.
   *
   * <p>See {@link #listVulnerabilitiesWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListVulnerabilitiesResponse&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ListVulnerabilitiesResponse> listVulnerabilitiesAsync(
      ListVulnerabilitiesOptionalParameters parameters) {
    return listVulnerabilitiesWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of vulnerabilities.
   *
   * <h3>Pagination</h3>
   *
   * <p>Pagination is enabled by default in both <code>vulnerabilities</code> and <code>assets
   * </code>. The size of the page varies depending on the endpoint and cannot be modified. To
   * automate the request of the next page, you can use the links section in the response.
   *
   * <p>This endpoint will return paginated responses. The pages are stored in the links section of
   * the response:
   *
   * <p><code>JSON
   * {
   *   "data": [...],
   *   "meta": {...},
   *   "links": {
   *     "self": "https://.../api/v2/security/vulnerabilities",
   *     "first": "https://.../api/v2/security/vulnerabilities?page[number]=1&amp;page[token]=abc",
   *     "last": "https://.../api/v2/security/vulnerabilities?page[number]=43&amp;page[token]=abc",
   *     "next": "https://.../api/v2/security/vulnerabilities?page[number]=2&amp;page[token]=abc"
   *   }
   * }</code>
   *
   * <ul>
   *   <li><code>links.previous</code> is empty if the first page is requested.
   *   <li><code>links.next</code> is empty if the last page is requested.
   * </ul>
   *
   * <h3>Token</h3>
   *
   * <p>Vulnerabilities can be created, updated or deleted at any point in time.
   *
   * <p>Upon the first request, a token is created to ensure consistency across subsequent paginated
   * requests.
   *
   * <p>A token is valid only for 24 hours.
   *
   * <h3>First request</h3>
   *
   * <p>We consider a request to be the first request when there is no <code>page[token]</code>
   * parameter.
   *
   * <p>The response of this first request contains the newly created token in the <code>links
   * </code> section.
   *
   * <p>This token can then be used in the subsequent paginated requests.
   *
   * <p><em>Note: The first request may take longer to complete than subsequent requests.</em>
   *
   * <h3>Subsequent requests</h3>
   *
   * <p>Any request containing valid <code>page[token]</code> and <code>page[number]</code>
   * parameters will be considered a subsequent request.
   *
   * <p>If the <code>token</code> is invalid, a <code>404</code> response will be returned.
   *
   * <p>If the page <code>number</code> is invalid, a <code>400</code> response will be returned.
   *
   * <p>The returned <code>token</code> is valid for all requests in the pagination sequence. To
   * send paginated requests in parallel, reuse the same <code>token</code> and change only the
   * <code>page[number]</code> parameter.
   *
   * <h3>Filtering</h3>
   *
   * <p>The request can include some filter parameters to filter the data to be retrieved. The
   * format of the filter parameters follows the <a
   * href="https://jsonapi.org/format/#fetching-filtering">JSON:API format</a>: <code>
   * filter[$prop_name]</code>, where <code>prop_name</code> is the property name in the entity
   * being filtered by.
   *
   * <p>All filters can include multiple values, where data will be filtered with an OR clause:
   * <code>filter[title]=Title1,Title2</code> will filter all vulnerabilities where title is equal
   * to <code>Title1</code> OR <code>Title2</code>.
   *
   * <p>String filters are case sensitive.
   *
   * <p>Boolean filters accept <code>true</code> or <code>false</code> as values.
   *
   * <p>Number filters must include an operator as a second filter input: <code>
   * filter[$prop_name][$operator]</code>. For example, for the vulnerabilities endpoint: <code>
   * filter[cvss.base.score][lte]=8</code>.
   *
   * <p>Available operators are: <code>eq</code> (==), <code>lt</code> (&lt;), <code>lte</code>
   * (&lt;=), <code>gt</code> (&gt;) and <code>gte</code> (&gt;=).
   *
   * <h3>Metadata</h3>
   *
   * <p>Following <a href="https://jsonapi.org/format/#document-meta">JSON:API format</a>, object
   * including non-standard meta-information.
   *
   * <p>This endpoint includes the meta member in the response. For more details on each of the
   * properties included in this section, check the endpoints response tables.
   *
   * <p><code>JSON
   * {
   *   "data": [...],
   *   "meta": {
   *     "total": 1500,
   *     "count": 18732,
   *     "token": "some_token"
   *   },
   *   "links": {...}
   * }</code>
   *
   * <h3>Extensions</h3>
   *
   * <p>Requests may include extensions to modify the behavior of the requested endpoint. The filter
   * parameters follow the <a href="https://jsonapi.org/extensions/#extensions">JSON:API format</a>
   * format: <code>ext:$extension_name</code>, where <code>extension_name</code> is the name of the
   * modifier that is being applied.
   *
   * <p>Extensions can only include one value: <code>ext:modifier=value</code>.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListVulnerabilitiesResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad request: The server cannot process the request due to invalid syntax in the request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not found: There is no request associated with the provided token. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   *
   * @deprecated
   */
  @Deprecated
  public ApiResponse<ListVulnerabilitiesResponse> listVulnerabilitiesWithHttpInfo(
      ListVulnerabilitiesOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listVulnerabilities";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    VulnerabilityType filterType = parameters.filterType;
    Double filterCvssBaseScoreOp = parameters.filterCvssBaseScoreOp;
    VulnerabilitySeverity filterCvssBaseSeverity = parameters.filterCvssBaseSeverity;
    String filterCvssBaseVector = parameters.filterCvssBaseVector;
    Double filterCvssDatadogScoreOp = parameters.filterCvssDatadogScoreOp;
    VulnerabilitySeverity filterCvssDatadogSeverity = parameters.filterCvssDatadogSeverity;
    String filterCvssDatadogVector = parameters.filterCvssDatadogVector;
    VulnerabilityStatus filterStatus = parameters.filterStatus;
    VulnerabilityTool filterTool = parameters.filterTool;
    String filterLibraryName = parameters.filterLibraryName;
    String filterLibraryVersion = parameters.filterLibraryVersion;
    String filterAdvisoryId = parameters.filterAdvisoryId;
    Boolean filterRisksExploitationProbability = parameters.filterRisksExploitationProbability;
    Boolean filterRisksPocExploitAvailable = parameters.filterRisksPocExploitAvailable;
    Boolean filterRisksExploitAvailable = parameters.filterRisksExploitAvailable;
    Double filterRisksEpssScoreOp = parameters.filterRisksEpssScoreOp;
    VulnerabilitySeverity filterRisksEpssSeverity = parameters.filterRisksEpssSeverity;
    String filterLanguage = parameters.filterLanguage;
    VulnerabilityEcosystem filterEcosystem = parameters.filterEcosystem;
    String filterCodeLocationLocation = parameters.filterCodeLocationLocation;
    String filterCodeLocationFilePath = parameters.filterCodeLocationFilePath;
    String filterCodeLocationMethod = parameters.filterCodeLocationMethod;
    Boolean filterFixAvailable = parameters.filterFixAvailable;
    String filterRepoDigests = parameters.filterRepoDigests;
    String filterOrigin = parameters.filterOrigin;
    Boolean filterRunningKernel = parameters.filterRunningKernel;
    String filterAssetName = parameters.filterAssetName;
    AssetType filterAssetType = parameters.filterAssetType;
    String filterAssetVersionFirst = parameters.filterAssetVersionFirst;
    String filterAssetVersionLast = parameters.filterAssetVersionLast;
    String filterAssetRepositoryUrl = parameters.filterAssetRepositoryUrl;
    Boolean filterAssetRisksInProduction = parameters.filterAssetRisksInProduction;
    Boolean filterAssetRisksUnderAttack = parameters.filterAssetRisksUnderAttack;
    Boolean filterAssetRisksIsPubliclyAccessible = parameters.filterAssetRisksIsPubliclyAccessible;
    Boolean filterAssetRisksHasPrivilegedAccess = parameters.filterAssetRisksHasPrivilegedAccess;
    Boolean filterAssetRisksHasAccessToSensitiveData =
        parameters.filterAssetRisksHasAccessToSensitiveData;
    String filterAssetEnvironments = parameters.filterAssetEnvironments;
    String filterAssetTeams = parameters.filterAssetTeams;
    String filterAssetArch = parameters.filterAssetArch;
    String filterAssetOperatingSystemName = parameters.filterAssetOperatingSystemName;
    String filterAssetOperatingSystemVersion = parameters.filterAssetOperatingSystemVersion;
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.base.score][`$op`]", filterCvssBaseScoreOp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.base.severity]", filterCvssBaseSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.base.vector]", filterCvssBaseVector));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[cvss.datadog.score][`$op`]", filterCvssDatadogScoreOp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.datadog.severity]", filterCvssDatadogSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.datadog.vector]", filterCvssDatadogVector));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tool]", filterTool));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[library.name]", filterLibraryName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[library.version]", filterLibraryVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[advisory.id]", filterAdvisoryId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.exploitation_probability]", filterRisksExploitationProbability));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.poc_exploit_available]", filterRisksPocExploitAvailable));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.exploit_available]", filterRisksExploitAvailable));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.epss.score][`$op`]", filterRisksEpssScoreOp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.epss.severity]", filterRisksEpssSeverity));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[language]", filterLanguage));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[ecosystem]", filterEcosystem));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[code_location.location]", filterCodeLocationLocation));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[code_location.file_path]", filterCodeLocationFilePath));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[code_location.method]", filterCodeLocationMethod));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[fix_available]", filterFixAvailable));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[repo_digests]", filterRepoDigests));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[running_kernel]", filterRunningKernel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.type]", filterAssetType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.version.first]", filterAssetVersionFirst));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.version.last]", filterAssetVersionLast));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.repository_url]", filterAssetRepositoryUrl));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.risks.in_production]", filterAssetRisksInProduction));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.risks.under_attack]", filterAssetRisksUnderAttack));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "",
            "filter[asset.risks.is_publicly_accessible]",
            filterAssetRisksIsPubliclyAccessible));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.risks.has_privileged_access]", filterAssetRisksHasPrivilegedAccess));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "",
            "filter[asset.risks.has_access_to_sensitive_data]",
            filterAssetRisksHasAccessToSensitiveData));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.environments]", filterAssetEnvironments));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.teams]", filterAssetTeams));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.arch]", filterAssetArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.operating_system.name]", filterAssetOperatingSystemName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.operating_system.version]", filterAssetOperatingSystemVersion));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listVulnerabilities",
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
        new GenericType<ListVulnerabilitiesResponse>() {});
  }

  /**
   * List vulnerabilities.
   *
   * <p>See {@link #listVulnerabilitiesWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListVulnerabilitiesResponse&gt;&gt;
   * @deprecated
   */
  @Deprecated
  public CompletableFuture<ApiResponse<ListVulnerabilitiesResponse>>
      listVulnerabilitiesWithHttpInfoAsync(ListVulnerabilitiesOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listVulnerabilities";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ListVulnerabilitiesResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    VulnerabilityType filterType = parameters.filterType;
    Double filterCvssBaseScoreOp = parameters.filterCvssBaseScoreOp;
    VulnerabilitySeverity filterCvssBaseSeverity = parameters.filterCvssBaseSeverity;
    String filterCvssBaseVector = parameters.filterCvssBaseVector;
    Double filterCvssDatadogScoreOp = parameters.filterCvssDatadogScoreOp;
    VulnerabilitySeverity filterCvssDatadogSeverity = parameters.filterCvssDatadogSeverity;
    String filterCvssDatadogVector = parameters.filterCvssDatadogVector;
    VulnerabilityStatus filterStatus = parameters.filterStatus;
    VulnerabilityTool filterTool = parameters.filterTool;
    String filterLibraryName = parameters.filterLibraryName;
    String filterLibraryVersion = parameters.filterLibraryVersion;
    String filterAdvisoryId = parameters.filterAdvisoryId;
    Boolean filterRisksExploitationProbability = parameters.filterRisksExploitationProbability;
    Boolean filterRisksPocExploitAvailable = parameters.filterRisksPocExploitAvailable;
    Boolean filterRisksExploitAvailable = parameters.filterRisksExploitAvailable;
    Double filterRisksEpssScoreOp = parameters.filterRisksEpssScoreOp;
    VulnerabilitySeverity filterRisksEpssSeverity = parameters.filterRisksEpssSeverity;
    String filterLanguage = parameters.filterLanguage;
    VulnerabilityEcosystem filterEcosystem = parameters.filterEcosystem;
    String filterCodeLocationLocation = parameters.filterCodeLocationLocation;
    String filterCodeLocationFilePath = parameters.filterCodeLocationFilePath;
    String filterCodeLocationMethod = parameters.filterCodeLocationMethod;
    Boolean filterFixAvailable = parameters.filterFixAvailable;
    String filterRepoDigests = parameters.filterRepoDigests;
    String filterOrigin = parameters.filterOrigin;
    Boolean filterRunningKernel = parameters.filterRunningKernel;
    String filterAssetName = parameters.filterAssetName;
    AssetType filterAssetType = parameters.filterAssetType;
    String filterAssetVersionFirst = parameters.filterAssetVersionFirst;
    String filterAssetVersionLast = parameters.filterAssetVersionLast;
    String filterAssetRepositoryUrl = parameters.filterAssetRepositoryUrl;
    Boolean filterAssetRisksInProduction = parameters.filterAssetRisksInProduction;
    Boolean filterAssetRisksUnderAttack = parameters.filterAssetRisksUnderAttack;
    Boolean filterAssetRisksIsPubliclyAccessible = parameters.filterAssetRisksIsPubliclyAccessible;
    Boolean filterAssetRisksHasPrivilegedAccess = parameters.filterAssetRisksHasPrivilegedAccess;
    Boolean filterAssetRisksHasAccessToSensitiveData =
        parameters.filterAssetRisksHasAccessToSensitiveData;
    String filterAssetEnvironments = parameters.filterAssetEnvironments;
    String filterAssetTeams = parameters.filterAssetTeams;
    String filterAssetArch = parameters.filterAssetArch;
    String filterAssetOperatingSystemName = parameters.filterAssetOperatingSystemName;
    String filterAssetOperatingSystemVersion = parameters.filterAssetOperatingSystemVersion;
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerabilities";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.base.score][`$op`]", filterCvssBaseScoreOp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.base.severity]", filterCvssBaseSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.base.vector]", filterCvssBaseVector));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[cvss.datadog.score][`$op`]", filterCvssDatadogScoreOp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.datadog.severity]", filterCvssDatadogSeverity));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[cvss.datadog.vector]", filterCvssDatadogVector));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[status]", filterStatus));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[tool]", filterTool));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[library.name]", filterLibraryName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[library.version]", filterLibraryVersion));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[advisory.id]", filterAdvisoryId));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.exploitation_probability]", filterRisksExploitationProbability));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.poc_exploit_available]", filterRisksPocExploitAvailable));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.exploit_available]", filterRisksExploitAvailable));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.epss.score][`$op`]", filterRisksEpssScoreOp));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.epss.severity]", filterRisksEpssSeverity));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[language]", filterLanguage));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[ecosystem]", filterEcosystem));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[code_location.location]", filterCodeLocationLocation));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[code_location.file_path]", filterCodeLocationFilePath));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[code_location.method]", filterCodeLocationMethod));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[fix_available]", filterFixAvailable));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[repo_digests]", filterRepoDigests));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[origin]", filterOrigin));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[running_kernel]", filterRunningKernel));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.name]", filterAssetName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.type]", filterAssetType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.version.first]", filterAssetVersionFirst));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.version.last]", filterAssetVersionLast));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.repository_url]", filterAssetRepositoryUrl));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.risks.in_production]", filterAssetRisksInProduction));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.risks.under_attack]", filterAssetRisksUnderAttack));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "",
            "filter[asset.risks.is_publicly_accessible]",
            filterAssetRisksIsPubliclyAccessible));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.risks.has_privileged_access]", filterAssetRisksHasPrivilegedAccess));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "",
            "filter[asset.risks.has_access_to_sensitive_data]",
            filterAssetRisksHasAccessToSensitiveData));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.environments]", filterAssetEnvironments));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.teams]", filterAssetTeams));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[asset.arch]", filterAssetArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.operating_system.name]", filterAssetOperatingSystemName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[asset.operating_system.version]", filterAssetOperatingSystemVersion));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listVulnerabilities",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListVulnerabilitiesResponse>> result =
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
        new GenericType<ListVulnerabilitiesResponse>() {});
  }

  /** Manage optional parameters to listVulnerableAssets. */
  public static class ListVulnerableAssetsOptionalParameters {
    private String pageToken;
    private Long pageNumber;
    private String filterName;
    private AssetType filterType;
    private String filterVersionFirst;
    private String filterVersionLast;
    private String filterRepositoryUrl;
    private Boolean filterRisksInProduction;
    private Boolean filterRisksUnderAttack;
    private Boolean filterRisksIsPubliclyAccessible;
    private Boolean filterRisksHasPrivilegedAccess;
    private Boolean filterRisksHasAccessToSensitiveData;
    private String filterEnvironments;
    private String filterTeams;
    private String filterArch;
    private String filterOperatingSystemName;
    private String filterOperatingSystemVersion;

    /**
     * Set pageToken.
     *
     * @param pageToken Its value must come from the <code>links</code> section of the response of
     *     the first request. Do not manually edit it. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters pageToken(String pageToken) {
      this.pageToken = pageToken;
      return this;
    }

    /**
     * Set pageNumber.
     *
     * @param pageNumber The page number to be retrieved. It should be equal or greater than <code>1
     *     </code> (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters pageNumber(Long pageNumber) {
      this.pageNumber = pageNumber;
      return this;
    }

    /**
     * Set filterName.
     *
     * @param filterName Filter by name. This field supports the usage of wildcards (*). (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterName(String filterName) {
      this.filterName = filterName;
      return this;
    }

    /**
     * Set filterType.
     *
     * @param filterType Filter by type. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterType(AssetType filterType) {
      this.filterType = filterType;
      return this;
    }

    /**
     * Set filterVersionFirst.
     *
     * @param filterVersionFirst Filter by the first version of the asset since it has been
     *     vulnerable. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterVersionFirst(String filterVersionFirst) {
      this.filterVersionFirst = filterVersionFirst;
      return this;
    }

    /**
     * Set filterVersionLast.
     *
     * @param filterVersionLast Filter by the last detected version of the asset. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterVersionLast(String filterVersionLast) {
      this.filterVersionLast = filterVersionLast;
      return this;
    }

    /**
     * Set filterRepositoryUrl.
     *
     * @param filterRepositoryUrl Filter by the repository url associated to the asset. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterRepositoryUrl(String filterRepositoryUrl) {
      this.filterRepositoryUrl = filterRepositoryUrl;
      return this;
    }

    /**
     * Set filterRisksInProduction.
     *
     * @param filterRisksInProduction Filter whether the asset is in production or not. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterRisksInProduction(
        Boolean filterRisksInProduction) {
      this.filterRisksInProduction = filterRisksInProduction;
      return this;
    }

    /**
     * Set filterRisksUnderAttack.
     *
     * @param filterRisksUnderAttack Filter whether the asset (Service) is under attack or not.
     *     (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterRisksUnderAttack(
        Boolean filterRisksUnderAttack) {
      this.filterRisksUnderAttack = filterRisksUnderAttack;
      return this;
    }

    /**
     * Set filterRisksIsPubliclyAccessible.
     *
     * @param filterRisksIsPubliclyAccessible Filter whether the asset (Host) is publicly accessible
     *     or not. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterRisksIsPubliclyAccessible(
        Boolean filterRisksIsPubliclyAccessible) {
      this.filterRisksIsPubliclyAccessible = filterRisksIsPubliclyAccessible;
      return this;
    }

    /**
     * Set filterRisksHasPrivilegedAccess.
     *
     * @param filterRisksHasPrivilegedAccess Filter whether the asset (Host) has privileged access
     *     or not. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterRisksHasPrivilegedAccess(
        Boolean filterRisksHasPrivilegedAccess) {
      this.filterRisksHasPrivilegedAccess = filterRisksHasPrivilegedAccess;
      return this;
    }

    /**
     * Set filterRisksHasAccessToSensitiveData.
     *
     * @param filterRisksHasAccessToSensitiveData Filter whether the asset (Host) has access to
     *     sensitive data or not. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterRisksHasAccessToSensitiveData(
        Boolean filterRisksHasAccessToSensitiveData) {
      this.filterRisksHasAccessToSensitiveData = filterRisksHasAccessToSensitiveData;
      return this;
    }

    /**
     * Set filterEnvironments.
     *
     * @param filterEnvironments Filter by environment. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterEnvironments(String filterEnvironments) {
      this.filterEnvironments = filterEnvironments;
      return this;
    }

    /**
     * Set filterTeams.
     *
     * @param filterTeams Filter by teams. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterTeams(String filterTeams) {
      this.filterTeams = filterTeams;
      return this;
    }

    /**
     * Set filterArch.
     *
     * @param filterArch Filter by architecture. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterArch(String filterArch) {
      this.filterArch = filterArch;
      return this;
    }

    /**
     * Set filterOperatingSystemName.
     *
     * @param filterOperatingSystemName Filter by operating system name. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterOperatingSystemName(
        String filterOperatingSystemName) {
      this.filterOperatingSystemName = filterOperatingSystemName;
      return this;
    }

    /**
     * Set filterOperatingSystemVersion.
     *
     * @param filterOperatingSystemVersion Filter by operating system version. (optional)
     * @return ListVulnerableAssetsOptionalParameters
     */
    public ListVulnerableAssetsOptionalParameters filterOperatingSystemVersion(
        String filterOperatingSystemVersion) {
      this.filterOperatingSystemVersion = filterOperatingSystemVersion;
      return this;
    }
  }

  /**
   * List vulnerable assets.
   *
   * <p>See {@link #listVulnerableAssetsWithHttpInfo}.
   *
   * @return ListVulnerableAssetsResponse
   * @throws ApiException if fails to make API call
   */
  public ListVulnerableAssetsResponse listVulnerableAssets() throws ApiException {
    return listVulnerableAssetsWithHttpInfo(new ListVulnerableAssetsOptionalParameters()).getData();
  }

  /**
   * List vulnerable assets.
   *
   * <p>See {@link #listVulnerableAssetsWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;ListVulnerableAssetsResponse&gt;
   */
  public CompletableFuture<ListVulnerableAssetsResponse> listVulnerableAssetsAsync() {
    return listVulnerableAssetsWithHttpInfoAsync(new ListVulnerableAssetsOptionalParameters())
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * List vulnerable assets.
   *
   * <p>See {@link #listVulnerableAssetsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return ListVulnerableAssetsResponse
   * @throws ApiException if fails to make API call
   */
  public ListVulnerableAssetsResponse listVulnerableAssets(
      ListVulnerableAssetsOptionalParameters parameters) throws ApiException {
    return listVulnerableAssetsWithHttpInfo(parameters).getData();
  }

  /**
   * List vulnerable assets.
   *
   * <p>See {@link #listVulnerableAssetsWithHttpInfoAsync}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ListVulnerableAssetsResponse&gt;
   */
  public CompletableFuture<ListVulnerableAssetsResponse> listVulnerableAssetsAsync(
      ListVulnerableAssetsOptionalParameters parameters) {
    return listVulnerableAssetsWithHttpInfoAsync(parameters)
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get a list of vulnerable assets.
   *
   * <h3>Pagination</h3>
   *
   * <p>Please review the <a href="#pagination">Pagination section for the "List
   * Vulnerabilities"</a> endpoint.
   *
   * <h3>Filtering</h3>
   *
   * <p>Please review the <a href="#filtering">Filtering section for the "List Vulnerabilities"</a>
   * endpoint.
   *
   * <h3>Metadata</h3>
   *
   * <p>Please review the <a href="#metadata">Metadata section for the "List Vulnerabilities"</a>
   * endpoint.
   *
   * @param parameters Optional parameters for the request.
   * @return ApiResponse&lt;ListVulnerableAssetsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 400 </td><td> Bad request: The server cannot process the request due to invalid syntax in the request. </td><td>  -  </td></tr>
   *       <tr><td> 403 </td><td> Forbidden: Access denied </td><td>  -  </td></tr>
   *       <tr><td> 404 </td><td> Not found: There is no request associated with the provided token. </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<ListVulnerableAssetsResponse> listVulnerableAssetsWithHttpInfo(
      ListVulnerableAssetsOptionalParameters parameters) throws ApiException {
    // Check if unstable operation is enabled
    String operationId = "listVulnerableAssets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      throw new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId));
    }
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    String filterName = parameters.filterName;
    AssetType filterType = parameters.filterType;
    String filterVersionFirst = parameters.filterVersionFirst;
    String filterVersionLast = parameters.filterVersionLast;
    String filterRepositoryUrl = parameters.filterRepositoryUrl;
    Boolean filterRisksInProduction = parameters.filterRisksInProduction;
    Boolean filterRisksUnderAttack = parameters.filterRisksUnderAttack;
    Boolean filterRisksIsPubliclyAccessible = parameters.filterRisksIsPubliclyAccessible;
    Boolean filterRisksHasPrivilegedAccess = parameters.filterRisksHasPrivilegedAccess;
    Boolean filterRisksHasAccessToSensitiveData = parameters.filterRisksHasAccessToSensitiveData;
    String filterEnvironments = parameters.filterEnvironments;
    String filterTeams = parameters.filterTeams;
    String filterArch = parameters.filterArch;
    String filterOperatingSystemName = parameters.filterOperatingSystemName;
    String filterOperatingSystemVersion = parameters.filterOperatingSystemVersion;
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerable-assets";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[version.first]", filterVersionFirst));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[version.last]", filterVersionLast));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[repository_url]", filterRepositoryUrl));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.in_production]", filterRisksInProduction));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.under_attack]", filterRisksUnderAttack));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.is_publicly_accessible]", filterRisksIsPubliclyAccessible));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.has_privileged_access]", filterRisksHasPrivilegedAccess));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.has_access_to_sensitive_data]", filterRisksHasAccessToSensitiveData));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[environments]", filterEnvironments));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[teams]", filterTeams));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[operating_system.name]", filterOperatingSystemName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[operating_system.version]", filterOperatingSystemVersion));

    Invocation.Builder builder =
        apiClient.createBuilder(
            "security-findings",
            com.datadog.api.client.securityfindings.Version.VERSION,
            "v2.SecurityMonitoringApi.listVulnerableAssets",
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
        new GenericType<ListVulnerableAssetsResponse>() {});
  }

  /**
   * List vulnerable assets.
   *
   * <p>See {@link #listVulnerableAssetsWithHttpInfo}.
   *
   * @param parameters Optional parameters for the request.
   * @return CompletableFuture&lt;ApiResponse&lt;ListVulnerableAssetsResponse&gt;&gt;
   */
  public CompletableFuture<ApiResponse<ListVulnerableAssetsResponse>>
      listVulnerableAssetsWithHttpInfoAsync(ListVulnerableAssetsOptionalParameters parameters) {
    // Check if unstable operation is enabled
    String operationId = "listVulnerableAssets";
    if (apiClient.isUnstableOperationEnabled("v2." + operationId)) {
      apiClient.getLogger().warning(String.format("Using unstable operation '%s'", operationId));
    } else {
      CompletableFuture<ApiResponse<ListVulnerableAssetsResponse>> result =
          new CompletableFuture<>();
      result.completeExceptionally(
          new ApiException(0, String.format("Unstable operation '%s' is disabled", operationId)));
      return result;
    }
    Object localVarPostBody = null;
    String pageToken = parameters.pageToken;
    Long pageNumber = parameters.pageNumber;
    String filterName = parameters.filterName;
    AssetType filterType = parameters.filterType;
    String filterVersionFirst = parameters.filterVersionFirst;
    String filterVersionLast = parameters.filterVersionLast;
    String filterRepositoryUrl = parameters.filterRepositoryUrl;
    Boolean filterRisksInProduction = parameters.filterRisksInProduction;
    Boolean filterRisksUnderAttack = parameters.filterRisksUnderAttack;
    Boolean filterRisksIsPubliclyAccessible = parameters.filterRisksIsPubliclyAccessible;
    Boolean filterRisksHasPrivilegedAccess = parameters.filterRisksHasPrivilegedAccess;
    Boolean filterRisksHasAccessToSensitiveData = parameters.filterRisksHasAccessToSensitiveData;
    String filterEnvironments = parameters.filterEnvironments;
    String filterTeams = parameters.filterTeams;
    String filterArch = parameters.filterArch;
    String filterOperatingSystemName = parameters.filterOperatingSystemName;
    String filterOperatingSystemVersion = parameters.filterOperatingSystemVersion;
    // create path and map variables
    String localVarPath = "/api/v2/security/vulnerable-assets";

    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[token]", pageToken));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "page[number]", pageNumber));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[name]", filterName));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[type]", filterType));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[version.first]", filterVersionFirst));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[version.last]", filterVersionLast));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[repository_url]", filterRepositoryUrl));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.in_production]", filterRisksInProduction));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[risks.under_attack]", filterRisksUnderAttack));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.is_publicly_accessible]", filterRisksIsPubliclyAccessible));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.has_privileged_access]", filterRisksHasPrivilegedAccess));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[risks.has_access_to_sensitive_data]", filterRisksHasAccessToSensitiveData));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[environments]", filterEnvironments));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[teams]", filterTeams));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "filter[arch]", filterArch));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs("", "filter[operating_system.name]", filterOperatingSystemName));
    localVarQueryParams.addAll(
        apiClient.parameterToPairs(
            "", "filter[operating_system.version]", filterOperatingSystemVersion));

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "security-findings",
              com.datadog.api.client.securityfindings.Version.VERSION,
              "v2.SecurityMonitoringApi.listVulnerableAssets",
              null,
              localVarPath,
              localVarQueryParams,
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {"apiKeyAuth", "appKeyAuth", "AuthZ"});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<ListVulnerableAssetsResponse>> result =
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
        new GenericType<ListVulnerableAssetsResponse>() {});
  }
}
