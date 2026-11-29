package s2;

import android.R;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseIntArray f12954b;
    public final Drawable c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12958h;

    /* JADX WARN: Multi-variable type inference failed */
    public e(String str, f fVar) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.f12954b = sparseIntArray;
        this.d = 0;
        this.f12955e = 0;
        this.f12956f = true;
        this.f12957g = 0;
        this.f12958h = 0;
        this.f12953a = str;
        this.c = (Drawable) fVar;
        sparseIntArray.put(R.attr.state_focused, 2);
        sparseIntArray.put(R.attr.state_hovered, 4);
        sparseIntArray.put(1, 1);
        sparseIntArray.put(R.attr.state_selected, 8);
        sparseIntArray.put(R.attr.state_pressed, 16);
        sparseIntArray.put(R.attr.state_enabled, 32);
    }

    public final void a(int[] iArr, int i9) {
        boolean z10 = false;
        for (int i10 : iArr) {
            if (i10 == i9) {
                z10 = true;
                break;
            }
        }
        SparseIntArray sparseIntArray = this.f12954b;
        if (!z10 || (this.f12957g & sparseIntArray.get(i9)) != 0) {
            if (z10) {
                return;
            }
            if ((sparseIntArray.get(i9) & this.f12957g) == 0) {
                return;
            }
        }
        k(i9, z10);
    }

    public final String b(int i9) {
        String str = "selected";
        switch (i9) {
            case 1:
                int i10 = this.d;
                if (i10 == 0) {
                    str = "pressed";
                } else if (i10 != 1) {
                    str = "Unknown";
                }
                return "touch entered #".concat(str);
            case R.attr.state_focused:
                return "focused";
            case R.attr.state_enabled:
                return "enabled";
            case R.attr.state_selected:
                return "selected";
            case R.attr.state_pressed:
                return "pressed";
            case R.attr.state_hovered:
                return "hovered";
            default:
                return "Unknown";
        }
    }

    @Override // s2.f
    public final void c(int i9, boolean z10, boolean z11, boolean z12) {
        SparseIntArray sparseIntArray = this.f12954b;
        if (z10) {
            this.f12958h = sparseIntArray.get(i9) | this.f12958h;
        } else {
            this.f12958h = (~sparseIntArray.get(i9)) & this.f12958h;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable, s2.f] */
    @Override // s2.f
    public final void d(int i9) {
        this.c.d(i9);
    }

    @Override // s2.f
    public final void e() {
        this.d = 0;
        k(1, false);
    }

    @Override // s2.f
    public final void f() {
        this.d = 0;
        k(1, true);
    }

    public final boolean g() {
        return (this.f12954b.get(R.attr.state_enabled) & this.f12957g) != 0;
    }

    public final boolean h() {
        return (this.f12954b.get(R.attr.state_focused) & this.f12957g) != 0;
    }

    public final boolean i(int i9) {
        return (this.f12955e & i9) == 0;
    }

    public final boolean j(int i9) {
        return (this.f12954b.get(i9) & this.f12958h) != 0;
    }

    public final void k(int i9, boolean z10) {
        int i10 = this.f12957g;
        SparseIntArray sparseIntArray = this.f12954b;
        int i11 = i10 & sparseIntArray.get(i9);
        String str = this.f12953a;
        if ((i11 != 0 && z10) || ((this.f12957g & sparseIntArray.get(i9)) == 0 && !z10)) {
            e2.a.d(str, "state " + b(i9) + " not changed: " + z10);
            if (i9 != 1) {
                return;
            }
        }
        boolean z11 = (this.f12957g & sparseIntArray.get(i9)) != 0;
        int i12 = this.f12957g;
        int i13 = sparseIntArray.get(i9);
        this.f12957g = z10 ? i12 | i13 : i12 & (~i13);
        d(i9);
        e2.a.a(str, "state " + b(i9) + " changed from " + z11 + " to " + z10);
    }

    public final void l(int[] iArr) {
        if (i(32)) {
            a(iArr, R.attr.state_enabled);
        }
        if (i(2)) {
            a(iArr, R.attr.state_focused);
        }
        if (i(4)) {
            a(iArr, R.attr.state_hovered);
        }
        if (i(8)) {
            a(iArr, R.attr.state_selected);
        }
        if (i(16)) {
            a(iArr, R.attr.state_pressed);
        }
    }
}
