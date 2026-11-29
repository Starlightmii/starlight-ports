package n7;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class c implements m7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f11842a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f11842a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // m7.a
    public final void a(Object obj, e eVar) throws IOException {
        String str = f11842a.format((Date) obj);
        eVar.e();
        eVar.f11850b.value(str);
    }
}
