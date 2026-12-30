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
@JsonDeserialize(using = RuleResponseIncludedItem.RuleResponseIncludedItemDeserializer.class)
@JsonSerialize(using = RuleResponseIncludedItem.RuleResponseIncludedItemSerializer.class)
public class RuleResponseIncludedItem extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(RuleResponseIncludedItem.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class RuleResponseIncludedItemSerializer
      extends StdSerializer<RuleResponseIncludedItem> {
    public RuleResponseIncludedItemSerializer(Class<RuleResponseIncludedItem> t) {
      super(t);
    }

    public RuleResponseIncludedItemSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RuleResponseIncludedItem value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class RuleResponseIncludedItemDeserializer
      extends StdDeserializer<RuleResponseIncludedItem> {
    public RuleResponseIncludedItemDeserializer() {
      this(RuleResponseIncludedItem.class);
    }

    public RuleResponseIncludedItemDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public RuleResponseIncludedItem deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize RuleIncludedScorecard
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RuleIncludedScorecard.class.equals(Integer.class)
            || RuleIncludedScorecard.class.equals(Long.class)
            || RuleIncludedScorecard.class.equals(Float.class)
            || RuleIncludedScorecard.class.equals(Double.class)
            || RuleIncludedScorecard.class.equals(Boolean.class)
            || RuleIncludedScorecard.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RuleIncludedScorecard.class.equals(Integer.class)
                        || RuleIncludedScorecard.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RuleIncludedScorecard.class.equals(Float.class)
                        || RuleIncludedScorecard.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RuleIncludedScorecard.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RuleIncludedScorecard.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RuleIncludedScorecard.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RuleIncludedScorecard) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RuleIncludedScorecard'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RuleIncludedScorecard'", e);
      }

      // deserialize ScorecardIncludedPolicyScope
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ScorecardIncludedPolicyScope.class.equals(Integer.class)
            || ScorecardIncludedPolicyScope.class.equals(Long.class)
            || ScorecardIncludedPolicyScope.class.equals(Float.class)
            || ScorecardIncludedPolicyScope.class.equals(Double.class)
            || ScorecardIncludedPolicyScope.class.equals(Boolean.class)
            || ScorecardIncludedPolicyScope.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ScorecardIncludedPolicyScope.class.equals(Integer.class)
                        || ScorecardIncludedPolicyScope.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ScorecardIncludedPolicyScope.class.equals(Float.class)
                        || ScorecardIncludedPolicyScope.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ScorecardIncludedPolicyScope.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ScorecardIncludedPolicyScope.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ScorecardIncludedPolicyScope.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ScorecardIncludedPolicyScope) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ScorecardIncludedPolicyScope'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ScorecardIncludedPolicyScope'", e);
      }

      // deserialize RuleIncludedPolicyScopeDiagnostics
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RuleIncludedPolicyScopeDiagnostics.class.equals(Integer.class)
            || RuleIncludedPolicyScopeDiagnostics.class.equals(Long.class)
            || RuleIncludedPolicyScopeDiagnostics.class.equals(Float.class)
            || RuleIncludedPolicyScopeDiagnostics.class.equals(Double.class)
            || RuleIncludedPolicyScopeDiagnostics.class.equals(Boolean.class)
            || RuleIncludedPolicyScopeDiagnostics.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RuleIncludedPolicyScopeDiagnostics.class.equals(Integer.class)
                        || RuleIncludedPolicyScopeDiagnostics.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RuleIncludedPolicyScopeDiagnostics.class.equals(Float.class)
                        || RuleIncludedPolicyScopeDiagnostics.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RuleIncludedPolicyScopeDiagnostics.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RuleIncludedPolicyScopeDiagnostics.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RuleIncludedPolicyScopeDiagnostics.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RuleIncludedPolicyScopeDiagnostics) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RuleIncludedPolicyScopeDiagnostics'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'RuleIncludedPolicyScopeDiagnostics'",
            e);
      }

      // deserialize RuleIncludedEntityScope
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RuleIncludedEntityScope.class.equals(Integer.class)
            || RuleIncludedEntityScope.class.equals(Long.class)
            || RuleIncludedEntityScope.class.equals(Float.class)
            || RuleIncludedEntityScope.class.equals(Double.class)
            || RuleIncludedEntityScope.class.equals(Boolean.class)
            || RuleIncludedEntityScope.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RuleIncludedEntityScope.class.equals(Integer.class)
                        || RuleIncludedEntityScope.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RuleIncludedEntityScope.class.equals(Float.class)
                        || RuleIncludedEntityScope.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RuleIncludedEntityScope.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RuleIncludedEntityScope.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RuleIncludedEntityScope.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RuleIncludedEntityScope) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RuleIncludedEntityScope'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RuleIncludedEntityScope'", e);
      }

      // deserialize RuleIncludedTemplate
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RuleIncludedTemplate.class.equals(Integer.class)
            || RuleIncludedTemplate.class.equals(Long.class)
            || RuleIncludedTemplate.class.equals(Float.class)
            || RuleIncludedTemplate.class.equals(Double.class)
            || RuleIncludedTemplate.class.equals(Boolean.class)
            || RuleIncludedTemplate.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RuleIncludedTemplate.class.equals(Integer.class)
                        || RuleIncludedTemplate.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RuleIncludedTemplate.class.equals(Float.class)
                        || RuleIncludedTemplate.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RuleIncludedTemplate.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RuleIncludedTemplate.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RuleIncludedTemplate.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RuleIncludedTemplate) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RuleIncludedTemplate'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RuleIncludedTemplate'", e);
      }

      // deserialize RuleIncludedExecutionState
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RuleIncludedExecutionState.class.equals(Integer.class)
            || RuleIncludedExecutionState.class.equals(Long.class)
            || RuleIncludedExecutionState.class.equals(Float.class)
            || RuleIncludedExecutionState.class.equals(Double.class)
            || RuleIncludedExecutionState.class.equals(Boolean.class)
            || RuleIncludedExecutionState.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RuleIncludedExecutionState.class.equals(Integer.class)
                        || RuleIncludedExecutionState.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RuleIncludedExecutionState.class.equals(Float.class)
                        || RuleIncludedExecutionState.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RuleIncludedExecutionState.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RuleIncludedExecutionState.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RuleIncludedExecutionState.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RuleIncludedExecutionState) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RuleIncludedExecutionState'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RuleIncludedExecutionState'", e);
      }

      RuleResponseIncludedItem ret = new RuleResponseIncludedItem();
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
    public RuleResponseIncludedItem getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "RuleResponseIncludedItem cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public RuleResponseIncludedItem() {
    super("oneOf", Boolean.FALSE);
  }

  public RuleResponseIncludedItem(RuleIncludedScorecard o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RuleResponseIncludedItem(ScorecardIncludedPolicyScope o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RuleResponseIncludedItem(RuleIncludedPolicyScopeDiagnostics o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RuleResponseIncludedItem(RuleIncludedEntityScope o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RuleResponseIncludedItem(RuleIncludedTemplate o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RuleResponseIncludedItem(RuleIncludedExecutionState o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("RuleIncludedScorecard", new GenericType<RuleIncludedScorecard>() {});
    schemas.put("ScorecardIncludedPolicyScope", new GenericType<ScorecardIncludedPolicyScope>() {});
    schemas.put(
        "RuleIncludedPolicyScopeDiagnostics",
        new GenericType<RuleIncludedPolicyScopeDiagnostics>() {});
    schemas.put("RuleIncludedEntityScope", new GenericType<RuleIncludedEntityScope>() {});
    schemas.put("RuleIncludedTemplate", new GenericType<RuleIncludedTemplate>() {});
    schemas.put("RuleIncludedExecutionState", new GenericType<RuleIncludedExecutionState>() {});
    JSON.registerDescendants(RuleResponseIncludedItem.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return RuleResponseIncludedItem.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: RuleIncludedScorecard, ScorecardIncludedPolicyScope,
   * RuleIncludedPolicyScopeDiagnostics, RuleIncludedEntityScope, RuleIncludedTemplate,
   * RuleIncludedExecutionState
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(RuleIncludedScorecard.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ScorecardIncludedPolicyScope.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        RuleIncludedPolicyScopeDiagnostics.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RuleIncludedEntityScope.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RuleIncludedTemplate.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RuleIncludedExecutionState.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be RuleIncludedScorecard, ScorecardIncludedPolicyScope,"
            + " RuleIncludedPolicyScopeDiagnostics, RuleIncludedEntityScope, RuleIncludedTemplate,"
            + " RuleIncludedExecutionState");
  }

  /**
   * Get the actual instance, which can be the following: RuleIncludedScorecard,
   * ScorecardIncludedPolicyScope, RuleIncludedPolicyScopeDiagnostics, RuleIncludedEntityScope,
   * RuleIncludedTemplate, RuleIncludedExecutionState
   *
   * @return The actual instance (RuleIncludedScorecard, ScorecardIncludedPolicyScope,
   *     RuleIncludedPolicyScopeDiagnostics, RuleIncludedEntityScope, RuleIncludedTemplate,
   *     RuleIncludedExecutionState)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `RuleIncludedScorecard`. If the actual instance is not
   * `RuleIncludedScorecard`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RuleIncludedScorecard`
   * @throws ClassCastException if the instance is not `RuleIncludedScorecard`
   */
  public RuleIncludedScorecard getRuleIncludedScorecard() throws ClassCastException {
    return (RuleIncludedScorecard) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ScorecardIncludedPolicyScope`. If the actual instance is not
   * `ScorecardIncludedPolicyScope`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ScorecardIncludedPolicyScope`
   * @throws ClassCastException if the instance is not `ScorecardIncludedPolicyScope`
   */
  public ScorecardIncludedPolicyScope getScorecardIncludedPolicyScope() throws ClassCastException {
    return (ScorecardIncludedPolicyScope) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RuleIncludedPolicyScopeDiagnostics`. If the actual instance is not
   * `RuleIncludedPolicyScopeDiagnostics`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RuleIncludedPolicyScopeDiagnostics`
   * @throws ClassCastException if the instance is not `RuleIncludedPolicyScopeDiagnostics`
   */
  public RuleIncludedPolicyScopeDiagnostics getRuleIncludedPolicyScopeDiagnostics()
      throws ClassCastException {
    return (RuleIncludedPolicyScopeDiagnostics) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RuleIncludedEntityScope`. If the actual instance is not
   * `RuleIncludedEntityScope`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RuleIncludedEntityScope`
   * @throws ClassCastException if the instance is not `RuleIncludedEntityScope`
   */
  public RuleIncludedEntityScope getRuleIncludedEntityScope() throws ClassCastException {
    return (RuleIncludedEntityScope) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RuleIncludedTemplate`. If the actual instance is not
   * `RuleIncludedTemplate`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RuleIncludedTemplate`
   * @throws ClassCastException if the instance is not `RuleIncludedTemplate`
   */
  public RuleIncludedTemplate getRuleIncludedTemplate() throws ClassCastException {
    return (RuleIncludedTemplate) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RuleIncludedExecutionState`. If the actual instance is not
   * `RuleIncludedExecutionState`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RuleIncludedExecutionState`
   * @throws ClassCastException if the instance is not `RuleIncludedExecutionState`
   */
  public RuleIncludedExecutionState getRuleIncludedExecutionState() throws ClassCastException {
    return (RuleIncludedExecutionState) super.getActualInstance();
  }
}
