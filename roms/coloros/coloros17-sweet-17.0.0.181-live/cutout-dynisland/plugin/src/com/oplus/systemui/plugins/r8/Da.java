package com.oplus.systemui.plugins.r8;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class Da implements Iterator, KMappedMarker {
    public final /* synthetic */ int b;
    public int c;
    public Object d;
    public Object e;
    public final /* synthetic */ InterfaceC0464pl f;

    public Da(Fa fa) {
        this.b = 0;
        this.f = fa;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        if (((File) fa.b).isDirectory()) {
            arrayDeque.push(b((File) fa.b));
        } else {
            if (!((File) fa.b).isFile()) {
                this.c = 2;
                return;
            }
            File rootFile = (File) fa.b;
            Intrinsics.checkNotNullParameter(rootFile, "rootFile");
            arrayDeque.push(new Ba(rootFile));
        }
    }

    public void a() {
        Object next;
        do {
            Iterator it = (Iterator) this.d;
            if (!it.hasNext()) {
                this.c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((com.oplus.systemui.livealert.classic.origin.m) ((Fa) this.f).c).invoke(next)).booleanValue());
        this.e = next;
        this.c = 1;
    }

    public AbstractC0732za b(File file) {
        int iOrdinal = ((FileWalkDirection) ((Fa) this.f).c).ordinal();
        if (iOrdinal == 0) {
            return new Ca(this, file);
        }
        if (iOrdinal == 1) {
            return new Aa(this, file);
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean c() {
        File file;
        this.c = 3;
        while (true) {
            ArrayDeque arrayDeque = (ArrayDeque) this.e;
            Ea ea = (Ea) arrayDeque.peek();
            if (ea != null) {
                File fileA = ea.a();
                if (fileA != null) {
                    if (!Intrinsics.areEqual(fileA, ea.a) && fileA.isDirectory()) {
                        int size = arrayDeque.size();
                        ((Fa) this.f).getClass();
                        if (size < Integer.MAX_VALUE) {
                            arrayDeque.push(b(fileA));
                        }
                    }
                    file = fileA;
                    break;
                }
                arrayDeque.pop();
            } else {
                file = null;
                break;
            }
        }
        if (file != null) {
            this.d = file;
            this.c = 1;
        } else {
            this.c = 2;
        }
        return this.c == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                int i = this.c;
                if (i == 0) {
                    return c();
                }
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
            default:
                if (this.c == -1) {
                    a();
                }
                return this.c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.b) {
            case 0:
                int i = this.c;
                if (i == 1) {
                    this.c = 0;
                    return (File) this.d;
                }
                if (i == 2 || !c()) {
                    throw new NoSuchElementException();
                }
                this.c = 0;
                return (File) this.d;
            default:
                if (this.c == -1) {
                    a();
                }
                if (this.c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.e;
                this.e = null;
                this.c = -1;
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public Da(Fa fa, byte b) {
        this.b = 1;
        this.f = fa;
        this.d = new C0271io((Fa) fa.b);
        this.c = -1;
    }
}
