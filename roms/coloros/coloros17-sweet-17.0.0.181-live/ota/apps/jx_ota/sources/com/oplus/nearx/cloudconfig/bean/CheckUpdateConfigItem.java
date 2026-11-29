package com.oplus.nearx.cloudconfig.bean;

import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.nearx.protobuff.wire.FieldEncoding;
import com.oplus.nearx.protobuff.wire.Message;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.n;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/oplus/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "Lcom/oplus/nearx/protobuff/wire/Message;", "", "", Const.CONFIG_CODE, "", BRPluginConfig.VERSION, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)Lcom/oplus/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "Ljava/lang/String;", "getConfig_code", "Ljava/lang/Integer;", "getVersion", "()Ljava/lang/Integer;", "Companion", "com/oplus/nearx/cloudconfig/bean/b", "com.oplus.nearx.cloudconfig-proto-wire"}, k = 1, mv = {1, 4, 0})
public final class CheckUpdateConfigItem extends Message {
    public static final com.oplus.nearx.protobuff.wire.g ADAPTER;
    public static final b Companion;
    private final String config_code;
    private final Integer version;

    static {
        b bVar = new b();
        Companion = bVar;
        ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, bVar.getClass(), 0);
    }

    public CheckUpdateConfigItem() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CheckUpdateConfigItem copy$default(CheckUpdateConfigItem checkUpdateConfigItem, String str, Integer num, ByteString byteString, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = checkUpdateConfigItem.config_code;
        }
        if ((i9 & 2) != 0) {
            num = checkUpdateConfigItem.version;
        }
        if ((i9 & 4) != 0) {
            byteString = checkUpdateConfigItem.unknownFields();
            kotlin.jvm.internal.j.c(byteString, "this.unknownFields()");
        }
        return checkUpdateConfigItem.copy(str, num, byteString);
    }

    public final CheckUpdateConfigItem copy(String config_code, Integer version, ByteString unknownFields) {
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
        return new CheckUpdateConfigItem(config_code, version, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof CheckUpdateConfigItem)) {
            return false;
        }
        CheckUpdateConfigItem checkUpdateConfigItem = (CheckUpdateConfigItem) other;
        return kotlin.jvm.internal.j.b(unknownFields(), checkUpdateConfigItem.unknownFields()) && kotlin.jvm.internal.j.b(this.config_code, checkUpdateConfigItem.config_code) && kotlin.jvm.internal.j.b(this.version, checkUpdateConfigItem.version);
    }

    public final String getConfig_code() {
        return this.config_code;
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
        int iHashCode2 = iHashCode + (num != null ? num.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.oplus.nearx.protobuff.wire.Message
    public /* synthetic */ com.oplus.nearx.protobuff.wire.c newBuilder() {
        if (m29newBuilder() == null) {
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
        return n.D0(arrayList, ", ", "CheckUpdateConfigItem{", "}", null, 56);
    }

    public /* synthetic */ CheckUpdateConfigItem(String str, Integer num, ByteString byteString, int i9, kotlin.jvm.internal.f fVar) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : num, (i9 & 4) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m29newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckUpdateConfigItem(String str, Integer num, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
        this.config_code = str;
        this.version = num;
    }
}
