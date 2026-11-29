package com.heytap.nearx.tangramconfig.bean;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.d;
import com.squareup.wire.h;
import com.squareup.wire.i;
import com.squareup.wire.internal.a;
import com.squareup.wire.j;
import com.squareup.wire.m;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class CheckUpdateConfigItem extends Message<CheckUpdateConfigItem, Builder> {
    public static final String DEFAULT_CONFIG_CODE = "";
    private static final long serialVersionUID = 0;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String config_code;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer config_version;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer version;
    public static final h ADAPTER = new ProtoAdapter_CheckUpdateConfigItem();
    public static final Integer DEFAULT_VERSION = 0;
    public static final Integer DEFAULT_CONFIG_VERSION = 0;

    public static final class Builder extends d {
        public String config_code;
        public Integer config_version;
        public Integer version;

        public Builder config_code(String str) {
            this.config_code = str;
            return this;
        }

        public Builder config_version(Integer num) {
            this.config_version = num;
            return this;
        }

        public Builder version(Integer num) {
            this.version = num;
            return this;
        }

        @Override // com.squareup.wire.d
        public CheckUpdateConfigItem build() {
            return new CheckUpdateConfigItem(this.config_code, this.version, this.config_version, buildUnknownFields());
        }
    }

    public static final class ProtoAdapter_CheckUpdateConfigItem extends h {
        public ProtoAdapter_CheckUpdateConfigItem() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckUpdateConfigItem.class);
        }

        @Override // com.squareup.wire.h
        public CheckUpdateConfigItem decode(i iVar) throws IOException {
            Builder builder = new Builder();
            long jC = iVar.c();
            while (true) {
                int iF = iVar.f();
                if (iF == -1) {
                    iVar.d(jC);
                    return builder.build();
                }
                if (iF == 1) {
                    builder.config_code((String) h.STRING.decode(iVar));
                } else if (iF == 2) {
                    builder.version((Integer) h.INT32.decode(iVar));
                } else if (iF != 3) {
                    FieldEncoding fieldEncoding = iVar.f8472h;
                    builder.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                } else {
                    builder.config_version((Integer) h.INT32.decode(iVar));
                }
            }
        }

        @Override // com.squareup.wire.h
        public void encode(j jVar, CheckUpdateConfigItem checkUpdateConfigItem) throws IOException {
            String str = checkUpdateConfigItem.config_code;
            if (str != null) {
                h.STRING.encodeWithTag(jVar, 1, str);
            }
            Integer num = checkUpdateConfigItem.version;
            if (num != null) {
                h.INT32.encodeWithTag(jVar, 2, num);
            }
            Integer num2 = checkUpdateConfigItem.config_version;
            if (num2 != null) {
                h.INT32.encodeWithTag(jVar, 3, num2);
            }
            jVar.c(checkUpdateConfigItem.unknownFields());
        }

        @Override // com.squareup.wire.h
        public int encodedSize(CheckUpdateConfigItem checkUpdateConfigItem) {
            String str = checkUpdateConfigItem.config_code;
            int iEncodedSizeWithTag = str != null ? h.STRING.encodedSizeWithTag(1, str) : 0;
            Integer num = checkUpdateConfigItem.version;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + (num != null ? h.INT32.encodedSizeWithTag(2, num) : 0);
            Integer num2 = checkUpdateConfigItem.config_version;
            return checkUpdateConfigItem.unknownFields().size() + iEncodedSizeWithTag2 + (num2 != null ? h.INT32.encodedSizeWithTag(3, num2) : 0);
        }

        @Override // com.squareup.wire.h
        public CheckUpdateConfigItem redact(CheckUpdateConfigItem checkUpdateConfigItem) {
            Builder builderNewBuilder = checkUpdateConfigItem.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }
    }

    public CheckUpdateConfigItem(String str, Integer num, Integer num2) {
        this(str, num, num2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckUpdateConfigItem)) {
            return false;
        }
        CheckUpdateConfigItem checkUpdateConfigItem = (CheckUpdateConfigItem) obj;
        return unknownFields().equals(checkUpdateConfigItem.unknownFields()) && a.c(this.config_code, checkUpdateConfigItem.config_code) && a.c(this.version, checkUpdateConfigItem.version) && a.c(this.config_version, checkUpdateConfigItem.config_version);
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.config_code;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Integer num = this.version;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.config_version;
        int iHashCode4 = iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.config_code != null) {
            sb2.append(", config_code=");
            sb2.append(this.config_code);
        }
        if (this.version != null) {
            sb2.append(", version=");
            sb2.append(this.version);
        }
        if (this.config_version != null) {
            sb2.append(", config_version=");
            sb2.append(this.config_version);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "CheckUpdateConfigItem{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public CheckUpdateConfigItem(String str, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.config_code = str;
        this.version = num;
        this.config_version = num2;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.config_code = this.config_code;
        builder.version = this.version;
        builder.config_version = this.config_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
