package com.oplus.systemui.livealert.classic.origin;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C0809b;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.r;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView;
import com.oplus.systemui.plugins.shared.template.wrapper.impl.u;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h(Object obj, boolean z, int i) {
        this.b = i;
        this.d = obj;
        this.c = z;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.Iterable, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        View viewI;
        switch (this.b) {
            case 0:
                boolean z = this.c;
                o oVar = (o) this.d;
                if (!z) {
                    oVar.g = true;
                }
                if (!oVar.h) {
                    u uVar = oVar.c;
                    FrameLayout frameLayoutK = uVar.k();
                    boolean z2 = z || !frameLayoutK.isAttachedToWindow();
                    if (oVar.g && z2) {
                        oVar.h = true;
                        frameLayoutK.removeOnAttachStateChangeListener(oVar.j);
                        uVar.h();
                        oVar.e = null;
                        break;
                    }
                }
                break;
            case 1:
                boolean z3 = this.c;
                com.oplus.systemui.livealert.notification.origin.e eVar = (com.oplus.systemui.livealert.notification.origin.e) this.d;
                if (!z3) {
                    eVar.g = true;
                }
                if (!eVar.h) {
                    u uVar2 = eVar.c;
                    FrameLayout frameLayoutK2 = uVar2.k();
                    boolean z4 = z3 || !frameLayoutK2.isAttachedToWindow();
                    if (eVar.g && z4) {
                        eVar.h = true;
                        frameLayoutK2.removeOnAttachStateChangeListener(eVar.j);
                        uVar2.h();
                        eVar.e = null;
                        break;
                    }
                }
                break;
            case 2:
                boolean z5 = this.c;
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u uVar3 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u) this.d;
                if (z5) {
                    com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", AbstractC0517rj.h(uVar3.m.size(), "inSuperpowerMod:capsule size="), null, 8);
                    ArrayList arrayList = uVar3.m;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
                        if (!aVar.y && (viewI = uVar3.i(aVar)) != null) {
                            ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) aVar.n).b(viewI, false);
                        }
                    }
                } else {
                    com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", AbstractC0517rj.h(uVar3.m.size(), "notSuperpowerMod:capsule size="), null, 8);
                    com.oplus.systemui.plugins.seedling.statemachine.i.m(new C0809b(uVar3, 3), new r(2));
                }
                break;
            case 3:
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVar2 = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o) this.d;
                if (this.c) {
                    ArrayList arrayList2 = oVar2.g;
                    Integer numValueOf = arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null;
                    ?? r6 = oVar2.h;
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "inSuperpowerMod:cardsize=" + numValueOf + ",instantsize=" + (r6 != 0 ? Integer.valueOf(r6.size()) : null), null, 8);
                    ArrayList arrayList3 = oVar2.g;
                    if (arrayList3 != null) {
                        int size2 = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList3.get(i2);
                            i2++;
                            com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
                            if (!aVar2.A) {
                                aVar2.j.h(aVar2.i.e(), false);
                            }
                        }
                    }
                    ?? r9 = oVar2.h;
                    if (r9 != 0) {
                        for (com.oplus.systemui.plugins.seedling.card.data.model.a aVar3 : r9) {
                            if (!aVar3.A) {
                                com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar3.i;
                                com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = aVar3.j;
                                dVar.h(cVar.e(), false);
                                dVar.h(cVar.f(), false);
                            }
                        }
                    }
                } else {
                    ArrayList arrayList4 = oVar2.g;
                    Integer numValueOf2 = arrayList4 != null ? Integer.valueOf(arrayList4.size()) : null;
                    ?? r7 = oVar2.h;
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "notSuperpowerMod:cardsize=" + numValueOf2 + ",instantsize=" + (r7 != 0 ? Integer.valueOf(r7.size()) : null) + " ", null, 8);
                    com.oplus.systemui.plugins.seedling.statemachine.i.m(new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.j(oVar2, 4), new r(4));
                }
                break;
            case 4:
                ((com.oplus.systemui.plugins.seedling.card.window.i) this.d).a(this.c);
                break;
            case 5:
                boolean z6 = this.c;
                com.oplus.systemui.plugins.seedling.notification.j jVar = (com.oplus.systemui.plugins.seedling.notification.j) this.d;
                if (z6) {
                    com.oplus.systemui.plugins.common.util.o.d("Notification", "NotificationController", com.heytap.log.a.e(jVar.d.size(), "inSuperpowerMod:size=", " "), null, 8);
                    List<com.oplus.systemui.plugins.seedling.data.interactor.n> list = jVar.d;
                    Intrinsics.checkNotNullExpressionValue(list, "access$getNotificationinfoList$p(...)");
                    for (com.oplus.systemui.plugins.seedling.data.interactor.n nVar : list) {
                        if (!nVar.g) {
                            com.oplus.systemui.plugins.livealert.lib.h hVarE = nVar.E(ViewSize.e);
                            if (hVarE == null) {
                                hVarE = nVar.E(ViewSize.d);
                            }
                            if (hVarE != null && hVarE.f(true) != null && (hVarE instanceof com.oplus.systemui.plugins.livealert.lib.f)) {
                                ((com.oplus.systemui.plugins.livealert.lib.f) hVarE).h(false);
                            }
                        }
                    }
                } else {
                    com.oplus.systemui.plugins.common.util.o.d("Notification", "NotificationController", com.heytap.log.a.e(jVar.d.size(), "notSuperpowerMod:size=", " "), null, 8);
                    List<com.oplus.systemui.plugins.seedling.data.interactor.n> list2 = jVar.d;
                    Intrinsics.checkNotNullExpressionValue(list2, "access$getNotificationinfoList$p(...)");
                    for (com.oplus.systemui.plugins.seedling.data.interactor.n nVar2 : list2) {
                        com.oplus.systemui.plugins.livealert.lib.h hVarE2 = nVar2.E(ViewSize.e);
                        if (hVarE2 == null) {
                            hVarE2 = nVar2.E(ViewSize.d);
                        }
                        if (hVarE2 != null && hVarE2.f(true) != null && (hVarE2 instanceof com.oplus.systemui.plugins.livealert.lib.f)) {
                            ((com.oplus.systemui.plugins.livealert.lib.f) hVarE2).h(true);
                        }
                    }
                }
                break;
            case 6:
                long j = Trace.TRACE_TAG_VIEW;
                StringBuilder sb = new StringBuilder("SysStateController#onQSExpandedChanged ");
                boolean z7 = this.c;
                sb.append(z7);
                Trace.traceBegin(j, sb.toString());
                q qVar = (q) this.d;
                qVar.c.c = z7;
                Iterator it = qVar.e.iterator();
                while (it.hasNext()) {
                    ((com.oplus.systemui.plugins.seedling.state.f) it.next()).onQSExpandedChanged(z7);
                }
                Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                break;
            case 7:
                Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
                if (pluginCtx != null) {
                    com.heytap.log.core.bean.c cVar2 = com.oplus.systemui.plugins.seedling.capsule.i.e;
                    com.oplus.systemui.plugins.seedling.capsule.n nVar3 = cVar2.u(pluginCtx).c;
                    int i3 = 1;
                    if (nVar3 != null) {
                        nVar3.w(!this.c);
                    }
                    com.oplus.systemui.plugins.seedling.capsule.n nVar4 = cVar2.u(pluginCtx).c;
                    boolean zJ = nVar4 != null ? nVar4.j() : true;
                    com.oplus.systemui.plugins.seedling.state.u uVar4 = (com.oplus.systemui.plugins.seedling.state.u) this.d;
                    int iOptInt = uVar4.b.optInt("curState", -1);
                    com.oplus.systemui.plugins.common.util.o.t("Base", "WindowController", "window controller call " + zJ + " " + iOptInt);
                    if (zJ && iOptInt == 1) {
                        i3 = 0;
                    }
                    if (uVar4.e(i3)) {
                        uVar4.f();
                    }
                }
                break;
            default:
                LyricsRecyclerView lyricsRecyclerView = (LyricsRecyclerView) this.d;
                if (lyricsRecyclerView.c >= 0) {
                    lyricsRecyclerView.b.notifyDataSetChanged();
                    lyricsRecyclerView.n(lyricsRecyclerView.c);
                }
                boolean z8 = !this.c;
                com.oplus.systemui.plugins.shared.template.section.model.media.h hVar = lyricsRecyclerView.x;
                if (hVar != null) {
                    lyricsRecyclerView.x = null;
                    lyricsRecyclerView.o(hVar, z8);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h(boolean z, Object obj, int i) {
        this.b = i;
        this.c = z;
        this.d = obj;
    }
}
