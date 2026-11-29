package com.oplus.nearx.cloudconfig.bean;

import com.heytap.backup.sdk.common.utils.Constants;
import com.oplus.nearx.protobuff.wire.FieldEncoding;
import com.oplus.nearx.protobuff.wire.Message;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.n;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001d\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b!\u0010\u0018¨\u0006$"}, d2 = {"Lcom/oplus/nearx/cloudconfig/bean/PluginInfo;", "Lcom/oplus/nearx/protobuff/wire/Message;", "", "", "pluginName", "md5", "", "size", Constants.MessagerConstants.PATH_KEY, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lokio/ByteString;)Lcom/oplus/nearx/cloudconfig/bean/PluginInfo;", "Ljava/lang/String;", "getPluginName", "getMd5", "Ljava/lang/Long;", "getSize", "()Ljava/lang/Long;", "getPath", "Companion", "com/oplus/nearx/cloudconfig/bean/i", "com.oplus.nearx.cloudconfig-proto-wire"}, k = 1, mv = {1, 4, 0})
public final class PluginInfo extends Message {
    public static final com.oplus.nearx.protobuff.wire.g ADAPTER;
    public static final i Companion;
    private final String md5;
    private final String path;
    private final String pluginName;
    private final Long size;

    static {
        i iVar = new i();
        Companion = iVar;
        ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, iVar.getClass(), 2);
    }

    public PluginInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PluginInfo copy$default(PluginInfo pluginInfo, String str, String str2, Long l4, String str3, ByteString byteString, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = pluginInfo.pluginName;
        }
        if ((i9 & 2) != 0) {
            str2 = pluginInfo.md5;
        }
        String str4 = str2;
        if ((i9 & 4) != 0) {
            l4 = pluginInfo.size;
        }
        Long l10 = l4;
        if ((i9 & 8) != 0) {
            str3 = pluginInfo.path;
        }
        String str5 = str3;
        if ((i9 & 16) != 0) {
            byteString = pluginInfo.unknownFields();
            kotlin.jvm.internal.j.c(byteString, "this.unknownFields()");
        }
        return pluginInfo.copy(str, str4, l10, str5, byteString);
    }

    public final PluginInfo copy(String pluginName, String md5, Long size, String path, ByteString unknownFields) {
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
        return new PluginInfo(pluginName, md5, size, path, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof PluginInfo)) {
            return false;
        }
        PluginInfo pluginInfo = (PluginInfo) other;
        return kotlin.jvm.internal.j.b(unknownFields(), pluginInfo.unknownFields()) && kotlin.jvm.internal.j.b(this.pluginName, pluginInfo.pluginName) && kotlin.jvm.internal.j.b(this.md5, pluginInfo.md5) && kotlin.jvm.internal.j.b(this.size, pluginInfo.size) && kotlin.jvm.internal.j.b(this.path, pluginInfo.path);
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPluginName() {
        return this.pluginName;
    }

    public final Long getSize() {
        return this.size;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        String str = this.pluginName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        String str2 = this.md5;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 37;
        Long l4 = this.size;
        int iHashCode3 = (iHashCode2 + (l4 != null ? l4.hashCode() : 0)) * 37;
        String str3 = this.path;
        int iHashCode4 = iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.oplus.nearx.protobuff.wire.Message
    public /* synthetic */ com.oplus.nearx.protobuff.wire.c newBuilder() {
        if (m32newBuilder() == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // com.oplus.nearx.protobuff.wire.Message
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.pluginName != null) {
            androidx.view.e.B(new StringBuilder("pluginName="), this.pluginName, arrayList);
        }
        if (this.md5 != null) {
            androidx.view.e.B(new StringBuilder("md5="), this.md5, arrayList);
        }
        if (this.size != null) {
            arrayList.add("size=" + this.size);
        }
        if (this.path != null) {
            androidx.view.e.B(new StringBuilder("path="), this.path, arrayList);
        }
        return n.D0(arrayList, ", ", "PluginInfo{", "}", null, 56);
    }

    public /* synthetic */ PluginInfo(String str, String str2, Long l4, String str3, ByteString byteString, int i9, kotlin.jvm.internal.f fVar) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : str2, (i9 & 4) != 0 ? null : l4, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m32newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginInfo(String str, String str2, Long l4, String str3, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        kotlin.jvm.internal.j.h(unknownFields, "unknownFields");
        this.pluginName = str;
        this.md5 = str2;
        this.size = l4;
        this.path = str3;
    }
}
