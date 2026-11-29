package t5;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Chip f13127a;

    public a(Chip chip) {
        this.f13127a = chip;
    }

    @Override // f6.f
    public final void onFontRetrievalFailed(int i9) {
    }

    @Override // f6.f
    public final void onFontRetrieved(Typeface typeface, boolean z10) {
        Chip chip = this.f13127a;
        d dVar = chip.f5444e;
        chip.setText(dVar.J0 ? dVar.L : chip.getText());
        chip.requestLayout();
        chip.invalidate();
    }
}
