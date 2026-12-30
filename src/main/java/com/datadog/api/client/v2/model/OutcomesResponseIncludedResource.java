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
    using = OutcomesResponseIncludedResource.OutcomesResponseIncludedResourceDeserializer.class)
@JsonSerialize(
    using = OutcomesResponseIncludedResource.OutcomesResponseIncludedResourceSerializer.class)
public class OutcomesResponseIncludedResource extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(OutcomesResponseIncludedResource.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class OutcomesResponseIncludedResourceSerializer
      extends StdSerializer<OutcomesResponseIncludedResource> {
    public OutcomesResponseIncludedResourceSerializer(Class<OutcomesResponseIncludedResource> t) {
      super(t);
    }

    public OutcomesResponseIncludedResourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        OutcomesResponseIncludedResource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class OutcomesResponseIncludedResourceDeserializer
      extends StdDeserializer<OutcomesResponseIncludedResource> {
    public OutcomesResponseIncludedResourceDeserializer() {
      this(OutcomesResponseIncludedResource.class);
    }

    public OutcomesResponseIncludedResourceDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public OutcomesResponseIncludedResource deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize OutcomesResponseIncludedItem
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (OutcomesResponseIncludedItem.class.equals(Integer.class)
            || OutcomesResponseIncludedItem.class.equals(Long.class)
            || OutcomesResponseIncludedItem.class.equals(Float.class)
            || OutcomesResponseIncludedItem.class.equals(Double.class)
            || OutcomesResponseIncludedItem.class.equals(Boolean.class)
            || OutcomesResponseIncludedItem.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((OutcomesResponseIncludedItem.class.equals(Integer.class)
                        || OutcomesResponseIncludedItem.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((OutcomesResponseIncludedItem.class.equals(Float.class)
                        || OutcomesResponseIncludedItem.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (OutcomesResponseIncludedItem.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (OutcomesResponseIncludedItem.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(OutcomesResponseIncludedItem.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((OutcomesResponseIncludedItem) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'OutcomesResponseIncludedItem'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'OutcomesResponseIncludedItem'", e);
      }

      // deserialize OutcomeIncludedEntity
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (OutcomeIncludedEntity.class.equals(Integer.class)
            || OutcomeIncludedEntity.class.equals(Long.class)
            || OutcomeIncludedEntity.class.equals(Float.class)
            || OutcomeIncludedEntity.class.equals(Double.class)
            || OutcomeIncludedEntity.class.equals(Boolean.class)
            || OutcomeIncludedEntity.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((OutcomeIncludedEntity.class.equals(Integer.class)
                        || OutcomeIncludedEntity.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((OutcomeIncludedEntity.class.equals(Float.class)
                        || OutcomeIncludedEntity.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (OutcomeIncludedEntity.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (OutcomeIncludedEntity.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(OutcomeIncludedEntity.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((OutcomeIncludedEntity) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'OutcomeIncludedEntity'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'OutcomeIncludedEntity'", e);
      }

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

      OutcomesResponseIncludedResource ret = new OutcomesResponseIncludedResource();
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
    public OutcomesResponseIncludedResource getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "OutcomesResponseIncludedResource cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public OutcomesResponseIncludedResource() {
    super("oneOf", Boolean.FALSE);
  }

  public OutcomesResponseIncludedResource(OutcomesResponseIncludedItem o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public OutcomesResponseIncludedResource(OutcomeIncludedEntity o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public OutcomesResponseIncludedResource(RuleIncludedScorecard o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public OutcomesResponseIncludedResource(RuleIncludedExecutionState o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public OutcomesResponseIncludedResource(RuleIncludedEntityScope o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("OutcomesResponseIncludedItem", new GenericType<OutcomesResponseIncludedItem>() {});
    schemas.put("OutcomeIncludedEntity", new GenericType<OutcomeIncludedEntity>() {});
    schemas.put("RuleIncludedScorecard", new GenericType<RuleIncludedScorecard>() {});
    schemas.put("RuleIncludedExecutionState", new GenericType<RuleIncludedExecutionState>() {});
    schemas.put("RuleIncludedEntityScope", new GenericType<RuleIncludedEntityScope>() {});
    JSON.registerDescendants(
        OutcomesResponseIncludedResource.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return OutcomesResponseIncludedResource.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: OutcomesResponseIncludedItem, OutcomeIncludedEntity,
   * RuleIncludedScorecard, RuleIncludedExecutionState, RuleIncludedEntityScope
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(OutcomesResponseIncludedItem.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(OutcomeIncludedEntity.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RuleIncludedScorecard.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RuleIncludedExecutionState.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RuleIncludedEntityScope.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be OutcomesResponseIncludedItem, OutcomeIncludedEntity,"
            + " RuleIncludedScorecard, RuleIncludedExecutionState, RuleIncludedEntityScope");
  }

  /**
   * Get the actual instance, which can be the following: OutcomesResponseIncludedItem,
   * OutcomeIncludedEntity, RuleIncludedScorecard, RuleIncludedExecutionState,
   * RuleIncludedEntityScope
   *
   * @return The actual instance (OutcomesResponseIncludedItem, OutcomeIncludedEntity,
   *     RuleIncludedScorecard, RuleIncludedExecutionState, RuleIncludedEntityScope)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `OutcomesResponseIncludedItem`. If the actual instance is not
   * `OutcomesResponseIncludedItem`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `OutcomesResponseIncludedItem`
   * @throws ClassCastException if the instance is not `OutcomesResponseIncludedItem`
   */
  public OutcomesResponseIncludedItem getOutcomesResponseIncludedItem() throws ClassCastException {
    return (OutcomesResponseIncludedItem) super.getActualInstance();
  }

  /**
   * Get the actual instance of `OutcomeIncludedEntity`. If the actual instance is not
   * `OutcomeIncludedEntity`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `OutcomeIncludedEntity`
   * @throws ClassCastException if the instance is not `OutcomeIncludedEntity`
   */
  public OutcomeIncludedEntity getOutcomeIncludedEntity() throws ClassCastException {
    return (OutcomeIncludedEntity) super.getActualInstance();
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
   * Get the actual instance of `RuleIncludedExecutionState`. If the actual instance is not
   * `RuleIncludedExecutionState`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RuleIncludedExecutionState`
   * @throws ClassCastException if the instance is not `RuleIncludedExecutionState`
   */
  public RuleIncludedExecutionState getRuleIncludedExecutionState() throws ClassCastException {
    return (RuleIncludedExecutionState) super.getActualInstance();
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
}
