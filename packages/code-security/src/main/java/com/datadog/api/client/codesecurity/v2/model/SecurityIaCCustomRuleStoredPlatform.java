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
 * The IaC (Infrastructure as Code) platform of the files that the rule scans, as stored. Rules
 * created outside this API can have a platform that custom rules don't support. Scans don't run
 * these rules, and create, update, and validate requests don't accept that platform. - <code>
 * ansible</code>: Ansible playbooks. - <code>azure_resource_manager</code>: Azure Resource Manager
 * templates. Custom rules don't support it. - <code>buildah</code>: Buildah files. Custom rules
 * don't support it. - <code>cicd</code>: GitHub Actions workflows. - <code>cloudformation</code>:
 * AWS CloudFormation templates. - <code>common</code>: Rules that aren't specific to one platform.
 * Custom rules don't support it. - <code>crossplane</code>: Crossplane manifests. Custom rules
 * don't support it. - <code>docker_compose</code>: Docker Compose files. - <code>dockerfile</code>:
 * Dockerfiles. - <code>google_deployment_manager</code>: Google Cloud Deployment Manager templates.
 * Custom rules don't support it. - <code>grpc</code>: gRPC Protocol Buffers definitions. Custom
 * rules don't support it. - <code>knative</code>: Knative manifests. Custom rules don't support it.
 * - <code>kubernetes</code>: Kubernetes manifests. - <code>openapi</code>: OpenAPI definitions.
 * Custom rules don't support it. - <code>pulumi</code>: Pulumi programs. Custom rules don't support
 * it. - <code>serverless_fw</code>: Serverless Framework files. Custom rules don't support it. -
 * <code>terraform</code>: Terraform configuration files.
 */
@JsonSerialize(
    using = SecurityIaCCustomRuleStoredPlatform.SecurityIaCCustomRuleStoredPlatformSerializer.class)
public class SecurityIaCCustomRuleStoredPlatform extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "ansible",
              "azure_resource_manager",
              "buildah",
              "cicd",
              "cloudformation",
              "common",
              "crossplane",
              "docker_compose",
              "dockerfile",
              "google_deployment_manager",
              "grpc",
              "knative",
              "kubernetes",
              "openapi",
              "pulumi",
              "serverless_fw",
              "terraform"));

  public static final SecurityIaCCustomRuleStoredPlatform ANSIBLE =
      new SecurityIaCCustomRuleStoredPlatform("ansible");
  public static final SecurityIaCCustomRuleStoredPlatform AZURE_RESOURCE_MANAGER =
      new SecurityIaCCustomRuleStoredPlatform("azure_resource_manager");
  public static final SecurityIaCCustomRuleStoredPlatform BUILDAH =
      new SecurityIaCCustomRuleStoredPlatform("buildah");
  public static final SecurityIaCCustomRuleStoredPlatform CICD =
      new SecurityIaCCustomRuleStoredPlatform("cicd");
  public static final SecurityIaCCustomRuleStoredPlatform CLOUDFORMATION =
      new SecurityIaCCustomRuleStoredPlatform("cloudformation");
  public static final SecurityIaCCustomRuleStoredPlatform COMMON =
      new SecurityIaCCustomRuleStoredPlatform("common");
  public static final SecurityIaCCustomRuleStoredPlatform CROSSPLANE =
      new SecurityIaCCustomRuleStoredPlatform("crossplane");
  public static final SecurityIaCCustomRuleStoredPlatform DOCKER_COMPOSE =
      new SecurityIaCCustomRuleStoredPlatform("docker_compose");
  public static final SecurityIaCCustomRuleStoredPlatform DOCKERFILE =
      new SecurityIaCCustomRuleStoredPlatform("dockerfile");
  public static final SecurityIaCCustomRuleStoredPlatform GOOGLE_DEPLOYMENT_MANAGER =
      new SecurityIaCCustomRuleStoredPlatform("google_deployment_manager");
  public static final SecurityIaCCustomRuleStoredPlatform GRPC =
      new SecurityIaCCustomRuleStoredPlatform("grpc");
  public static final SecurityIaCCustomRuleStoredPlatform KNATIVE =
      new SecurityIaCCustomRuleStoredPlatform("knative");
  public static final SecurityIaCCustomRuleStoredPlatform KUBERNETES =
      new SecurityIaCCustomRuleStoredPlatform("kubernetes");
  public static final SecurityIaCCustomRuleStoredPlatform OPENAPI =
      new SecurityIaCCustomRuleStoredPlatform("openapi");
  public static final SecurityIaCCustomRuleStoredPlatform PULUMI =
      new SecurityIaCCustomRuleStoredPlatform("pulumi");
  public static final SecurityIaCCustomRuleStoredPlatform SERVERLESS_FW =
      new SecurityIaCCustomRuleStoredPlatform("serverless_fw");
  public static final SecurityIaCCustomRuleStoredPlatform TERRAFORM =
      new SecurityIaCCustomRuleStoredPlatform("terraform");

  SecurityIaCCustomRuleStoredPlatform(String value) {
    super(value, allowedValues);
  }

  public static class SecurityIaCCustomRuleStoredPlatformSerializer
      extends StdSerializer<SecurityIaCCustomRuleStoredPlatform> {
    public SecurityIaCCustomRuleStoredPlatformSerializer(
        Class<SecurityIaCCustomRuleStoredPlatform> t) {
      super(t);
    }

    public SecurityIaCCustomRuleStoredPlatformSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityIaCCustomRuleStoredPlatform value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityIaCCustomRuleStoredPlatform fromValue(String value) {
    return new SecurityIaCCustomRuleStoredPlatform(value);
  }
}
