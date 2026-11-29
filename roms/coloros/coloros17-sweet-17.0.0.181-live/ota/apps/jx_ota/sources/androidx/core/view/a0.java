package androidx.core.view;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1379e;

    public a0(int i9, Class cls, int i10, int i11, int i12) {
        this.f1379e = i12;
        this.f1381a = i9;
        this.d = cls;
        this.c = i10;
        this.f1382b = i11;
    }

    @Override // androidx.core.view.c0
    public final Object d(View view) {
        switch (this.f1379e) {
            case 0:
                return p0.b(view);
            case 1:
                return r0.a(view);
            default:
                return Boolean.valueOf(p0.c(view));
        }
    }

    @Override // androidx.core.view.c0
    public final void e(View view, Object obj) {
        switch (this.f1379e) {
            case 0:
                p0.h(view, (CharSequence) obj);
                break;
            case 1:
                r0.c(view, (CharSequence) obj);
                break;
            default:
                p0.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // androidx.core.view.c0
    public final boolean h(Object obj, Object obj2) {
        switch (this.f1379e) {
            case 0:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return true ^ ((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
        }
    }
}
