package com.oplus.nearx.cloudconfig.bean;

import com.oplus.nearx.protobuff.wire.FieldEncoding;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.n;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.oplus.nearx.protobuff.wire.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.oplus.nearx.protobuff.wire.e f7890k;

    public c(FieldEncoding fieldEncoding, Class cls) {
        super(fieldEncoding, cls);
        this.f7890k = new com.oplus.nearx.protobuff.wire.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.nearx.protobuff.wire.g
    public final Object b(final com.oplus.nearx.protobuff.wire.h reader) {
        kotlin.jvm.internal.j.h(reader, "reader");
        final ArrayList arrayList = new ArrayList();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = null;
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = null;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new CheckUpdateConfigRequest(arrayList, (String) ref$ObjectRef.element, (SystemCondition) ref$ObjectRef2.element, linkedHashMap, re.c.A(reader, new sf.b() { // from class: com.oplus.nearx.cloudconfig.bean.CheckUpdateConfigRequest$Companion$ADAPTER$1$decode$unknownFields$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // sf.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v9, types: [T, com.oplus.nearx.cloudconfig.bean.SystemCondition] */
            public final Object invoke(int i9) throws IOException {
                if (i9 == 1) {
                    List list = arrayList;
                    Object objB = CheckUpdateConfigItem.ADAPTER.b(reader);
                    kotlin.jvm.internal.j.c(objB, "CheckUpdateConfigItem.ADAPTER.decode(reader)");
                    return Boolean.valueOf(list.add(objB));
                }
                n nVar = n.f10928a;
                if (i9 == 2) {
                    ref$ObjectRef.element = (String) com.oplus.nearx.protobuff.wire.g.f7912i.b(reader);
                    return nVar;
                }
                if (i9 == 3) {
                    ref$ObjectRef2.element = (SystemCondition) SystemCondition.ADAPTER.b(reader);
                    return nVar;
                }
                if (i9 != 4) {
                    re.c.V(reader);
                    return nVar;
                }
                Map map = linkedHashMap;
                Object objB2 = this.this$0.f7890k.b(reader);
                kotlin.jvm.internal.j.c(objB2, "custom_paramsAdapter.decode(reader)");
                map.putAll((Map) objB2);
                return nVar;
            }
        }));
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final void d(a0.d writer, Object obj) {
        CheckUpdateConfigRequest value = (CheckUpdateConfigRequest) obj;
        kotlin.jvm.internal.j.h(writer, "writer");
        kotlin.jvm.internal.j.h(value, "value");
        CheckUpdateConfigItem.ADAPTER.a().f(writer, 1, value.getItem_list());
        com.oplus.nearx.protobuff.wire.g.f7912i.f(writer, 2, value.getProduct_id());
        SystemCondition.ADAPTER.f(writer, 3, value.getSystem_condition());
        this.f7890k.f(writer, 4, value.getCustom_params());
        writer.t(value.unknownFields());
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final int g(Object obj) {
        CheckUpdateConfigRequest value = (CheckUpdateConfigRequest) obj;
        kotlin.jvm.internal.j.h(value, "value");
        int iH = this.f7890k.h(4, value.getCustom_params()) + SystemCondition.ADAPTER.h(3, value.getSystem_condition()) + com.oplus.nearx.protobuff.wire.g.f7912i.h(2, value.getProduct_id()) + CheckUpdateConfigItem.ADAPTER.a().h(1, value.getItem_list());
        ByteString byteStringUnknownFields = value.unknownFields();
        kotlin.jvm.internal.j.c(byteStringUnknownFields, "value.unknownFields()");
        return byteStringUnknownFields.size() + iH;
    }
}
