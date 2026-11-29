package l;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6860a;
    public final /* synthetic */ k d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6862c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6861b = -1;

    public i(k kVar) {
        this.d = kVar;
        this.f6860a = kVar.e() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f6862c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i7 = this.f6861b;
        k kVar = this.d;
        Object objC = kVar.c(i7, 0);
        if (key != objC && (key == null || !key.equals(objC))) {
            return false;
        }
        Object value = entry.getValue();
        Object objC2 = kVar.c(this.f6861b, 1);
        return value == objC2 || (value != null && value.equals(objC2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f6862c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.d.c(this.f6861b, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f6862c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.d.c(this.f6861b, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6861b < this.f6860a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f6862c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i7 = this.f6861b;
        k kVar = this.d;
        Object objC = kVar.c(i7, 0);
        Object objC2 = kVar.c(this.f6861b, 1);
        return (objC == null ? 0 : objC.hashCode()) ^ (objC2 != null ? objC2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f6861b++;
        this.f6862c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6862c) {
            throw new IllegalStateException();
        }
        this.d.i(this.f6861b);
        this.f6861b--;
        this.f6860a--;
        this.f6862c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f6862c) {
            return this.d.j(this.f6861b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
