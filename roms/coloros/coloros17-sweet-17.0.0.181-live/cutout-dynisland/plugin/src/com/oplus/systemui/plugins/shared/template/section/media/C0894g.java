package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.wrapper.os.UserHandle;
import com.oplus.wrapper.provider.Settings;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0894g {
    public static final C0892f d = new C0892f(0);
    public static C0894g e;
    public final Context a;
    public Y0 b;
    public s1 c;

    public C0894g(Context context) {
        this.a = context;
    }

    public final void a(int i) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "MPImmersiveManager", AbstractC0517rj.h(i, "recordImmersiveMode: "), null, 8);
        Settings.System.putIntForUser(this.a.getContentResolver(), "la_lyric_mode", i, UserHandle.USER_CURRENT);
    }
}
