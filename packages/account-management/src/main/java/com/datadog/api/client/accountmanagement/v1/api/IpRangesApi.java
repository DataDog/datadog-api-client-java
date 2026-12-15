package com.datadog.api.client.accountmanagement.v1.api;

import com.datadog.api.client.accountmanagement.v1.model.IPRanges;
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.core.ApiResponse;
import com.datadog.api.client.core.Pair;
import com.datadog.api.client.core.ServerConfiguration;
import com.datadog.api.client.core.ServerVariable;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.core.GenericType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IpRangesApi {
  private ApiClient apiClient;

  public IpRangesApi() {
    this(ApiClient.getDefaultApiClient());
  }

  public IpRangesApi(ApiClient apiClient) {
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
   * List IP Ranges.
   *
   * <p>See {@link #getIPRangesWithHttpInfo}.
   *
   * @return IPRanges
   * @throws ApiException if fails to make API call
   */
  public IPRanges getIPRanges() throws ApiException {
    return getIPRangesWithHttpInfo().getData();
  }

  /**
   * List IP Ranges.
   *
   * <p>See {@link #getIPRangesWithHttpInfoAsync}.
   *
   * @return CompletableFuture&lt;IPRanges&gt;
   */
  public CompletableFuture<IPRanges> getIPRangesAsync() {
    return getIPRangesWithHttpInfoAsync()
        .thenApply(
            response -> {
              return response.getData();
            });
  }

  /**
   * Get information about Datadog IP ranges.
   *
   * @return ApiResponse&lt;IPRanges&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
   *     <table border="1">
   *    <caption>Response details</caption>
   *       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
   *       <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
   *       <tr><td> 429 </td><td> Too many requests </td><td>  -  </td></tr>
   *     </table>
   */
  public ApiResponse<IPRanges> getIPRangesWithHttpInfo() throws ApiException {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder =
        apiClient.createBuilder(
            "account-management",
            com.datadog.api.client.accountmanagement.Version.VERSION,
            "v1.IpRangesApi.getIPRanges",
            new ArrayList<ServerConfiguration>(
                Arrays.asList(
                    new ServerConfiguration(
                        "https://{subdomain}.{site}",
                        "No description provided",
                        new HashMap<String, ServerVariable>() {
                          {
                            put(
                                "site",
                                new ServerVariable(
                                    "The regional site for Datadog customers.",
                                    "datadoghq.com",
                                    new HashSet<String>(
                                        Arrays.asList(
                                            "datadoghq.com",
                                            "us3.datadoghq.com",
                                            "us5.datadoghq.com",
                                            "ap1.datadoghq.com",
                                            "ap2.datadoghq.com",
                                            "uk1.datadoghq.com",
                                            "datadoghq.eu",
                                            "ddog-gov.com",
                                            "us2.ddog-gov.com"))));
                            put(
                                "subdomain",
                                new ServerVariable(
                                    "The subdomain where the API is deployed.",
                                    "ip-ranges",
                                    new HashSet<String>()));
                          }
                        }),
                    new ServerConfiguration(
                        "{protocol}://{name}",
                        "No description provided",
                        new HashMap<String, ServerVariable>() {
                          {
                            put(
                                "name",
                                new ServerVariable(
                                    "Full site DNS name.",
                                    "ip-ranges.datadoghq.com",
                                    new HashSet<String>()));
                            put(
                                "protocol",
                                new ServerVariable(
                                    "The protocol for accessing the API.",
                                    "https",
                                    new HashSet<String>()));
                          }
                        }),
                    new ServerConfiguration(
                        "https://{subdomain}.datadoghq.com",
                        "No description provided",
                        new HashMap<String, ServerVariable>() {
                          {
                            put(
                                "subdomain",
                                new ServerVariable(
                                    "The subdomain where the API is deployed.",
                                    "ip-ranges",
                                    new HashSet<String>()));
                          }
                        }))),
            localVarPath,
            new ArrayList<Pair>(),
            localVarHeaderParams,
            new HashMap<String, String>(),
            new String[] {"application/json"},
            new String[] {});
    return apiClient.invokeAPI(
        "GET",
        builder,
        localVarHeaderParams,
        new String[] {},
        localVarPostBody,
        new HashMap<String, Object>(),
        false,
        new GenericType<IPRanges>() {});
  }

  /**
   * List IP Ranges.
   *
   * <p>See {@link #getIPRangesWithHttpInfo}.
   *
   * @return CompletableFuture&lt;ApiResponse&lt;IPRanges&gt;&gt;
   */
  public CompletableFuture<ApiResponse<IPRanges>> getIPRangesWithHttpInfoAsync() {
    Object localVarPostBody = null;
    // create path and map variables
    String localVarPath = "/";

    Map<String, String> localVarHeaderParams = new HashMap<String, String>();

    Invocation.Builder builder;
    try {
      builder =
          apiClient.createBuilder(
              "account-management",
              com.datadog.api.client.accountmanagement.Version.VERSION,
              "v1.IpRangesApi.getIPRanges",
              new ArrayList<ServerConfiguration>(
                  Arrays.asList(
                      new ServerConfiguration(
                          "https://{subdomain}.{site}",
                          "No description provided",
                          new HashMap<String, ServerVariable>() {
                            {
                              put(
                                  "site",
                                  new ServerVariable(
                                      "The regional site for Datadog customers.",
                                      "datadoghq.com",
                                      new HashSet<String>(
                                          Arrays.asList(
                                              "datadoghq.com",
                                              "us3.datadoghq.com",
                                              "us5.datadoghq.com",
                                              "ap1.datadoghq.com",
                                              "ap2.datadoghq.com",
                                              "uk1.datadoghq.com",
                                              "datadoghq.eu",
                                              "ddog-gov.com",
                                              "us2.ddog-gov.com"))));
                              put(
                                  "subdomain",
                                  new ServerVariable(
                                      "The subdomain where the API is deployed.",
                                      "ip-ranges",
                                      new HashSet<String>()));
                            }
                          }),
                      new ServerConfiguration(
                          "{protocol}://{name}",
                          "No description provided",
                          new HashMap<String, ServerVariable>() {
                            {
                              put(
                                  "name",
                                  new ServerVariable(
                                      "Full site DNS name.",
                                      "ip-ranges.datadoghq.com",
                                      new HashSet<String>()));
                              put(
                                  "protocol",
                                  new ServerVariable(
                                      "The protocol for accessing the API.",
                                      "https",
                                      new HashSet<String>()));
                            }
                          }),
                      new ServerConfiguration(
                          "https://{subdomain}.datadoghq.com",
                          "No description provided",
                          new HashMap<String, ServerVariable>() {
                            {
                              put(
                                  "subdomain",
                                  new ServerVariable(
                                      "The subdomain where the API is deployed.",
                                      "ip-ranges",
                                      new HashSet<String>()));
                            }
                          }))),
              localVarPath,
              new ArrayList<Pair>(),
              localVarHeaderParams,
              new HashMap<String, String>(),
              new String[] {"application/json"},
              new String[] {});
    } catch (ApiException ex) {
      CompletableFuture<ApiResponse<IPRanges>> result = new CompletableFuture<>();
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
        new GenericType<IPRanges>() {});
  }
}
