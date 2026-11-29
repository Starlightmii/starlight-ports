package androidx.window.embedding;

import androidx.window.core.ExperimentalWindowApi;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
public final class SplitInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityStack f2355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActivityStack f2356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2357c;

    public SplitInfo(ActivityStack activityStack, ActivityStack activityStack2, float f2) {
        this.f2355a = activityStack;
        this.f2356b = activityStack2;
        this.f2357c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitInfo)) {
            return false;
        }
        SplitInfo splitInfo = (SplitInfo) obj;
        return i.a(this.f2355a, splitInfo.f2355a) && i.a(this.f2356b, splitInfo.f2356b) && this.f2357c == splitInfo.f2357c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2357c) + ((this.f2356b.hashCode() + (this.f2355a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SplitInfo:{");
        sb.append("primaryActivityStack=" + this.f2355a + ',');
        sb.append("secondaryActivityStack=" + this.f2356b + ',');
        sb.append("splitRatio=" + this.f2357c + '}');
        String string = sb.toString();
        i.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
