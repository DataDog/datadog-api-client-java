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
@JsonDeserialize(using = TextMatch.TextMatchDeserializer.class)
@JsonSerialize(using = TextMatch.TextMatchSerializer.class)
public class TextMatch extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(TextMatch.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class TextMatchSerializer extends StdSerializer<TextMatch> {
    public TextMatchSerializer(Class<TextMatch> t) {
      super(t);
    }

    public TextMatchSerializer() {
      this(null);
    }

    @Override
    public void serialize(TextMatch value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class TextMatchDeserializer extends StdDeserializer<TextMatch> {
    public TextMatchDeserializer() {
      this(TextMatch.class);
    }

    public TextMatchDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public TextMatch deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize TextMatchIs
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextMatchIs.class.equals(Integer.class)
            || TextMatchIs.class.equals(Long.class)
            || TextMatchIs.class.equals(Float.class)
            || TextMatchIs.class.equals(Double.class)
            || TextMatchIs.class.equals(Boolean.class)
            || TextMatchIs.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextMatchIs.class.equals(Integer.class) || TextMatchIs.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextMatchIs.class.equals(Float.class) || TextMatchIs.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextMatchIs.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextMatchIs.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextMatchIs.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextMatchIs) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextMatchIs'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextMatchIs'", e);
      }

      // deserialize TextMatchIsNot
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextMatchIsNot.class.equals(Integer.class)
            || TextMatchIsNot.class.equals(Long.class)
            || TextMatchIsNot.class.equals(Float.class)
            || TextMatchIsNot.class.equals(Double.class)
            || TextMatchIsNot.class.equals(Boolean.class)
            || TextMatchIsNot.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextMatchIsNot.class.equals(Integer.class)
                        || TextMatchIsNot.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextMatchIsNot.class.equals(Float.class)
                        || TextMatchIsNot.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextMatchIsNot.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextMatchIsNot.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextMatchIsNot.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextMatchIsNot) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextMatchIsNot'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextMatchIsNot'", e);
      }

      // deserialize TextMatchContains
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextMatchContains.class.equals(Integer.class)
            || TextMatchContains.class.equals(Long.class)
            || TextMatchContains.class.equals(Float.class)
            || TextMatchContains.class.equals(Double.class)
            || TextMatchContains.class.equals(Boolean.class)
            || TextMatchContains.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextMatchContains.class.equals(Integer.class)
                        || TextMatchContains.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextMatchContains.class.equals(Float.class)
                        || TextMatchContains.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextMatchContains.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextMatchContains.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextMatchContains.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextMatchContains) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextMatchContains'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextMatchContains'", e);
      }

      // deserialize TextMatchDoesNotContain
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextMatchDoesNotContain.class.equals(Integer.class)
            || TextMatchDoesNotContain.class.equals(Long.class)
            || TextMatchDoesNotContain.class.equals(Float.class)
            || TextMatchDoesNotContain.class.equals(Double.class)
            || TextMatchDoesNotContain.class.equals(Boolean.class)
            || TextMatchDoesNotContain.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextMatchDoesNotContain.class.equals(Integer.class)
                        || TextMatchDoesNotContain.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextMatchDoesNotContain.class.equals(Float.class)
                        || TextMatchDoesNotContain.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextMatchDoesNotContain.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextMatchDoesNotContain.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextMatchDoesNotContain.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextMatchDoesNotContain) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextMatchDoesNotContain'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextMatchDoesNotContain'", e);
      }

      // deserialize TextMatchStartsWith
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextMatchStartsWith.class.equals(Integer.class)
            || TextMatchStartsWith.class.equals(Long.class)
            || TextMatchStartsWith.class.equals(Float.class)
            || TextMatchStartsWith.class.equals(Double.class)
            || TextMatchStartsWith.class.equals(Boolean.class)
            || TextMatchStartsWith.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextMatchStartsWith.class.equals(Integer.class)
                        || TextMatchStartsWith.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextMatchStartsWith.class.equals(Float.class)
                        || TextMatchStartsWith.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextMatchStartsWith.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextMatchStartsWith.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextMatchStartsWith.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextMatchStartsWith) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextMatchStartsWith'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextMatchStartsWith'", e);
      }

      // deserialize TextMatchEndsWith
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (TextMatchEndsWith.class.equals(Integer.class)
            || TextMatchEndsWith.class.equals(Long.class)
            || TextMatchEndsWith.class.equals(Float.class)
            || TextMatchEndsWith.class.equals(Double.class)
            || TextMatchEndsWith.class.equals(Boolean.class)
            || TextMatchEndsWith.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((TextMatchEndsWith.class.equals(Integer.class)
                        || TextMatchEndsWith.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((TextMatchEndsWith.class.equals(Float.class)
                        || TextMatchEndsWith.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (TextMatchEndsWith.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (TextMatchEndsWith.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(TextMatchEndsWith.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((TextMatchEndsWith) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'TextMatchEndsWith'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'TextMatchEndsWith'", e);
      }

      TextMatch ret = new TextMatch();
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
    public TextMatch getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "TextMatch cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public TextMatch() {
    super("oneOf", Boolean.FALSE);
  }

  public TextMatch(TextMatchIs o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TextMatch(TextMatchIsNot o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TextMatch(TextMatchContains o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TextMatch(TextMatchDoesNotContain o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TextMatch(TextMatchStartsWith o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TextMatch(TextMatchEndsWith o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("TextMatchIs", new GenericType<TextMatchIs>() {});
    schemas.put("TextMatchIsNot", new GenericType<TextMatchIsNot>() {});
    schemas.put("TextMatchContains", new GenericType<TextMatchContains>() {});
    schemas.put("TextMatchDoesNotContain", new GenericType<TextMatchDoesNotContain>() {});
    schemas.put("TextMatchStartsWith", new GenericType<TextMatchStartsWith>() {});
    schemas.put("TextMatchEndsWith", new GenericType<TextMatchEndsWith>() {});
    JSON.registerDescendants(TextMatch.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return TextMatch.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: TextMatchIs, TextMatchIsNot, TextMatchContains,
   * TextMatchDoesNotContain, TextMatchStartsWith, TextMatchEndsWith
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(TextMatchIs.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TextMatchIsNot.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TextMatchContains.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TextMatchDoesNotContain.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TextMatchStartsWith.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(TextMatchEndsWith.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be TextMatchIs, TextMatchIsNot, TextMatchContains,"
            + " TextMatchDoesNotContain, TextMatchStartsWith, TextMatchEndsWith");
  }

  /**
   * Get the actual instance, which can be the following: TextMatchIs, TextMatchIsNot,
   * TextMatchContains, TextMatchDoesNotContain, TextMatchStartsWith, TextMatchEndsWith
   *
   * @return The actual instance (TextMatchIs, TextMatchIsNot, TextMatchContains,
   *     TextMatchDoesNotContain, TextMatchStartsWith, TextMatchEndsWith)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextMatchIs`. If the actual instance is not `TextMatchIs`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `TextMatchIs`
   * @throws ClassCastException if the instance is not `TextMatchIs`
   */
  public TextMatchIs getTextMatchIs() throws ClassCastException {
    return (TextMatchIs) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextMatchIsNot`. If the actual instance is not `TextMatchIsNot`,
   * the ClassCastException will be thrown.
   *
   * @return The actual instance of `TextMatchIsNot`
   * @throws ClassCastException if the instance is not `TextMatchIsNot`
   */
  public TextMatchIsNot getTextMatchIsNot() throws ClassCastException {
    return (TextMatchIsNot) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextMatchContains`. If the actual instance is not
   * `TextMatchContains`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TextMatchContains`
   * @throws ClassCastException if the instance is not `TextMatchContains`
   */
  public TextMatchContains getTextMatchContains() throws ClassCastException {
    return (TextMatchContains) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextMatchDoesNotContain`. If the actual instance is not
   * `TextMatchDoesNotContain`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TextMatchDoesNotContain`
   * @throws ClassCastException if the instance is not `TextMatchDoesNotContain`
   */
  public TextMatchDoesNotContain getTextMatchDoesNotContain() throws ClassCastException {
    return (TextMatchDoesNotContain) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextMatchStartsWith`. If the actual instance is not
   * `TextMatchStartsWith`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TextMatchStartsWith`
   * @throws ClassCastException if the instance is not `TextMatchStartsWith`
   */
  public TextMatchStartsWith getTextMatchStartsWith() throws ClassCastException {
    return (TextMatchStartsWith) super.getActualInstance();
  }

  /**
   * Get the actual instance of `TextMatchEndsWith`. If the actual instance is not
   * `TextMatchEndsWith`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `TextMatchEndsWith`
   * @throws ClassCastException if the instance is not `TextMatchEndsWith`
   */
  public TextMatchEndsWith getTextMatchEndsWith() throws ClassCastException {
    return (TextMatchEndsWith) super.getActualInstance();
  }
}
