package x4;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f10582b;

    public /* synthetic */ m0(q0 q0Var, int i7) {
        this.f10581a = i7;
        this.f10582b = q0Var;
    }

    @Override // x4.g0
    public final int getBarrierDirection() {
        switch (this.f10581a) {
        }
        return -1;
    }

    @Override // x4.g0
    public final Rect getDisplayFrame() {
        switch (this.f10581a) {
            case 0:
                return this.f10582b.f10594a;
            case 1:
                return this.f10582b.f10597e;
            case 2:
                return this.f10582b.f10597e;
            default:
                return this.f10582b.f10599g;
        }
    }

    @Override // x4.g0
    public final Rect getOutsets() {
        switch (this.f10581a) {
            case 0:
                return q0.P;
            case 1:
                return q0.P;
            case 2:
                return q0.Q;
            default:
                return q0.P;
        }
    }

    @Override // x4.g0
    public final int getType() {
        switch (this.f10581a) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 1;
            default:
                return 3;
        }
    }
}
