package kf;

import kotlin.text.v;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f10839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f10840b;

    static {
        if (!((Boolean) c.f10841a.getValue()).booleanValue()) {
            f10839a = 5;
        }
        f10840b = v.O(a.a("persist.sys.assert.panic", "false"), "true") || v.O(a.a("persist.sys.assert.enable", "false"), "true");
    }
}
