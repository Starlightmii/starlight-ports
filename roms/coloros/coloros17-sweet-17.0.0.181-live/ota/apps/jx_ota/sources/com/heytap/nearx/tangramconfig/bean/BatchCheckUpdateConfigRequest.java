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
public final class BatchCheckUpdateConfigRequest extends Message<BatchCheckUpdateConfigRequest, Builder> {
    public static final h ADAPTER = new ProtoAdapter_BatchCheckUpdateConfigRequest();
    private static final long serialVersionUID = 0;

    @m(adapter = "com.heytap.nearx.tangramconfig.bean.CommonSystemCondition#ADAPTER", tag = 2)
    public final CommonSystemCondition common_system_condition;

    @m(adapter = "com.heytap.nearx.tangramconfig.bean.CheckUpdateConfigRequest#ADAPTER", label = WireField$Label.REPEATED, tag = 1)
    public final List<CheckUpdateConfigRequest> product;

    public static final class Builder extends d {
        public CommonSystemCondition common_system_condition;
        public List<CheckUpdateConfigRequest> product = a.e();

        public Builder common_system_condition(CommonSystemCondition commonSystemCondition) {
            this.common_system_condition = commonSystemCondition;
            return this;
        }

        public Builder product(List<CheckUpdateConfigRequest> list) {
            a.a(list);
            this.product = list;
            return this;
        }

        @Override // com.squareup.wire.d
        public BatchCheckUpdateConfigRequest build() {
            return new BatchCheckUpdateConfigRequest(this.product, this.common_system_condition, buildUnknownFields());
        }
    }

    public static final class ProtoAdapter_BatchCheckUpdateConfigRequest extends h {
        public ProtoAdapter_BatchCheckUpdateConfigRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, BatchCheckUpdateConfigRequest.class);
        }

        @Override // com.squareup.wire.h
        public BatchCheckUpdateConfigRequest decode(i iVar) throws IOException {
            Builder builder = new Builder();
            long jC = iVar.c();
            while (true) {
                int iF = iVar.f();
                if (iF == -1) {
                    iVar.d(jC);
                    return builder.build();
                }
                if (iF == 1) {
                    builder.product.add((CheckUpdateConfigRequest) CheckUpdateConfigRequest.ADAPTER.decode(iVar));
                } else if (iF != 2) {
                    FieldEncoding fieldEncoding = iVar.f8472h;
                    builder.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                } else {
                    builder.common_system_condition((CommonSystemCondition) CommonSystemCondition.ADAPTER.decode(iVar));
                }
            }
        }

        @Override // com.squareup.wire.h
        public void encode(j jVar, BatchCheckUpdateConfigRequest batchCheckUpdateConfigRequest) throws IOException {
            CheckUpdateConfigRequest.ADAPTER.asRepeated().encodeWithTag(jVar, 1, batchCheckUpdateConfigRequest.product);
            CommonSystemCondition commonSystemCondition = batchCheckUpdateConfigRequest.common_system_condition;
            if (commonSystemCondition != null) {
                CommonSystemCondition.ADAPTER.encodeWithTag(jVar, 2, commonSystemCondition);
            }
            jVar.c(batchCheckUpdateConfigRequest.unknownFields());
        }

        @Override // com.squareup.wire.h
        public int encodedSize(BatchCheckUpdateConfigRequest batchCheckUpdateConfigRequest) {
            int iEncodedSizeWithTag = CheckUpdateConfigRequest.ADAPTER.asRepeated().encodedSizeWithTag(1, batchCheckUpdateConfigRequest.product);
            CommonSystemCondition commonSystemCondition = batchCheckUpdateConfigRequest.common_system_condition;
            return batchCheckUpdateConfigRequest.unknownFields().size() + iEncodedSizeWithTag + (commonSystemCondition != null ? CommonSystemCondition.ADAPTER.encodedSizeWithTag(2, commonSystemCondition) : 0);
        }

        @Override // com.squareup.wire.h
        public BatchCheckUpdateConfigRequest redact(BatchCheckUpdateConfigRequest batchCheckUpdateConfigRequest) {
            Builder builderNewBuilder = batchCheckUpdateConfigRequest.newBuilder();
            a.f(builderNewBuilder.product, CheckUpdateConfigRequest.ADAPTER);
            CommonSystemCondition commonSystemCondition = builderNewBuilder.common_system_condition;
            if (commonSystemCondition != null) {
                builderNewBuilder.common_system_condition = (CommonSystemCondition) CommonSystemCondition.ADAPTER.redact(commonSystemCondition);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }
    }

    public BatchCheckUpdateConfigRequest(List<CheckUpdateConfigRequest> list, CommonSystemCondition commonSystemCondition) {
        this(list, commonSystemCondition, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatchCheckUpdateConfigRequest)) {
            return false;
        }
        BatchCheckUpdateConfigRequest batchCheckUpdateConfigRequest = (BatchCheckUpdateConfigRequest) obj;
        return unknownFields().equals(batchCheckUpdateConfigRequest.unknownFields()) && this.product.equals(batchCheckUpdateConfigRequest.product) && a.c(this.common_system_condition, batchCheckUpdateConfigRequest.common_system_condition);
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = (this.product.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        CommonSystemCondition commonSystemCondition = this.common_system_condition;
        int iHashCode2 = (commonSystemCondition != null ? commonSystemCondition.hashCode() : 0) + iHashCode;
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.product.isEmpty()) {
            sb2.append(", product=");
            sb2.append(this.product);
        }
        if (this.common_system_condition != null) {
            sb2.append(", common_system_condition=");
            sb2.append(this.common_system_condition);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "BatchCheckUpdateConfigRequest{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public BatchCheckUpdateConfigRequest(List<CheckUpdateConfigRequest> list, CommonSystemCondition commonSystemCondition, ByteString byteString) {
        super(ADAPTER, byteString);
        this.product = a.d("product", list);
        this.common_system_condition = commonSystemCondition;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.product = a.b("product", this.product);
        builder.common_system_condition = this.common_system_condition;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
