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
public final class SystemCondition extends Message<SystemCondition, Builder> {
    public static final String DEFAULT_BUILD_NUMBER = "";
    public static final String DEFAULT_CHANNEL_ID = "";
    public static final String DEFAULT_IMEI = "";
    public static final String DEFAULT_MODEL = "";
    public static final String DEFAULT_PACKAGE_NAME = "";
    public static final String DEFAULT_PLATFORM_BRAND = "";
    public static final String DEFAULT_PLATFORM_OS_VERSION = "";
    public static final String DEFAULT_REGION_CODE = "";
    public static final String DEFAULT_VERSION_NAME = "";
    private static final long serialVersionUID = 0;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer adg_model;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String build_number;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String channel_id;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String imei;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String model;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String package_name;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer platform_android_version;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String platform_brand;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String platform_os_version;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer preview;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String region_code;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer resolution_height;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer resolution_width;

    @m(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer version_code;

    @m(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String version_name;
    public static final h ADAPTER = new ProtoAdapter_SystemCondition();
    public static final Integer DEFAULT_VERSION_CODE = 0;
    public static final Integer DEFAULT_PLATFORM_ANDROID_VERSION = 0;
    public static final Integer DEFAULT_ADG_MODEL = 0;
    public static final Integer DEFAULT_PREVIEW = 0;
    public static final Integer DEFAULT_RESOLUTION_WIDTH = 0;
    public static final Integer DEFAULT_RESOLUTION_HEIGHT = 0;

    public static final class Builder extends d {
        public Integer adg_model;
        public String build_number;
        public String channel_id;
        public String imei;
        public String model;
        public String package_name;
        public Integer platform_android_version;
        public String platform_brand;
        public String platform_os_version;
        public Integer preview;
        public String region_code;
        public Integer resolution_height;
        public Integer resolution_width;
        public Integer version_code;
        public String version_name;

        public Builder adg_model(Integer num) {
            this.adg_model = num;
            return this;
        }

        public Builder build_number(String str) {
            this.build_number = str;
            return this;
        }

        public Builder channel_id(String str) {
            this.channel_id = str;
            return this;
        }

        public Builder imei(String str) {
            this.imei = str;
            return this;
        }

        public Builder model(String str) {
            this.model = str;
            return this;
        }

        public Builder package_name(String str) {
            this.package_name = str;
            return this;
        }

        public Builder platform_android_version(Integer num) {
            this.platform_android_version = num;
            return this;
        }

        public Builder platform_brand(String str) {
            this.platform_brand = str;
            return this;
        }

        public Builder platform_os_version(String str) {
            this.platform_os_version = str;
            return this;
        }

        public Builder preview(Integer num) {
            this.preview = num;
            return this;
        }

        public Builder region_code(String str) {
            this.region_code = str;
            return this;
        }

        public Builder resolution_height(Integer num) {
            this.resolution_height = num;
            return this;
        }

        public Builder resolution_width(Integer num) {
            this.resolution_width = num;
            return this;
        }

        public Builder version_code(Integer num) {
            this.version_code = num;
            return this;
        }

        public Builder version_name(String str) {
            this.version_name = str;
            return this;
        }

        @Override // com.squareup.wire.d
        public SystemCondition build() {
            return new SystemCondition(this.package_name, this.version_code, this.build_number, this.channel_id, this.platform_brand, this.platform_os_version, this.platform_android_version, this.model, this.region_code, this.adg_model, this.preview, this.version_name, this.resolution_width, this.resolution_height, this.imei, buildUnknownFields());
        }
    }

    public static final class ProtoAdapter_SystemCondition extends h {
        public ProtoAdapter_SystemCondition() {
            super(FieldEncoding.LENGTH_DELIMITED, SystemCondition.class);
        }

        @Override // com.squareup.wire.h
        public SystemCondition decode(i iVar) throws IOException {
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
                        builder.package_name((String) h.STRING.decode(iVar));
                        break;
                    case 2:
                        builder.version_code((Integer) h.INT32.decode(iVar));
                        break;
                    case 3:
                        builder.build_number((String) h.STRING.decode(iVar));
                        break;
                    case 4:
                        builder.channel_id((String) h.STRING.decode(iVar));
                        break;
                    case 5:
                        builder.platform_brand((String) h.STRING.decode(iVar));
                        break;
                    case 6:
                        builder.platform_os_version((String) h.STRING.decode(iVar));
                        break;
                    case 7:
                        builder.platform_android_version((Integer) h.INT32.decode(iVar));
                        break;
                    case 8:
                        builder.model((String) h.STRING.decode(iVar));
                        break;
                    case 9:
                        builder.region_code((String) h.STRING.decode(iVar));
                        break;
                    case 10:
                        builder.adg_model((Integer) h.INT32.decode(iVar));
                        break;
                    case 11:
                        builder.preview((Integer) h.INT32.decode(iVar));
                        break;
                    case 12:
                        builder.version_name((String) h.STRING.decode(iVar));
                        break;
                    case 13:
                        builder.resolution_width((Integer) h.INT32.decode(iVar));
                        break;
                    case 14:
                        builder.resolution_height((Integer) h.INT32.decode(iVar));
                        break;
                    case 15:
                        builder.imei((String) h.STRING.decode(iVar));
                        break;
                    default:
                        FieldEncoding fieldEncoding = iVar.f8472h;
                        builder.addUnknownField(iF, fieldEncoding, fieldEncoding.rawProtoAdapter().decode(iVar));
                        break;
                }
            }
        }

        @Override // com.squareup.wire.h
        public void encode(j jVar, SystemCondition systemCondition) throws IOException {
            String str = systemCondition.package_name;
            if (str != null) {
                h.STRING.encodeWithTag(jVar, 1, str);
            }
            Integer num = systemCondition.version_code;
            if (num != null) {
                h.INT32.encodeWithTag(jVar, 2, num);
            }
            String str2 = systemCondition.build_number;
            if (str2 != null) {
                h.STRING.encodeWithTag(jVar, 3, str2);
            }
            String str3 = systemCondition.channel_id;
            if (str3 != null) {
                h.STRING.encodeWithTag(jVar, 4, str3);
            }
            String str4 = systemCondition.platform_brand;
            if (str4 != null) {
                h.STRING.encodeWithTag(jVar, 5, str4);
            }
            String str5 = systemCondition.platform_os_version;
            if (str5 != null) {
                h.STRING.encodeWithTag(jVar, 6, str5);
            }
            Integer num2 = systemCondition.platform_android_version;
            if (num2 != null) {
                h.INT32.encodeWithTag(jVar, 7, num2);
            }
            String str6 = systemCondition.model;
            if (str6 != null) {
                h.STRING.encodeWithTag(jVar, 8, str6);
            }
            String str7 = systemCondition.region_code;
            if (str7 != null) {
                h.STRING.encodeWithTag(jVar, 9, str7);
            }
            Integer num3 = systemCondition.adg_model;
            if (num3 != null) {
                h.INT32.encodeWithTag(jVar, 10, num3);
            }
            Integer num4 = systemCondition.preview;
            if (num4 != null) {
                h.INT32.encodeWithTag(jVar, 11, num4);
            }
            String str8 = systemCondition.version_name;
            if (str8 != null) {
                h.STRING.encodeWithTag(jVar, 12, str8);
            }
            Integer num5 = systemCondition.resolution_width;
            if (num5 != null) {
                h.INT32.encodeWithTag(jVar, 13, num5);
            }
            Integer num6 = systemCondition.resolution_height;
            if (num6 != null) {
                h.INT32.encodeWithTag(jVar, 14, num6);
            }
            String str9 = systemCondition.imei;
            if (str9 != null) {
                h.STRING.encodeWithTag(jVar, 15, str9);
            }
            jVar.c(systemCondition.unknownFields());
        }

        @Override // com.squareup.wire.h
        public int encodedSize(SystemCondition systemCondition) {
            String str = systemCondition.package_name;
            int iEncodedSizeWithTag = str != null ? h.STRING.encodedSizeWithTag(1, str) : 0;
            Integer num = systemCondition.version_code;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + (num != null ? h.INT32.encodedSizeWithTag(2, num) : 0);
            String str2 = systemCondition.build_number;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + (str2 != null ? h.STRING.encodedSizeWithTag(3, str2) : 0);
            String str3 = systemCondition.channel_id;
            int iEncodedSizeWithTag4 = iEncodedSizeWithTag3 + (str3 != null ? h.STRING.encodedSizeWithTag(4, str3) : 0);
            String str4 = systemCondition.platform_brand;
            int iEncodedSizeWithTag5 = iEncodedSizeWithTag4 + (str4 != null ? h.STRING.encodedSizeWithTag(5, str4) : 0);
            String str5 = systemCondition.platform_os_version;
            int iEncodedSizeWithTag6 = iEncodedSizeWithTag5 + (str5 != null ? h.STRING.encodedSizeWithTag(6, str5) : 0);
            Integer num2 = systemCondition.platform_android_version;
            int iEncodedSizeWithTag7 = iEncodedSizeWithTag6 + (num2 != null ? h.INT32.encodedSizeWithTag(7, num2) : 0);
            String str6 = systemCondition.model;
            int iEncodedSizeWithTag8 = iEncodedSizeWithTag7 + (str6 != null ? h.STRING.encodedSizeWithTag(8, str6) : 0);
            String str7 = systemCondition.region_code;
            int iEncodedSizeWithTag9 = iEncodedSizeWithTag8 + (str7 != null ? h.STRING.encodedSizeWithTag(9, str7) : 0);
            Integer num3 = systemCondition.adg_model;
            int iEncodedSizeWithTag10 = iEncodedSizeWithTag9 + (num3 != null ? h.INT32.encodedSizeWithTag(10, num3) : 0);
            Integer num4 = systemCondition.preview;
            int iEncodedSizeWithTag11 = iEncodedSizeWithTag10 + (num4 != null ? h.INT32.encodedSizeWithTag(11, num4) : 0);
            String str8 = systemCondition.version_name;
            int iEncodedSizeWithTag12 = iEncodedSizeWithTag11 + (str8 != null ? h.STRING.encodedSizeWithTag(12, str8) : 0);
            Integer num5 = systemCondition.resolution_width;
            int iEncodedSizeWithTag13 = iEncodedSizeWithTag12 + (num5 != null ? h.INT32.encodedSizeWithTag(13, num5) : 0);
            Integer num6 = systemCondition.resolution_height;
            int iEncodedSizeWithTag14 = iEncodedSizeWithTag13 + (num6 != null ? h.INT32.encodedSizeWithTag(14, num6) : 0);
            String str9 = systemCondition.imei;
            return systemCondition.unknownFields().size() + iEncodedSizeWithTag14 + (str9 != null ? h.STRING.encodedSizeWithTag(15, str9) : 0);
        }

        @Override // com.squareup.wire.h
        public SystemCondition redact(SystemCondition systemCondition) {
            Builder builderNewBuilder = systemCondition.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }
    }

