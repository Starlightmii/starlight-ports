package okio;

import java.util.zip.Inflater;
import ka.i;

/* JADX INFO: renamed from: okio.-InflaterSourceExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class InflaterSourceExtensions {
    public static final InflaterSource inflate(Source source, Inflater inflater) {
        i.e(source, "<this>");
        i.e(inflater, "inflater");
        return new InflaterSource(source, inflater);
    }

    public static /* synthetic */ InflaterSource inflate$default(Source source, Inflater inflater, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            inflater = new Inflater();
        }
        i.e(source, "<this>");
        i.e(inflater, "inflater");
        return new InflaterSource(source, inflater);
    }
}
