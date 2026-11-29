package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.pantanal.log.common.ILog;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.Card;
import pantanal.app.ICardFactory;
import pantanal.app.app_card.AppCardImpl;
import pantanal.app.bean.CardCategory;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.app.bean.Configuration;
import pantanal.app.instant.InstantCardImpl;
import pantanal.decision.IServiceDecision;
import pantanal.internal.datachannel.ServiceManagerProxy;

/* JADX INFO: loaded from: classes.dex */
public final class K5 implements ICardFactory {
    public static final K5 a = new K5();

    @Override // pantanal.app.ICardFactory
    public final Card newCard(Context context, CardCategory category, CardViewInfo cardViewInfo, ServiceManagerProxy serviceManagerProxy, Configuration configuration, IServiceDecision iServiceDecision, String randomKey) {
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(serviceManagerProxy, "serviceManagerProxy");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(randomKey, "randomKey");
        CardViewInfoKt.getLoadEvent(cardViewInfo).a(100, 20, false);
        try {
            if (!configuration.getSupportedCardCategory().contains(category)) {
                ILog.DefaultImpls.w$default(Oh.b, "CardFactory", "newCard is failed , category not in supportedCardCategory", false, null, false, 0, false, null, 252, null);
                return null;
            }
            int i = J5.a[category.ordinal()];
            try {
                if (i != 1) {
                    return (i == 2 || i == 3) ? new AppCardImpl(serviceManagerProxy, context, cardViewInfo, configuration, randomKey) : new pantanal.app.seedling.b(serviceManagerProxy, context2, cardViewInfo, configuration, randomKey, iServiceDecision);
                }
                try {
                    return new InstantCardImpl(context, cardViewInfo, configuration, iServiceDecision, randomKey);
                } catch (Throwable th) {
                    th = th;
                    context2 = context;
                    Throwable thA = Result.a(kotlin.b.a(th));
                    if (thA != null) {
                        String strB = com.heytap.log.a.B("newCard failed: ", thA.getMessage());
                        ILog.DefaultImpls.w$default(Oh.b, "CardFactory", strB, false, null, false, 0, false, null, 252, null);
                        CardViewInfoKt.getLoadEvent(cardViewInfo).o(context2, strB);
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                context2 = context;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
