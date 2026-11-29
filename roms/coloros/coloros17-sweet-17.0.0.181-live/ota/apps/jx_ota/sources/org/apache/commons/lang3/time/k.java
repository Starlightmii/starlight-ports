package org.apache.commons.lang3.time;

import java.text.ParsePosition;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12451a;

    public k(String str) {
        this.f12451a = str;
    }

    @Override // org.apache.commons.lang3.time.o
    public final boolean a() {
        return false;
    }

    @Override // org.apache.commons.lang3.time.o
    public final boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i9) {
        int i10 = 0;
        while (true) {
            String str2 = this.f12451a;
            if (i10 >= str2.length()) {
                parsePosition.setIndex(parsePosition.getIndex() + str2.length());
                return true;
            }
            int index = parsePosition.getIndex() + i10;
            if (index == str.length()) {
                parsePosition.setErrorIndex(index);
                return false;
            }
            if (str2.charAt(i10) != str.charAt(index)) {
                parsePosition.setErrorIndex(index);
                return false;
            }
            i10++;
        }
    }

    public final String toString() {
        return androidx.view.e.p(new StringBuilder("CopyQuotedStrategy [formatField="), this.f12451a, "]");
    }
}
