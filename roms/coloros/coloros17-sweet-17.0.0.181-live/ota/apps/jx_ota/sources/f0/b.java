package f0;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import androidx.emoji2.text.j;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f8772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k9.a f8773b;

    public b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        k9.a aVar = new k9.a(15);
        super(inputConnection, false);
        this.f8772a = editText;
        this.f8773b = aVar;
        if (j.f1558j != null) {
            j jVarA = j.a();
            if (jVarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            androidx.emoji2.text.e eVar = jVarA.f1561e;
            eVar.getClass();
            Bundle bundle = editorInfo.extras;
            androidx.emoji2.text.flatbuffer.b bVar = (androidx.emoji2.text.flatbuffer.b) eVar.c.f2886a;
            int iA = bVar.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.d).getInt(iA + bVar.f1381a) : 0);
            Bundle bundle2 = editorInfo.extras;
            eVar.f1551a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i9, int i10) {
        Editable editableText = this.f8772a.getEditableText();
        this.f8773b.getClass();
        return k9.a.m(this, editableText, i9, i10, false) || super.deleteSurroundingText(i9, i10);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i9, int i10) {
        Editable editableText = this.f8772a.getEditableText();
        this.f8773b.getClass();
        return k9.a.m(this, editableText, i9, i10, true) || super.deleteSurroundingTextInCodePoints(i9, i10);
    }
}
