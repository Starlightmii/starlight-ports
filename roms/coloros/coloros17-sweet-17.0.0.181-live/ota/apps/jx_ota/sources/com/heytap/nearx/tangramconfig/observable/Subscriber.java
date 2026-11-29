package com.heytap.nearx.tangramconfig.observable;

import com.heytap.nearx.tangramconfig.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Subscriber;", "T", "Lkotlin/Function1;", "Lkotlin/n;", "Lcom/heytap/nearx/tangramconfig/observable/OnErrorSubscriber;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface Subscriber<T> extends sf.b, OnErrorSubscriber {
    @Override // sf.b
    /* synthetic */ Object invoke(Object obj);
}
