package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2330b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2329a = new HashMap();
    public final ArrayList c = new ArrayList();

    public w(View view) {
        this.f2330b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f2330b == wVar.f2330b && this.f2329a.equals(wVar.f2329a);
    }

    public final int hashCode() {
        return this.f2329a.hashCode() + (this.f2330b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbU = androidx.view.e.u("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbU.append(this.f2330b);
        sbU.append("\n");
        String strL = androidx.view.e.l(sbU.toString(), "    values:");
        HashMap map = this.f2329a;
        for (String str : map.keySet()) {
            strL = strL + "    " + str + ": " + map.get(str) + "\n";
        }
        return strL;
    }
}
