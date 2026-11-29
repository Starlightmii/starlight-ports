package a2;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.preference.SeekBarPreference;
import com.coui.appcompat.edittext.COUICodeInputView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements View.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f74b;

    public /* synthetic */ i(Object obj, int i9) {
        this.f73a = i9;
        this.f74b = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
        switch (this.f73a) {
            case 0:
                COUICodeInputView cOUICodeInputView = (COUICodeInputView) this.f74b;
                if (cOUICodeInputView.c.isEmpty() || i9 != 67 || keyEvent.getAction() != 0 || cOUICodeInputView.c.size() <= 0) {
                    return false;
                }
                ArrayList arrayList = cOUICodeInputView.c;
                arrayList.remove(arrayList.size() - 1);
                COUICodeInputView.a(cOUICodeInputView);
                return true;
            default:
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                SeekBarPreference seekBarPreference = (SeekBarPreference) this.f74b;
                if ((!seekBarPreference.f1917a0 && (i9 == 21 || i9 == 22)) || i9 == 23 || i9 == 66) {
                    return false;
                }
                SeekBar seekBar = seekBarPreference.Y;
                if (seekBar != null) {
                    return seekBar.onKeyDown(i9, keyEvent);
                }
                Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
                return false;
        }
    }
}
