package androidx.emoji2.text.flatbuffer;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
class Utf8Safe$UnpairedSurrogateException extends IllegalArgumentException {
    public Utf8Safe$UnpairedSurrogateException(int i9, int i10) {
        super(e.g(i9, "Unpaired surrogate at index ", i10, " of "));
    }
}
