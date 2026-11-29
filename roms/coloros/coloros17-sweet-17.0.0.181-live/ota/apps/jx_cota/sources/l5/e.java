package l5;

import android.R;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseIntArray f6987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f6988c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6992h;

    /* JADX WARN: Multi-variable type inference failed */
    public e(String str, f fVar) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.f6987b = sparseIntArray;
        this.d = 0;
        this.f6989e = 0;
        this.f6990f = true;
        this.f6991g = 0;
        this.f6992h = 0;
        this.f6986a = str;
        this.f6988c = (Drawable) fVar;
        sparseIntArray.put(R.attr.state_focused, 2);
        sparseIntArray.put(R.attr.state_hovered, 4);
        sparseIntArray.put(1, 1);
        sparseIntArray.put(R.attr.state_selected, 8);
        sparseIntArray.put(R.attr.state_pressed, 16);
        sparseIntArray.put(R.attr.state_enabled, 32);
    }

    public final void a(int i7, int[] iArr) {
        boolean z10 = false;
        for (int i10 : iArr) {
            if (i10 == i7) {
                z10 = true;
                break;
            }
        }
        SparseIntArray sparseIntArray = this.f6987b;
        if (!z10 || (this.f6991g & sparseIntArray.get(i7)) != 0) {
            if (z10) {
                return;
            }
            if ((sparseIntArray.get(i7) & this.f6991g) == 0) {
                return;
            }
        }
        j(i7, z10);
    }

    public final String b(int i7) {
        String str = "selected";
        switch (i7) {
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

    @Override // l5.f
    public final void c(int i7, boolean z10, boolean z11, boolean z12) {
        SparseIntArray sparseIntArray = this.f6987b;
        if (z10) {
            this.f6992h = sparseIntArray.get(i7) | this.f6992h;
        } else {
            this.f6992h = (~sparseIntArray.get(i7)) & this.f6992h;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable, l5.f] */
    @Override // l5.f
    public final void d(int i7) {
        this.f6988c.d(i7);
    }

    @Override // l5.f
    public final void e() {
        this.d = 0;
        j(1, false);
    }

    @Override // l5.f
    public final void f() {
        this.d = 0;
        j(1, true);
    }

    public final boolean g() {
        return (this.f6987b.get(R.attr.state_enabled) & this.f6991g) != 0;
    }

    public final boolean h() {
        return (this.f6987b.get(R.attr.state_focused) & this.f6991g) != 0;
    }

    public final boolean i(int i7) {
        return (this.f6987b.get(i7) & this.f6992h) != 0;
    }

    public final void j(int i7, boolean z10) {
        int i10 = this.f6991g;
        SparseIntArray sparseIntArray = this.f6987b;
        int i11 = i10 & sparseIntArray.get(i7);
        String str = this.f6986a;
        if ((i11 != 0 && z10) || ((this.f6991g & sparseIntArray.get(i7)) == 0 && !z10)) {
            w4.a.c(str, "state " + b(i7) + " not changed: " + z10);
            if (i7 != 1) {
                return;
            }
        }
        boolean z11 = (this.f6991g & sparseIntArray.get(i7)) != 0;
        int i12 = this.f6991g;
        int i13 = sparseIntArray.get(i7);
        this.f6991g = z10 ? i12 | i13 : i12 & (~i13);
        d(i7);
        w4.a.a(str, "state " + b(i7) + " changed from " + z11 + " to " + z10);
    }

    public final void k(int[] iArr) {
        if ((this.f6989e & 32) == 0) {
            a(R.attr.state_enabled, iArr);
        }
        if ((this.f6989e & 2) == 0) {
            a(R.attr.state_focused, iArr);
        }
        if ((this.f6989e & 4) == 0) {
            a(R.attr.state_hovered, iArr);
        }
        if ((this.f6989e & 8) == 0) {
            a(R.attr.state_selected, iArr);
        }
        if ((this.f6989e & 16) == 0) {
            a(R.attr.state_pressed, iArr);
        }
    }
}
