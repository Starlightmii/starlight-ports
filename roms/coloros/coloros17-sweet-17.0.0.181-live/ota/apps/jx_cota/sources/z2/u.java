package z2;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Appendable f11028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11029b = true;

    public u(Appendable appendable) {
        this.f11028a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c5) throws IOException {
        boolean z10 = this.f11029b;
        Appendable appendable = this.f11028a;
        if (z10) {
            this.f11029b = false;
            appendable.append("  ");
        }
        this.f11029b = c5 == '\n';
        appendable.append(c5);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i7, int i10) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z10 = this.f11029b;
        Appendable appendable = this.f11028a;
        boolean z11 = false;
        if (z10) {
            this.f11029b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i10 - 1) == '\n') {
            z11 = true;
        }
        this.f11029b = z11;
        appendable.append(charSequence, i7, i10);
        return this;
    }
}
