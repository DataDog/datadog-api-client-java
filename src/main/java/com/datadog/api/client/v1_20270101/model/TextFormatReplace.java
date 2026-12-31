/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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
@JsonDeserialize(using = TextFormatReplace.TextFormatReplaceDeserializer.class)
@JsonSerialize(using = TextFormatReplace.TextFormatReplaceSerializer.class)
public class TextFormatReplace extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(TextFormatReplace.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class TextFormatReplaceSerializer extends StdSerializer<TextFormatReplace> {
    public TextFormatReplaceSerializer(Class<TextFormatReplace> t) {
      super(t);
    }

    public TextFormatReplaceSerializer() {
      this(null);
    }

    @Override
    public void serialize(TextFormatReplace value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class TextFormatReplaceDeserializer extends StdDeserializer<TextFormatReplace> {
    public TextFormatReplaceDeserializer() {
      this(TextFormatReplace.class);
    }

    public TextFormatReplaceDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public TextFormatReplace deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize TextFormatReplaceSubstring
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextFormatReplaceSubstring.class.equals(Integer.class)
            || TextFormatReplaceSubstring.class.equals(Long.class)
            || TextFormatReplaceSubstring.class.equals(Float.class)
            || TextFormatReplaceSubstring.class.equals(Double.class)
            || TextFormatReplaceSubstring.class.equals(Boolean.class)
            || TextFormatReplaceSubstring.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextFormatReplaceSubstring.class.equals(Integer.class)
                        || TextFormatReplaceSubstring.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextFormatReplaceSubstring.class.equals(Float.class)
                        || TextFormatReplaceSubstring.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextFormatReplaceSubstring.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextFormatReplaceSubstring.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextFormatReplaceSubstring.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextFormatReplaceSubstring) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextFormatReplaceSubstring'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextFormatReplaceSubstring'", e);
      }

      // deserialize TextFormatReplaceAll
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextFormatReplaceAll.class.equals(Integer.class)
            || TextFormatReplaceAll.class.equals(Long.class)
            || TextFormatReplaceAll.class.equals(Float.class)
            || TextFormatReplaceAll.class.equals(Double.class)
            || TextFormatReplaceAll.class.equals(Boolean.class)
            || TextFormatReplaceAll.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextFormatReplaceAll.class.equals(Integer.class)
                        || TextFormatReplaceAll.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextFormatReplaceAll.class.equals(Float.class)
                        || TextFormatReplaceAll.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextFormatReplaceAll.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextFormatReplaceAll.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextFormatReplaceAll.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextFormatReplaceAll) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextFormatReplaceAll'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextFormatReplaceAll'", e);
      }

      TextFormatReplace ret = new TextFormatReplace();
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
    public TextFormatReplace getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "TextFormatReplace cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public TextFormatReplace() {
    super("oneOf", Boolean.FALSE);
  }

  public TextFormatReplace(TextFormatReplaceSubstring o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TextFormatReplace(TextFormatReplaceAll o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("TextFormatReplaceSubstring", new GenericType<TextFormatReplaceSubstring>() {});
    schemas.put("TextFormatReplaceAll", new GenericType<TextFormatReplaceAll>() {});
    JSON.registerDescendants(TextFormatReplace.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return TextFormatReplace.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: TextFormatReplaceSubstring, TextFormatReplaceAll
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(TextFormatReplaceSubstring.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TextFormatReplaceAll.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be TextFormatReplaceSubstring, TextFormatReplaceAll");
  }

  /**
   * Get the actual instance, which can be the following: TextFormatReplaceSubstring,
   * TextFormatReplaceAll
   *
   * @return The actual instance (TextFormatReplaceSubstring, TextFormatReplaceAll)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextFormatReplaceSubstring`. If the actual instance is not
   * `TextFormatReplaceSubstring`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TextFormatReplaceSubstring`
   * @throws ClassCastException if the instance is not `TextFormatReplaceSubstring`
   */
  public TextFormatReplaceSubstring getTextFormatReplaceSubstring() throws ClassCastException {
    return (TextFormatReplaceSubstring) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextFormatReplaceAll`. If the actual instance is not
   * `TextFormatReplaceAll`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TextFormatReplaceAll`
   * @throws ClassCastException if the instance is not `TextFormatReplaceAll`
   */
  public TextFormatReplaceAll getTextFormatReplaceAll() throws ClassCastException {
    return (TextFormatReplaceAll) super.getActualInstance();
  }
}
