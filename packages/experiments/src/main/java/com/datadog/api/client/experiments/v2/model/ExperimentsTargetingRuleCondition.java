/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.experiments.v2.model;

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
    using = ExperimentsTargetingRuleCondition.ExperimentsTargetingRuleConditionDeserializer.class)
@JsonSerialize(
    using = ExperimentsTargetingRuleCondition.ExperimentsTargetingRuleConditionSerializer.class)
public class ExperimentsTargetingRuleCondition extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(ExperimentsTargetingRuleCondition.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ExperimentsTargetingRuleConditionSerializer
      extends StdSerializer<ExperimentsTargetingRuleCondition> {
    public ExperimentsTargetingRuleConditionSerializer(Class<ExperimentsTargetingRuleCondition> t) {
      super(t);
    }

    public ExperimentsTargetingRuleConditionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsTargetingRuleCondition value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ExperimentsTargetingRuleConditionDeserializer
      extends StdDeserializer<ExperimentsTargetingRuleCondition> {
    public ExperimentsTargetingRuleConditionDeserializer() {
      this(ExperimentsTargetingRuleCondition.class);
    }

    public ExperimentsTargetingRuleConditionDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ExperimentsTargetingRuleCondition deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ExperimentsSavedFilterCondition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ExperimentsSavedFilterCondition.class.equals(Integer.class)
            || ExperimentsSavedFilterCondition.class.equals(Long.class)
            || ExperimentsSavedFilterCondition.class.equals(Float.class)
            || ExperimentsSavedFilterCondition.class.equals(Double.class)
            || ExperimentsSavedFilterCondition.class.equals(Boolean.class)
            || ExperimentsSavedFilterCondition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ExperimentsSavedFilterCondition.class.equals(Integer.class)
                        || ExperimentsSavedFilterCondition.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ExperimentsSavedFilterCondition.class.equals(Float.class)
                        || ExperimentsSavedFilterCondition.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ExperimentsSavedFilterCondition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ExperimentsSavedFilterCondition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ExperimentsSavedFilterCondition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ExperimentsSavedFilterCondition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ExperimentsSavedFilterCondition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'ExperimentsSavedFilterCondition'", e);
      }

      // deserialize ExperimentsInlineCondition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ExperimentsInlineCondition.class.equals(Integer.class)
            || ExperimentsInlineCondition.class.equals(Long.class)
            || ExperimentsInlineCondition.class.equals(Float.class)
            || ExperimentsInlineCondition.class.equals(Double.class)
            || ExperimentsInlineCondition.class.equals(Boolean.class)
            || ExperimentsInlineCondition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ExperimentsInlineCondition.class.equals(Integer.class)
                        || ExperimentsInlineCondition.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ExperimentsInlineCondition.class.equals(Float.class)
                        || ExperimentsInlineCondition.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ExperimentsInlineCondition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ExperimentsInlineCondition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ExperimentsInlineCondition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ExperimentsInlineCondition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ExperimentsInlineCondition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ExperimentsInlineCondition'", e);
      }

      ExperimentsTargetingRuleCondition ret = new ExperimentsTargetingRuleCondition();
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
    public ExperimentsTargetingRuleCondition getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "ExperimentsTargetingRuleCondition cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ExperimentsTargetingRuleCondition() {
    super("oneOf", Boolean.FALSE);
  }

  public ExperimentsTargetingRuleCondition(ExperimentsSavedFilterCondition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ExperimentsTargetingRuleCondition(ExperimentsInlineCondition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ExperimentsSavedFilterCondition", new GenericType<ExperimentsSavedFilterCondition>() {});
    schemas.put("ExperimentsInlineCondition", new GenericType<ExperimentsInlineCondition>() {});
    JSON.registerDescendants(
        ExperimentsTargetingRuleCondition.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ExperimentsTargetingRuleCondition.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ExperimentsSavedFilterCondition, ExperimentsInlineCondition
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        ExperimentsSavedFilterCondition.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ExperimentsInlineCondition.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ExperimentsSavedFilterCondition,"
            + " ExperimentsInlineCondition");
  }

  /**
   * Get the actual instance, which can be the following: ExperimentsSavedFilterCondition,
   * ExperimentsInlineCondition
   *
   * @return The actual instance (ExperimentsSavedFilterCondition, ExperimentsInlineCondition)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ExperimentsSavedFilterCondition`. If the actual instance is not
   * `ExperimentsSavedFilterCondition`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ExperimentsSavedFilterCondition`
   * @throws ClassCastException if the instance is not `ExperimentsSavedFilterCondition`
   */
  public ExperimentsSavedFilterCondition getExperimentsSavedFilterCondition()
      throws ClassCastException {
    return (ExperimentsSavedFilterCondition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ExperimentsInlineCondition`. If the actual instance is not
   * `ExperimentsInlineCondition`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ExperimentsInlineCondition`
   * @throws ClassCastException if the instance is not `ExperimentsInlineCondition`
   */
  public ExperimentsInlineCondition getExperimentsInlineCondition() throws ClassCastException {
    return (ExperimentsInlineCondition) super.getActualInstance();
  }
}
