package com.oplus.systemui.plugins.shared.api;

import android.content.res.Configuration;
import android.os.Bundle;
import com.android.systemui.plugins.anim.SpringAnimWrapper;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    boolean a();

    Object b(String str);

    SpringAnimWrapper e(Bundle bundle);

    void f(b bVar);

    void notifyConfigurationChanged(Configuration configuration);
}
