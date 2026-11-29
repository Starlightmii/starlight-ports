package androidx.window.embedding;

import android.os.IBinder;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SplitInfo;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SplitInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityStack f2507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActivityStack f2508b;
    public final SplitAttributes c;
    public final IBinder d;

    public SplitInfo(ActivityStack activityStack, ActivityStack activityStack2, SplitAttributes splitAttributes, IBinder token) {
        j.g(token, "token");
        this.f2507a = activityStack;
        this.f2508b = activityStack2;
        this.c = splitAttributes;
        this.d = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitInfo)) {
            return false;
        }
        SplitInfo splitInfo = (SplitInfo) obj;
        return j.b(this.f2507a, splitInfo.f2507a) && j.b(this.f2508b, splitInfo.f2508b) && j.b(this.c, splitInfo.c) && j.b(this.d, splitInfo.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.f2508b.hashCode() + (this.f2507a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SplitInfo:{");
        sb2.append("primaryActivityStack=" + this.f2507a + ", ");
        sb2.append("secondaryActivityStack=" + this.f2508b + ", ");
        sb2.append("splitAttributes=" + this.c + ", ");
        StringBuilder sb3 = new StringBuilder("token=");
        sb3.append(this.d);
        sb2.append(sb3.toString());
        sb2.append("}");
        String string = sb2.toString();
        j.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
