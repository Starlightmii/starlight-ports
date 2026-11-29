package com.oplus.systemui.plugins.seedling.notification.data.model;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.f;
import com.oplus.systemui.plugins.livealert.lib.h;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i;
import com.oplus.systemui.plugins.seedling.state.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class c extends CustomRowEntry implements SeedlingPlugin.ChangeListener {
    public final n a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String key, View customView, ArrayList arrayList, int i, String str, String str2, boolean z, boolean z2, String str3, n model) {
        super(key, customView, arrayList, i, str, str2, z, z2, str3, false);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(customView, "customView");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
    }

    public final Bundle getBundle(Bundle info) {
        Intrinsics.checkNotNullParameter(info, "info");
        o.d("Notification", "NtfCustomRowEntry", "[getBundle] key=" + getKey() + ", info:" + info, null, 8);
        if (!Intrinsics.areEqual(info.getString("method"), "getImmersiveArea")) {
            return null;
        }
        ViewSize viewSize = ViewSize.e;
        n nVar = this.a;
        h hVarE = nVar.E(viewSize);
        if (hVarE == null) {
            hVarE = nVar.E(ViewSize.d);
        }
        Object objB = hVarE != null ? hVarE.b("getImmersiveArea") : null;
        Rect rect = objB instanceof Rect ? (Rect) objB : null;
        Bundle bundle = new Bundle();
        bundle.putParcelable("rect", rect);
        o.d("Notification", "NtfCustomRowEntry", "[getBundle] wrapper=" + hVarE + ", rect:" + rect, null, 8);
        return bundle;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [T, com.oplus.systemui.plugins.livealert.lib.h] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, com.oplus.systemui.plugins.livealert.lib.h] */
    public final List getSpringAnimations(Bundle config) {
        EmptyList emptyListA;
        Intrinsics.checkNotNullParameter(config, "config");
        int i = config.getInt("animType");
        int i2 = 0;
        int i3 = config.getInt("fromState", 0);
        int i4 = config.getInt("toState", 0);
        int i5 = config.getInt("cardSize", 1);
        o.d("Notification", "NtfCustomRowEntry", AbstractC0517rj.k(com.heytap.log.a.n("animType:", i, i3, ", fromState: ", " toState:"), i4, i5, " cardSize:"), null, 8);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        n nVar = this.a;
        if (i5 == 1) {
            objectRef.element = nVar.E(ViewSize.e);
        } else if (i5 == 3) {
            objectRef.element = nVar.E(ViewSize.f);
        }
        o.t("Notification", "NtfCustomRowEntry", "viewWrapper:" + objectRef.element);
        ArrayList arrayList = new ArrayList();
        T t = objectRef.element;
        f fVar = t instanceof f ? (f) t : null;
        if (fVar != null && (emptyListA = fVar.a(config)) != null) {
            arrayList.addAll(emptyListA);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(new com.oplus.systemui.plugins.seedling.notification.n((C0086c5) obj));
        }
        o.d("Notification", "NtfCustomRowEntry", "getSpringAnimationToNotification dataList:" + arrayList2, null, 8);
        return arrayList2;
    }

    public final SpringAnimWrapper getSpringAnimator(Bundle config) {
        h hVarE;
        Intrinsics.checkNotNullParameter(config, "config");
        o.t("Notification", "NtfCustomRowEntry", "getAnimator, config: " + config);
        config.getInt("animType");
        config.getInt("fromState", 0);
        config.getInt("toState", 0);
        int i = config.getInt("cardSize", 1);
        n nVar = this.a;
        if (i == 1) {
            h hVarE2 = nVar.E(ViewSize.e);
            hVarE = hVarE2 == null ? nVar.E(ViewSize.d) : hVarE2;
        } else if (i != 2) {
            hVarE = i != 3 ? null : nVar.E(ViewSize.f);
        } else {
            hVarE = nVar.E(ViewSize.c);
        }
        f fVar = hVarE instanceof f ? (f) hVarE : null;
        if (fVar != null) {
            return fVar.n(config);
        }
        return null;
    }

    public final void onChangeCancel(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        o.d("Template", "NtfCustomRowEntry", "[onChangeCancel] key=" + getKey() + " bundle=" + bundle, null, 8);
    }

    public final void onChangeEnd(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        o.t("Template", "NtfCustomRowEntry", "[onChangeEnd] key=" + getKey() + " bundle=" + bundle);
        int i = bundle.getInt("cardSize", 1);
        int i2 = bundle.getInt("fromState");
        int i3 = bundle.getInt("toState");
        if (i != 3 || i2 == i3) {
            return;
        }
        if (i2 == 2 || i3 == 2) {
            e eVar = com.oplus.systemui.plugins.seedling.notification.c.g;
            Context context = getCustomView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.oplus.systemui.plugins.seedling.notification.surface.e eVarA = eVar.w(context).a(getKey());
            if (eVarA != null) {
                if (i2 == 2) {
                    eVarA.f(getKey());
                } else {
                    eVarA.g(getKey());
                }
            }
        }
    }

    public final void onChangeStart(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        o.d("Template", "NtfCustomRowEntry", "[onChangeStart] key=" + getKey() + " bundle=" + bundle, null, 8);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x018e  */
    public final void onPreChange(Bundle bundle) {
        h hVarE;
        com.oplus.systemui.plugins.seedling.notification.surface.b bVar;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        o.t("Template", "NtfCustomRowEntry", "[onPreChange] key=" + getKey() + " bundle=" + bundle);
        int i = bundle.getInt("cardSize", 1);
        boolean z = bundle.getBoolean("animate", true);
        int i2 = bundle.getInt("fromState");
        int i3 = bundle.getInt("toState");
        n nVar = this.a;
        if (i == 1) {
            hVarE = nVar.E(ViewSize.e);
        } else if (i != 3) {
            hVarE = null;
        } else {
            hVarE = nVar.E(ViewSize.f);
            if (i2 != i3 && (i2 == 2 || i3 == 2)) {
                e eVar = com.oplus.systemui.plugins.seedling.notification.c.g;
                Context context = getCustomView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.oplus.systemui.plugins.seedling.notification.surface.e eVarA = eVar.w(context).a(getKey());
                if (eVarA != null) {
                    if (i2 == 2) {
                        eVarA.h(getKey(), z);
                        if (!z) {
                            eVarA.f(getKey());
                        }
                    } else {
                        if (q.i.D().b.l == 1) {
                            eVarA.e(getKey(), true);
                        }
                        String cardKey = getKey();
                        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
                        o.t("Notification", "SurfaceViewProxy", "[onStartToShow]cardKey=" + cardKey + ", withAnimation=" + z);
                        i iVar = (i) eVarA.f.get(cardKey);
                        if (iVar != null) {
                            StringBuilder sb = new StringBuilder("[onStartToShow] key=");
                            String str = iVar.b;
                            sb.append(str);
                            sb.append(", withAnimation=");
                            sb.append(z);
                            sb.append(", immersiveType=");
                            sb.append(iVar.d);
                            o.d("Notification", "SurfaceViewHolder", sb.toString(), null, 8);
                            boolean z2 = iVar.i;
                            if (!z2) {
                                o.t("Notification", "BaseSurfaceViewHolder", "[onStartToShow] key=" + str + ", observerAnim=" + iVar.g + ", expectedToShow=" + z2);
                                boolean z3 = iVar.i;
                                WeakReference weakReference = iVar.e;
                                if (!z3) {
                                    iVar.i = true;
                                    if (iVar.g && (bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) weakReference.get()) != null) {
                                        bVar.f(3, null, str);
                                    }
                                    iVar.j = true;
                                }
                                if (Build.VERSION.SDK_INT >= 36) {
                                    SurfaceView surfaceView = iVar.m;
                                    if (surfaceView.getChildSurfacePackage() == null) {
                                        iVar.d();
                                        SurfaceView surfaceView2 = iVar.c;
                                        o.t("Notification", "SurfaceViewHolder", "[trySendBindHostToken] key=" + str + ", from onStartToShow, isLaidOut=" + surfaceView2.isLaidOut());
                                        if (surfaceView2.isLaidOut()) {
                                            surfaceView2.getViewTreeObserver().removeOnPreDrawListener(iVar);
                                            com.oplus.systemui.plugins.seedling.notification.surface.b bVar2 = (com.oplus.systemui.plugins.seedling.notification.surface.b) weakReference.get();
                                            if (bVar2 != null) {
                                                bVar2.c(str, iVar.i(), surfaceView.getHostToken());
                                            }
                                        } else {
                                            surfaceView2.getViewTreeObserver().addOnPreDrawListener(iVar);
                                        }
                                    } else {
                                        iVar.c(z);
                                    }
                                } else {
                                    iVar.c(z);
                                }
                            }
                        }
                        if (!z) {
                            eVarA.g(getKey());
                        }
                    }
                }
            }
        }
        f fVar = hVarE instanceof f ? (f) hVarE : null;
        if (fVar != null) {
            fVar.onPreChange(bundle);
        }
    }

    public final void updateBundle(Bundle info) {
        Rect contentRect;
        Intrinsics.checkNotNullParameter(info, "info");
        o.d("Notification", "NtfCustomRowEntry", "[updateBundle] key=" + getKey() + ", info:" + info, null, 8);
        String string = info.getString("method");
        if (string != null) {
            int iHashCode = string.hashCode();
            e eVar = com.oplus.systemui.plugins.seedling.notification.c.g;
            if (iHashCode == -1973642997) {
                if (string.equals("hideSurface")) {
                    Context context = getCustomView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    com.oplus.systemui.plugins.seedling.notification.surface.e eVarA = eVar.w(context).a(getKey());
                    if (eVarA != null) {
                        String cardKey = getKey();
                        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
                        o.t("Notification", "SurfaceViewProxy", "[hideSurface] cardKey=" + cardKey);
                        i iVar = (i) eVarA.f.get(cardKey);
                        if (iVar != null) {
                            iVar.l();
                        }
                        i iVar2 = (i) eVarA.g.get(cardKey);
                        if (iVar2 != null) {
                            iVar2.l();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode != -1528928908) {
                if (iHashCode == 339367541 && string.equals("updateSurfaceViewAlpha")) {
                    float f = info.getFloat("alpha");
                    Context context2 = getCustomView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    com.oplus.systemui.plugins.seedling.notification.surface.e eVarA2 = eVar.w(context2).a(getKey());
                    if (eVarA2 != null) {
                        String cardKey2 = getKey();
                        Intrinsics.checkNotNullParameter(cardKey2, "cardKey");
                        i iVar3 = (i) eVarA2.f.get(cardKey2);
                        if (iVar3 != null) {
                            iVar3.o(iVar3.r, f);
                        }
                        i iVar4 = (i) eVarA2.g.get(cardKey2);
                        if (iVar4 != null) {
                            iVar4.o(iVar4.r, f);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (string.equals("updateContentRect") && (contentRect = (Rect) info.getParcelable("rect", Rect.class)) != null) {
                Context context3 = getCustomView().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                com.oplus.systemui.plugins.seedling.notification.c cVarW = eVar.w(context3);
                String cardKey3 = getKey();
                Intrinsics.checkNotNullParameter(cardKey3, "key");
                Intrinsics.checkNotNullParameter(contentRect, "contentRect");
                com.oplus.systemui.plugins.seedling.notification.surface.e eVarA3 = cVarW.a(cardKey3);
                if (eVarA3 != null) {
                    Intrinsics.checkNotNullParameter(cardKey3, "cardKey");
                    Intrinsics.checkNotNullParameter(contentRect, "contentRect");
                    o.d("Notification", "SurfaceViewProxy", "[updateContentRect]cardKey=" + cardKey3 + ", contentRect=" + contentRect, null, 8);
                    i iVar5 = (i) eVarA3.f.get(cardKey3);
                    if (iVar5 != null) {
                        Rect rect = iVar5.h;
                        iVar5.h = contentRect;
                        if (Intrinsics.areEqual(contentRect, rect) || rect == null) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder("[setInfoRect] key=");
                        String str = iVar5.b;
                        sb.append(str);
                        sb.append(", last=");
                        sb.append(rect);
                        sb.append(", value=");
                        sb.append(contentRect);
                        o.d("Notification", "BaseSurfaceViewHolder", sb.toString(), null, 8);
                        com.oplus.systemui.plugins.seedling.notification.surface.b bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) iVar5.e.get();
                        if (bVar != null) {
                            bVar.d(iVar5.i(), str);
                        }
                    }
                }
            }
        }
    }
}
