package kotlin.jvm.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends kotlin.collections.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10916b = 1;
    public int c;
    public final Object d;

    public a(CharSequence charSequence) {
        super(0);
        this.d = charSequence;
    }

    @Override // kotlin.collections.m
    public final char a() {
        switch (this.f10916b) {
            case 0:
                try {
                    char[] cArr = (char[]) this.d;
                    int i9 = this.c;
                    this.c = i9 + 1;
                    return cArr[i9];
                } catch (ArrayIndexOutOfBoundsException e3) {
                    this.c--;
                    throw new NoSuchElementException(e3.getMessage());
                }
            default:
                int i10 = this.c;
                this.c = i10 + 1;
                return ((CharSequence) this.d).charAt(i10);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10916b) {
            case 0:
                return this.c < ((char[]) this.d).length;
            default:
                return this.c < ((CharSequence) this.d).length();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(char[] array) {
        super(0);
        j.g(array, "array");
        this.d = array;
    }
}
