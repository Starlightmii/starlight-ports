package s0;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f8752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r2.b f8753b;

    public b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        r2.b bVar = new r2.b(25);
        super(inputConnection, false);
        this.f8752a = editText;
        this.f8753b = bVar;
        if (androidx.emoji2.text.i.f1383k != null) {
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            if (iVarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            androidx.emoji2.text.e eVar = iVarA.f1387e;
            eVar.getClass();
            Bundle bundle = editorInfo.extras;
            r0.b bVar2 = (r0.b) eVar.f1379c.f1413b;
            int iA = bVar2.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar2.d).getInt(iA + bVar2.f6300a) : 0);
            Bundle bundle2 = editorInfo.extras;
            eVar.f1377a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i7, int i10) {
        Editable editableText = this.f8752a.getEditableText();
        this.f8753b.getClass();
        return r2.b.r(this, editableText, i7, i10, false) || super.deleteSurroundingText(i7, i10);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i7, int i10) {
        Editable editableText = this.f8752a.getEditableText();
        this.f8753b.getClass();
        return r2.b.r(this, editableText, i7, i10, true) || super.deleteSurroundingTextInCodePoints(i7, i10);
    }
}
