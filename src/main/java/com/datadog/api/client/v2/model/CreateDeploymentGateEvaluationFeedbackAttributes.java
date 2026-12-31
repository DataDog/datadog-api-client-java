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
    using =
        CreateDeploymentGateEvaluationFeedbackAttributes
            .CreateDeploymentGateEvaluationFeedbackAttributesDeserializer.class)
@JsonSerialize(
    using =
        CreateDeploymentGateEvaluationFeedbackAttributes
            .CreateDeploymentGateEvaluationFeedbackAttributesSerializer.class)
public class CreateDeploymentGateEvaluationFeedbackAttributes extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(CreateDeploymentGateEvaluationFeedbackAttributes.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class CreateDeploymentGateEvaluationFeedbackAttributesSerializer
      extends StdSerializer<CreateDeploymentGateEvaluationFeedbackAttributes> {
    public CreateDeploymentGateEvaluationFeedbackAttributesSerializer(
        Class<CreateDeploymentGateEvaluationFeedbackAttributes> t) {
      super(t);
    }

    public CreateDeploymentGateEvaluationFeedbackAttributesSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CreateDeploymentGateEvaluationFeedbackAttributes value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class CreateDeploymentGateEvaluationFeedbackAttributesDeserializer
      extends StdDeserializer<CreateDeploymentGateEvaluationFeedbackAttributes> {
    public CreateDeploymentGateEvaluationFeedbackAttributesDeserializer() {
      this(CreateDeploymentGateEvaluationFeedbackAttributes.class);
    }

    public CreateDeploymentGateEvaluationFeedbackAttributesDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public CreateDeploymentGateEvaluationFeedbackAttributes deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(Integer.class)
            || CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(Long.class)
            || CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(Float.class)
            || CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                Double.class)
            || CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                Boolean.class)
            || CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                            Integer.class)
                        || CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                            Float.class)
                        || CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes'",
            e);
      }

      // deserialize CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(Integer.class)
            || CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(Long.class)
            || CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(Float.class)
            || CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(Double.class)
            || CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                Boolean.class)
            || CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                            Integer.class)
                        || CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                            Float.class)
                        || CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                        Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class.equals(
                        String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes'",
            e);
      }

      CreateDeploymentGateEvaluationFeedbackAttributes ret =
          new CreateDeploymentGateEvaluationFeedbackAttributes();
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
    public CreateDeploymentGateEvaluationFeedbackAttributes getNullValue(
        DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "CreateDeploymentGateEvaluationFeedbackAttributes cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public CreateDeploymentGateEvaluationFeedbackAttributes() {
    super("oneOf", Boolean.FALSE);
  }

  public CreateDeploymentGateEvaluationFeedbackAttributes(
      CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public CreateDeploymentGateEvaluationFeedbackAttributes(
      CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes",
        new GenericType<CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes>() {});
    schemas.put(
        "CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes",
        new GenericType<CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes>() {});
    JSON.registerDescendants(
        CreateDeploymentGateEvaluationFeedbackAttributes.class,
        Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return CreateDeploymentGateEvaluationFeedbackAttributes.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes,
   * CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes.class,
        instance,
        new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be"
            + " CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes,"
            + " CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes");
  }

  /**
   * Get the actual instance, which can be the following:
   * CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes,
   * CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes
   *
   * @return The actual instance (CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes,
   *     CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes`. If
   * the actual instance is not `CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes`
   * @throws ClassCastException if the instance is not
   *     `CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes`
   */
  public CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes
      getCreateDeploymentGateEvaluationFeedbackWithVerdictAttributes() throws ClassCastException {
    return (CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes) super.getActualInstance();
  }

  /**
   * Get the actual instance of `CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes`. If the
   * actual instance is not `CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes`
   * @throws ClassCastException if the instance is not
   *     `CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes`
   */
  public CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes
      getCreateDeploymentGateEvaluationFeedbackWithLegacyAttributes() throws ClassCastException {
    return (CreateDeploymentGateEvaluationFeedbackWithLegacyAttributes) super.getActualInstance();
  }
}
