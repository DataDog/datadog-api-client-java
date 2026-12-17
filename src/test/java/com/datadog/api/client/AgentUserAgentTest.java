package com.datadog.api.client;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.datadog.api.client.v1.api.AuthenticationApi;
import jakarta.ws.rs.client.ClientRequestFilter;
import jakarta.ws.rs.core.Response;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;
import org.junit.Test;

public class AgentUserAgentTest {

  @Test
  public void sendsClaudeCodeUserAgent() throws Exception {
    // Start the SDK in a fresh JVM with the marker in its environment.
    String java = Paths.get(System.getProperty("java.home"), "bin", "java").toString();
    String classPath =
        System.getProperty("surefire.test.class.path", System.getProperty("java.class.path"));
    ProcessBuilder builder =
        new ProcessBuilder(java, "-cp", classPath, AgentUserAgentTest.class.getName());
    builder.environment().put("CLAUDECODE", "1");
    Process process = builder.inheritIO().start();
    try {
      assertTrue("The request subprocess timed out", process.waitFor(30, TimeUnit.SECONDS));
      assertEquals("The request subprocess failed", 0, process.exitValue());
    } finally {
      process.destroyForcibly();
    }
  }

  public static void main(String[] args) throws Exception {
    ApiClient client = new ApiClient().setBasePath("https://agent-identification.test");
    client.setApiKey("test-key");
    client
        .getHttpClient()
        .register(
            (ClientRequestFilter)
                request -> {
                  assertEquals("GET", request.getMethod());
                  assertEquals("/api/v1/validate", request.getUri().getPath());
                  String userAgent = request.getHeaderString("User-Agent");
                  assertTrue(
                      "User-Agent: " + userAgent,
                      userAgent != null && userAgent.endsWith("; ai-agent claude-code)"));
                  request.abortWith(Response.ok("{\"valid\":true}", "application/json").build());
                });
    try {
      assertEquals(Boolean.TRUE, new AuthenticationApi(client).validate().getValid());
    } finally {
      client.getHttpClient().close();
    }
  }
}
