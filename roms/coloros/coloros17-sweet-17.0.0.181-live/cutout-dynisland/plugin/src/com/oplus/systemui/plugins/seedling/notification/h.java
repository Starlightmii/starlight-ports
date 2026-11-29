package com.oplus.systemui.plugins.seedling.notification;

import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.oplus.systemui.plugins.baseservice.keyguard.a {
    public final /* synthetic */ j a;

    public h(j jVar) {
        this.a = jVar;
    }

    public static void d(com.oplus.systemui.plugins.seedling.data.interactor.n nVar, LockNtfMode lockNtfMode) {
        List<Object> listJ;
        o.d("Notification", "NotificationController", "[setCardNtfMode] " + nVar.a.getKey() + " lockNtfMode=" + com.heytap.log.strategy.f.U(lockNtfMode), null, 8);
        com.oplus.systemui.plugins.livealert.lib.m mVar = nVar.a;
        if (mVar.getSourceType() == SourceType.SOURCE_SEEDLING) {
            com.oplus.systemui.plugins.livealert.lib.h hVarE = nVar.E(ViewSize.e);
            if (hVarE == null) {
                hVarE = nVar.E(ViewSize.d);
            }
            listJ = hVarE != null ? AbstractC0324kl.B(hVarE) : EmptyList.b;
        } else {
            listJ = mVar.j();
        }
        if (listJ != null) {
            for (Object obj : listJ) {
                com.oplus.systemui.plugins.livealert.lib.a aVar = obj instanceof com.oplus.systemui.plugins.livealert.lib.a ? (com.oplus.systemui.plugins.livealert.lib.a) obj : null;
                if (aVar != null) {
                    aVar.A(com.heytap.log.strategy.f.U(lockNtfMode));
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.baseservice.keyguard.a
    public final void a(boolean z) {
        j jVar = this.a;
        int size = jVar.g.size();
        List list = jVar.h;
        o.t("Notification", "NotificationController", "onLockNtfAnimationStateChanged, isAnimationRunning=" + z + ", infoSize: " + size + ", blockSize: " + (list != null ? Integer.valueOf(list.size()) : null));
        if (z) {
            jVar.h = L6.r0(jVar.g);
        }
        j.a(jVar, jVar.h, z);
        if (z) {
            return;
        }
        jVar.h = null;
    }

    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.baseservice.keyguard.a
    public final void b(LockNtfMode lockNtfMode, String reason, List curItem) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        String str;
        com.oplus.systemui.plugins.seedling.data.interactor.n nVarC;
        Intrinsics.checkNotNullParameter(lockNtfMode, "lockNtfMode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(curItem, "curItem");
        Iterator it = curItem.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (Intrinsics.areEqual((String) next, "null"));
        String str2 = (String) next;
        o.t("Notification", "NotificationController", "[onLockNtfModeChanged] lockNtfMode=" + lockNtfMode + ", item=" + str2 + ", reason=" + reason);
        j jVar = this.a;
        List list = jVar.d;
        Intrinsics.checkNotNullExpressionValue(list, "access$getNotificationinfoList$p(...)");
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.data.interactor.n) next2).a.getKey(), str2));
        com.oplus.systemui.plugins.seedling.data.interactor.n nVar = (com.oplus.systemui.plugins.seedling.data.interactor.n) next2;
        if (nVar != null && jVar.j != null) {
            c.e(com.heytap.log.strategy.f.U(lockNtfMode), Integer.parseInt(reason), nVar.a.q());
        }
        LockNtfMode lockNtfMode2 = LockNtfMode.d;
        if (lockNtfMode != lockNtfMode2) {
            List<com.oplus.systemui.plugins.seedling.data.interactor.n> list2 = jVar.d;
            Intrinsics.checkNotNullExpressionValue(list2, "access$getNotificationinfoList$p(...)");
            for (com.oplus.systemui.plugins.seedling.data.interactor.n nVar2 : list2) {
                Intrinsics.checkNotNull(nVar2);
                d(nVar2, lockNtfMode);
            }
            jVar.u = lockNtfMode;
            if (!Intrinsics.areEqual(reason, "305")) {
                jVar.t = null;
                ArrayList arrayList = jVar.g;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    com.oplus.systemui.plugins.seedling.data.interactor.n nVar3 = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj;
                    com.oplus.systemui.plugins.seedling.data.config.e eVar = nVar3.d;
                    if (eVar != null && eVar.x != 0 && jVar.j != null) {
                        c.e(com.heytap.log.strategy.f.U(lockNtfMode), Integer.parseInt(reason), nVar3.a.q());
                    }
                }
            }
        } else {
            if (str2 == null) {
                return;
            }
            if (!Intrinsics.areEqual(jVar.t, str2) && (str = jVar.t) != null && (nVarC = jVar.c(str)) != null) {
                d(nVarC, jVar.u);
            }
            com.oplus.systemui.plugins.seedling.data.interactor.n nVarC2 = jVar.c(str2);
            if (nVarC2 != null) {
                d(nVarC2, lockNtfMode2);
            }
            jVar.t = str2;
        }
        List list3 = jVar.d;
        Intrinsics.checkNotNullExpressionValue(list3, "access$getNotificationinfoList$p(...)");
        Iterator it3 = list3.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.data.interactor.n) next3).a.getKey(), jVar.t));
        com.oplus.systemui.plugins.seedling.data.interactor.n nVar4 = (com.oplus.systemui.plugins.seedling.data.interactor.n) next3;
        if (lockNtfMode != LockNtfMode.d || nVar4 == null) {
            return;
        }
        com.oplus.systemui.plugins.livealert.lib.m mVar = nVar4.a;
        if (com.heytap.log.core.bean.b.z(mVar.q())) {
            Iterator it4 = jVar.p.iterator();
            do {
                if (!it4.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it4.next();
            } while (!Intrinsics.areEqual(mVar.getKey(), ((CustomRowEntry) next4).getKey()));
            CustomRowEntry customRowEntry = (CustomRowEntry) next4;
            o.d("Notification", "NotificationController", "[updateMusicArtBg] " + mVar.q() + ", view: " + (customRowEntry != null ? customRowEntry.getImmersiveBgView() : null), null, 8);
            SeedlingPlugin.IStub iStub = jVar.c;
            if (iStub != null) {
                iStub.updateMusicArtBg(customRowEntry);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.baseservice.keyguard.a
    public final void c(boolean z) {
        com.oplus.systemui.plugins.livealert.lib.h hVarE;
        com.heytap.log.a.u("onLockCapsuleColorChanged, isDark=", "Notification", "NotificationController", z);
        j jVar = this.a;
        if (jVar.i != null) {
            List notifyInfoList = jVar.d;
            Intrinsics.checkNotNullExpressionValue(notifyInfoList, "access$getNotificationinfoList$p(...)");
            Intrinsics.checkNotNullParameter(notifyInfoList, "notifyInfoList");
            int i = 0;
            for (Object obj : notifyInfoList) {
                int i2 = i + 1;
                if (i < 0) {
                    H6.V();
                    throw null;
                }
                com.oplus.systemui.plugins.seedling.data.interactor.n nVar = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj;
                ArrayList arrayList = new ArrayList();
                if (nVar.a.getSourceType() != SourceType.SOURCE_SEEDLING && (hVarE = nVar.E(ViewSize.c)) != null) {
                    arrayList.add(hVarE);
                }
                com.oplus.systemui.plugins.livealert.lib.h hVarE2 = nVar.E(ViewSize.e);
                if (hVarE2 == null) {
                    hVarE2 = nVar.E(ViewSize.d);
                }
                if (hVarE2 != null) {
                    arrayList.add(hVarE2);
                }
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    com.oplus.systemui.plugins.livealert.lib.h hVar = (com.oplus.systemui.plugins.livealert.lib.h) obj2;
                    if (hVar.f(true) != null && (hVar instanceof com.oplus.systemui.plugins.livealert.lib.a)) {
                        m.f((com.oplus.systemui.plugins.livealert.lib.a) hVar, z);
                    }
                }
                i = i2;
            }
        }
        if (jVar.l) {
            jVar.e();
            jVar.f("Keyguard lock Capsule color change", jVar.g, false);
        }
    }
}
