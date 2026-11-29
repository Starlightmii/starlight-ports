package com.oplus.nearx.cloudconfig.bean;

import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.nearx.protobuff.wire.FieldEncoding;
import com.oplus.nearx.protobuff.wire.Message;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.n;
import okio.ByteString;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\u0018\u0000 /2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0095\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u009b\u0001\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b*\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b+\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b,\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b-\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b.\u0010%¨\u00061"}, d2 = {"Lcom/oplus/nearx/cloudconfig/bean/SystemCondition;", "Lcom/oplus/nearx/protobuff/wire/Message;", "", "", "package_name", "", Fields.VERSION_CODE_FIELD, Fields.BUILD_NUMBER_FIELD, Fields.CHANNEL_ID_FIELD, Fields.PLATFORM_BRAND_FIELD, Fields.PLATFORM_OS_VERSION_FIELD, Fields.PLATFORM_ANDROID_VERSION_FIELD, "model", "region_code", "adg_model", Fields.PREVIEW_FIELD, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)Lcom/oplus/nearx/cloudconfig/bean/SystemCondition;", "Ljava/lang/String;", "getPackage_name", "Ljava/lang/Integer;", "getVersion_code", "()Ljava/lang/Integer;", "getBuild_number", "getChannel_id", "getPlatform_brand", "getPlatform_os_version", "getPlatform_android_version", "getModel", "getRegion_code", "getAdg_model", "getPreview", "Companion", "com/oplus/nearx/cloudconfig/bean/j", "com.oplus.nearx.cloudconfig-proto-wire"}, k = 1, mv = {1, 4, 0})
public final class SystemCondition extends Message {
    public static final com.oplus.nearx.protobuff.wire.g ADAPTER;
    public static final j Companion;
    private final Integer adg_model;
    private final String build_number;
    private final String channel_id;
    private final String model;
    private final String package_name;
    private final Integer platform_android_version;
    private final String platform_brand;
    private final String platform_os_version;
    private final Integer preview;
    private final String region_code;
    private final Integer version_code;

