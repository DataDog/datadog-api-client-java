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
@JsonDeserialize(using = ConditionalFormats.ConditionalFormatsDeserializer.class)
@JsonSerialize(using = ConditionalFormats.ConditionalFormatsSerializer.class)
public class ConditionalFormats extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(ConditionalFormats.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ConditionalFormatsSerializer extends StdSerializer<ConditionalFormats> {
    public ConditionalFormatsSerializer(Class<ConditionalFormats> t) {
      super(t);
    }

    public ConditionalFormatsSerializer() {
      this(null);
    }

    @Override
    public void serialize(ConditionalFormats value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ConditionalFormatsDeserializer extends StdDeserializer<ConditionalFormats> {
    public ConditionalFormatsDeserializer() {
      this(ConditionalFormats.class);
    }

    public ConditionalFormatsDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ConditionalFormats deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      Object deserializedUnparsed = null;
      int matchUnparsed = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ThresholdFormattingRuleList
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ThresholdFormattingRuleList.class.equals(Integer.class)
            || ThresholdFormattingRuleList.class.equals(Long.class)
            || ThresholdFormattingRuleList.class.equals(Float.class)
            || ThresholdFormattingRuleList.class.equals(Double.class)
            || ThresholdFormattingRuleList.class.equals(Boolean.class)
            || ThresholdFormattingRuleList.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ThresholdFormattingRuleList.class.equals(Integer.class)
                        || ThresholdFormattingRuleList.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ThresholdFormattingRuleList.class.equals(Float.class)
                        || ThresholdFormattingRuleList.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ThresholdFormattingRuleList.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ThresholdFormattingRuleList.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ThresholdFormattingRuleList.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ThresholdFormattingRuleList) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ThresholdFormattingRuleList'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ThresholdFormattingRuleList'", e);
      }

      // deserialize RangeFormattingRuleList
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RangeFormattingRuleList.class.equals(Integer.class)
            || RangeFormattingRuleList.class.equals(Long.class)
            || RangeFormattingRuleList.class.equals(Float.class)
            || RangeFormattingRuleList.class.equals(Double.class)
            || RangeFormattingRuleList.class.equals(Boolean.class)
            || RangeFormattingRuleList.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RangeFormattingRuleList.class.equals(Integer.class)
                        || RangeFormattingRuleList.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RangeFormattingRuleList.class.equals(Float.class)
                        || RangeFormattingRuleList.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RangeFormattingRuleList.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RangeFormattingRuleList.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RangeFormattingRuleList.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RangeFormattingRuleList) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RangeFormattingRuleList'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RangeFormattingRuleList'", e);
      }

      ConditionalFormats ret = new ConditionalFormats();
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
    public ConditionalFormats getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "ConditionalFormats cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ConditionalFormats() {
    super("oneOf", Boolean.FALSE);
  }

  public ConditionalFormats(ThresholdFormattingRuleList o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ConditionalFormats(RangeFormattingRuleList o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("ThresholdFormattingRuleList", new GenericType<ThresholdFormattingRuleList>() {});
    schemas.put("RangeFormattingRuleList", new GenericType<RangeFormattingRuleList>() {});
    JSON.registerDescendants(ConditionalFormats.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ConditionalFormats.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ThresholdFormattingRuleList, RangeFormattingRuleList
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(ThresholdFormattingRuleList.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RangeFormattingRuleList.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ThresholdFormattingRuleList, RangeFormattingRuleList");
  }

  /**
   * Get the actual instance, which can be the following: ThresholdFormattingRuleList,
   * RangeFormattingRuleList
   *
   * @return The actual instance (ThresholdFormattingRuleList, RangeFormattingRuleList)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ThresholdFormattingRuleList`. If the actual instance is not
   * `ThresholdFormattingRuleList`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ThresholdFormattingRuleList`
   * @throws ClassCastException if the instance is not `ThresholdFormattingRuleList`
   */
  public ThresholdFormattingRuleList getThresholdFormattingRuleList() throws ClassCastException {
    return (ThresholdFormattingRuleList) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RangeFormattingRuleList`. If the actual instance is not
   * `RangeFormattingRuleList`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RangeFormattingRuleList`
   * @throws ClassCastException if the instance is not `RangeFormattingRuleList`
   */
  public RangeFormattingRuleList getRangeFormattingRuleList() throws ClassCastException {
    return (RangeFormattingRuleList) super.getActualInstance();
  }
}
