package com.datadog.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Resolves a monolith operation to the split package class that holds it. */
public final class PackageMapping {
  private static final String MAPPING_FILE = "package-mapping.json";
  private static Map<String, String> classes;

  private PackageMapping() {}

  /**
   * Return the fully qualified split API class for {@code version.monolithClass.method}, such as
   * {@code v2.SecurityMonitoringApi.listFindings}.
   */
  public static String apiClassName(String version, String monolithClass, String method) {
    if (!version.matches("v\\d+")) {
      throw new IllegalStateException(
          "Operation version " + version + " is not generated: split packages are base-only");
    }
    String key = version + "." + monolithClass + "." + method;
    String className = load().get(key);
    if (className == null) {
      throw new IllegalStateException("No split package holds " + key + "; see " + MAPPING_FILE);
    }
    return className;
  }

  private static synchronized Map<String, String> load() {
    if (classes != null) {
      return classes;
    }
    List<Map<String, String>> records;
    try {
      records =
          new ObjectMapper()
              .readValue(new File(MAPPING_FILE), new TypeReference<List<Map<String, String>>>() {});
    } catch (IOException e) {
      throw new IllegalStateException("Cannot read " + MAPPING_FILE, e);
    }
    Map<String, String> result = new HashMap<>();
    for (Map<String, String> record : records) {
      result.put(record.get("monolith"), record.get("namespace") + "." + record.get("class"));
    }
    classes = result;
    return classes;
  }
}
