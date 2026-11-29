package com.heytap.nearx.tangramconfig.bean;

import androidx.view.e;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.ProtoReader;
import com.heytap.nearx.protobuff.wire.ProtoWriter;
import com.heytap.nearx.protobuff.wire.WireField;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.n;
import okio.ByteString;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010Ja\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0002H\u0017J\b\u0010#\u001a\u00020\u0004H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u000b\u0010\u0018R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006%"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/TapManifest;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "artifactId", "", "artifactVersion", "", "pluginList", "", "Lcom/heytap/nearx/tangramconfig/bean/PluginInfo;", "extInfo", "isEnable", "", "exceptionStateCode", "unknownFields", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Lokio/ByteString;)V", "getArtifactId", "()Ljava/lang/String;", "getArtifactVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExceptionStateCode", "getExtInfo", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPluginList", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/tangramconfig/bean/TapManifest;", "equals", "other", "", "hashCode", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TapManifest extends Message {
    public static final ProtoAdapter<TapManifest> ADAPTER;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 1)
    private final String artifactId;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 2)
    private final Integer artifactVersion;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 6)
    private final Integer exceptionStateCode;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 4)
    private final String extInfo;

    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#BOOL", tag = 5)
    private final Boolean isEnable;

    @WireField(adapter = "com.heytap.nearx.tangramconfig.PluginInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    private final List<PluginInfo> pluginList;

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final Class<?> cls = companion.getClass();
        ADAPTER = new ProtoAdapter<TapManifest>(fieldEncoding, cls) { // from class: com.heytap.nearx.tangramconfig.bean.TapManifest$Companion$ADAPTER$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public TapManifest decode(final ProtoReader reader) throws IOException {
                j.g(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                final ArrayList arrayList = new ArrayList();
                final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                final Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                final Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
                return new TapManifest((String) ref$ObjectRef.element, (Integer) ref$ObjectRef2.element, arrayList, (String) ref$ObjectRef3.element, (Boolean) ref$ObjectRef4.element, (Integer) ref$ObjectRef5.element, WireUtilKt.forEachTag(reader, new b() { // from class: com.heytap.nearx.tangramconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).intValue());
                    }

                    /* JADX WARN: Type inference failed for: r2v11, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v13, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.Object] */
                    public final Object invoke(int i9) throws IOException {
                        n nVar = n.f10928a;
                        switch (i9) {
                            case 1:
                                ref$ObjectRef.element = ProtoAdapter.STRING.decode(reader);
                                return nVar;
                            case 2:
                                ref$ObjectRef2.element = ProtoAdapter.INT32.decode(reader);
                                return nVar;
                            case 3:
                                List<PluginInfo> list = arrayList;
                                PluginInfo pluginInfoDecode = PluginInfo.ADAPTER.decode(reader);
                                j.f(pluginInfoDecode, "ADAPTER.decode(reader)");
                                return Boolean.valueOf(list.add(pluginInfoDecode));
                            case 4:
                                ref$ObjectRef3.element = ProtoAdapter.STRING.decode(reader);
                                return nVar;
                            case 5:
                                ref$ObjectRef4.element = ProtoAdapter.BOOL.decode(reader);
                                return nVar;
                            case 6:
                                ref$ObjectRef5.element = ProtoAdapter.INT32.decode(reader);
                                return nVar;
                            default:
                                WireUtilKt.readUnknownField(reader, i9);
                                return nVar;
                        }
                    }
                }));
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public void encode(ProtoWriter writer, TapManifest value) throws IOException {
                j.g(writer, "writer");
                j.g(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                protoAdapter.encodeWithTag(writer, 1, value.getArtifactId());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
                protoAdapter2.encodeWithTag(writer, 2, value.getArtifactVersion());
                PluginInfo.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.getPluginList());
                protoAdapter.encodeWithTag(writer, 4, value.getExtInfo());
                ProtoAdapter.BOOL.encodeWithTag(writer, 5, value.getIsEnable());
                protoAdapter2.encodeWithTag(writer, 6, value.getExceptionStateCode());
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public int encodedSize(TapManifest value) {
                j.g(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, value.getArtifactId());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
                int iEncodedSizeWithTag2 = protoAdapter2.encodedSizeWithTag(6, value.getExceptionStateCode()) + ProtoAdapter.BOOL.encodedSizeWithTag(5, value.getIsEnable()) + protoAdapter.encodedSizeWithTag(4, value.getExtInfo()) + PluginInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, value.getPluginList()) + protoAdapter2.encodedSizeWithTag(2, value.getArtifactVersion()) + iEncodedSizeWithTag;
                ByteString byteStringUnknownFields = value.unknownFields();
                j.f(byteStringUnknownFields, "value.unknownFields()");
                return Okio_api_250Kt.sizes(byteStringUnknownFields) + iEncodedSizeWithTag2;
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public TapManifest redact(TapManifest value) {
                j.g(value, "value");
                return TapManifest.copy$default(value, null, null, WireUtilKt.redactElements(value.getPluginList(), PluginInfo.ADAPTER), null, null, null, ByteString.EMPTY, 59, null);
            }
        };
    }

    public TapManifest() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TapManifest copy$default(TapManifest tapManifest, String str, Integer num, List list, String str2, Boolean bool, Integer num2, ByteString byteString, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = tapManifest.artifactId;
        }
        if ((i9 & 2) != 0) {
            num = tapManifest.artifactVersion;
        }
        Integer num3 = num;
        if ((i9 & 4) != 0) {
            list = tapManifest.pluginList;
        }
        List list2 = list;
        if ((i9 & 8) != 0) {
            str2 = tapManifest.extInfo;
        }
        String str3 = str2;
        if ((i9 & 16) != 0) {
            bool = tapManifest.isEnable;
        }
        Boolean bool2 = bool;
        if ((i9 & 32) != 0) {
            num2 = tapManifest.exceptionStateCode;
        }
        Integer num4 = num2;
        if ((i9 & 64) != 0) {
            byteString = tapManifest.unknownFields();
            j.f(byteString, "this.unknownFields()");
        }
        return tapManifest.copy(str, num3, list2, str3, bool2, num4, byteString);
    }

    public final TapManifest copy(String artifactId, Integer artifactVersion, List<PluginInfo> pluginList, String extInfo, Boolean isEnable, Integer exceptionStateCode, ByteString unknownFields) {
        j.g(pluginList, "pluginList");
        j.g(unknownFields, "unknownFields");
        return new TapManifest(artifactId, artifactVersion, pluginList, extInfo, isEnable, exceptionStateCode, unknownFields);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof TapManifest)) {
            return false;
        }
        TapManifest tapManifest = (TapManifest) other;
        return j.b(unknownFields(), tapManifest.unknownFields()) && j.b(this.artifactId, tapManifest.artifactId) && j.b(this.artifactVersion, tapManifest.artifactVersion) && j.b(this.pluginList, tapManifest.pluginList) && j.b(this.extInfo, tapManifest.extInfo) && j.b(this.isEnable, tapManifest.isEnable) && j.b(this.exceptionStateCode, tapManifest.exceptionStateCode);
    }

    public final String getArtifactId() {
        return this.artifactId;
    }

    public final Integer getArtifactVersion() {
        return this.artifactVersion;
    }

    public final Integer getExceptionStateCode() {
        return this.exceptionStateCode;
    }

    public final String getExtInfo() {
        return this.extInfo;
    }

    public final List<PluginInfo> getPluginList() {
        return this.pluginList;
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        String str = this.artifactId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        Integer num = this.artifactVersion;
        int iHashCode2 = (this.pluginList.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 37)) * 37;
        String str2 = this.extInfo;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        Boolean bool = this.isEnable;
        int iHashCode4 = (iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 37;
        Integer num2 = this.exceptionStateCode;
        int iHashCode5 = iHashCode4 + (num2 != null ? num2.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: isEnable, reason: from getter */
    public final Boolean getIsEnable() {
        return this.isEnable;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return (Message.Builder) m16newBuilder();
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.artifactId != null) {
            e.B(new StringBuilder("artifactId="), this.artifactId, arrayList);
        }
        if (this.artifactVersion != null) {
            arrayList.add("artifactVersion=" + this.artifactVersion);
        }
        if (!this.pluginList.isEmpty()) {
            arrayList.add("pluginList=" + this.pluginList);
        }
        if (this.extInfo != null) {
            e.B(new StringBuilder("extInfo="), this.extInfo, arrayList);
        }
        if (this.isEnable != null) {
            arrayList.add("isEnable=" + this.isEnable);
        }
        if (this.exceptionStateCode != null) {
            arrayList.add("exceptionStateCode=" + this.exceptionStateCode);
        }
        return kotlin.collections.n.D0(arrayList, ", ", "TapManifest{", "}", null, 56);
    }

    public TapManifest(String str, Integer num, List list, String str2, Boolean bool, Integer num2, ByteString byteString, int i9, f fVar) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : num, (i9 & 4) != 0 ? EmptyList.INSTANCE : list, (i9 & 8) != 0 ? null : str2, (i9 & 16) != 0 ? null : bool, (i9 & 32) != 0 ? null : num2, (i9 & 64) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m16newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapManifest(String str, Integer num, List<PluginInfo> pluginList, String str2, Boolean bool, Integer num2, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        j.g(pluginList, "pluginList");
        j.g(unknownFields, "unknownFields");
        this.artifactId = str;
        this.artifactVersion = num;
        this.pluginList = pluginList;
        this.extInfo = str2;
        this.isEnable = bool;
        this.exceptionStateCode = num2;
    }
}
