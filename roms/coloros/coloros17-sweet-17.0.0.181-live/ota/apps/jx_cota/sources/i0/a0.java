package i0;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6297e;

    public a0(int i7, Class cls, int i10, int i11, int i12) {
        this.f6297e = i12;
        this.f6300a = i7;
        this.d = cls;
        this.f6302c = i10;
        this.f6301b = i11;
    }

    @Override // i0.c0
    public final Object c(View view) {
        switch (this.f6297e) {
            case 0:
                return k0.b(view);
            case 1:
                return m0.b(view);
            default:
                return Boolean.valueOf(k0.c(view));
        }
    }

    @Override // i0.c0
    public final void d(View view, Object obj) {
        switch (this.f6297e) {
            case 0:
                k0.h(view, (CharSequence) obj);
                break;
            case 1:
                m0.e(view, (CharSequence) obj);
                break;
            default:
                k0.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // i0.c0
    public final boolean g(Object obj, Object obj2) {
        switch (this.f6297e) {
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
