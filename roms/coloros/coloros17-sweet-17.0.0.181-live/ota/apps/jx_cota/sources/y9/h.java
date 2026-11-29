package y9;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractCollection f10845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10846b;

    public h(AbstractCollection abstractCollection, int i7) {
        this.f10845a = abstractCollection;
        this.f10846b = i7;
    }

    private final Object readResolve() {
        return this.f10845a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        AbstractCollection abstractCollectionD;
        ka.i.e(objectInput, "input");
        byte b10 = objectInput.readByte();
        int i7 = b10 & 1;
        if ((b10 & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b10) + '.');
        }
        int i10 = objectInput.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i10 + '.');
        }
        int i11 = 0;
        if (i7 == 0) {
            b bVar = new b(i10);
            while (i11 < i10) {
                bVar.add(objectInput.readObject());
                i11++;
            }
            abstractCollectionD = t2.d.d(bVar);
        } else {
            if (i7 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i7 + '.');
            }
            j jVar = new j(new e(i10));
            while (i11 < i10) {
                jVar.add(objectInput.readObject());
                i11++;
            }
            e eVar = jVar.f10849a;
            eVar.b();
            eVar.f10841m = true;
            if (eVar.f10838i <= 0) {
                ka.i.c(e.f10830n, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
            }
            abstractCollectionD = jVar;
            if (eVar.f10838i <= 0) {
                abstractCollectionD = j.f10848b;
            }
        }
        this.f10845a = abstractCollectionD;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        ka.i.e(objectOutput, "output");
        objectOutput.writeByte(this.f10846b);
        objectOutput.writeInt(this.f10845a.size());
        Iterator it = this.f10845a.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }
}
