package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.u;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10902b;
    public final /* synthetic */ u c;

    public c(u uVar) {
        this.c = uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f10901a == null && !this.f10902b) {
            String line = ((BufferedReader) this.c.f10876b).readLine();
            this.f10901a = line;
            if (line == null) {
                this.f10902b = true;
            }
        }
        return this.f10901a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f10901a;
        this.f10901a = null;
        j.d(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
