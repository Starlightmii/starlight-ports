package com.platform.usercenter.account.ams.interfaces;

import com.platform.usercenter.account.ams.trace.Chain;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface IAcTraceStorage {
    void clearTraceChain();

    List<Chain> getTraceChainAll();

    long getTraceConfig(String str, long j2);

    void removeTraceChain(String str);

    void removeTraceConfig(String str);

    void saveTraceChain(Chain chain);

    void saveTraceConfig(String str, long j2);
}
