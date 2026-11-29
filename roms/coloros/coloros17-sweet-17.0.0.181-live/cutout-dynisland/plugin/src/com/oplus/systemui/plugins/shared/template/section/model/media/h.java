package com.oplus.systemui.plugins.shared.template.section.model.media;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final List a;
    public final int b;

    public /* synthetic */ h() {
        this(null, -1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.b != hVar.b) {
            return false;
        }
        return com.heytap.log.strategy.f.L(this.a, hVar.a);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.b) * 31;
        List list = this.a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        List list = this.a;
        return "ImmersiveLyricsModel(lines=" + (list != null ? Integer.valueOf(list.size()) : null) + ", position=" + this.b + ")";
    }

    public h(List list, int i) {
        this.a = list;
        this.b = i;
    }
}
