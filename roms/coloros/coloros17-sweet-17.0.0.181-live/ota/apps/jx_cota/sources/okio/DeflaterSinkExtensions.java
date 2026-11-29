package okio;

import java.util.zip.Deflater;
import ka.i;

/* JADX INFO: renamed from: okio.-DeflaterSinkExtensions, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class DeflaterSinkExtensions {
    public static final DeflaterSink deflate(Sink sink, Deflater deflater) {
        i.e(sink, "<this>");
        i.e(deflater, "deflater");
        return new DeflaterSink(sink, deflater);
    }

    public static /* synthetic */ DeflaterSink deflate$default(Sink sink, Deflater deflater, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            deflater = new Deflater();
        }
        i.e(sink, "<this>");
        i.e(deflater, "deflater");
        return new DeflaterSink(sink, deflater);
    }
}
