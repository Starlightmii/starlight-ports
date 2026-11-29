package pantanal.app;

import android.content.Context;
import pantanal.app.bean.CardCategory;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.Configuration;
import pantanal.decision.IServiceDecision;
import pantanal.internal.datachannel.ServiceManagerProxy;

/* JADX INFO: loaded from: classes.dex */
public interface ICardFactory {
    Card newCard(Context context, CardCategory cardCategory, CardViewInfo cardViewInfo, ServiceManagerProxy serviceManagerProxy, Configuration configuration, IServiceDecision iServiceDecision, String str);
}
