package com.oplus.systemui.plugins.seedling.card.window;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import com.oplus.systemui.livealert.seedling.origin.q;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0645w7;
import com.oplus.systemui.plugins.seedling.card.ui.model.k;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.wrapper.os.Trace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e o = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(3);
    public static volatile i p;
    public final Context a;
    public final Context b;
    public boolean c;
    public WindowManager e;
    public boolean f;
    public com.oplus.systemui.plugins.seedling.card.ui.view.e g;
    public f h;
    public int i;
    public d l;
    public Handler m;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final h j = new h(this);
    public final C0645w7 k = new C0645w7(1073754628);
    public final q n = new q(6, this);

    public i(Context context, Context context2) {
        this.a = context;
        this.b = context2;
    }

    public final void a(boolean z) {
        CardContainer cardContainer;
        CardContainer cardContainer2;
        if (this.f) {
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.g;
            if (eVar != null && (cardContainer2 = eVar.getCardContainer()) != null) {
                cardContainer2.k();
            }
            if (z != this.c) {
                i(z);
                return;
            }
            return;
        }
        this.f = true;
        if (this.e == null) {
            Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
            this.e = sysUiCtx != null ? (WindowManager) sysUiCtx.getSystemService(WindowManager.class) : null;
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = this.g;
        if (eVar2 != null && (cardContainer = eVar2.getCardContainer()) != null) {
            cardContainer.k();
        }
        WindowManager windowManager = this.e;
        if (windowManager != null) {
            windowManager.addView(this.g, f(z));
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar3 = this.g;
        if (eVar3 != null) {
            eVar3.g();
        }
    }

    public final void b(boolean z) {
        String strP = o.z.q(this.a).p();
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SeedlingCardWindowController", "cardAppearPreAction interceptBack: " + z + ", notificationPackageName: " + strP, null, 8);
        if (strP == null || StringsKt.isBlank(strP)) {
            a(z);
        } else {
            this.d.postDelayed(new com.oplus.systemui.livealert.classic.origin.h(this, z, 4), 500L);
        }
    }

    public final void c() {
        CardContainer cardContainer;
        k cardUiState;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.g;
        if ((eVar == null || (cardContainer = eVar.getCardContainer()) == null || (cardUiState = cardContainer.getCardUiState()) == null || !cardUiState.b) && com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h.r.p(this.a).n()) {
            b(true);
        } else {
            b(false);
        }
    }

    public final void d() {
        String strP = o.z.q(this.a).p();
        com.oplus.systemui.livealert.classic.origin.a aVar = new com.oplus.systemui.livealert.classic.origin.a(9, this);
        if (strP == null || StringsKt.isBlank(strP)) {
            aVar.invoke();
        } else {
            this.d.postDelayed(new x(26, aVar), 500L);
        }
    }

    public final void e() {
        CardContainer cardContainer;
        List<CardView> cardViews;
        if (this.f) {
            this.f = false;
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, "removeViewImmediate");
            d dVar = this.l;
            if (dVar != null && (cardContainer = dVar.s) != null && (cardViews = cardContainer.getCardViews()) != null) {
                Iterator<T> it = cardViews.iterator();
                while (it.hasNext()) {
                    ((CardView) it.next()).j();
                }
            }
            WindowManager windowManager = this.e;
            if (windowManager != null) {
                windowManager.removeViewImmediate(this.g);
            }
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
        }
    }

    public final WindowManager.LayoutParams f(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SeedlingCardWindowController", AbstractC0517rj.j("interceptBack: ", z), null, 8);
        this.c = z;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2017, (z ? 131072 : 8) | 25428256, -3);
        layoutParams.setTitle("SeedlingCard");
        layoutParams.gravity = 48;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        return layoutParams;
    }

    public final void g() {
        CardContainer cardContainer;
        InstantContainer instantContainer;
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (sysUiCtx != null) {
            com.oplus.systemui.plugins.seedling.card.ui.view.e listener = new com.oplus.systemui.plugins.seedling.card.ui.view.e(sysUiCtx);
            Context context = this.a;
            View.inflate(context, R.layout.seedling_card_root, listener);
            listener.setClipChildren(false);
            listener.setClipToPadding(false);
            this.g = listener;
            new b(context, sysUiCtx, listener).d();
            o viewModel = o.z.q(context);
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerRoot", "initViewModel", null, 8);
            listener.b = viewModel;
            if (listener.c == null) {
                CardContainer cardContainer2 = (CardContainer) listener.findViewById(R.id.card_container);
                listener.c = cardContainer2;
                if (cardContainer2 != null) {
                    cardContainer2.j(viewModel.c);
                }
                CardContainer cardContainer3 = listener.c;
                if (cardContainer3 != null) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    cardContainer3.f = listener;
                }
            }
            if (listener.d == null) {
                InstantContainer instantContainer2 = (InstantContainer) listener.findViewById(R.id.instant_container);
                listener.d = instantContainer2;
                if (instantContainer2 != null) {
                    s viewModel2 = viewModel.d;
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantContainer", "initViewModel", null, 8);
                    instantContainer2.e = viewModel2;
                    if (viewModel2 != null) {
                        com.oplus.systemui.plugins.baseservice.common.d dVar = new com.oplus.systemui.plugins.baseservice.common.d(14, instantContainer2);
                        if (!Intrinsics.areEqual(dVar, viewModel2.m)) {
                            viewModel2.m = dVar;
                        }
                    }
                }
            }
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.g;
            if (eVar != null && (instantContainer = eVar.getInstantContainer()) != null) {
                f fVar = new f(context, sysUiCtx, instantContainer);
                this.h = fVar;
                fVar.d();
            }
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = this.g;
            if (eVar2 == null || (cardContainer = eVar2.getCardContainer()) == null) {
                return;
            }
            d dVar2 = new d(context, sysUiCtx, cardContainer);
            this.l = dVar2;
            dVar2.d();
        }
    }

    public final void h() {
        if (s.o.r(this.a).j) {
            i(true);
        } else {
            i(false);
        }
    }

    public final void i(boolean z) {
        if (!this.f || z == this.c) {
            return;
        }
        WindowManager windowManager = this.e;
        if (windowManager != null) {
            windowManager.updateViewLayout(this.g, f(z));
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.g;
        if (eVar != null) {
            eVar.g();
        }
    }

    public final void j(boolean z) {
        if (z) {
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.g;
            if (eVar != null) {
                eVar.setVisibility(0);
                return;
            }
            return;
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = this.g;
        if (eVar2 != null) {
            eVar2.setVisibility(8);
        }
    }

    public final boolean k() {
        return this.i == 2 && com.oplus.systemui.plugins.seedling.state.q.i.D().c.g == 2;
    }
}
