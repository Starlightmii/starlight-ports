package com.heytap.msp.ipc.client;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface TargetModifier {
    default TargetInfo modify(Context context, TargetInfo targetInfo) {
        return targetInfo;
    }

    default List<TargetInfo> modify(Context context, List<TargetInfo> list) {
        return list;
    }
}
