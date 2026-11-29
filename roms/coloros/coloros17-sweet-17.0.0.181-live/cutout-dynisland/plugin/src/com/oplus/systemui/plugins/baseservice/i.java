package com.oplus.systemui.plugins.baseservice;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.data.config.k;
import com.oplus.systemui.plugins.seedling.data.config.l;
import com.oplus.wrapper.content.ContentResolver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final com.heytap.log.core.bean.c h = new com.heytap.log.core.bean.c(15);
    public static i i;
    public final Context a;
    public final InterfaceC0206ge b;
    public final HashMap c;
    public final Handler d;
    public final ArrayList e;
    public int f;
    public final ArrayList g;

    public i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(2, this));
        this.c = new HashMap();
        this.d = new Handler(Looper.getMainLooper());
        this.e = new ArrayList();
        this.f = -1;
        this.g = new ArrayList();
    }

    public final void a(k callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.g) {
            try {
                if (this.g.contains(callback)) {
                    this.g.remove(callback);
                    this.g.add(callback);
                } else {
                    this.g.add(callback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(int i2) {
        List<k> listR0;
        List listR1;
        o.t("Base", "UserSetupTracker", AbstractC0517rj.g(i2, this.f, "register ", " vs "));
        int i3 = this.f;
        boolean z = i3 != i2;
        if (z && i3 == -1) {
            this.f = i2;
            synchronized (this.g) {
                listR1 = L6.r0(this.g);
            }
            Iterator it = listR1.iterator();
            while (it.hasNext()) {
                ((k) it.next()).getClass();
            }
        }
        this.f = i2;
        if (!this.c.containsKey(Integer.valueOf(i2))) {
            this.c.put(Integer.valueOf(i2), new h(this, i2));
            h hVar = (h) this.c.get(Integer.valueOf(i2));
            if (hVar != null) {
                ((ContentResolver) this.b.getValue()).registerContentObserver(Settings.Secure.getUriFor(com.oplus.wrapper.provider.Settings.Secure.USER_SETUP_COMPLETE), false, hVar, i2);
            }
        }
        if (z) {
            synchronized (this.g) {
                listR0 = L6.r0(this.g);
            }
            for (k kVar : listR0) {
                switch (kVar.a) {
                    case 0:
                        l lVar = (l) kVar.b;
                        lVar.e = lVar.a();
                        int i4 = Settings.Global.getInt(lVar.a.getContentResolver(), "seedling_bubble_switch", 0);
                        lVar.f = i4;
                        o.d("Base", "SettingsSwitchManager", AbstractC0517rj.g(lVar.e, i4, "user changed: click=", ",bubble="), null, 8);
                        break;
                    default:
                        ((com.oplus.systemui.plugins.seedling.state.k) kVar.b).i();
                        break;
                }
            }
        }
    }
}
