package com.pantanal.fundation.internal.json;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0065bc;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.P3;
import com.oplus.systemui.plugins.r8.Tb;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC0206ge a = kotlin.a.b(new Function0<Tb>() { // from class: com.pantanal.fundation.internal.json.JsonUtils$gson$2
        @Override // kotlin.jvm.functions.Function0
        public final Tb invoke() {
            return new Tb();
        }
    });

    public static final Object a(Class cls, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(cls, "cls");
        try {
            JsonAdapter jsonAdapterAdapter = new Moshi.Builder().add(AbstractC0065bc.a).add(new P3(15)).add(new P3(17)).addLast(new KotlinJsonAdapterFactory()).build().adapter(cls);
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "Builder()\n              …            .adapter(cls)");
            return jsonAdapterAdapter.fromJson(json);
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA == null) {
                return null;
            }
            ILog.DefaultImpls.i$default(Oh.b, "JsonUtils", com.heytap.log.a.B("fromJsonString failed,msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
            return null;
        }
    }

    public static final String b(Class cls, Object obj) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        try {
            JsonAdapter jsonAdapterAdapter = new Moshi.Builder().add(AbstractC0065bc.a).add(new P3(15)).add(new P3(17)).addLast(new KotlinJsonAdapterFactory()).build().adapter(cls);
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "Builder()\n              …    .build().adapter(cls)");
            String json = jsonAdapterAdapter.toJson(obj);
            Intrinsics.checkNotNullExpressionValue(json, "jsonAdapter.toJson(bean)");
            return json;
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA == null) {
                return "";
            }
            ILog.DefaultImpls.i$default(Oh.b, "JsonUtils", com.heytap.log.a.B("toJsonString failed,msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
            return "";
        }
    }
}
