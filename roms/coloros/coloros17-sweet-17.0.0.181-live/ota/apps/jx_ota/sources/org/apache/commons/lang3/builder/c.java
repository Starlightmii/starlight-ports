package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static volatile ToStringStyle d = ToStringStyle.DEFAULT_STYLE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuffer f12354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12355b;
    public final ToStringStyle c;

    public c(Object obj, ToStringStyle toStringStyle) {
        toStringStyle = toStringStyle == null ? d : toStringStyle;
        StringBuffer stringBuffer = new StringBuffer(512);
        this.f12354a = stringBuffer;
        this.c = toStringStyle;
        this.f12355b = obj;
        toStringStyle.appendStart(stringBuffer, obj);
    }

    public String toString() {
        ToStringStyle toStringStyle = this.c;
        StringBuffer stringBuffer = this.f12354a;
        Object obj = this.f12355b;
        if (obj == null) {
            stringBuffer.append(toStringStyle.getNullText());
        } else {
            toStringStyle.appendEnd(stringBuffer, obj);
        }
        return stringBuffer.toString();
    }
}
