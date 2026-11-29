package y9;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f10847a;

    private final Object readResolve() {
        return this.f10847a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        ka.i.e(objectInput, "input");
        byte b10 = objectInput.readByte();
        if (b10 != 0) {
            throw new InvalidObjectException(okio.a.f(b10, "Unsupported flags value: "));
        }
        int i7 = objectInput.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i7 + '.');
        }
        e eVar = new e(i7);
        for (int i10 = 0; i10 < i7; i10++) {
            eVar.put(objectInput.readObject(), objectInput.readObject());
        }
        eVar.b();
        eVar.f10841m = true;
        if (eVar.f10838i <= 0) {
            eVar = e.f10830n;
            ka.i.c(eVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        }
        this.f10847a = eVar;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        ka.i.e(objectOutput, "output");
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.f10847a.f10838i);
        for (Map.Entry entry : (f) this.f10847a.entrySet()) {
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }
}
