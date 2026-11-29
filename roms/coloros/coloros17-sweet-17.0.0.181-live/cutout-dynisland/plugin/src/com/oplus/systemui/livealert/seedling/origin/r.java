package com.oplus.systemui.livealert.seedling.origin;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final com.heytap.log.core.bean.c f = new com.heytap.log.core.bean.c(11);
    public static final Uri g = Uri.parse("content://com.oplus.pantanal.ums.settings/insert_brand_switch");
    public static final Uri h = Uri.parse("content://com.oplus.pantanal.ums.settings/query_brand_settings/");
    public static volatile r i;
    public boolean a;
    public Handler b;
    public volatile com.heytap.log.strategy.f c = k.g;
    public final InterfaceC0206ge d;
    public final InterfaceC0206ge e;

    public r() {
        final int i2 = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.livealert.seedling.origin.n
            public final /* synthetic */ r c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        r rVar = this.c;
                        Handler handler = rVar.b;
                        if (handler == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                            handler = null;
                        }
                        return new p(rVar, handler, 0);
                    default:
                        return new q(0, this.c);
                }
            }
        });
        final int i3 = 1;
        this.e = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.livealert.seedling.origin.n
            public final /* synthetic */ r c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        r rVar = this.c;
                        Handler handler = rVar.b;
                        if (handler == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                            handler = null;
                        }
                        return new p(rVar, handler, 0);
                    default:
                        return new q(0, this.c);
                }
            }
        });
    }

    public static boolean b(String pkgName) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
        if (lVar != null) {
            try {
                PackageInfo packageInfo = lVar.a.getPackageManager().getPackageInfo(pkgName, 4096);
                if (packageInfo != null && (strArr = packageInfo.requestedPermissions) != null) {
                    for (String str : strArr) {
                        if (Intrinsics.areEqual(str, "android.permission.POST_PROMOTED_NOTIFICATIONS")) {
                            return true;
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                com.heytap.log.a.q(8, "PackageManager.NameNotFoundException: ", pkgName, "Origin", "SeedlingConfigHelper");
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final boolean a(Context context, String str, boolean z) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        String string;
        ?? r8 = 0;
        try {
            try {
                cursorQuery = context.getContentResolver().query(h, null, "hostPkgName=?", new String[]{str}, null);
                if (cursorQuery != null) {
                    while (true) {
                        try {
                            if (cursorQuery.moveToNext()) {
                                if (str.equals(cursorQuery.getString(cursorQuery.getColumnIndex("hostPkgName")))) {
                                    string = cursorQuery.getString(cursorQuery.getColumnIndex("brandCode"));
                                    cursorQuery.close();
                                }
                            }
                        } catch (IllegalStateException unused) {
                            com.oplus.systemui.plugins.common.util.o.j("SeedlingConfigHelper", "cursor seedling service failed", null, 12);
                            if (cursorQuery != null) {
                            }
                            string = null;
                            if (string != null) {
                                return false;
                            }
                            return false;
                        } catch (URISyntaxException unused2) {
                            com.oplus.systemui.plugins.common.util.o.j("SeedlingConfigHelper", "cursor seedling service uri " + h + " err", null, 12);
                            if (cursorQuery != null) {
                            }
                            string = null;
                            if (string != null) {
                                return false;
                            }
                            return false;
                        }
                        if (string != null || (!b(str) && !z)) {
                            return false;
                        }
                        Handler handler = this.b;
                        if (handler == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                            handler = null;
                        }
                        handler.post(new o(string, 0));
                        com.oplus.systemui.plugins.common.util.o.d("Base", "SeedlingConfigHelper", "disableSeedling serviceId ".concat(string), null, 8);
                        return true;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
                r8 = context;
                if (r8 != 0) {
                    throw th;
                }
                r8.close();
                throw th;
            }
        } catch (IllegalStateException unused3) {
            cursorQuery = null;
        } catch (URISyntaxException unused4) {
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r8 != 0) {
                throw th;
            }
            r8.close();
            throw th;
        }
        string = null;
        if (string != null) {
            return false;
        }
        return false;
    }

    public final void c() {
        com.heytap.log.strategy.f jVar;
        com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
        if (lVar != null) {
            Context context = lVar.a;
            String string = Settings.Global.getString(context.getContentResolver(), "livealert_disable_seedling");
            if (Intrinsics.areEqual(string, "ALL")) {
                jVar = C0023i.g;
            } else if (string == null || StringsKt.isBlank(string)) {
                jVar = k.g;
            } else {
                ArrayList arrayList = new ArrayList();
                List<String> listD = StringsKt.D(string, new String[]{";"}, 0, 6);
                for (String str : listD) {
                    if (a(context, str, false)) {
                        arrayList.add(str);
                    }
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                intentFilter.addDataScheme("package");
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    intentFilter.addDataSchemeSpecificPart((String) it.next(), 0);
                }
                BroadcastReceiver broadcastReceiver = (BroadcastReceiver) this.e.getValue();
                Handler handler = this.b;
                if (handler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bgHandler");
                    handler = null;
                }
                context.registerReceiver(broadcastReceiver, intentFilter, null, handler);
                com.oplus.systemui.plugins.common.util.o.d("Base", "SeedlingConfigHelper", "registerPkgReceiver", null, 8);
                jVar = new j(arrayList);
            }
            this.c = jVar;
            com.oplus.systemui.plugins.common.util.o.d("Base", "SeedlingConfigHelper", "loadLivealertDisableSeedlingConfig " + this.c, null, 8);
        }
    }

    public final void d() {
        if (this.c instanceof j) {
            try {
                com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
                if (lVar != null) {
                    lVar.a.unregisterReceiver((BroadcastReceiver) this.e.getValue());
                    Unit unit = Unit.a;
                }
            } catch (Throwable th) {
                kotlin.b.a(th);
            }
            com.oplus.systemui.plugins.common.util.o.d("Base", "SeedlingConfigHelper", "unregisterPkgReceiver", null, 8);
        }
    }
}
