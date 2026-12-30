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
    using = CampaignResponseIncludedItem.CampaignResponseIncludedItemDeserializer.class)
@JsonSerialize(using = CampaignResponseIncludedItem.CampaignResponseIncludedItemSerializer.class)
public class CampaignResponseIncludedItem extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(CampaignResponseIncludedItem.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class CampaignResponseIncludedItemSerializer
      extends StdSerializer<CampaignResponseIncludedItem> {
    public CampaignResponseIncludedItemSerializer(Class<CampaignResponseIncludedItem> t) {
      super(t);
    }

    public CampaignResponseIncludedItemSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CampaignResponseIncludedItem value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class CampaignResponseIncludedItemDeserializer
      extends StdDeserializer<CampaignResponseIncludedItem> {
    public CampaignResponseIncludedItemDeserializer() {
      this(CampaignResponseIncludedItem.class);
    }

    public CampaignResponseIncludedItemDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public CampaignResponseIncludedItem deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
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

      // deserialize CampaignIncludedScore
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CampaignIncludedScore.class.equals(Integer.class)
            || CampaignIncludedScore.class.equals(Long.class)
            || CampaignIncludedScore.class.equals(Float.class)
            || CampaignIncludedScore.class.equals(Double.class)
            || CampaignIncludedScore.class.equals(Boolean.class)
            || CampaignIncludedScore.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CampaignIncludedScore.class.equals(Integer.class)
                        || CampaignIncludedScore.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CampaignIncludedScore.class.equals(Float.class)
                        || CampaignIncludedScore.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CampaignIncludedScore.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CampaignIncludedScore.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(CampaignIncludedScore.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CampaignIncludedScore) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'CampaignIncludedScore'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'CampaignIncludedScore'", e);
      }

      CampaignResponseIncludedItem ret = new CampaignResponseIncludedItem();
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
    public CampaignResponseIncludedItem getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "CampaignResponseIncludedItem cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public CampaignResponseIncludedItem() {
    super("oneOf", Boolean.FALSE);
  }

  public CampaignResponseIncludedItem(ScorecardIncludedPolicyScope o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public CampaignResponseIncludedItem(CampaignIncludedScore o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("ScorecardIncludedPolicyScope", new GenericType<ScorecardIncludedPolicyScope>() {});
    schemas.put("CampaignIncludedScore", new GenericType<CampaignIncludedScore>() {});
    JSON.registerDescendants(
        CampaignResponseIncludedItem.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return CampaignResponseIncludedItem.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ScorecardIncludedPolicyScope, CampaignIncludedScore
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(ScorecardIncludedPolicyScope.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(CampaignIncludedScore.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ScorecardIncludedPolicyScope, CampaignIncludedScore");
  }

  /**
   * Get the actual instance, which can be the following: ScorecardIncludedPolicyScope,
   * CampaignIncludedScore
   *
   * @return The actual instance (ScorecardIncludedPolicyScope, CampaignIncludedScore)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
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
   * Get the actual instance of `CampaignIncludedScore`. If the actual instance is not
   * `CampaignIncludedScore`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `CampaignIncludedScore`
   * @throws ClassCastException if the instance is not `CampaignIncludedScore`
   */
  public CampaignIncludedScore getCampaignIncludedScore() throws ClassCastException {
    return (CampaignIncludedScore) super.getActualInstance();
  }
}
