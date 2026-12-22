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
        OpenAIComplianceIntegrationAccountAuthenticationUpdate
            .OpenAIComplianceIntegrationAccountAuthenticationUpdateDeserializer.class)
@JsonSerialize(
    using =
        OpenAIComplianceIntegrationAccountAuthenticationUpdate
            .OpenAIComplianceIntegrationAccountAuthenticationUpdateSerializer.class)
public class OpenAIComplianceIntegrationAccountAuthenticationUpdate extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(OpenAIComplianceIntegrationAccountAuthenticationUpdate.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class OpenAIComplianceIntegrationAccountAuthenticationUpdateSerializer
      extends StdSerializer<OpenAIComplianceIntegrationAccountAuthenticationUpdate> {
    public OpenAIComplianceIntegrationAccountAuthenticationUpdateSerializer(
        Class<OpenAIComplianceIntegrationAccountAuthenticationUpdate> t) {
      super(t);
    }

    public OpenAIComplianceIntegrationAccountAuthenticationUpdateSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        OpenAIComplianceIntegrationAccountAuthenticationUpdate value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class OpenAIComplianceIntegrationAccountAuthenticationUpdateDeserializer
      extends StdDeserializer<OpenAIComplianceIntegrationAccountAuthenticationUpdate> {
    public OpenAIComplianceIntegrationAccountAuthenticationUpdateDeserializer() {
      this(OpenAIComplianceIntegrationAccountAuthenticationUpdate.class);
    }

    public OpenAIComplianceIntegrationAccountAuthenticationUpdateDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public OpenAIComplianceIntegrationAccountAuthenticationUpdate deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(Integer.class)
            || OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(Long.class)
            || OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(Float.class)
            || OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(Double.class)
            || OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(Boolean.class)
            || OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(
                            Integer.class)
                        || OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(
                            Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(Float.class)
                        || OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema"
                  + " 'OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema"
                + " 'OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate'",
            e);
      }

      OpenAIComplianceIntegrationAccountAuthenticationUpdate ret =
          new OpenAIComplianceIntegrationAccountAuthenticationUpdate();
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
    public OpenAIComplianceIntegrationAccountAuthenticationUpdate getNullValue(
        DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(),
          "OpenAIComplianceIntegrationAccountAuthenticationUpdate cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public OpenAIComplianceIntegrationAccountAuthenticationUpdate() {
    super("oneOf", Boolean.FALSE);
  }

  public OpenAIComplianceIntegrationAccountAuthenticationUpdate(
      OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate",
        new GenericType<OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate>() {});
    JSON.registerDescendants(
        OpenAIComplianceIntegrationAccountAuthenticationUpdate.class,
        Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return OpenAIComplianceIntegrationAccountAuthenticationUpdate.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate.class,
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
        "Invalid instance type. Must be OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate");
  }

  /**
   * Get the actual instance, which can be the following:
   * OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate
   *
   * @return The actual instance (OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate`. If the
   * actual instance is not `OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate`
   * @throws ClassCastException if the instance is not
   *     `OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate`
   */
  public OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate
      getOpenAIComplianceIntegrationAccountBearerTokenAuthUpdate() throws ClassCastException {
    return (OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate) super.getActualInstance();
  }
}
