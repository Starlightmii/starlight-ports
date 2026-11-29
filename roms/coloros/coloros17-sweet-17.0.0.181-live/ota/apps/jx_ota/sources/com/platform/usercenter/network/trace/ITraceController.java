package com.platform.usercenter.network.trace;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ITraceController {
    LogScope logControl();

    boolean traceControl(Map<String, String> map);
}
