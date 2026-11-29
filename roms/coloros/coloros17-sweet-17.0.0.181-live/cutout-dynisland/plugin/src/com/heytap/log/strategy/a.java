package com.heytap.log.strategy;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.log.util.g;
import com.oplus.systemui.livealert.seedling.origin.A;
import com.oplus.systemui.livealert.seedling.origin.I;
import com.oplus.systemui.livealert.seedling.origin.w;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.utrace.lib.HLogConst;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public a(com.heytap.log.util.f fVar, String str, String str2) {
        this.e = fVar;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        switch (this.b) {
            case 0:
                e eVar = (e) this.e;
                Context context = (Context) this.d;
                String str = (String) this.c;
                boolean z = false;
                try {
                    try {
                        string = Settings.System.getString(context.getContentResolver(), "hlog_salvage_config");
                    } catch (Throwable th) {
                        e.d("Failed to read salvage config from Settings: " + th);
                        string = "";
                    }
                    e.d("checkSimplifiedConfigMatch: settings -> " + string);
                    if (!TextUtils.isEmpty(string)) {
                        String packageName = context != null ? context.getPackageName() : "";
                        if (!TextUtils.isEmpty(packageName)) {
                            JSONArray jSONArray = new JSONArray(string);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString(HLogConst.KEY_TRACE_PKG, "");
                                    String strOptString2 = jSONObjectOptJSONObject.optString(HLogConst.KEY_BUSINESS, "");
                                    long jOptLong = jSONObjectOptJSONObject.optLong("traceId", -1L);
                                    boolean zEquals = !TextUtils.isEmpty(strOptString) ? strOptString.equals(packageName) : false;
                                    boolean zEquals2 = (TextUtils.isEmpty(str) || TextUtils.isEmpty(strOptString2)) ? true : str.equals(strOptString2);
                                    if (zEquals && zEquals2) {
                                        if (jOptLong > 0) {
                                            if (TextUtils.isEmpty(strOptString2)) {
                                                strOptString2 = str;
                                            }
                                            if (!eVar.k(jOptLong, strOptString2)) {
                                                e.d("checkSimplifiedConfigMatch: found match and local task not exists, pkg=" + packageName + ", business=" + strOptString2 + ", traceId=" + jOptLong);
                                                z = true;
                                            } else {
                                                e.d("checkSimplifiedConfigMatch: found match but local task exists, traceId=" + jOptLong + ", pkg=" + packageName + ", business=" + strOptString2);
                                            }
                                        } else {
                                            e.d("checkSimplifiedConfigMatch: found match but traceId is invalid, traceId=" + jOptLong + ", pkg=" + packageName + ", business=" + str);
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    e.d("checkSimplifiedConfigMatch error: " + th2);
                }
                if (z) {
                    e.d("reQueryKitConfig: found match in Settings and local task not exists, calling syncConfigs");
                    if (e.r(context)) {
                        g.a(new b(eVar, context));
                    } else {
                        g.a(new c(eVar, context, str));
                    }
                } else if (eVar.p(context)) {
                    e.d("reQueryKitConfig: IPC allowed, calling syncConfigs");
                    if (e.r(context)) {
                        g.a(new b(eVar, context));
                    } else {
                        g.a(new c(eVar, context, str));
                    }
                }
                break;
            case 1:
                String str2 = (String) this.c;
                boolean zContains = str2.contains("dto");
                String str3 = (String) this.d;
                com.heytap.log.util.f fVar = (com.heytap.log.util.f) this.e;
                if (zContains) {
                    fVar.a.edit().putString(str2, str3).commit();
                } else {
                    fVar.a.edit().putString(str2, str3).apply();
                }
                break;
            default:
                if (((A) this.d).f) {
                    o.t("Base", "SeedlingSdkController", "ignore init, userId: " + ((A) this.d).c);
                } else {
                    w wVar = ((A) this.d).e;
                    if (wVar != null) {
                        I i2 = (I) this.c;
                        Boolean bool = (Boolean) this.e;
                        Intrinsics.checkNotNull(bool);
                        wVar.invoke(i2, bool);
                    }
                }
                break;
        }
    }

    public a(e eVar, Context context, String str) {
        this.e = eVar;
        this.d = context;
        this.c = str;
    }

    public a(A a, I i, Boolean bool) {
        this.d = a;
        this.c = i;
        this.e = bool;
    }
}
