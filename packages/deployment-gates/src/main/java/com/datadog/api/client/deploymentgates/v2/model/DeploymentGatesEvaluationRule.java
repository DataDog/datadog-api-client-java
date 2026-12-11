/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.deploymentgates.v2.model;

import com.datadog.api.client.core.AbstractOpenApiSchema;
import com.datadog.api.client.core.JSON;
import com.datadog.api.client.core.UnparsedObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import jakarta.ws.rs.core.GenericType;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
@JsonDeserialize(
    using = DeploymentGatesEvaluationRule.DeploymentGatesEvaluationRuleDeserializer.class)
@JsonSerialize(using = DeploymentGatesEvaluationRule.DeploymentGatesEvaluationRuleSerializer.class)
public class DeploymentGatesEvaluationRule extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(DeploymentGatesEvaluationRule.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class DeploymentGatesEvaluationRuleSerializer
      extends StdSerializer<DeploymentGatesEvaluationRule> {
    public DeploymentGatesEvaluationRuleSerializer(Class<DeploymentGatesEvaluationRule> t) {
      super(t);
    }

    public DeploymentGatesEvaluationRuleSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGatesEvaluationRule value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class DeploymentGatesEvaluationRuleDeserializer
      extends StdDeserializer<DeploymentGatesEvaluationRule> {
    public DeploymentGatesEvaluationRuleDeserializer() {
      this(DeploymentGatesEvaluationRule.class);
    }

    public DeploymentGatesEvaluationRuleDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public DeploymentGatesEvaluationRule deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize DeploymentGatesMonitorRule
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentGatesMonitorRule.class.equals(Integer.class)
            || DeploymentGatesMonitorRule.class.equals(Long.class)
            || DeploymentGatesMonitorRule.class.equals(Float.class)
            || DeploymentGatesMonitorRule.class.equals(Double.class)
            || DeploymentGatesMonitorRule.class.equals(Boolean.class)
            || DeploymentGatesMonitorRule.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentGatesMonitorRule.class.equals(Integer.class)
                        || DeploymentGatesMonitorRule.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentGatesMonitorRule.class.equals(Float.class)
                        || DeploymentGatesMonitorRule.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentGatesMonitorRule.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentGatesMonitorRule.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DeploymentGatesMonitorRule.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentGatesMonitorRule) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DeploymentGatesMonitorRule'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'DeploymentGatesMonitorRule'", e);
      }

      // deserialize DeploymentGatesFDDRule
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentGatesFDDRule.class.equals(Integer.class)
            || DeploymentGatesFDDRule.class.equals(Long.class)
            || DeploymentGatesFDDRule.class.equals(Float.class)
            || DeploymentGatesFDDRule.class.equals(Double.class)
            || DeploymentGatesFDDRule.class.equals(Boolean.class)
            || DeploymentGatesFDDRule.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentGatesFDDRule.class.equals(Integer.class)
                        || DeploymentGatesFDDRule.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentGatesFDDRule.class.equals(Float.class)
                        || DeploymentGatesFDDRule.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentGatesFDDRule.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentGatesFDDRule.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DeploymentGatesFDDRule.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentGatesFDDRule) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DeploymentGatesFDDRule'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'DeploymentGatesFDDRule'", e);
      }

      // deserialize DeploymentGatesBitsDeploymentAnalysisRule
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Integer.class)
            || DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Long.class)
            || DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Float.class)
            || DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Double.class)
            || DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Boolean.class)
            || DeploymentGatesBitsDeploymentAnalysisRule.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Integer.class)
                        || DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Float.class)
                        || DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentGatesBitsDeploymentAnalysisRule.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentGatesBitsDeploymentAnalysisRule.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DeploymentGatesBitsDeploymentAnalysisRule.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentGatesBitsDeploymentAnalysisRule) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'DeploymentGatesBitsDeploymentAnalysisRule'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DeploymentGatesBitsDeploymentAnalysisRule'",
            e);
      }

      DeploymentGatesEvaluationRule ret = new DeploymentGatesEvaluationRule();
      if (match == 1) {
        ret.setActualInstance(deserialized);
      } else {
        Map<String, Object> res =
            new ObjectMapper()
                .readValue(
                    tree.traverse(jp.getCodec()).readValueAsTree().toString(),
                    new TypeReference<Map<String, Object>>() {});
        ret.setActualInstance(new UnparsedObject(res));
      }
      return ret;
    }

    /** Handle deserialization of the 'null' value. */
    @Override
    public DeploymentGatesEvaluationRule getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "DeploymentGatesEvaluationRule cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public DeploymentGatesEvaluationRule() {
    super("oneOf", Boolean.FALSE);
  }

  public DeploymentGatesEvaluationRule(DeploymentGatesMonitorRule o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DeploymentGatesEvaluationRule(DeploymentGatesFDDRule o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DeploymentGatesEvaluationRule(DeploymentGatesBitsDeploymentAnalysisRule o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("DeploymentGatesMonitorRule", new GenericType<DeploymentGatesMonitorRule>() {});
    schemas.put("DeploymentGatesFDDRule", new GenericType<DeploymentGatesFDDRule>() {});
    schemas.put(
        "DeploymentGatesBitsDeploymentAnalysisRule",
        new GenericType<DeploymentGatesBitsDeploymentAnalysisRule>() {});
    JSON.registerDescendants(
        DeploymentGatesEvaluationRule.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return DeploymentGatesEvaluationRule.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: DeploymentGatesMonitorRule, DeploymentGatesFDDRule,
   * DeploymentGatesBitsDeploymentAnalysisRule
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(DeploymentGatesMonitorRule.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(DeploymentGatesFDDRule.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DeploymentGatesBitsDeploymentAnalysisRule.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be DeploymentGatesMonitorRule, DeploymentGatesFDDRule,"
            + " DeploymentGatesBitsDeploymentAnalysisRule");
  }

  /**
   * Get the actual instance, which can be the following: DeploymentGatesMonitorRule,
   * DeploymentGatesFDDRule, DeploymentGatesBitsDeploymentAnalysisRule
   *
   * @return The actual instance (DeploymentGatesMonitorRule, DeploymentGatesFDDRule,
   *     DeploymentGatesBitsDeploymentAnalysisRule)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentGatesMonitorRule`. If the actual instance is not
   * `DeploymentGatesMonitorRule`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentGatesMonitorRule`
   * @throws ClassCastException if the instance is not `DeploymentGatesMonitorRule`
   */
  public DeploymentGatesMonitorRule getDeploymentGatesMonitorRule() throws ClassCastException {
    return (DeploymentGatesMonitorRule) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentGatesFDDRule`. If the actual instance is not
   * `DeploymentGatesFDDRule`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentGatesFDDRule`
   * @throws ClassCastException if the instance is not `DeploymentGatesFDDRule`
   */
  public DeploymentGatesFDDRule getDeploymentGatesFDDRule() throws ClassCastException {
    return (DeploymentGatesFDDRule) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentGatesBitsDeploymentAnalysisRule`. If the actual instance
   * is not `DeploymentGatesBitsDeploymentAnalysisRule`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentGatesBitsDeploymentAnalysisRule`
   * @throws ClassCastException if the instance is not `DeploymentGatesBitsDeploymentAnalysisRule`
   */
  public DeploymentGatesBitsDeploymentAnalysisRule getDeploymentGatesBitsDeploymentAnalysisRule()
      throws ClassCastException {
    return (DeploymentGatesBitsDeploymentAnalysisRule) super.getActualInstance();
  }
}
