package h6;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes.dex */
public final class a extends t6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Chip f6240a;

    public a(Chip chip) {
        this.f6240a = chip;
    }

    @Override // t6.f
    public final void onFontRetrievalFailed(int i7) {
    }

    @Override // t6.f
    public final void onFontRetrieved(Typeface typeface, boolean z10) {
        Chip chip = this.f6240a;
        d dVar = chip.f4366e;
        chip.setText(dVar.D0 ? dVar.F : chip.getText());
        chip.requestLayout();
        chip.invalidate();
    }
}
