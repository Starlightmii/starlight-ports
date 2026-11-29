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
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class CheckUpdateConfigResponse extends Message<CheckUpdateConfigResponse, Builder> {
    public static final String DEFAULT_PRODUCT_ID = "";
    public static final String DEFAULT_REQ_ID = "";
    private static final long serialVersionUID = 0;

    @m(adapter = "com.heytap.nearx.tangramconfig.bean.UpdateConfigItem#ADAPTER", label = WireField$Label.REPEATED, tag = 4)
    public final List<UpdateConfigItem> item;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String product_id;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer product_version;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String req_id;
    public static final h ADAPTER = new ProtoAdapter_CheckUpdateConfigResponse();
    public static final Integer DEFAULT_PRODUCT_VERSION = 0;

    public static final class Builder extends d {
        public List<UpdateConfigItem> item = a.e();
        public String product_id;
        public Integer product_version;
        public String req_id;

        public Builder item(List<UpdateConfigItem> list) {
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

        @Override // com.squareup.wire.d
        public CheckUpdateConfigResponse build() {
            return new CheckUpdateConfigResponse(this.product_id, this.product_version, this.req_id, this.item, buildUnknownFields());
        }
    }

    public static final class ProtoAdapter_CheckUpdateConfigResponse extends h {
        public ProtoAdapter_CheckUpdateConfigResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckUpdateConfigResponse.class);
        }

        @Override // com.squareup.wire.h
        public CheckUpdateConfigResponse decode(i iVar) throws IOException {
            Builder builder = new Builder();
            long jC = iVar.c();
            while (true) {
                int iF = iVar.f();
                if (iF == -1) {
                    iVar.d(jC);
                    return builder.build();
                }
                if (iF == 1) {
                    builder.product_id((String) h.STRING.decode(iVar));
                } else if (iF == 2) {
                    builder.product_version((Integer) h.INT32.decode(iVar));
                } else if (iF == 3) {
                    builder.req_id((String) h.STRING.decode(iVar));
                } else if (iF != 4) {
                    FieldEncoding fieldEncoding = iVar.f8472h;
                    builder.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                } else {
                    builder.item.add((UpdateConfigItem) UpdateConfigItem.ADAPTER.decode(iVar));
                }
            }
        }

        @Override // com.squareup.wire.h
        public void encode(j jVar, CheckUpdateConfigResponse checkUpdateConfigResponse) throws IOException {
            String str = checkUpdateConfigResponse.product_id;
            if (str != null) {
                h.STRING.encodeWithTag(jVar, 1, str);
            }
            Integer num = checkUpdateConfigResponse.product_version;
            if (num != null) {
                h.INT32.encodeWithTag(jVar, 2, num);
            }
            String str2 = checkUpdateConfigResponse.req_id;
            if (str2 != null) {
                h.STRING.encodeWithTag(jVar, 3, str2);
            }
            UpdateConfigItem.ADAPTER.asRepeated().encodeWithTag(jVar, 4, checkUpdateConfigResponse.item);
            jVar.c(checkUpdateConfigResponse.unknownFields());
        }

        @Override // com.squareup.wire.h
        public int encodedSize(CheckUpdateConfigResponse checkUpdateConfigResponse) {
            String str = checkUpdateConfigResponse.product_id;
            int iEncodedSizeWithTag = str != null ? h.STRING.encodedSizeWithTag(1, str) : 0;
            Integer num = checkUpdateConfigResponse.product_version;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + (num != null ? h.INT32.encodedSizeWithTag(2, num) : 0);
            String str2 = checkUpdateConfigResponse.req_id;
            return checkUpdateConfigResponse.unknownFields().size() + UpdateConfigItem.ADAPTER.asRepeated().encodedSizeWithTag(4, checkUpdateConfigResponse.item) + iEncodedSizeWithTag2 + (str2 != null ? h.STRING.encodedSizeWithTag(3, str2) : 0);
        }

        @Override // com.squareup.wire.h
        public CheckUpdateConfigResponse redact(CheckUpdateConfigResponse checkUpdateConfigResponse) {
            Builder builderNewBuilder = checkUpdateConfigResponse.newBuilder();
            a.f(builderNewBuilder.item, UpdateConfigItem.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }
    }

    public CheckUpdateConfigResponse(String str, Integer num, String str2, List<UpdateConfigItem> list) {
        this(str, num, str2, list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckUpdateConfigResponse)) {
            return false;
        }
        CheckUpdateConfigResponse checkUpdateConfigResponse = (CheckUpdateConfigResponse) obj;
        return unknownFields().equals(checkUpdateConfigResponse.unknownFields()) && a.c(this.product_id, checkUpdateConfigResponse.product_id) && a.c(this.product_version, checkUpdateConfigResponse.product_version) && a.c(this.req_id, checkUpdateConfigResponse.req_id) && this.item.equals(checkUpdateConfigResponse.item);
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.product_id;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Integer num = this.product_version;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 37;
        String str2 = this.req_id;
        int iHashCode4 = ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 37) + this.item.hashCode();
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.product_id != null) {
            sb2.append(", product_id=");
            sb2.append(this.product_id);
        }
        if (this.product_version != null) {
            sb2.append(", product_version=");
            sb2.append(this.product_version);
        }
        if (this.req_id != null) {
            sb2.append(", req_id=");
            sb2.append(this.req_id);
        }
        if (!this.item.isEmpty()) {
            sb2.append(", item=");
            sb2.append(this.item);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "CheckUpdateConfigResponse{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public CheckUpdateConfigResponse(String str, Integer num, String str2, List<UpdateConfigItem> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.product_id = str;
        this.product_version = num;
        this.req_id = str2;
        this.item = a.d("item", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.product_id = this.product_id;
        builder.product_version = this.product_version;
        builder.req_id = this.req_id;
        builder.item = a.b("item", this.item);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
