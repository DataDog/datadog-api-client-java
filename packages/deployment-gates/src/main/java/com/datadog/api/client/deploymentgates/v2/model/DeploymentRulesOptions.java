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
@JsonDeserialize(using = DeploymentRulesOptions.DeploymentRulesOptionsDeserializer.class)
@JsonSerialize(using = DeploymentRulesOptions.DeploymentRulesOptionsSerializer.class)
public class DeploymentRulesOptions extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(DeploymentRulesOptions.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class DeploymentRulesOptionsSerializer
      extends StdSerializer<DeploymentRulesOptions> {
    public DeploymentRulesOptionsSerializer(Class<DeploymentRulesOptions> t) {
      super(t);
    }

    public DeploymentRulesOptionsSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentRulesOptions value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class DeploymentRulesOptionsDeserializer
      extends StdDeserializer<DeploymentRulesOptions> {
    public DeploymentRulesOptionsDeserializer() {
      this(DeploymentRulesOptions.class);
    }

    public DeploymentRulesOptionsDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public DeploymentRulesOptions deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize DeploymentRuleOptionsFaultyDeploymentDetection
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Integer.class)
            || DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Long.class)
            || DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Float.class)
            || DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Double.class)
            || DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Boolean.class)
            || DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Integer.class)
                        || DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Float.class)
                        || DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentRuleOptionsFaultyDeploymentDetection.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DeploymentRuleOptionsFaultyDeploymentDetection.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentRuleOptionsFaultyDeploymentDetection) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'DeploymentRuleOptionsFaultyDeploymentDetection'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DeploymentRuleOptionsFaultyDeploymentDetection'",
            e);
      }

      // deserialize DeploymentRuleOptionsMonitor
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentRuleOptionsMonitor.class.equals(Integer.class)
            || DeploymentRuleOptionsMonitor.class.equals(Long.class)
            || DeploymentRuleOptionsMonitor.class.equals(Float.class)
            || DeploymentRuleOptionsMonitor.class.equals(Double.class)
            || DeploymentRuleOptionsMonitor.class.equals(Boolean.class)
            || DeploymentRuleOptionsMonitor.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentRuleOptionsMonitor.class.equals(Integer.class)
                        || DeploymentRuleOptionsMonitor.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentRuleOptionsMonitor.class.equals(Float.class)
                        || DeploymentRuleOptionsMonitor.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentRuleOptionsMonitor.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentRuleOptionsMonitor.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DeploymentRuleOptionsMonitor.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentRuleOptionsMonitor) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DeploymentRuleOptionsMonitor'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'DeploymentRuleOptionsMonitor'", e);
      }

      // deserialize DeploymentRuleOptionsMonitorIds
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentRuleOptionsMonitorIds.class.equals(Integer.class)
            || DeploymentRuleOptionsMonitorIds.class.equals(Long.class)
            || DeploymentRuleOptionsMonitorIds.class.equals(Float.class)
            || DeploymentRuleOptionsMonitorIds.class.equals(Double.class)
            || DeploymentRuleOptionsMonitorIds.class.equals(Boolean.class)
            || DeploymentRuleOptionsMonitorIds.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentRuleOptionsMonitorIds.class.equals(Integer.class)
                        || DeploymentRuleOptionsMonitorIds.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentRuleOptionsMonitorIds.class.equals(Float.class)
                        || DeploymentRuleOptionsMonitorIds.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentRuleOptionsMonitorIds.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentRuleOptionsMonitorIds.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DeploymentRuleOptionsMonitorIds.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentRuleOptionsMonitorIds) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DeploymentRuleOptionsMonitorIds'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'DeploymentRuleOptionsMonitorIds'", e);
      }

      DeploymentRulesOptions ret = new DeploymentRulesOptions();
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
    public DeploymentRulesOptions getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "DeploymentRulesOptions cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public DeploymentRulesOptions() {
    super("oneOf", Boolean.FALSE);
  }

  public DeploymentRulesOptions(DeploymentRuleOptionsFaultyDeploymentDetection o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DeploymentRulesOptions(DeploymentRuleOptionsMonitor o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DeploymentRulesOptions(DeploymentRuleOptionsMonitorIds o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "DeploymentRuleOptionsFaultyDeploymentDetection",
        new GenericType<DeploymentRuleOptionsFaultyDeploymentDetection>() {});
    schemas.put("DeploymentRuleOptionsMonitor", new GenericType<DeploymentRuleOptionsMonitor>() {});
    schemas.put(
        "DeploymentRuleOptionsMonitorIds", new GenericType<DeploymentRuleOptionsMonitorIds>() {});
    JSON.registerDescendants(DeploymentRulesOptions.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return DeploymentRulesOptions.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: DeploymentRuleOptionsFaultyDeploymentDetection,
   * DeploymentRuleOptionsMonitor, DeploymentRuleOptionsMonitorIds
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        DeploymentRuleOptionsFaultyDeploymentDetection.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(DeploymentRuleOptionsMonitor.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DeploymentRuleOptionsMonitorIds.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be DeploymentRuleOptionsFaultyDeploymentDetection,"
            + " DeploymentRuleOptionsMonitor, DeploymentRuleOptionsMonitorIds");
  }

  /**
   * Get the actual instance, which can be the following:
   * DeploymentRuleOptionsFaultyDeploymentDetection, DeploymentRuleOptionsMonitor,
   * DeploymentRuleOptionsMonitorIds
   *
   * @return The actual instance (DeploymentRuleOptionsFaultyDeploymentDetection,
   *     DeploymentRuleOptionsMonitor, DeploymentRuleOptionsMonitorIds)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentRuleOptionsFaultyDeploymentDetection`. If the actual
   * instance is not `DeploymentRuleOptionsFaultyDeploymentDetection`, the ClassCastException will
   * be thrown.
   *
   * @return The actual instance of `DeploymentRuleOptionsFaultyDeploymentDetection`
   * @throws ClassCastException if the instance is not
   *     `DeploymentRuleOptionsFaultyDeploymentDetection`
   */
  public DeploymentRuleOptionsFaultyDeploymentDetection
      getDeploymentRuleOptionsFaultyDeploymentDetection() throws ClassCastException {
    return (DeploymentRuleOptionsFaultyDeploymentDetection) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentRuleOptionsMonitor`. If the actual instance is not
   * `DeploymentRuleOptionsMonitor`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentRuleOptionsMonitor`
   * @throws ClassCastException if the instance is not `DeploymentRuleOptionsMonitor`
   */
  public DeploymentRuleOptionsMonitor getDeploymentRuleOptionsMonitor() throws ClassCastException {
    return (DeploymentRuleOptionsMonitor) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentRuleOptionsMonitorIds`. If the actual instance is not
   * `DeploymentRuleOptionsMonitorIds`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentRuleOptionsMonitorIds`
   * @throws ClassCastException if the instance is not `DeploymentRuleOptionsMonitorIds`
   */
  public DeploymentRuleOptionsMonitorIds getDeploymentRuleOptionsMonitorIds()
      throws ClassCastException {
    return (DeploymentRuleOptionsMonitorIds) super.getActualInstance();
  }
}
