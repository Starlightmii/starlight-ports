package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.log.common.ILog;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.CardKt;
import pantanal.app.OnLoadCallback;
import pantanal.app.bean.CardViewInfoKt;

/* JADX INFO: loaded from: classes.dex */
public final class Sk implements OnLoadCallback {
    public final /* synthetic */ pantanal.app.seedling.b a;

    public Sk(pantanal.app.seedling.b bVar) {
        this.a = bVar;
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onCardViewCreated(Object innerCard, View view, Map map) {
        Intrinsics.checkNotNullParameter(innerCard, "innerCard");
        Intrinsics.checkNotNullParameter(view, "view");
        OnLoadCallback.DefaultImpls.onCardViewCreated(this, innerCard, view, map);
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onError(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Oh oh = Oh.b;
        pantanal.app.seedling.b bVar = this.a;
        String str = bVar.h;
        String str2 = bVar.g;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" engineCardLoadCallback error: ");
        sb.append(str2);
        sb.append(", code: ");
        sb.append(i);
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.j(sb, ", msg: ", message), false, null, false, 0, false, null, 252, null);
        pantanal.app.seedling.b bVar2 = this.a;
        Context context = bVar2.b;
        if (context != null) {
            CardViewInfoKt.getLoadEvent(bVar2.c).o(context, message);
        }
        pantanal.app.seedling.b bVar3 = this.a;
        bVar3.j = null;
        OnLoadCallback onLoadCallback = bVar3.m;
        if (onLoadCallback != null) {
            onLoadCallback.onError(i, message);
        }
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onFirstFrame(View view) {
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", this.a.h + " engineCardLoadCallback,onFirstFrame view= " + view, false, null, false, 0, false, null, 252, null);
        if (view != null) {
            view.setTag(CardKt.KEY_CARD_UNIQUE_IDENTIFIER_VIEW_TAG, this.a.g);
        }
        OnLoadCallback onLoadCallback = this.a.m;
        if (onLoadCallback != null) {
            onLoadCallback.onFirstFrame(view);
        }
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onPreview(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(this.a.h, " engineCardLoadCallback: onPreview"), false, null, false, 0, false, null, 252, null);
    }

    @Override // pantanal.app.OnLoadCallback
    public final void onSuccess(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Oh oh = Oh.b;
        pantanal.app.seedling.b bVar = this.a;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", bVar.h + " engineCardLoadCallback: clientCallback:" + bVar.m + " onSuccess " + view, false, null, false, 0, false, null, 252, null);
        pantanal.app.seedling.b bVar2 = this.a;
        bVar2.j = view;
        M5 loadEvent = CardViewInfoKt.getLoadEvent(bVar2.c);
        loadEvent.getClass();
        loadEvent.a(VibrateUtils.STRENGTH_OFFSET, 70, false);
        String str = loadEvent.d;
        AtomicBoolean atomicBoolean = loadEvent.l;
        ILog.DefaultImpls.i$default(oh, "CardLoadTrackEvent", str + " loadSuccess loadFinish:" + atomicBoolean, false, null, false, 0, false, null, 252, null);
        if (!atomicBoolean.get()) {
            Context context = com.pantanal.fundation.internal.track.a.f.i().b;
            if (context != null) {
                loadEvent.p(context);
            }
            atomicBoolean.set(true);
        }
        view.setTag(CardKt.KEY_CARD_UNIQUE_IDENTIFIER_VIEW_TAG, this.a.g);
        OnLoadCallback onLoadCallback = this.a.m;
        if (onLoadCallback != null) {
            onLoadCallback.onSuccess(view);
        }
    }
}
