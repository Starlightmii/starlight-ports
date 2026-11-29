package com.oplus.systemui.plugins.shared.data.media.model;

import android.app.PendingIntent;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class t {
    public final String a;
    public final String b;
    public final PendingIntent c;
    public final y d;
    public final String e;
    public final y f;
    public final LinkedHashMap g;
    public final String h;
    public final String i;
    public final y j;
    public final String k;
    public final String l;
    public final String m;
    public final List n;
    public final List o;
    public final s p;
    public final boolean q;
    public final C0844a r;
    public final boolean s;
    public final Object t;

    public t(String str, String str2, PendingIntent pendingIntent, y yVar, String str3, y yVar2, LinkedHashMap topRightIconImmersive, String str4, String str5, y yVar3, String str6, String str7, String str8, List list, List list2, s sVar, boolean z, boolean z2) {
        C0844a primaryColor = new C0844a(0, 0, 0, 0, 0, 0, 0);
        Intrinsics.checkNotNullParameter(topRightIconImmersive, "topRightIconImmersive");
        Intrinsics.checkNotNullParameter(primaryColor, "primaryColor");
        this.a = str;
        this.b = str2;
        this.c = pendingIntent;
        this.d = yVar;
        this.e = str3;
        this.f = yVar2;
        this.g = topRightIconImmersive;
        this.h = str4;
        this.i = str5;
        this.j = yVar3;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = list;
        this.o = list2;
        this.p = sVar;
        this.q = z;
        this.r = primaryColor;
        this.s = z2;
        this.t = kotlin.a.a(LazyThreadSafetyMode.c, new com.oplus.systemui.livealert.classic.origin.a(29, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && hashCode() == ((t) obj).hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final int hashCode() {
        return ((Number) this.t.getValue()).intValue();
    }

    public final String toString() {
        return "MediaInfo(uniqueId=" + this.a + ", voiceLabel=" + this.b + ", actionIntent=" + this.c + ", albumArt=" + this.d + ", rotate=" + this.e + ", topRightIcon=" + this.f + ", topRightIconImmersive=" + this.g + ", songName=" + this.h + ", artist=" + this.i + ", iconBeforeArtist=" + this.j + ", iconBeforeArtistVoiceLabel=" + this.k + ", processMode=" + this.l + ", pkg=" + this.m + ", btnList=" + this.n + ", picList=" + this.o + ", lyricModel=" + this.p + ", isLyricSupported=" + this.q + ", primaryColor=" + this.r + ", artworkFullBgEnable=" + this.s + ")";
    }
}
