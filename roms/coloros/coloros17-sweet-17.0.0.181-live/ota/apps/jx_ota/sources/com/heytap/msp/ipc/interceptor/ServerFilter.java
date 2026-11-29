package com.heytap.msp.ipc.interceptor;

import android.content.Context;
import com.heytap.msp.ipc.client.TargetInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ServerFilter {
    TargetInfo filter(Context context, List<TargetInfo> list);
}
