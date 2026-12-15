/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aiobservability.v2.model;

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
@JsonDeserialize(using = LLMObsPromptTemplate.LLMObsPromptTemplateDeserializer.class)
@JsonSerialize(using = LLMObsPromptTemplate.LLMObsPromptTemplateSerializer.class)
public class LLMObsPromptTemplate extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(LLMObsPromptTemplate.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class LLMObsPromptTemplateSerializer extends StdSerializer<LLMObsPromptTemplate> {
    public LLMObsPromptTemplateSerializer(Class<LLMObsPromptTemplate> t) {
      super(t);
    }

    public LLMObsPromptTemplateSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsPromptTemplate value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class LLMObsPromptTemplateDeserializer
      extends StdDeserializer<LLMObsPromptTemplate> {
    public LLMObsPromptTemplateDeserializer() {
      this(LLMObsPromptTemplate.class);
    }

    public LLMObsPromptTemplateDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public LLMObsPromptTemplate deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      Object deserializedUnparsed = null;
      int matchUnparsed = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize String
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (String.class.equals(Integer.class)
            || String.class.equals(Long.class)
            || String.class.equals(Float.class)
            || String.class.equals(Double.class)
            || String.class.equals(Boolean.class)
            || String.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((String.class.equals(Integer.class) || String.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((String.class.equals(Float.class) || String.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (String.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (String.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(String.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          deserialized = tmp;
          match++;

          log.log(Level.FINER, "Input data matches schema 'String'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'String'", e);
      }

      // deserialize LLMObsPromptChatTemplate
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LLMObsPromptChatTemplate.class.equals(Integer.class)
            || LLMObsPromptChatTemplate.class.equals(Long.class)
            || LLMObsPromptChatTemplate.class.equals(Float.class)
            || LLMObsPromptChatTemplate.class.equals(Double.class)
            || LLMObsPromptChatTemplate.class.equals(Boolean.class)
            || LLMObsPromptChatTemplate.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LLMObsPromptChatTemplate.class.equals(Integer.class)
                        || LLMObsPromptChatTemplate.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LLMObsPromptChatTemplate.class.equals(Float.class)
                        || LLMObsPromptChatTemplate.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LLMObsPromptChatTemplate.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LLMObsPromptChatTemplate.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(LLMObsPromptChatTemplate.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LLMObsPromptChatTemplate) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LLMObsPromptChatTemplate'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'LLMObsPromptChatTemplate'", e);
      }

      // deserialize LLMObsPromptAuthoringMessagesTemplate
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LLMObsPromptAuthoringMessagesTemplate.class.equals(Integer.class)
            || LLMObsPromptAuthoringMessagesTemplate.class.equals(Long.class)
            || LLMObsPromptAuthoringMessagesTemplate.class.equals(Float.class)
            || LLMObsPromptAuthoringMessagesTemplate.class.equals(Double.class)
            || LLMObsPromptAuthoringMessagesTemplate.class.equals(Boolean.class)
            || LLMObsPromptAuthoringMessagesTemplate.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LLMObsPromptAuthoringMessagesTemplate.class.equals(Integer.class)
                        || LLMObsPromptAuthoringMessagesTemplate.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LLMObsPromptAuthoringMessagesTemplate.class.equals(Float.class)
                        || LLMObsPromptAuthoringMessagesTemplate.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LLMObsPromptAuthoringMessagesTemplate.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LLMObsPromptAuthoringMessagesTemplate.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec()).readValueAs(LLMObsPromptAuthoringMessagesTemplate.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LLMObsPromptAuthoringMessagesTemplate) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LLMObsPromptAuthoringMessagesTemplate'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'LLMObsPromptAuthoringMessagesTemplate'",
            e);
      }

      LLMObsPromptTemplate ret = new LLMObsPromptTemplate();
      if (match == 1) {
        ret.setActualInstance(deserialized);
      } else if (match == 0 && matchUnparsed == 1) {
        ret.setActualInstance(deserializedUnparsed);
        ret.unparsed = true;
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
    public LLMObsPromptTemplate getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "LLMObsPromptTemplate cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public LLMObsPromptTemplate() {
    super("oneOf", Boolean.FALSE);
  }

  public LLMObsPromptTemplate(String o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public LLMObsPromptTemplate(LLMObsPromptChatTemplate o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public LLMObsPromptTemplate(LLMObsPromptAuthoringMessagesTemplate o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("String", new GenericType<String>() {});
    schemas.put("LLMObsPromptChatTemplate", new GenericType<LLMObsPromptChatTemplate>() {});
    schemas.put(
        "LLMObsPromptAuthoringMessagesTemplate",
        new GenericType<LLMObsPromptAuthoringMessagesTemplate>() {});
    JSON.registerDescendants(LLMObsPromptTemplate.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return LLMObsPromptTemplate.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: String, LLMObsPromptChatTemplate,
   * LLMObsPromptAuthoringMessagesTemplate
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(String.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(LLMObsPromptChatTemplate.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        LLMObsPromptAuthoringMessagesTemplate.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be String, LLMObsPromptChatTemplate,"
            + " LLMObsPromptAuthoringMessagesTemplate");
  }

  /**
   * Get the actual instance, which can be the following: String, LLMObsPromptChatTemplate,
   * LLMObsPromptAuthoringMessagesTemplate
   *
   * @return The actual instance (String, LLMObsPromptChatTemplate,
   *     LLMObsPromptAuthoringMessagesTemplate)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `String`. If the actual instance is not `String`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `String`
   * @throws ClassCastException if the instance is not `String`
   */
  public String getString() throws ClassCastException {
    return (String) super.getActualInstance();
  }

  /**
   * Get the actual instance of `LLMObsPromptChatTemplate`. If the actual instance is not
   * `LLMObsPromptChatTemplate`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `LLMObsPromptChatTemplate`
   * @throws ClassCastException if the instance is not `LLMObsPromptChatTemplate`
   */
  public LLMObsPromptChatTemplate getLLMObsPromptChatTemplate() throws ClassCastException {
    return (LLMObsPromptChatTemplate) super.getActualInstance();
  }

  /**
   * Get the actual instance of `LLMObsPromptAuthoringMessagesTemplate`. If the actual instance is
   * not `LLMObsPromptAuthoringMessagesTemplate`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `LLMObsPromptAuthoringMessagesTemplate`
   * @throws ClassCastException if the instance is not `LLMObsPromptAuthoringMessagesTemplate`
   */
  public LLMObsPromptAuthoringMessagesTemplate getLLMObsPromptAuthoringMessagesTemplate()
      throws ClassCastException {
    return (LLMObsPromptAuthoringMessagesTemplate) super.getActualInstance();
  }
}
