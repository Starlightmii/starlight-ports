package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.stream.Stream;
import org.apache.commons.compress.archivers.sevenz.d;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    private final Class<?>[] optionClasses;

    public k(Class<?>... clsArr) {
        Objects.requireNonNull(clsArr, "optionClasses");
        this.optionClasses = clsArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isOptionInstance$0(Object obj, Class cls) {
        return cls.isInstance(obj);
    }

    public static int toInt(Object obj, int i) {
        return obj instanceof Number ? ((Number) obj).intValue() : i;
    }

    public abstract InputStream decode(String str, InputStream inputStream, long j, d dVar, byte[] bArr, int i);

    public OutputStream encode(OutputStream outputStream, Object obj) {
        throw new UnsupportedOperationException("Method doesn't support writing");
    }

    public byte[] getOptionsAsProperties(Object obj) {
        return ByteUtils.EMPTY_BYTE_ARRAY;
    }

    public Object getOptionsFromCoder(d dVar, InputStream inputStream) {
        return null;
    }

    public boolean isOptionInstance(Object obj) {
        Stream streamOf = Stream.of((Object[]) this.optionClasses);
        j jVar = new j(0);
        jVar.b = obj;
        VarHandle.storeStoreFence();
        return streamOf.anyMatch(jVar);
    }
}
