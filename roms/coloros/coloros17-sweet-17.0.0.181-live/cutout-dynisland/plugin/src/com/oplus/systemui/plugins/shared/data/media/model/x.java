package com.oplus.systemui.plugins.shared.data.media.model;

import android.app.PendingIntent;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public final String a;
    public final String b;
    public final i c;
    public final String d;
    public final String e;
    public final PendingIntent f;
    public final o g;
    public final boolean h;
    public final C0844a i;
    public final Object j;

    public x(String str, String str2, i iVar, String songName, String str3, PendingIntent pendingIntent, o oVar, boolean z, C0844a primaryColor) {
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(primaryColor, "primaryColor");
        this.a = str;
        this.b = str2;
        this.c = iVar;
        this.d = songName;
        this.e = str3;
        this.f = pendingIntent;
        this.g = oVar;
        this.h = z;
        this.i = primaryColor;
        this.j = kotlin.a.a(LazyThreadSafetyMode.c, new w(0, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && hashCode() == ((x) obj).hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final int hashCode() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final String toString() {
        return "MiniContentModel(uniqueId=" + this.a + ", pkg=" + this.b + ", primaryIcon=" + this.c + ", songName=" + ((Object) this.d) + ", artist=" + ((Object) this.e) + ", actionIntent=" + this.f + ", playPauseButton=" + this.g + ", isPlayingState=" + this.h + ", primaryColor=" + this.i + ")";
    }
}
