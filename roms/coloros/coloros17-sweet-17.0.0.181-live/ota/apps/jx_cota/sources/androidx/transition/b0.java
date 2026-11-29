package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2153b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2152a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f2154c = new ArrayList();

    public b0(View view) {
        this.f2153b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f2153b == b0Var.f2153b && this.f2152a.equals(b0Var.f2152a);
    }

    public final int hashCode() {
        return this.f2152a.hashCode() + (this.f2153b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbB = n.f.b("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbB.append(this.f2153b);
        sbB.append(StringUtils.LF);
        String strN = a0.c.n(sbB.toString(), "    values:");
        HashMap map = this.f2152a;
        for (String str : map.keySet()) {
            strN = strN + "    " + str + ": " + map.get(str) + StringUtils.LF;
        }
        return strN;
    }
}
