package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d2 f902b;

    public /* synthetic */ z1(d2 d2Var, int i7) {
        this.f901a = i7;
        this.f902b = d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f901a) {
            case 0:
                r1 r1Var = this.f902b.f686c;
                if (r1Var != null) {
                    r1Var.setListSelectionHidden(true);
                    r1Var.requestLayout();
                }
                break;
            default:
                d2 d2Var = this.f902b;
                r1 r1Var2 = d2Var.f686c;
                if (r1Var2 != null && r1Var2.isAttachedToWindow() && d2Var.f686c.getCount() > d2Var.f686c.getChildCount() && d2Var.f686c.getChildCount() <= d2Var.f694m) {
                    d2Var.f706y.setInputMethodMode(2);
                    d2Var.show();
                    break;
                }
                break;
        }
    }
}
