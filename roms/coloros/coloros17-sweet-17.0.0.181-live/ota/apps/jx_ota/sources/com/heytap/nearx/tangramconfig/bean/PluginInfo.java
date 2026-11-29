package com.heytap.nearx.tangramconfig.bean;

import androidx.view.e;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.ProtoReader;
import com.heytap.nearx.protobuff.wire.ProtoWriter;
import com.heytap.nearx.protobuff.wire.WireField;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.n;
import okio.ByteString;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJE\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0017J\b\u0010\u001c\u001a\u00020\u0004H\u0016R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/PluginInfo;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "pluginName", "", "md5", "size", "", Constants.MessagerConstants.PATH_KEY, "unknownFields", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lokio/ByteString;)V", "getMd5", "()Ljava/lang/String;", "getPath", "getPluginName", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lokio/ByteString;)Lcom/heytap/nearx/tangramconfig/bean/PluginInfo;", "equals", "", "other", "", "hashCode", "", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PluginInfo extends Message {
    public static final ProtoAdapter<PluginInfo> ADAPTER;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 2)
    private final String md5;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 4)
    private final String path;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 1)
    private final String pluginName;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#UINT64", tag = 3)
    private final Long size;

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final Class<?> cls = companion.getClass();
        ADAPTER = new ProtoAdapter<PluginInfo>(fieldEncoding, cls) { // from class: com.heytap.nearx.tangramconfig.bean.PluginInfo$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public PluginInfo decode(final ProtoReader reader) throws IOException {
                j.g(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                final Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                return new PluginInfo((String) ref$ObjectRef.element, (String) ref$ObjectRef2.element, (Long) ref$ObjectRef3.element, (String) ref$ObjectRef4.element, WireUtilKt.forEachTag(reader, new b() { // from class: com.heytap.nearx.tangramconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return n.f10928a;
                    }

                    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Object] */
                    public final void invoke(int i9) {
                        if (i9 == 1) {
                            ref$ObjectRef.element = ProtoAdapter.STRING.decode(reader);
                            return;
                        }
                        if (i9 == 2) {
                            ref$ObjectRef2.element = ProtoAdapter.STRING.decode(reader);
                        } else if (i9 == 3) {
                            ref$ObjectRef3.element = ProtoAdapter.UINT64.decode(reader);
                        } else if (i9 != 4) {
                            WireUtilKt.readUnknownField(reader, i9);
                        } else {
                            ref$ObjectRef4.element = ProtoAdapter.STRING.decode(reader);
                        }
                    }
                }));
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public void encode(ProtoWriter writer, PluginInfo value) throws IOException {
                j.g(writer, "writer");
                j.g(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                protoAdapter.encodeWithTag(writer, 1, value.getPluginName());
                protoAdapter.encodeWithTag(writer, 2, value.getMd5());
                ProtoAdapter.UINT64.encodeWithTag(writer, 3, value.getSize());
                protoAdapter.encodeWithTag(writer, 4, value.getPath());
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public int encodedSize(PluginInfo value) {
                j.g(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(4, value.getPath()) + ProtoAdapter.UINT64.encodedSizeWithTag(3, value.getSize()) + protoAdapter.encodedSizeWithTag(2, value.getMd5()) + protoAdapter.encodedSizeWithTag(1, value.getPluginName());
                ByteString byteStringUnknownFields = value.unknownFields();
                j.f(byteStringUnknownFields, "value.unknownFields()");
                return Okio_api_250Kt.sizes(byteStringUnknownFields) + iEncodedSizeWithTag;
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public PluginInfo redact(PluginInfo value) {
                j.g(value, "value");
                return PluginInfo.copy$default(value, null, null, null, null, ByteString.EMPTY, 15, null);
            }
        };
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
            j.f(byteString, "this.unknownFields()");
        }
        return pluginInfo.copy(str, str4, l10, str5, byteString);
    }

    public final PluginInfo copy(String pluginName, String md5, Long size, String path, ByteString unknownFields) {
        j.g(unknownFields, "unknownFields");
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
        return j.b(unknownFields(), pluginInfo.unknownFields()) && j.b(this.pluginName, pluginInfo.pluginName) && j.b(this.md5, pluginInfo.md5) && j.b(this.size, pluginInfo.size) && j.b(this.path, pluginInfo.path);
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

    @Override // com.heytap.nearx.protobuff.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return (Message.Builder) m15newBuilder();
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.pluginName != null) {
            e.B(new StringBuilder("pluginName="), this.pluginName, arrayList);
        }
        if (this.md5 != null) {
            e.B(new StringBuilder("md5="), this.md5, arrayList);
        }
        if (this.size != null) {
            arrayList.add("size=" + this.size);
        }
        if (this.path != null) {
            e.B(new StringBuilder("path="), this.path, arrayList);
        }
        return kotlin.collections.n.D0(arrayList, ", ", "PluginInfo{", "}", null, 56);
    }

    public /* synthetic */ PluginInfo(String str, String str2, Long l4, String str3, ByteString byteString, int i9, f fVar) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : str2, (i9 & 4) != 0 ? null : l4, (i9 & 8) != 0 ? null : str3, (i9 & 16) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m15newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginInfo(String str, String str2, Long l4, String str3, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        j.g(unknownFields, "unknownFields");
        this.pluginName = str;
        this.md5 = str2;
        this.size = l4;
        this.path = str3;
    }
}