    static {
        j jVar = new j();
        Companion = jVar;
        ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, jVar.getClass(), 3);
    }

    public SystemCondition() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ SystemCondition copy$default(SystemCondition systemCondition, String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString, int i9, Object obj) {
        ByteString byteStringUnknownFields;
        String str8 = (i9 & 1) != 0 ? systemCondition.package_name : str;
        Integer num5 = (i9 & 2) != 0 ? systemCondition.version_code : num;
        String str9 = (i9 & 4) != 0 ? systemCondition.build_number : str2;
        String str10 = (i9 & 8) != 0 ? systemCondition.channel_id : str3;
        String str11 = (i9 & 16) != 0 ? systemCondition.platform_brand : str4;
        String str12 = (i9 & 32) != 0 ? systemCondition.platform_os_version : str5;
        Integer num6 = (i9 & 64) != 0 ? systemCondition.platform_android_version : num2;
        String str13 = (i9 & 128) != 0 ? systemCondition.model : str6;
        String str14 = (i9 & 256) != 0 ? systemCondition.region_code : str7;
        Integer num7 = (i9 & 512) != 0 ? systemCondition.adg_model : num3;
        Integer num8 = (i9 & Segment.SHARE_MINIMUM) != 0 ? systemCondition.preview : num4;
        if ((i9 & 2048) != 0) {
            byteStringUnknownFields = systemCondition.unknownFields();
            kotlin.jvm.internal.j.c(byteStringUnknownFields, "this.unknownFields()");
        } else {
            byteStringUnknownFields = byteString;
        }
        return systemCondition.copy(str8, num5, str9, str10, str11, str12, num6, str13, str14, num7, num8, byteStringUnknownFields);
    }

    public final SystemCondition copy(String package_name, Integer version_code, String build_number, String channel_id, String platform_brand, String platform_os_version, Integer platform_android_version, String model, String region_code, Integer adg_model, Integer preview, ByteString unknownFields) {
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
        return new SystemCondition(package_name, version_code, build_number, channel_id, platform_brand, platform_os_version, platform_android_version, model, region_code, adg_model, preview, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof SystemCondition)) {
            return false;
        }
        SystemCondition systemCondition = (SystemCondition) other;
        return kotlin.jvm.internal.j.b(unknownFields(), systemCondition.unknownFields()) && kotlin.jvm.internal.j.b(this.package_name, systemCondition.package_name) && kotlin.jvm.internal.j.b(this.version_code, systemCondition.version_code) && kotlin.jvm.internal.j.b(this.build_number, systemCondition.build_number) && kotlin.jvm.internal.j.b(this.channel_id, systemCondition.channel_id) && kotlin.jvm.internal.j.b(this.platform_brand, systemCondition.platform_brand) && kotlin.jvm.internal.j.b(this.platform_os_version, systemCondition.platform_os_version) && kotlin.jvm.internal.j.b(this.platform_android_version, systemCondition.platform_android_version) && kotlin.jvm.internal.j.b(this.model, systemCondition.model) && kotlin.jvm.internal.j.b(this.region_code, systemCondition.region_code) && kotlin.jvm.internal.j.b(this.adg_model, systemCondition.adg_model) && kotlin.jvm.internal.j.b(this.preview, systemCondition.preview);
    }

    public final Integer getAdg_model() {
        return this.adg_model;
    }

    public final String getBuild_number() {
        return this.build_number;
    }

    public final String getChannel_id() {
        return this.channel_id;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getPackage_name() {
        return this.package_name;
    }

    public final Integer getPlatform_android_version() {
        return this.platform_android_version;
    }

    public final String getPlatform_brand() {
        return this.platform_brand;
    }

    public final String getPlatform_os_version() {
        return this.platform_os_version;
    }

    public final Integer getPreview() {
        return this.preview;
    }

    public final String getRegion_code() {
        return this.region_code;
    }

    public final Integer getVersion_code() {
        return this.version_code;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        String str = this.package_name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        Integer num = this.version_code;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 37;
        String str2 = this.build_number;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.channel_id;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.platform_brand;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 37;
        String str5 = this.platform_os_version;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 37;
        Integer num2 = this.platform_android_version;
        int iHashCode7 = (iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 37;
        String str6 = this.model;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 37;
        String str7 = this.region_code;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 37;
        Integer num3 = this.adg_model;
        int iHashCode10 = (iHashCode9 + (num3 != null ? num3.hashCode() : 0)) * 37;
        Integer num4 = this.preview;
        int iHashCode11 = iHashCode10 + (num4 != null ? num4.hashCode() : 0);
        this.hashCode = iHashCode11;
        return iHashCode11;
    }

    @Override // com.oplus.nearx.protobuff.wire.Message
    public /* synthetic */ com.oplus.nearx.protobuff.wire.c newBuilder() {
        if (m33newBuilder() == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // com.oplus.nearx.protobuff.wire.Message
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.package_name != null) {
            androidx.view.e.B(new StringBuilder("package_name="), this.package_name, arrayList);
        }
        if (this.version_code != null) {
            arrayList.add("version_code=" + this.version_code);
        }
        if (this.build_number != null) {
            androidx.view.e.B(new StringBuilder("build_number="), this.build_number, arrayList);
        }
        if (this.channel_id != null) {
            androidx.view.e.B(new StringBuilder("channel_id="), this.channel_id, arrayList);
        }
        if (this.platform_brand != null) {
            androidx.view.e.B(new StringBuilder("platform_brand="), this.platform_brand, arrayList);
        }
        if (this.platform_os_version != null) {
            androidx.view.e.B(new StringBuilder("platform_os_version="), this.platform_os_version, arrayList);
        }
        if (this.platform_android_version != null) {
            arrayList.add("platform_android_version=" + this.platform_android_version);
        }
        if (this.model != null) {
            androidx.view.e.B(new StringBuilder("model="), this.model, arrayList);
        }
        if (this.region_code != null) {
            androidx.view.e.B(new StringBuilder("region_code="), this.region_code, arrayList);
        }
        if (this.adg_model != null) {
            arrayList.add("adg_model=" + this.adg_model);
        }
        if (this.preview != null) {
            arrayList.add("preview=" + this.preview);
        }
        return n.D0(arrayList, ", ", "SystemCondition{", "}", null, 56);
    }

    public /* synthetic */ SystemCondition(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString, int i9, kotlin.jvm.internal.f fVar) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : num, (i9 & 4) != 0 ? null : str2, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? null : str4, (i9 & 32) != 0 ? null : str5, (i9 & 64) != 0 ? null : num2, (i9 & 128) != 0 ? null : str6, (i9 & 256) != 0 ? null : str7, (i9 & 512) != 0 ? null : num3, (i9 & Segment.SHARE_MINIMUM) != 0 ? null : num4, (i9 & 2048) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m33newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemCondition(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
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
    }
}
