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
public final class BatchCheckUpdateConfigResponse extends Message<BatchCheckUpdateConfigResponse, Builder> {
    public static final h ADAPTER = new ProtoAdapter_BatchCheckUpdateConfigResponse();
    public static final Integer DEFAULT_ERROR_CODE = 0;
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_REQ_ID = "";
    private static final long serialVersionUID = 0;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer error_code;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String msg;

    @m(adapter = "com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigResponse#ADAPTER", label = WireField$Label.REPEATED, tag = 5)
    public final List<CheckUpdateConfigResponse> product;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String req_id;

    public static final class Builder extends d {
        public Integer error_code;
        public String msg;
        public List<CheckUpdateConfigResponse> product = a.e();
        public String req_id;

        public Builder error_code(Integer num) {
            this.error_code = num;
            return this;
        }

        public Builder msg(String str) {
            this.msg = str;
            return this;
        }

        public Builder product(List<CheckUpdateConfigResponse> list) {
            a.a(list);
            this.product = list;
            return this;
        }

        public Builder req_id(String str) {
            this.req_id = str;
            return this;
        }

        @Override // com.squareup.wire.d
        public BatchCheckUpdateConfigResponse build() {
            return new BatchCheckUpdateConfigResponse(this.error_code, this.msg, this.req_id, this.product, buildUnknownFields());
        }
    }

    public static final class ProtoAdapter_BatchCheckUpdateConfigResponse extends h {
        public ProtoAdapter_BatchCheckUpdateConfigResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchCheckUpdateConfigResponse.class);
        }

        @Override // com.squareup.wire.h
        public BatchCheckUpdateConfigResponse decode(i iVar) throws IOException {
            Builder builder = new Builder();
            long jC = iVar.c();
            while (true) {
                int iF = iVar.f();
                if (iF == -1) {
                    iVar.d(jC);
                    return builder.build();
                }
                if (iF == 1) {
                    builder.error_code((Integer) h.INT32.decode(iVar));
                } else if (iF == 2) {
                    builder.msg((String) h.STRING.decode(iVar));
                } else if (iF == 3) {
                    builder.req_id((String) h.STRING.decode(iVar));
                } else if (iF != 5) {
                    FieldEncoding fieldEncoding = iVar.f8472h;
                    builder.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                } else {
                    builder.product.add((CheckUpdateConfigResponse) CheckUpdateConfigResponse.ADAPTER.decode(iVar));
                }
            }
        }

        @Override // com.squareup.wire.h
        public void encode(j jVar, BatchCheckUpdateConfigResponse batchCheckUpdateConfigResponse) throws IOException {
            Integer num = batchCheckUpdateConfigResponse.error_code;
            if (num != null) {
                h.INT32.encodeWithTag(jVar, 1, num);
            }
            String str = batchCheckUpdateConfigResponse.msg;
            if (str != null) {
                h.STRING.encodeWithTag(jVar, 2, str);
            }
            String str2 = batchCheckUpdateConfigResponse.req_id;
            if (str2 != null) {
                h.STRING.encodeWithTag(jVar, 3, str2);
            }
            CheckUpdateConfigResponse.ADAPTER.asRepeated().encodeWithTag(jVar, 5, batchCheckUpdateConfigResponse.product);
            jVar.c(batchCheckUpdateConfigResponse.unknownFields());
        }

        @Override // com.squareup.wire.h
        public int encodedSize(BatchCheckUpdateConfigResponse batchCheckUpdateConfigResponse) {
            Integer num = batchCheckUpdateConfigResponse.error_code;
            int iEncodedSizeWithTag = num != null ? h.INT32.encodedSizeWithTag(1, num) : 0;
            String str = batchCheckUpdateConfigResponse.msg;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + (str != null ? h.STRING.encodedSizeWithTag(2, str) : 0);
            String str2 = batchCheckUpdateConfigResponse.req_id;
            return batchCheckUpdateConfigResponse.unknownFields().size() + CheckUpdateConfigResponse.ADAPTER.asRepeated().encodedSizeWithTag(5, batchCheckUpdateConfigResponse.product) + iEncodedSizeWithTag2 + (str2 != null ? h.STRING.encodedSizeWithTag(3, str2) : 0);
        }

        @Override // com.squareup.wire.h
        public BatchCheckUpdateConfigResponse redact(BatchCheckUpdateConfigResponse batchCheckUpdateConfigResponse) {
            Builder builderNewBuilder = batchCheckUpdateConfigResponse.newBuilder();
            a.f(builderNewBuilder.product, CheckUpdateConfigResponse.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }
    }

    public BatchCheckUpdateConfigResponse(Integer num, String str, String str2, List<CheckUpdateConfigResponse> list) {
        this(num, str, str2, list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchCheckUpdateConfigResponse)) {
            return false;
        }
        BatchCheckUpdateConfigResponse batchCheckUpdateConfigResponse = (BatchCheckUpdateConfigResponse) obj;
        return unknownFields().equals(batchCheckUpdateConfigResponse.unknownFields()) && a.c(this.error_code, batchCheckUpdateConfigResponse.error_code) && a.c(this.msg, batchCheckUpdateConfigResponse.msg) && a.c(this.req_id, batchCheckUpdateConfigResponse.req_id) && this.product.equals(batchCheckUpdateConfigResponse.product);
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Integer num = this.error_code;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 37;
        String str = this.msg;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.req_id;
        int iHashCode4 = ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 37) + this.product.hashCode();
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.error_code != null) {
            sb2.append(", error_code=");
            sb2.append(this.error_code);
        }
        if (this.msg != null) {
            sb2.append(", msg=");
            sb2.append(this.msg);
        }
        if (this.req_id != null) {
            sb2.append(", req_id=");
            sb2.append(this.req_id);
        }
        if (!this.product.isEmpty()) {
            sb2.append(", product=");
            sb2.append(this.product);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "BatchCheckUpdateConfigResponse{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public BatchCheckUpdateConfigResponse(Integer num, String str, String str2, List<CheckUpdateConfigResponse> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.error_code = num;
        this.msg = str;
        this.req_id = str2;
        this.product = a.d("product", list);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.error_code = this.error_code;
        builder.msg = this.msg;
        builder.req_id = this.req_id;
        builder.product = a.b("product", this.product);
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
