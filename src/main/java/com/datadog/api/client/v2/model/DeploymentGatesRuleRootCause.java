/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.datadog.api.client.AbstractOpenApiSchema;
import com.datadog.api.client.JSON;
import com.datadog.api.client.UnparsedObject;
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
    using = DeploymentGatesRuleRootCause.DeploymentGatesRuleRootCauseDeserializer.class)
@JsonSerialize(using = DeploymentGatesRuleRootCause.DeploymentGatesRuleRootCauseSerializer.class)
public class DeploymentGatesRuleRootCause extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(DeploymentGatesRuleRootCause.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class DeploymentGatesRuleRootCauseSerializer
      extends StdSerializer<DeploymentGatesRuleRootCause> {
    public DeploymentGatesRuleRootCauseSerializer(Class<DeploymentGatesRuleRootCause> t) {
      super(t);
    }

    public DeploymentGatesRuleRootCauseSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        DeploymentGatesRuleRootCause value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class DeploymentGatesRuleRootCauseDeserializer
      extends StdDeserializer<DeploymentGatesRuleRootCause> {
    public DeploymentGatesRuleRootCauseDeserializer() {
      this(DeploymentGatesRuleRootCause.class);
    }

    public DeploymentGatesRuleRootCauseDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public DeploymentGatesRuleRootCause deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize DeploymentGatesRuleCodeChangeRootCause
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentGatesRuleCodeChangeRootCause.class.equals(Integer.class)
            || DeploymentGatesRuleCodeChangeRootCause.class.equals(Long.class)
            || DeploymentGatesRuleCodeChangeRootCause.class.equals(Float.class)
            || DeploymentGatesRuleCodeChangeRootCause.class.equals(Double.class)
            || DeploymentGatesRuleCodeChangeRootCause.class.equals(Boolean.class)
            || DeploymentGatesRuleCodeChangeRootCause.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentGatesRuleCodeChangeRootCause.class.equals(Integer.class)
                        || DeploymentGatesRuleCodeChangeRootCause.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentGatesRuleCodeChangeRootCause.class.equals(Float.class)
                        || DeploymentGatesRuleCodeChangeRootCause.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentGatesRuleCodeChangeRootCause.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentGatesRuleCodeChangeRootCause.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DeploymentGatesRuleCodeChangeRootCause.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentGatesRuleCodeChangeRootCause) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'DeploymentGatesRuleCodeChangeRootCause'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DeploymentGatesRuleCodeChangeRootCause'",
            e);
      }

      // deserialize DeploymentGatesRuleInfraRootCause
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentGatesRuleInfraRootCause.class.equals(Integer.class)
            || DeploymentGatesRuleInfraRootCause.class.equals(Long.class)
            || DeploymentGatesRuleInfraRootCause.class.equals(Float.class)
            || DeploymentGatesRuleInfraRootCause.class.equals(Double.class)
            || DeploymentGatesRuleInfraRootCause.class.equals(Boolean.class)
            || DeploymentGatesRuleInfraRootCause.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentGatesRuleInfraRootCause.class.equals(Integer.class)
                        || DeploymentGatesRuleInfraRootCause.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentGatesRuleInfraRootCause.class.equals(Float.class)
                        || DeploymentGatesRuleInfraRootCause.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentGatesRuleInfraRootCause.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentGatesRuleInfraRootCause.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DeploymentGatesRuleInfraRootCause.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentGatesRuleInfraRootCause) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DeploymentGatesRuleInfraRootCause'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'DeploymentGatesRuleInfraRootCause'", e);
      }

      // deserialize DeploymentGatesRuleServiceRootCause
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DeploymentGatesRuleServiceRootCause.class.equals(Integer.class)
            || DeploymentGatesRuleServiceRootCause.class.equals(Long.class)
            || DeploymentGatesRuleServiceRootCause.class.equals(Float.class)
            || DeploymentGatesRuleServiceRootCause.class.equals(Double.class)
            || DeploymentGatesRuleServiceRootCause.class.equals(Boolean.class)
            || DeploymentGatesRuleServiceRootCause.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DeploymentGatesRuleServiceRootCause.class.equals(Integer.class)
                        || DeploymentGatesRuleServiceRootCause.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DeploymentGatesRuleServiceRootCause.class.equals(Float.class)
                        || DeploymentGatesRuleServiceRootCause.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DeploymentGatesRuleServiceRootCause.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DeploymentGatesRuleServiceRootCause.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DeploymentGatesRuleServiceRootCause.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DeploymentGatesRuleServiceRootCause) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DeploymentGatesRuleServiceRootCause'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DeploymentGatesRuleServiceRootCause'",
            e);
      }

      DeploymentGatesRuleRootCause ret = new DeploymentGatesRuleRootCause();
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
    public DeploymentGatesRuleRootCause getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "DeploymentGatesRuleRootCause cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public DeploymentGatesRuleRootCause() {
    super("oneOf", Boolean.FALSE);
  }

  public DeploymentGatesRuleRootCause(DeploymentGatesRuleCodeChangeRootCause o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DeploymentGatesRuleRootCause(DeploymentGatesRuleInfraRootCause o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public DeploymentGatesRuleRootCause(DeploymentGatesRuleServiceRootCause o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "DeploymentGatesRuleCodeChangeRootCause",
        new GenericType<DeploymentGatesRuleCodeChangeRootCause>() {});
    schemas.put(
        "DeploymentGatesRuleInfraRootCause",
        new GenericType<DeploymentGatesRuleInfraRootCause>() {});
    schemas.put(
        "DeploymentGatesRuleServiceRootCause",
        new GenericType<DeploymentGatesRuleServiceRootCause>() {});
    JSON.registerDescendants(
        DeploymentGatesRuleRootCause.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return DeploymentGatesRuleRootCause.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: DeploymentGatesRuleCodeChangeRootCause,
   * DeploymentGatesRuleInfraRootCause, DeploymentGatesRuleServiceRootCause
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        DeploymentGatesRuleCodeChangeRootCause.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DeploymentGatesRuleInfraRootCause.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DeploymentGatesRuleServiceRootCause.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be DeploymentGatesRuleCodeChangeRootCause,"
            + " DeploymentGatesRuleInfraRootCause, DeploymentGatesRuleServiceRootCause");
  }

  /**
   * Get the actual instance, which can be the following: DeploymentGatesRuleCodeChangeRootCause,
   * DeploymentGatesRuleInfraRootCause, DeploymentGatesRuleServiceRootCause
   *
   * @return The actual instance (DeploymentGatesRuleCodeChangeRootCause,
   *     DeploymentGatesRuleInfraRootCause, DeploymentGatesRuleServiceRootCause)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentGatesRuleCodeChangeRootCause`. If the actual instance is
   * not `DeploymentGatesRuleCodeChangeRootCause`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentGatesRuleCodeChangeRootCause`
   * @throws ClassCastException if the instance is not `DeploymentGatesRuleCodeChangeRootCause`
   */
  public DeploymentGatesRuleCodeChangeRootCause getDeploymentGatesRuleCodeChangeRootCause()
      throws ClassCastException {
    return (DeploymentGatesRuleCodeChangeRootCause) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentGatesRuleInfraRootCause`. If the actual instance is not
   * `DeploymentGatesRuleInfraRootCause`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentGatesRuleInfraRootCause`
   * @throws ClassCastException if the instance is not `DeploymentGatesRuleInfraRootCause`
   */
  public DeploymentGatesRuleInfraRootCause getDeploymentGatesRuleInfraRootCause()
      throws ClassCastException {
    return (DeploymentGatesRuleInfraRootCause) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DeploymentGatesRuleServiceRootCause`. If the actual instance is not
   * `DeploymentGatesRuleServiceRootCause`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DeploymentGatesRuleServiceRootCause`
   * @throws ClassCastException if the instance is not `DeploymentGatesRuleServiceRootCause`
   */
  public DeploymentGatesRuleServiceRootCause getDeploymentGatesRuleServiceRootCause()
      throws ClassCastException {
    return (DeploymentGatesRuleServiceRootCause) super.getActualInstance();
  }
}
