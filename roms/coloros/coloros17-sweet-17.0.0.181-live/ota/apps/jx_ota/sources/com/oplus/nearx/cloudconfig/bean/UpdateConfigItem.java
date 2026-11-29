package com.oplus.nearx.cloudconfig.bean;

import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.nearx.protobuff.wire.FieldEncoding;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.n;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 '2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(Be\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJk\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b$\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b%\u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b&\u0010!¨\u0006)"}, d2 = {"Lcom/oplus/nearx/cloudconfig/bean/UpdateConfigItem;", "Lcom/oplus/nearx/protobuff/wire/Message;", "", "", Const.CONFIG_CODE, "", BRPluginConfig.VERSION, "url", "pub_key", "interval_time", Message.TYPE, "download_under_wifi", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)Lcom/oplus/nearx/cloudconfig/bean/UpdateConfigItem;", "Ljava/lang/String;", "getConfig_code", "Ljava/lang/Integer;", "getVersion", "()Ljava/lang/Integer;", "getUrl", "getPub_key", "getInterval_time", "getType", "getDownload_under_wifi", "Companion", "com/oplus/nearx/cloudconfig/bean/l", "com.oplus.nearx.cloudconfig-proto-wire"}, k = 1, mv = {1, 4, 0})
public final class UpdateConfigItem extends com.oplus.nearx.protobuff.wire.Message {
    private final String config_code;
    private final Integer download_under_wifi;
    private final Integer interval_time;
    private final String pub_key;
    private final Integer type;
    private final String url;
    private final Integer version;
    public static final l Companion = new l();
    public static final com.oplus.nearx.protobuff.wire.g ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, UpdateConfigItem.class, 5);

    public UpdateConfigItem() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ UpdateConfigItem copy$default(UpdateConfigItem updateConfigItem, String str, Integer num, String str2, String str3, Integer num2, Integer num3, Integer num4, ByteString byteString, int i9, Object obj) {
        ByteString byteStringUnknownFields;
        String str4 = (i9 & 1) != 0 ? updateConfigItem.config_code : str;
        Integer num5 = (i9 & 2) != 0 ? updateConfigItem.version : num;
        String str5 = (i9 & 4) != 0 ? updateConfigItem.url : str2;
        String str6 = (i9 & 8) != 0 ? updateConfigItem.pub_key : str3;
        Integer num6 = (i9 & 16) != 0 ? updateConfigItem.interval_time : num2;
        Integer num7 = (i9 & 32) != 0 ? updateConfigItem.type : num3;
        Integer num8 = (i9 & 64) != 0 ? updateConfigItem.download_under_wifi : num4;
        if ((i9 & 128) != 0) {
            byteStringUnknownFields = updateConfigItem.unknownFields();
            kotlin.jvm.internal.j.c(byteStringUnknownFields, "this.unknownFields()");
        } else {
            byteStringUnknownFields = byteString;
        }
        return updateConfigItem.copy(str4, num5, str5, str6, num6, num7, num8, byteStringUnknownFields);
    }

    public final UpdateConfigItem copy(String config_code, Integer version, String url, String pub_key, Integer interval_time, Integer type, Integer download_under_wifi, ByteString unknownFields) {
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
        return new UpdateConfigItem(config_code, version, url, pub_key, interval_time, type, download_under_wifi, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof UpdateConfigItem)) {
            return false;
        }
        UpdateConfigItem updateConfigItem = (UpdateConfigItem) other;
        return kotlin.jvm.internal.j.b(unknownFields(), updateConfigItem.unknownFields()) && kotlin.jvm.internal.j.b(this.config_code, updateConfigItem.config_code) && kotlin.jvm.internal.j.b(this.version, updateConfigItem.version) && kotlin.jvm.internal.j.b(this.url, updateConfigItem.url) && kotlin.jvm.internal.j.b(this.pub_key, updateConfigItem.pub_key) && kotlin.jvm.internal.j.b(this.interval_time, updateConfigItem.interval_time) && kotlin.jvm.internal.j.b(this.type, updateConfigItem.type) && kotlin.jvm.internal.j.b(this.download_under_wifi, updateConfigItem.download_under_wifi);
    }

    public final String getConfig_code() {
        return this.config_code;
    }

    public final Integer getDownload_under_wifi() {
        return this.download_under_wifi;
    }

    public final Integer getInterval_time() {
        return this.interval_time;
    }

    public final String getPub_key() {
        return this.pub_key;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        String str = this.config_code;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        Integer num = this.version;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 37;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.pub_key;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 37;
        Integer num2 = this.interval_time;
        int iHashCode5 = (iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 37;
        Integer num3 = this.type;
        int iHashCode6 = (iHashCode5 + (num3 != null ? num3.hashCode() : 0)) * 37;
        Integer num4 = this.download_under_wifi;
        int iHashCode7 = iHashCode6 + (num4 != null ? num4.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    @Override // com.oplus.nearx.protobuff.wire.Message
    public /* synthetic */ com.oplus.nearx.protobuff.wire.c newBuilder() {
        if (m35newBuilder() == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // com.oplus.nearx.protobuff.wire.Message
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.config_code != null) {
            androidx.view.e.B(new StringBuilder("config_code="), this.config_code, arrayList);
        }
        if (this.version != null) {
            arrayList.add("version=" + this.version);
        }
        if (this.url != null) {
            androidx.view.e.B(new StringBuilder("url="), this.url, arrayList);
        }
        if (this.pub_key != null) {
            androidx.view.e.B(new StringBuilder("pub_key="), this.pub_key, arrayList);
        }
        if (this.interval_time != null) {
            arrayList.add("interval_time=" + this.interval_time);
        }
        if (this.type != null) {
            arrayList.add("type=" + this.type);
        }
        if (this.download_under_wifi != null) {
            arrayList.add("download_under_wifi =" + this.download_under_wifi + ' ');
        }
        return n.D0(arrayList, ", ", "UpdateConfigItem{", "}", null, 56);
    }

    public /* synthetic */ UpdateConfigItem(String str, Integer num, String str2, String str3, Integer num2, Integer num3, Integer num4, ByteString byteString, int i9, kotlin.jvm.internal.f fVar) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : num, (i9 & 4) != 0 ? null : str2, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? null : num2, (i9 & 32) != 0 ? null : num3, (i9 & 64) != 0 ? null : num4, (i9 & 128) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m35newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateConfigItem(String str, Integer num, String str2, String str3, Integer num2, Integer num3, Integer num4, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
        this.config_code = str;
        this.version = num;
        this.url = str2;
        this.pub_key = str3;
        this.interval_time = num2;
        this.type = num3;
        this.download_under_wifi = num4;
    }
}
