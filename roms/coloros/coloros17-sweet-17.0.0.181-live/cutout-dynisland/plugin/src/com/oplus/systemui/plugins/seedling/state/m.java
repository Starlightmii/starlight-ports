package com.oplus.systemui.plugins.seedling.state;

import android.os.Handler;
import com.oplus.osense.OsenseResEventClient;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.Q2;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Q2 {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e f = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(15);
    public static m g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static final Handler l;
    public static final com.heytap.log.brd.a m;
    public final OsenseResEventClient c;
    public final OSenseManager$mEventType$1 d;
    public l e;

    static {
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        l = com.heytap.log.core.bean.b.q().a();
        com.heytap.log.brd.a aVar = new com.heytap.log.brd.a();
        aVar.d = new AtomicInteger(0);
        aVar.c = new AtomicBoolean(false);
        m = aVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.systemui.plugins.seedling.state.OSenseManager$mEventType$1] */
    public m() {
        new CopyOnWriteArrayList();
        this.c = OsenseResEventClient.getInstance();
        this.d = new HashSet<Integer>() { // from class: com.oplus.systemui.plugins.seedling.state.OSenseManager$mEventType$1
            {
                add(101);
                add(103);
            }

            @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final /* bridge */ boolean contains(Object obj) {
                if (obj instanceof Integer) {
                    return super.contains((Integer) obj);
                }
                return false;
            }

            @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final /* bridge */ boolean remove(Object obj) {
                if (obj == null ? true : obj instanceof Integer) {
                    return super.remove((Integer) obj);
                }
                return false;
            }
        };
        this.e = new l(this);
    }

    public static boolean h() {
        return h || i || j || k;
    }

    public final void g(int i2) {
        com.oplus.systemui.plugins.common.util.o.t("Origin", "OSenseManager", "Osense Manager callback is running");
        f(AbstractC0423o8.e(new Pair("REASON", String.valueOf(i2))));
    }
}