    public SystemCondition(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, String str8, Integer num5, Integer num6, String str9) {
        this(str, num, str2, str3, str4, str5, num2, str6, str7, num3, num4, str8, num5, num6, str9, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SystemCondition)) {
            return false;
        }
        SystemCondition systemCondition = (SystemCondition) obj;
        return unknownFields().equals(systemCondition.unknownFields()) && a.c(this.package_name, systemCondition.package_name) && a.c(this.version_code, systemCondition.version_code) && a.c(this.build_number, systemCondition.build_number) && a.c(this.channel_id, systemCondition.channel_id) && a.c(this.platform_brand, systemCondition.platform_brand) && a.c(this.platform_os_version, systemCondition.platform_os_version) && a.c(this.platform_android_version, systemCondition.platform_android_version) && a.c(this.model, systemCondition.model) && a.c(this.region_code, systemCondition.region_code) && a.c(this.adg_model, systemCondition.adg_model) && a.c(this.preview, systemCondition.preview) && a.c(this.version_name, systemCondition.version_name) && a.c(this.resolution_width, systemCondition.resolution_width) && a.c(this.resolution_height, systemCondition.resolution_height) && a.c(this.imei, systemCondition.imei);
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        String str = this.package_name;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Integer num = this.version_code;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 37;
        String str2 = this.build_number;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.channel_id;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.platform_brand;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 37;
        String str5 = this.platform_os_version;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 37;
        Integer num2 = this.platform_android_version;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 37;
        String str6 = this.model;
        int iHashCode9 = (iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 37;
        String str7 = this.region_code;
        int iHashCode10 = (iHashCode9 + (str7 != null ? str7.hashCode() : 0)) * 37;
        Integer num3 = this.adg_model;
        int iHashCode11 = (iHashCode10 + (num3 != null ? num3.hashCode() : 0)) * 37;
        Integer num4 = this.preview;
        int iHashCode12 = (iHashCode11 + (num4 != null ? num4.hashCode() : 0)) * 37;
        String str8 = this.version_name;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 37;
        Integer num5 = this.resolution_width;
        int iHashCode14 = (iHashCode13 + (num5 != null ? num5.hashCode() : 0)) * 37;
        Integer num6 = this.resolution_height;
        int iHashCode15 = (iHashCode14 + (num6 != null ? num6.hashCode() : 0)) * 37;
        String str9 = this.imei;
        int iHashCode16 = iHashCode15 + (str9 != null ? str9.hashCode() : 0);
        this.hashCode = iHashCode16;
        return iHashCode16;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.package_name != null) {
            sb2.append(", package_name=");
            sb2.append(this.package_name);
        }
        if (this.version_code != null) {
            sb2.append(", version_code=");
            sb2.append(this.version_code);
        }
        if (this.build_number != null) {
            sb2.append(", build_number=");
            sb2.append(this.build_number);
        }
        if (this.channel_id != null) {
            sb2.append(", channel_id=");
            sb2.append(this.channel_id);
        }
        if (this.platform_brand != null) {
            sb2.append(", platform_brand=");
            sb2.append(this.platform_brand);
        }
        if (this.platform_os_version != null) {
            sb2.append(", platform_os_version=");
            sb2.append(this.platform_os_version);
        }
        if (this.platform_android_version != null) {
            sb2.append(", platform_android_version=");
            sb2.append(this.platform_android_version);
        }
        if (this.model != null) {
            sb2.append(", model=");
            sb2.append(this.model);
        }
        if (this.region_code != null) {
            sb2.append(", region_code=");
            sb2.append(this.region_code);
        }
        if (this.adg_model != null) {
            sb2.append(", adg_model=");
            sb2.append(this.adg_model);
        }
        if (this.preview != null) {
            sb2.append(", preview=");
            sb2.append(this.preview);
        }
        if (this.version_name != null) {
            sb2.append(", version_name=");
            sb2.append(this.version_name);
        }
        if (this.resolution_width != null) {
            sb2.append(", resolution_width=");
            sb2.append(this.resolution_width);
        }
        if (this.resolution_height != null) {
            sb2.append(", resolution_height=");
            sb2.append(this.resolution_height);
        }
        if (this.imei != null) {
            sb2.append(", imei=");
            sb2.append(this.imei);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "SystemCondition{");
        sbReplace.append('}');
        return sbReplace.toString();
    }

    public SystemCondition(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, String str8, Integer num5, Integer num6, String str9, ByteString byteString) {
        super(ADAPTER, byteString);
        this.package_name = str;
        this.version_code = num;
        this.build_number = str2;
        this.channel_id = str3;
        this.platform_brand = str4;
        this.platform_os_version = str5;
        this.platform_android_version = num2;
        this.model = str6;
        this.region_code = str7;
        this.adg_model = num3;
        this.preview = num4;
        this.version_name = str8;
        this.resolution_width = num5;
        this.resolution_height = num6;
        this.imei = str9;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.package_name = this.package_name;
        builder.version_code = this.version_code;
        builder.build_number = this.build_number;
        builder.channel_id = this.channel_id;
        builder.platform_brand = this.platform_brand;
        builder.platform_os_version = this.platform_os_version;
        builder.platform_android_version = this.platform_android_version;
        builder.model = this.model;
        builder.region_code = this.region_code;
        builder.adg_model = this.adg_model;
        builder.preview = this.preview;
        builder.version_name = this.version_name;
        builder.resolution_width = this.resolution_width;
        builder.resolution_height = this.resolution_height;
        builder.imei = this.imei;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
