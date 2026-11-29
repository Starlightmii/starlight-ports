package com.pantanal.server.content.recommendlist;

import com.oplus.utrace.sdk.UTraceContext;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ListObserver {
    void onListChanged(List<ServiceInfo> list, UTraceContext uTraceContext);
}
