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
public final class CommonSystemCondition extends Message<CommonSystemCondition, Builder> {
    public static final h ADAPTER = new ProtoAdapter_CommonSystemCondition();
    public static final String DEFAULT_ANDROID_VERSION = "";
    public static final String DEFAULT_DUID = "";
    public static final String DEFAULT_GUID = "";
    public static final String DEFAULT_MODEL = "";
    public static final String DEFAULT_OS_VERSION = "";
    public static final String DEFAULT_OUID = "";
    public static final String DEFAULT_PLATFORM_BRAND = "";
    private static final long serialVersionUID = 0;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String android_version;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String duid;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String guid;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String model;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String os_version;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String ouid;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String platform_brand;

    public static final class Builder extends d {
        public String android_version;
        public String duid;
        public String guid;
        public String model;
        public String os_version;
        public String ouid;
        public String platform_brand;

        public Builder android_version(String str) {
            this.android_version = str;
            return this;
        }

        public Builder duid(String str) {
            this.duid = str;
            return this;
        }

        public Builder guid(String str) {
            this.guid = str;
            return this;
        }

        public Builder model(String str) {
            this.model = str;
            return this;
        }

        public Builder os_version(String str) {
            this.os_version = str;
            return this;
        }

        public Builder ouid(String str) {
            this.ouid = str;
            return this;
        }

        public Builder platform_brand(String str) {
            this.platform_brand = str;
            return this;
        }

        @Override // com.squareup.wire.d
        public CommonSystemCondition build() {
            return new CommonSystemCondition(this.platform_brand, this.model, this.ouid, this.duid, this.guid, this.android_version, this.os_version, buildUnknownFields());
        }
    }

    public static final class ProtoAdapter_CommonSystemCondition extends h {
        public ProtoAdapter_CommonSystemCondition() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonSystemCondition.class);
        }

        @Override // com.squareup.wire.h
        public CommonSystemCondition decode(i iVar) throws IOException {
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
                        builder.platform_brand((String) h.STRING.decode(iVar));
                        break;
                    case 2:
                        builder.model((String) h.STRING.decode(iVar));
                        break;
                    case 3:
                        builder.ouid((String) h.STRING.decode(iVar));
                        break;
                    case 4:
                        builder.duid((String) h.STRING.decode(iVar));
                        break;
                    case 5:
                        builder.guid((String) h.STRING.decode(iVar));
                        break;
                    case 6:
                        builder.android_version((String) h.STRING.decode(iVar));
                        break;
                    case 7:
                        builder.os_version((String) h.STRING.decode(iVar));
                        break;
                    default:
                        FieldEncoding fieldEncoding = iVar.f8472h;
                        builder.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                        break;
                }
            }
        }

        @Override // com.squareup.wire.h
        public void encode(j jVar, CommonSystemCondition commonSystemCondition) throws IOException {
            String str = commonSystemCondition.platform_brand;
            if (str != null) {
                h.STRING.encodeWithTag(jVar, 1, str);
            }
            String str2 = commonSystemCondition.model;
            if (str2 != null) {
                h.STRING.encodeWithTag(jVar, 2, str2);
            }
            String str3 = commonSystemCondition.ouid;
            if (str3 != null) {
                h.STRING.encodeWithTag(jVar, 3, str3);
            }
            String str4 = commonSystemCondition.duid;
            if (str4 != null) {
                h.STRING.encodeWithTag(jVar, 4, str4);
            }
            String str5 = commonSystemCondition.guid;
            if (str5 != null) {
                h.STRING.encodeWithTag(jVar, 5, str5);
            }
            String str6 = commonSystemCondition.android_version;
            if (str6 != null) {
                h.STRING.encodeWithTag(jVar, 6, str6);
            }
            String str7 = commonSystemCondition.os_version;
            if (str7 != null) {
                h.STRING.encodeWithTag(jVar, 7, str7);
            }
            jVar.c(commonSystemCondition.unknownFields());
        }

        @Override // com.squareup.wire.h
        public int encodedSize(CommonSystemCondition commonSystemCondition) {
            String str = commonSystemCondition.platform_brand;
            int iEncodedSizeWithTag = str != null ? h.STRING.encodedSizeWithTag(1, str) : 0;
            String str2 = commonSystemCondition.model;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + (str2 != null ? h.STRING.encodedSizeWithTag(2, str2) : 0);
            String str3 = commonSystemCondition.ouid;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + (str3 != null ? h.STRING.encodedSizeWithTag(3, str3) : 0);
            String str4 = commonSystemCondition.duid;
            int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + (str4 != null ? h.STRING.encodedSizeWithTag(4, str4) : 0);
            String str5 = commonSystemCondition.guid;
            int iEncodedSizeWithTag5 = iEncodedSizeWithTag4 + (str5 != null ? h.STRING.encodedSizeWithTag(5, str5) : 0);
            String str6 = commonSystemCondition.android_version;
            int iEncodedSizeWithTag6 = iEncodedSizeWithTag5 + (str6 != null ? h.STRING.encodedSizeWithTag(6, str6) : 0);
            String str7 = commonSystemCondition.os_version;
            return commonSystemCondition.unknownFields().size() + iEncodedSizeWithTag6 + (str7 != null ? h.STRING.encodedSizeWithTag(7, str7) : 0);
        }

        @Override // com.squareup.wire.h
        public CommonSystemCondition redact(CommonSystemCondition commonSystemCondition) {
            Builder builderNewBuilder = commonSystemCondition.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }
    }

    public CommonSystemCondition(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, str7, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonSystemCondition)) {
            return false;
        }
        CommonSystemCondition commonSystemCondition = (CommonSystemCondition) obj;
        return unknownFields().equals(commonSystemCondition.unknownFields()) && a.c(this.platform_brand, commonSystemCondition.platform_brand) && a.c(this.model, commonSystemCondition.model) && a.c(this.ouid, commonSystemCondition.ouid) && a.c(this.duid, commonSystemCondition.duid) && a.c(this.guid, commonSystemCondition.guid) && a.c(this.android_version, commonSystemCondition.android_version) && a.c(this.os_version, commonSystemCondition.os_version);
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.platform_brand;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.model;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.ouid;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.duid;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 37;
        String str5 = this.guid;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 37;
        String str6 = this.android_version;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 37;
        String str7 = this.os_version;
        int iHashCode8 = iHashCode7 + (str7 != null ? str7.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.platform_brand != null) {
            sb2.append(", platform_brand=");
            sb2.append(this.platform_brand);
        }
        if (this.model != null) {
            sb2.append(", model=");
            sb2.append(this.model);
        }
        if (this.ouid != null) {
            sb2.append(", ouid=");
            sb2.append(this.ouid);
        }
        if (this.duid != null) {
            sb2.append(", duid=");
            sb2.append(this.duid);
        }
        if (this.guid != null) {
            sb2.append(", guid=");
            sb2.append(this.guid);
        }
        if (this.android_version != null) {
            sb2.append(", android_version=");
            sb2.append(this.android_version);
        }
        if (this.os_version != null) {
            sb2.append(", os_version=");
            sb2.append(this.os_version);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "CommonSystemCondition{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public CommonSystemCondition(String str, String str2, String str3, String str4, String str5, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.platform_brand = str;
        this.model = str2;
        this.ouid = str3;
        this.duid = str4;
        this.guid = str5;
        this.android_version = str6;
        this.os_version = str7;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.platform_brand = this.platform_brand;
        builder.model = this.model;
        builder.ouid = this.ouid;
        builder.duid = this.duid;
        builder.guid = this.guid;
        builder.android_version = this.android_version;
        builder.os_version = this.os_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
