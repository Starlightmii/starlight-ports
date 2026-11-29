package com.oplus.systemui.plugins.r8;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Ig extends RemoteCallbackList {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public Ig(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        HashMap map = this.a.c;
        Integer num = (Integer) obj;
        num.intValue();
        map.remove(num);
    }
}
