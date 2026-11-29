package com.oplus.nearx.cloudconfig.bean;

import com.oplus.nearx.protobuff.wire.FieldEncoding;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.n;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.oplus.nearx.protobuff.wire.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7889k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(FieldEncoding fieldEncoding, Class cls, int i9) {
        super(fieldEncoding, cls);
        this.f7889k = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.nearx.protobuff.wire.g
    public final Object b(final com.oplus.nearx.protobuff.wire.h reader) {
        switch (this.f7889k) {
            case 0:
                kotlin.jvm.internal.j.h(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = null;
                final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                ref$ObjectRef2.element = null;
                return new CheckUpdateConfigItem((String) ref$ObjectRef.element, (Integer) ref$ObjectRef2.element, re.c.A(reader, new sf.b() { // from class: com.oplus.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return n.f10928a;
                    }

                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Integer] */
                    public final void invoke(int i9) {
                        if (i9 == 1) {
                            ref$ObjectRef.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                        } else if (i9 != 2) {
                            re.c.V(reader);
                        } else {
                            ref$ObjectRef2.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                        }
                    }
                }));
            case 1:
                kotlin.jvm.internal.j.h(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                ref$ObjectRef3.element = null;
                final ArrayList arrayList = new ArrayList();
                final Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                ref$ObjectRef4.element = null;
                final Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
                ref$ObjectRef5.element = null;
                return new CheckUpdateConfigResponse((Integer) ref$ObjectRef3.element, arrayList, (String) ref$ObjectRef4.element, (Integer) ref$ObjectRef5.element, re.c.A(reader, new sf.b() { // from class: com.oplus.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).intValue());
                    }

                    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.String] */
                    public final Object invoke(int i9) {
                        n nVar = n.f10928a;
                        if (i9 == 1) {
                            ref$ObjectRef3.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                            return nVar;
                        }
                        if (i9 == 2) {
                            List list = arrayList;
                            Object objB = UpdateConfigItem.ADAPTER.b(reader);
                            kotlin.jvm.internal.j.c(objB, "UpdateConfigItem.ADAPTER.decode(reader)");
                            return Boolean.valueOf(list.add(objB));
                        }
                        if (i9 == 3) {
                            ref$ObjectRef4.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                            return nVar;
                        }
                        if (i9 != 4) {
                            re.c.V(reader);
                            return nVar;
                        }
                        ref$ObjectRef5.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                        return nVar;
                    }
                }));
            case 2:
                kotlin.jvm.internal.j.h(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
                ref$ObjectRef6.element = null;
                final Ref$ObjectRef ref$ObjectRef7 = new Ref$ObjectRef();
                ref$ObjectRef7.element = null;
                final Ref$ObjectRef ref$ObjectRef8 = new Ref$ObjectRef();
                ref$ObjectRef8.element = null;
                final Ref$ObjectRef ref$ObjectRef9 = new Ref$ObjectRef();
                ref$ObjectRef9.element = null;
                return new PluginInfo((String) ref$ObjectRef6.element, (String) ref$ObjectRef7.element, (Long) ref$ObjectRef8.element, (String) ref$ObjectRef9.element, re.c.A(reader, new sf.b() { // from class: com.oplus.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return n.f10928a;
                    }

                    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.Long] */
                    public final void invoke(int i9) {
                        if (i9 == 1) {
                            ref$ObjectRef6.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                            return;
                        }
                        if (i9 == 2) {
                            ref$ObjectRef7.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                        } else if (i9 == 3) {
                            ref$ObjectRef8.element = (Long) com.oplus.nearx.protobuff.wire.g.f7910g.b(reader);
                        } else if (i9 != 4) {
                            re.c.V(reader);
                        } else {
                            ref$ObjectRef9.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                        }
                    }
                }));
            case 3:
                kotlin.jvm.internal.j.h(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef10 = new Ref$ObjectRef();
                ref$ObjectRef10.element = null;
                final Ref$ObjectRef ref$ObjectRef11 = new Ref$ObjectRef();
                ref$ObjectRef11.element = null;
                final Ref$ObjectRef ref$ObjectRef12 = new Ref$ObjectRef();
                ref$ObjectRef12.element = null;
                final Ref$ObjectRef ref$ObjectRef13 = new Ref$ObjectRef();
                ref$ObjectRef13.element = null;
                final Ref$ObjectRef ref$ObjectRef14 = new Ref$ObjectRef();
                ref$ObjectRef14.element = null;
                final Ref$ObjectRef ref$ObjectRef15 = new Ref$ObjectRef();
                ref$ObjectRef15.element = null;
                final Ref$ObjectRef ref$ObjectRef16 = new Ref$ObjectRef();
                ref$ObjectRef16.element = null;
                final Ref$ObjectRef ref$ObjectRef17 = new Ref$ObjectRef();
                ref$ObjectRef17.element = null;
                final Ref$ObjectRef ref$ObjectRef18 = new Ref$ObjectRef();
                ref$ObjectRef18.element = null;
                final Ref$ObjectRef ref$ObjectRef19 = new Ref$ObjectRef();
                ref$ObjectRef19.element = null;
                final Ref$ObjectRef ref$ObjectRef20 = new Ref$ObjectRef();
                ref$ObjectRef20.element = null;
                return new SystemCondition((String) ref$ObjectRef10.element, (Integer) ref$ObjectRef11.element, (String) ref$ObjectRef12.element, (String) ref$ObjectRef13.element, (String) ref$ObjectRef14.element, (String) ref$ObjectRef15.element, (Integer) ref$ObjectRef16.element, (String) ref$ObjectRef17.element, (String) ref$ObjectRef18.element, (Integer) ref$ObjectRef19.element, (Integer) ref$ObjectRef20.element, re.c.A(reader, new sf.b() { // from class: com.oplus.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return n.f10928a;
                    }

                    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v21, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v24, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v27, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v30, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v33, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.String] */
                    public final void invoke(int i9) {
                        switch (i9) {
                            case 1:
                                ref$ObjectRef10.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 2:
                                ref$ObjectRef11.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            case 3:
                                ref$ObjectRef12.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 4:
                                ref$ObjectRef13.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 5:
                                ref$ObjectRef14.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 6:
                                ref$ObjectRef15.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 7:
                                ref$ObjectRef16.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            case 8:
                                ref$ObjectRef17.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 9:
                                ref$ObjectRef18.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 10:
                                ref$ObjectRef19.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            case 11:
                                ref$ObjectRef20.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            default:
                                re.c.V(reader);
                                break;
                        }
                    }
                }));
            case 4:
                kotlin.jvm.internal.j.h(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef21 = new Ref$ObjectRef();
                ref$ObjectRef21.element = null;
                final Ref$ObjectRef ref$ObjectRef22 = new Ref$ObjectRef();
                ref$ObjectRef22.element = null;
                final ArrayList arrayList2 = new ArrayList();
                final Ref$ObjectRef ref$ObjectRef23 = new Ref$ObjectRef();
                ref$ObjectRef23.element = null;
                final Ref$ObjectRef ref$ObjectRef24 = new Ref$ObjectRef();
                ref$ObjectRef24.element = null;
                final Ref$ObjectRef ref$ObjectRef25 = new Ref$ObjectRef();
                ref$ObjectRef25.element = null;
                return new TapManifest((String) ref$ObjectRef21.element, (Integer) ref$ObjectRef22.element, arrayList2, (String) ref$ObjectRef23.element, (Boolean) ref$ObjectRef24.element, (Integer) ref$ObjectRef25.element, re.c.A(reader, new sf.b() { // from class: com.oplus.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).intValue());
                    }

                    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r2v15, types: [T, java.lang.Boolean] */
                    /* JADX WARN: Type inference failed for: r2v18, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Integer] */
                    public final Object invoke(int i9) {
                        n nVar = n.f10928a;
                        switch (i9) {
                            case 1:
                                ref$ObjectRef21.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                return nVar;
                            case 2:
                                ref$ObjectRef22.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                return nVar;
                            case 3:
                                List list = arrayList2;
                                Object objB = PluginInfo.ADAPTER.b(reader);
                                kotlin.jvm.internal.j.c(objB, "PluginInfo.ADAPTER.decode(reader)");
                                return Boolean.valueOf(list.add(objB));
                            case 4:
                                ref$ObjectRef23.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                return nVar;
                            case 5:
                                ref$ObjectRef24.element = (Boolean) com.oplus.nearx.protobuff.wire.g.d.b(reader);
                                return nVar;
                            case 6:
                                ref$ObjectRef25.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                return nVar;
                            default:
                                re.c.V(reader);
                                return nVar;
                        }
                    }
                }));
            default:
                kotlin.jvm.internal.j.h(reader, "reader");
                final Ref$ObjectRef ref$ObjectRef26 = new Ref$ObjectRef();
                ref$ObjectRef26.element = null;
                final Ref$ObjectRef ref$ObjectRef27 = new Ref$ObjectRef();
                ref$ObjectRef27.element = null;
                final Ref$ObjectRef ref$ObjectRef28 = new Ref$ObjectRef();
                ref$ObjectRef28.element = null;
                final Ref$ObjectRef ref$ObjectRef29 = new Ref$ObjectRef();
                ref$ObjectRef29.element = null;
                final Ref$ObjectRef ref$ObjectRef30 = new Ref$ObjectRef();
                ref$ObjectRef30.element = null;
                final Ref$ObjectRef ref$ObjectRef31 = new Ref$ObjectRef();
                ref$ObjectRef31.element = null;
                final Ref$ObjectRef ref$ObjectRef32 = new Ref$ObjectRef();
                ref$ObjectRef32.element = null;
                return new UpdateConfigItem((String) ref$ObjectRef26.element, (Integer) ref$ObjectRef27.element, (String) ref$ObjectRef28.element, (String) ref$ObjectRef29.element, (Integer) ref$ObjectRef30.element, (Integer) ref$ObjectRef31.element, (Integer) ref$ObjectRef32.element, re.c.A(reader, new sf.b() { // from class: com.oplus.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return n.f10928a;
                    }

                    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v21, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.String] */
                    public final void invoke(int i9) {
                        switch (i9) {
                            case 1:
                                ref$ObjectRef26.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 2:
                                ref$ObjectRef27.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            case 3:
                                ref$ObjectRef28.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 4:
                                ref$ObjectRef29.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                                break;
                            case 5:
                                ref$ObjectRef30.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            case 6:
                                ref$ObjectRef31.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            case 7:
                                ref$ObjectRef32.element = (Integer) com.oplus.nearx.protobuff.wire.g.f7908e.b(reader);
                                break;
                            default:
                                re.c.V(reader);
                                break;
                        }
                    }
                }));
        }
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final void d(a0.d writer, Object obj) {
        switch (this.f7889k) {
            case 0:
                CheckUpdateConfigItem value = (CheckUpdateConfigItem) obj;
                kotlin.jvm.internal.j.h(writer, "writer");
                kotlin.jvm.internal.j.h(value, "value");
                com.oplus.nearx.protobuff.wire.g.f7912i.f(writer, 1, value.getConfig_code());
                com.oplus.nearx.protobuff.wire.g.f7908e.f(writer, 2, value.getVersion());
                writer.t(value.unknownFields());
                break;
            case 1:
                CheckUpdateConfigResponse value2 = (CheckUpdateConfigResponse) obj;
                kotlin.jvm.internal.j.h(writer, "writer");
                kotlin.jvm.internal.j.h(value2, "value");
                com.oplus.nearx.protobuff.wire.d dVar = com.oplus.nearx.protobuff.wire.g.f7908e;
                dVar.f(writer, 1, value2.getError_code());
                UpdateConfigItem.ADAPTER.a().f(writer, 2, value2.getItem_list());
                com.oplus.nearx.protobuff.wire.g.f7912i.f(writer, 3, value2.getProduct_id());
                dVar.f(writer, 4, value2.getProduct_max_version());
                writer.t(value2.unknownFields());
                break;
            case 2:
                PluginInfo value3 = (PluginInfo) obj;
                kotlin.jvm.internal.j.h(writer, "writer");
                kotlin.jvm.internal.j.h(value3, "value");
                com.oplus.nearx.protobuff.wire.d dVar2 = com.oplus.nearx.protobuff.wire.g.f7912i;
                dVar2.f(writer, 1, value3.getPluginName());
                dVar2.f(writer, 2, value3.getMd5());
                com.oplus.nearx.protobuff.wire.g.f7910g.f(writer, 3, value3.getSize());
                dVar2.f(writer, 4, value3.getPath());
                writer.t(value3.unknownFields());
                break;
            case 3:
                SystemCondition value4 = (SystemCondition) obj;
                kotlin.jvm.internal.j.h(writer, "writer");
                kotlin.jvm.internal.j.h(value4, "value");
                com.oplus.nearx.protobuff.wire.d dVar3 = com.oplus.nearx.protobuff.wire.g.f7912i;
                dVar3.f(writer, 1, value4.getPackage_name());
                com.oplus.nearx.protobuff.wire.d dVar4 = com.oplus.nearx.protobuff.wire.g.f7908e;
                dVar4.f(writer, 2, value4.getVersion_code());
                dVar3.f(writer, 3, value4.getBuild_number());
                dVar3.f(writer, 4, value4.getChannel_id());
                dVar3.f(writer, 5, value4.getPlatform_brand());
                dVar3.f(writer, 6, value4.getPlatform_os_version());
                dVar4.f(writer, 7, value4.getPlatform_android_version());
                dVar3.f(writer, 8, value4.getModel());
                dVar3.f(writer, 9, value4.getRegion_code());
                dVar4.f(writer, 10, value4.getAdg_model());
                dVar4.f(writer, 11, value4.getPreview());
                writer.t(value4.unknownFields());
                break;
            case 4:
                TapManifest value5 = (TapManifest) obj;
                kotlin.jvm.internal.j.h(writer, "writer");
                kotlin.jvm.internal.j.h(value5, "value");
                com.oplus.nearx.protobuff.wire.d dVar5 = com.oplus.nearx.protobuff.wire.g.f7912i;
                dVar5.f(writer, 1, value5.getArtifactId());
                com.oplus.nearx.protobuff.wire.d dVar6 = com.oplus.nearx.protobuff.wire.g.f7908e;
                dVar6.f(writer, 2, value5.getArtifactVersion());
                PluginInfo.ADAPTER.a().f(writer, 3, value5.getPluginList());
                dVar5.f(writer, 4, value5.getExtInfo());
                com.oplus.nearx.protobuff.wire.g.d.f(writer, 5, value5.isEnable());
                dVar6.f(writer, 6, value5.getExceptionStateCode());
                writer.t(value5.unknownFields());
                break;
            default:
                UpdateConfigItem value6 = (UpdateConfigItem) obj;
                kotlin.jvm.internal.j.h(writer, "writer");
                kotlin.jvm.internal.j.h(value6, "value");
                com.oplus.nearx.protobuff.wire.d dVar7 = com.oplus.nearx.protobuff.wire.g.f7912i;
                dVar7.f(writer, 1, value6.getConfig_code());
                com.oplus.nearx.protobuff.wire.d dVar8 = com.oplus.nearx.protobuff.wire.g.f7908e;
                dVar8.f(writer, 2, value6.getVersion());
                dVar7.f(writer, 3, value6.getUrl());
                dVar7.f(writer, 4, value6.getPub_key());
                dVar8.f(writer, 5, value6.getInterval_time());
                dVar8.f(writer, 6, value6.getType());
                dVar8.f(writer, 7, value6.getDownload_under_wifi());
                writer.t(value6.unknownFields());
                break;
        }
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final int g(Object obj) {
        switch (this.f7889k) {
            case 0:
                CheckUpdateConfigItem value = (CheckUpdateConfigItem) obj;
                kotlin.jvm.internal.j.h(value, "value");
                int iH = com.oplus.nearx.protobuff.wire.g.f7908e.h(2, value.getVersion()) + com.oplus.nearx.protobuff.wire.g.f7912i.h(1, value.getConfig_code());
                ByteString byteStringUnknownFields = value.unknownFields();
                kotlin.jvm.internal.j.c(byteStringUnknownFields, "value.unknownFields()");
                return byteStringUnknownFields.size() + iH;
            case 1:
                CheckUpdateConfigResponse value2 = (CheckUpdateConfigResponse) obj;
                kotlin.jvm.internal.j.h(value2, "value");
                com.oplus.nearx.protobuff.wire.d dVar = com.oplus.nearx.protobuff.wire.g.f7908e;
                int iH2 = dVar.h(4, value2.getProduct_max_version()) + com.oplus.nearx.protobuff.wire.g.f7912i.h(3, value2.getProduct_id()) + UpdateConfigItem.ADAPTER.a().h(2, value2.getItem_list()) + dVar.h(1, value2.getError_code());
                ByteString byteStringUnknownFields2 = value2.unknownFields();
                kotlin.jvm.internal.j.c(byteStringUnknownFields2, "value.unknownFields()");
                return byteStringUnknownFields2.size() + iH2;
            case 2:
                PluginInfo value3 = (PluginInfo) obj;
                kotlin.jvm.internal.j.h(value3, "value");
                com.oplus.nearx.protobuff.wire.d dVar2 = com.oplus.nearx.protobuff.wire.g.f7912i;
                int iH3 = dVar2.h(4, value3.getPath()) + com.oplus.nearx.protobuff.wire.g.f7910g.h(3, value3.getSize()) + dVar2.h(2, value3.getMd5()) + dVar2.h(1, value3.getPluginName());
                ByteString byteStringUnknownFields3 = value3.unknownFields();
                kotlin.jvm.internal.j.c(byteStringUnknownFields3, "value.unknownFields()");
                return byteStringUnknownFields3.size() + iH3;
            case 3:
                SystemCondition value4 = (SystemCondition) obj;
                kotlin.jvm.internal.j.h(value4, "value");
                com.oplus.nearx.protobuff.wire.d dVar3 = com.oplus.nearx.protobuff.wire.g.f7912i;
                int iH4 = dVar3.h(1, value4.getPackage_name());
                com.oplus.nearx.protobuff.wire.d dVar4 = com.oplus.nearx.protobuff.wire.g.f7908e;
                int iH5 = dVar4.h(11, value4.getPreview()) + dVar4.h(10, value4.getAdg_model()) + dVar3.h(9, value4.getRegion_code()) + dVar3.h(8, value4.getModel()) + dVar4.h(7, value4.getPlatform_android_version()) + dVar3.h(6, value4.getPlatform_os_version()) + dVar3.h(5, value4.getPlatform_brand()) + dVar3.h(4, value4.getChannel_id()) + dVar3.h(3, value4.getBuild_number()) + dVar4.h(2, value4.getVersion_code()) + iH4;
                ByteString byteStringUnknownFields4 = value4.unknownFields();
                kotlin.jvm.internal.j.c(byteStringUnknownFields4, "value.unknownFields()");
                return byteStringUnknownFields4.size() + iH5;
            case 4:
                TapManifest value5 = (TapManifest) obj;
                kotlin.jvm.internal.j.h(value5, "value");
                com.oplus.nearx.protobuff.wire.d dVar5 = com.oplus.nearx.protobuff.wire.g.f7912i;
                int iH6 = dVar5.h(1, value5.getArtifactId());
                com.oplus.nearx.protobuff.wire.d dVar6 = com.oplus.nearx.protobuff.wire.g.f7908e;
                int iH7 = dVar6.h(6, value5.getExceptionStateCode()) + com.oplus.nearx.protobuff.wire.g.d.h(5, value5.isEnable()) + dVar5.h(4, value5.getExtInfo()) + PluginInfo.ADAPTER.a().h(3, value5.getPluginList()) + dVar6.h(2, value5.getArtifactVersion()) + iH6;
                ByteString byteStringUnknownFields5 = value5.unknownFields();
                kotlin.jvm.internal.j.c(byteStringUnknownFields5, "value.unknownFields()");
                return byteStringUnknownFields5.size() + iH7;
            default:
                UpdateConfigItem value6 = (UpdateConfigItem) obj;
                kotlin.jvm.internal.j.h(value6, "value");
                com.oplus.nearx.protobuff.wire.d dVar7 = com.oplus.nearx.protobuff.wire.g.f7912i;
                int iH8 = dVar7.h(1, value6.getConfig_code());
                com.oplus.nearx.protobuff.wire.d dVar8 = com.oplus.nearx.protobuff.wire.g.f7908e;
                int iH9 = dVar8.h(7, value6.getDownload_under_wifi()) + dVar8.h(6, value6.getType()) + dVar8.h(5, value6.getInterval_time()) + dVar7.h(4, value6.getPub_key()) + dVar7.h(3, value6.getUrl()) + dVar8.h(2, value6.getVersion()) + iH8;
                ByteString byteStringUnknownFields6 = value6.unknownFields();
                kotlin.jvm.internal.j.c(byteStringUnknownFields6, "value.unknownFields()");
                return byteStringUnknownFields6.size() + iH9;
        }
    }
}
