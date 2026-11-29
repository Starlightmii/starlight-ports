package n7;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11849a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f11850b;
    public final HashMap c;
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f11851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11852f;

    public e(BufferedWriter bufferedWriter, HashMap map, HashMap map2, a aVar, boolean z10) {
        this.f11850b = new JsonWriter(bufferedWriter);
        this.c = map;
        this.d = map2;
        this.f11851e = aVar;
        this.f11852f = z10;
    }

    public final e a(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f11850b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        b(entry.getValue(), (String) key);
                    } catch (ClassCastException e3) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e3);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            m7.c cVar = (m7.c) this.c.get(obj.getClass());
            if (cVar != null) {
                jsonWriter.beginObject();
                cVar.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            m7.d dVar = (m7.d) this.d.get(obj.getClass());
            if (dVar != null) {
                dVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f11851e.a(obj, this);
                throw null;
            }
            String strName = ((Enum) obj).name();
            e();
            jsonWriter.value(strName);
            return this;
        }
        if (obj instanceof byte[]) {
            e();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i9 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i9 < length) {
                jsonWriter.value(iArr[i9]);
                i9++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i9 < length2) {
                long j2 = jArr[i9];
                e();
                jsonWriter.value(j2);
                i9++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i9 < length3) {
                jsonWriter.value(dArr[i9]);
                i9++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i9 < length4) {
                jsonWriter.value(zArr[i9]);
                i9++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i9 < length5) {
                a(numberArr[i9]);
                i9++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i9 < length6) {
                a(objArr[i9]);
                i9++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final e b(Object obj, String str) throws IOException {
        boolean z10 = this.f11852f;
        JsonWriter jsonWriter = this.f11850b;
        if (z10) {
            if (obj != null) {
                e();
                jsonWriter.name(str);
                a(obj);
            }
            return this;
        }
        e();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
        } else {
            a(obj);
        }
        return this;
    }

    public final void c(m7.b bVar, long j2) throws IOException {
        String str = bVar.f11537a;
        e();
        JsonWriter jsonWriter = this.f11850b;
        jsonWriter.name(str);
        e();
        jsonWriter.value(j2);
    }

    public final void d(m7.b bVar, Object obj) throws IOException {
        b(obj, bVar.f11537a);
    }

    public final void e() {
        if (!this.f11849a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
