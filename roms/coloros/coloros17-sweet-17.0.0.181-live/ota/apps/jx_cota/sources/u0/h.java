package u0;

import androidx.fragment.app.Fragment;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f9513a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment, String str) {
        super(str);
        i.e(fragment, "fragment");
        this.f9513a = fragment;
    }
}
