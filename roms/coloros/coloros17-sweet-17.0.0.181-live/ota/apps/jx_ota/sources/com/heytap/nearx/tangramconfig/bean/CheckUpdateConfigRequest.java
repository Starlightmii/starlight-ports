package com.heytap.nearx.tangramconfig.bean;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.WireField$Label;
import com.squareup.wire.d;
import com.squareup.wire.h;
import com.squareup.wire.i;
import com.squareup.wire.internal.a;
import com.squareup.wire.j;
import com.squareup.wire.m;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class CheckUpdateConfigRequest extends Message<CheckUpdateConfigRequest, Builder> {
    public static final String DEFAULT_PRODUCT_ID = "";
    public static final String DEFAULT_REQ_ID = "";
    private static final long serialVersionUID = 0;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> custom_params;

    @m(adapter = "com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigItem#ADAPTER", label = WireField$Label.REPEATED, tag = 1)
    public final List<CheckUpdateConfigItem> item;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String product_id;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer product_version;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String req_id;

    @m(adapter = "com.heytap.nearx.tangramconfig.bean.SystemCondition#ADAPTER", tag = 3)
    public final SystemCondition system_condition;
    public static final h ADAPTER = new ProtoAdapter_CheckUpdateConfigRequest();
    public static final Integer DEFAULT_PRODUCT_VERSION = 0;

    public static final class Builder extends d {
        public String product_id;
        public Integer product_version;
        public String req_id;
        public SystemCondition system_condition;
        public List<CheckUpdateConfigItem> item = a.e();
        public Map<String, String> custom_params = new LinkedHashMap();

        public Builder custom_params(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("map == null");
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null) {
                    throw new NullPointerException("map.containsKey(null)");
                }
                if (entry.getValue() == null) {
                    throw new NullPointerException("Value for key " + ((Object) entry.getKey()) + " is null");
                }
            }
            this.custom_params = map;
            return this;
        }

        public Builder item(List<CheckUpdateConfigItem> list) {
            a.a(list);
            this.item = list;
            return this;
        }

        public Builder product_id(String str) {
            this.product_id = str;
            return this;
        }

        public Builder product_version(Integer num) {
            this.product_version = num;
            return this;
        }

        public Builder req_id(String str) {
            this.req_id = str;
            return this;
        }

        public Builder system_condition(SystemCondition systemCondition) {
            this.system_condition = systemCondition;
            return this;
        }

        @Override // com.squareup.wire.d
        public CheckUpdateConfigRequest build() {
            return new CheckUpdateConfigRequest(this.item, this.product_id, this.system_condition, this.custom_params, this.req_id, this.product_version, buildUnknownFields());
        }
    }

    public static final class ProtoAdapter_CheckUpdateConfigRequest extends h {
        private final h custom_params;

        public ProtoAdapter_CheckUpdateConfigRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckUpdateConfigRequest.class);
            h hVar = h.STRING;
            this.custom_params = h.newMapAdapter(hVar, hVar);
        }

        @Override // com.squareup.wire.h
        public CheckUpdateConfigRequest decode(i iVar) throws IOException {
            Builder builder = new Builder();
            long jC = iVar.c();
            while (true) {
                int iF = iVar.f();
                if (iF == -1) {
                    iVar.d(jC);
                    return builder.build();
                }
                switch (iF) {
                    case 1:
                        builder.item.add((CheckUpdateConfigItem) CheckUpdateConfigItem.ADAPTER.decode(iVar));
                        break;
                    case 2:
                        builder.product_id((String) h.STRING.decode(iVar));
                        break;
                    case 3:
                        builder.system_condition((SystemCondition) SystemCondition.ADAPTER.decode(iVar));
                        break;
                    case 4:
                        builder.custom_params.putAll((Map) this.custom_params.decode(iVar));
                        break;
                    case 5:
                        builder.req_id((String) h.STRING.decode(iVar));
                        break;
                    case 6:
                        builder.product_version((Integer) h.INT32.decode(iVar));
                        break;
                    default:
                        FieldEncoding fieldEncoding = iVar.f8472h;
                        builder.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                        break;
                }
            }
        }

        @Override // com.squareup.wire.h
        public void encode(j jVar, CheckUpdateConfigRequest checkUpdateConfigRequest) throws IOException {
            CheckUpdateConfigItem.ADAPTER.asRepeated().encodeWithTag(jVar, 1, checkUpdateConfigRequest.item);
            String str = checkUpdateConfigRequest.product_id;
            if (str != null) {
                h.STRING.encodeWithTag(jVar, 2, str);
            }
            SystemCondition systemCondition = checkUpdateConfigRequest.system_condition;
            if (systemCondition != null) {
                SystemCondition.ADAPTER.encodeWithTag(jVar, 3, systemCondition);
            }
            this.custom_params.encodeWithTag(jVar, 4, checkUpdateConfigRequest.custom_params);
            String str2 = checkUpdateConfigRequest.req_id;
            if (str2 != null) {
                h.STRING.encodeWithTag(jVar, 5, str2);
            }
            Integer num = checkUpdateConfigRequest.product_version;
            if (num != null) {
                h.INT32.encodeWithTag(jVar, 6, num);
            }
            jVar.c(checkUpdateConfigRequest.unknownFields());
        }

        @Override // com.squareup.wire.h
        public int encodedSize(CheckUpdateConfigRequest checkUpdateConfigRequest) {
            int iEncodedSizeWithTag = CheckUpdateConfigItem.ADAPTER.asRepeated().encodedSizeWithTag(1, checkUpdateConfigRequest.item);
            String str = checkUpdateConfigRequest.product_id;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + (str != null ? h.STRING.encodedSizeWithTag(2, str) : 0);
            SystemCondition systemCondition = checkUpdateConfigRequest.system_condition;
            int iEncodedSizeWithTag3 = this.custom_params.encodedSizeWithTag(4, checkUpdateConfigRequest.custom_params) + iEncodedSizeWithTag2 + (systemCondition != null ? SystemCondition.ADAPTER.encodedSizeWithTag(3, systemCondition) : 0);
            String str2 = checkUpdateConfigRequest.req_id;
            int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + (str2 != null ? h.STRING.encodedSizeWithTag(5, str2) : 0);
            Integer num = checkUpdateConfigRequest.product_version;
            return checkUpdateConfigRequest.unknownFields().size() + iEncodedSizeWithTag4 + (num != null ? h.INT32.encodedSizeWithTag(6, num) : 0);
        }

        @Override // com.squareup.wire.h
        public CheckUpdateConfigRequest redact(CheckUpdateConfigRequest checkUpdateConfigRequest) {
            Builder builderNewBuilder = checkUpdateConfigRequest.newBuilder();
            a.f(builderNewBuilder.item, CheckUpdateConfigItem.ADAPTER);
            SystemCondition systemCondition = builderNewBuilder.system_condition;
            if (systemCondition != null) {
                builderNewBuilder.system_condition = (SystemCondition) SystemCondition.ADAPTER.redact(systemCondition);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }
    }

    public CheckUpdateConfigRequest(List<CheckUpdateConfigItem> list, String str, SystemCondition systemCondition, Map<String, String> map, String str2, Integer num) {
        this(list, str, systemCondition, map, str2, num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckUpdateConfigRequest)) {
            return false;
        }
        CheckUpdateConfigRequest checkUpdateConfigRequest = (CheckUpdateConfigRequest) obj;
        return unknownFields().equals(checkUpdateConfigRequest.unknownFields()) && this.item.equals(checkUpdateConfigRequest.item) && a.c(this.product_id, checkUpdateConfigRequest.product_id) && a.c(this.system_condition, checkUpdateConfigRequest.system_condition) && this.custom_params.equals(checkUpdateConfigRequest.custom_params) && a.c(this.req_id, checkUpdateConfigRequest.req_id) && a.c(this.product_version, checkUpdateConfigRequest.product_version);
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (this.item.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        String str = this.product_id;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        SystemCondition systemCondition = this.system_condition;
        int iHashCode3 = (this.custom_params.hashCode() + ((iHashCode2 + (systemCondition != null ? systemCondition.hashCode() : 0)) * 37)) * 37;
        String str2 = this.req_id;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 37;
        Integer num = this.product_version;
        int iHashCode5 = iHashCode4 + (num != null ? num.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.item.isEmpty()) {
            sb2.append(", item=");
            sb2.append(this.item);
        }
        if (this.product_id != null) {
            sb2.append(", product_id=");
            sb2.append(this.product_id);
        }
        if (this.system_condition != null) {
            sb2.append(", system_condition=");
            sb2.append(this.system_condition);
        }
        if (!this.custom_params.isEmpty()) {
            sb2.append(", custom_params=");
            sb2.append(this.custom_params);
        }
        if (this.req_id != null) {
            sb2.append(", req_id=");
            sb2.append(this.req_id);
        }
        if (this.product_version != null) {
            sb2.append(", product_version=");
            sb2.append(this.product_version);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "CheckUpdateConfigRequest{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public CheckUpdateConfigRequest(List<CheckUpdateConfigItem> list, String str, SystemCondition systemCondition, Map<String, String> map, String str2, Integer num, ByteString byteString) {
        Map<String, String> mapUnmodifiableMap;
        super(ADAPTER, byteString);
        this.item = a.d("item", list);
        this.product_id = str;
        this.system_condition = systemCondition;
        if (map == null) {
            throw new NullPointerException("custom_params == null");
        }
        if (map.isEmpty()) {
            mapUnmodifiableMap = Collections.emptyMap();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            if (linkedHashMap.containsKey(null)) {
                throw new IllegalArgumentException("custom_params.containsKey(null)");
            }
            if (linkedHashMap.containsValue(null)) {
                throw new IllegalArgumentException("custom_params.containsValue(null)");
            }
            mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        }
        this.custom_params = mapUnmodifiableMap;
        this.req_id = str2;
        this.product_version = num;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.item = a.b("item", this.item);
        builder.product_id = this.product_id;
        builder.system_condition = this.system_condition;
        Map<String, String> map = this.custom_params;
        if (map == null) {
            throw new NullPointerException("custom_params == null");
        }
        builder.custom_params = new LinkedHashMap(map);
        builder.req_id = this.req_id;
        builder.product_version = this.product_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
