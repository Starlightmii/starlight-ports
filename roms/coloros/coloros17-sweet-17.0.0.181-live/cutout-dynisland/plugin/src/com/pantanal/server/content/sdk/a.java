package com.pantanal.server.content.sdk;

import android.content.Context;
import android.net.Uri;
import com.oplus.channel.server.IUserContext;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.C0451p8;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.Ul;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.lib.PackageNames;
import com.pantanal.server.content.recommendlist.ListObserver;
import com.pantanal.server.content.utils.b;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final C0730z8 c = new C0730z8(23);
    public static final Uri d = Uri.parse("content://com.oplus.pantanal.ums.statictis/engine_version");
    public static final C0369ma e = AbstractC0510rc.u("#entrance_version");
    public static final C0369ma f = AbstractC0510rc.u("#entrance_export_config");
    public static int g;
    public static Cm h;
    public static boolean i;
    public static Cm j;
    public static volatile a k;
    public static boolean l;
    public static final ConcurrentHashMap m;
    public Context a;
    public IUserContext b;

    static {
        Uri.parse("content://com.oplus.pantanal.ums.statictis/type");
        g = -1;
        m = new ConcurrentHashMap();
    }

    public static void b() {
        if (Intrinsics.areEqual(c.h().getPackageName(), PackageNames.LAUNCHER)) {
            j = kotlinx.coroutines.a.d(AbstractC0200g8.a(f), null, new StaticSdk$getExportConfig$1(2, null), 3);
        }
    }

    public static void c() {
        h = kotlinx.coroutines.a.d(AbstractC0200g8.a(e), null, new StaticSdk$getPlatformVerison$1(2, null), 3);
    }

    public static void f() {
        Ze.e("StaticSdk", "call watchDatabase..");
        if (b.b() >= 30 || !Intrinsics.areEqual(c.h().getPackageName(), PackageNames.ASSISTANT_SCREEN)) {
            com.pantanal.server.content.upkmanage.protocol.a.d.a().b();
        } else {
            Ze.e("StaticSdk", "call watchDatabase , os 13 and pkgName is assistantscreen");
        }
    }

    public final List a(Set entranceType, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Ze.e("StaticSdk", Intrinsics.stringPlus("getCurRecommendList ", Integer.valueOf(i2)));
        if (i2 == 4) {
            com.pantanal.server.content.decision.cardsupport.shelf.b.c.getClass();
            ((Ul) com.pantanal.server.content.decision.cardsupport.shelf.b.f.getValue()).getClass();
            return Ul.b();
        }
        com.pantanal.server.content.decision.a.c.getClass();
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Ze.f("DecisionCenter", "query desicion list");
        if (z) {
            C0451p8 c0451p8C = com.pantanal.server.content.decision.a.c();
            Uri uri = C0451p8.b;
            c0451p8C.getClass();
            return C0451p8.c(entranceType, null);
        }
        C0451p8 c0451p8C2 = com.pantanal.server.content.decision.a.c();
        Uri uri2 = C0451p8.b;
        c0451p8C2.getClass();
        return com.pantanal.server.content.decision.a.b(C0451p8.c(entranceType, null));
    }

    public final void d(int i2, int i3, boolean z, ListObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Ze.e("StaticSdk", "register. type = " + i3 + '.');
        if (i3 == 4) {
            com.pantanal.server.content.decision.cardsupport.shelf.b.c.a(observer);
        } else {
            com.pantanal.server.content.decision.a.c.k(i2, z, observer);
        }
    }

    public final void e(int i2, int i3, boolean z) {
        Ze.e("StaticSdk", "unregister. entranceType:" + i2 + " isSupportMultiInstance:" + z + " type = " + i3 + '.');
        if (i3 == 4) {
            com.pantanal.server.content.decision.cardsupport.shelf.b.c.getClass();
            com.pantanal.server.content.decision.cardsupport.shelf.b.b();
        } else {
            com.pantanal.server.content.decision.a.c.getClass();
            com.pantanal.server.content.decision.a.l(i2, z);
        }
    }
}
