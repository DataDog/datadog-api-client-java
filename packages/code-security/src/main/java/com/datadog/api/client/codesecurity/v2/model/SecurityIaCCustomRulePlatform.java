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
 * The IaC (Infrastructure as Code) platform of the files that the rule scans. - <code>ansible
 * </code>: Ansible playbooks. - <code>cicd</code>: GitHub Actions workflows. - <code>cloudformation
 * </code>: AWS CloudFormation templates. - <code>docker_compose</code>: Docker Compose files. -
 * <code>dockerfile</code>: Dockerfiles. - <code>kubernetes</code>: Kubernetes manifests. - <code>
 * terraform</code>: Terraform configuration files.
 *
 * <p>List operations filter on it with <code>filter[platform]=terraform</code>.
 */
@JsonSerialize(using = SecurityIaCCustomRulePlatform.SecurityIaCCustomRulePlatformSerializer.class)
public class SecurityIaCCustomRulePlatform extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "ansible",
              "cicd",
              "cloudformation",
              "docker_compose",
              "dockerfile",
              "kubernetes",
              "terraform"));

  public static final SecurityIaCCustomRulePlatform ANSIBLE =
      new SecurityIaCCustomRulePlatform("ansible");
  public static final SecurityIaCCustomRulePlatform CICD =
      new SecurityIaCCustomRulePlatform("cicd");
  public static final SecurityIaCCustomRulePlatform CLOUDFORMATION =
      new SecurityIaCCustomRulePlatform("cloudformation");
  public static final SecurityIaCCustomRulePlatform DOCKER_COMPOSE =
      new SecurityIaCCustomRulePlatform("docker_compose");
  public static final SecurityIaCCustomRulePlatform DOCKERFILE =
      new SecurityIaCCustomRulePlatform("dockerfile");
  public static final SecurityIaCCustomRulePlatform KUBERNETES =
      new SecurityIaCCustomRulePlatform("kubernetes");
  public static final SecurityIaCCustomRulePlatform TERRAFORM =
      new SecurityIaCCustomRulePlatform("terraform");

  SecurityIaCCustomRulePlatform(String value) {
    super(value, allowedValues);
  }

  public static class SecurityIaCCustomRulePlatformSerializer
      extends StdSerializer<SecurityIaCCustomRulePlatform> {
    public SecurityIaCCustomRulePlatformSerializer(Class<SecurityIaCCustomRulePlatform> t) {
      super(t);
    }

    public SecurityIaCCustomRulePlatformSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityIaCCustomRulePlatform value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityIaCCustomRulePlatform fromValue(String value) {
    return new SecurityIaCCustomRulePlatform(value);
  }
}
