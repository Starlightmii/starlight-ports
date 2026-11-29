package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends a3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f670c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(AppCompatTextView appCompatTextView) {
        super(appCompatTextView);
        this.f670c = appCompatTextView;
        this.f669b = appCompatTextView;
    }

    @Override // androidx.appcompat.widget.b1
    public final void a(int i7) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i7);
    }

    @Override // androidx.appcompat.widget.b1
    public final void b(int i7) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i7);
    }

    @Override // androidx.appcompat.widget.b1
    public final void c(int i7, float f2) {
        super/*android.widget.TextView*/.setLineHeight(i7, f2);
    }
}
