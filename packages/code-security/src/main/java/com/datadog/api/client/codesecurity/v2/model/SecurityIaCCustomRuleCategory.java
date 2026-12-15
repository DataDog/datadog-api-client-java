/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

import com.datadog.api.client.core.ModelEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * The category of the misconfiguration that the rule detects. - <code>access_control</code>: Access
 * to resources. - <code>availability</code>: Resilience and uptime of resources. - <code>backup
 * </code>: Backups, snapshots, and versioning. - <code>best_practices</code>: General configuration
 * practices. - <code>bill_of_materials</code>: Inventory of the components that the configuration
 * declares. - <code>build_process</code>: Build and image instructions. - <code>encryption</code>:
 * Encryption of data at rest and in transit. - <code>insecure_configurations</code>: Settings that
 * weaken security. - <code>insecure_defaults</code>: Default values that weaken security. - <code>
 * least_privilege</code>: Permissions broader than the resource needs. - <code>
 * networking_and_firewall</code>: Network exposure and firewall rules. - <code>observability</code>
 * : Logging, monitoring, and auditing. - <code>resource_management</code>: Resource limits and
 * quotas. - <code>secret_management</code>: Secrets and credentials in the configuration. - <code>
 * structure_and_semantics</code>: Syntax and structure of the configuration. - <code>supply_chain
 * </code>: Origin and integrity of dependencies and images.
 */
@JsonSerialize(using = SecurityIaCCustomRuleCategory.SecurityIaCCustomRuleCategorySerializer.class)
public class SecurityIaCCustomRuleCategory extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "access_control",
              "availability",
              "backup",
              "best_practices",
              "bill_of_materials",
              "build_process",
              "encryption",
              "insecure_configurations",
              "insecure_defaults",
              "least_privilege",
              "networking_and_firewall",
              "observability",
              "resource_management",
              "secret_management",
              "structure_and_semantics",
              "supply_chain"));

  public static final SecurityIaCCustomRuleCategory ACCESS_CONTROL =
      new SecurityIaCCustomRuleCategory("access_control");
  public static final SecurityIaCCustomRuleCategory AVAILABILITY =
      new SecurityIaCCustomRuleCategory("availability");
  public static final SecurityIaCCustomRuleCategory BACKUP =
      new SecurityIaCCustomRuleCategory("backup");
  public static final SecurityIaCCustomRuleCategory BEST_PRACTICES =
      new SecurityIaCCustomRuleCategory("best_practices");
  public static final SecurityIaCCustomRuleCategory BILL_OF_MATERIALS =
      new SecurityIaCCustomRuleCategory("bill_of_materials");
  public static final SecurityIaCCustomRuleCategory BUILD_PROCESS =
      new SecurityIaCCustomRuleCategory("build_process");
  public static final SecurityIaCCustomRuleCategory ENCRYPTION =
      new SecurityIaCCustomRuleCategory("encryption");
  public static final SecurityIaCCustomRuleCategory INSECURE_CONFIGURATIONS =
      new SecurityIaCCustomRuleCategory("insecure_configurations");
  public static final SecurityIaCCustomRuleCategory INSECURE_DEFAULTS =
      new SecurityIaCCustomRuleCategory("insecure_defaults");
  public static final SecurityIaCCustomRuleCategory LEAST_PRIVILEGE =
      new SecurityIaCCustomRuleCategory("least_privilege");
  public static final SecurityIaCCustomRuleCategory NETWORKING_AND_FIREWALL =
      new SecurityIaCCustomRuleCategory("networking_and_firewall");
  public static final SecurityIaCCustomRuleCategory OBSERVABILITY =
      new SecurityIaCCustomRuleCategory("observability");
  public static final SecurityIaCCustomRuleCategory RESOURCE_MANAGEMENT =
      new SecurityIaCCustomRuleCategory("resource_management");
  public static final SecurityIaCCustomRuleCategory SECRET_MANAGEMENT =
      new SecurityIaCCustomRuleCategory("secret_management");
  public static final SecurityIaCCustomRuleCategory STRUCTURE_AND_SEMANTICS =
      new SecurityIaCCustomRuleCategory("structure_and_semantics");
  public static final SecurityIaCCustomRuleCategory SUPPLY_CHAIN =
      new SecurityIaCCustomRuleCategory("supply_chain");

  SecurityIaCCustomRuleCategory(String value) {
    super(value, allowedValues);
  }

  public static class SecurityIaCCustomRuleCategorySerializer
      extends StdSerializer<SecurityIaCCustomRuleCategory> {
    public SecurityIaCCustomRuleCategorySerializer(Class<SecurityIaCCustomRuleCategory> t) {
      super(t);
    }

    public SecurityIaCCustomRuleCategorySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityIaCCustomRuleCategory value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityIaCCustomRuleCategory fromValue(String value) {
    return new SecurityIaCCustomRuleCategory(value);
  }
}
