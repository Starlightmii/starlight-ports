package org.apache.commons.lang3.time;

import java.text.ParsePosition;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12453a;

    public m(int i9) {
        this.f12453a = i9;
    }

    @Override // org.apache.commons.lang3.time.o
    public final boolean a() {
        return true;
    }

    @Override // org.apache.commons.lang3.time.o
    public final boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i9) {
        int index = parsePosition.getIndex();
        int length = str.length();
        if (i9 == 0) {
            while (index < length && Character.isWhitespace(str.charAt(index))) {
                index++;
            }
            parsePosition.setIndex(index);
        } else {
            int i10 = i9 + index;
            if (length > i10) {
                length = i10;
            }
        }
        while (index < length && Character.isDigit(str.charAt(index))) {
            index++;
        }
        if (parsePosition.getIndex() == index) {
            parsePosition.setErrorIndex(index);
            return false;
        }
        int i11 = Integer.parseInt(str.substring(parsePosition.getIndex(), index));
        parsePosition.setIndex(index);
        calendar.set(this.f12453a, c(fastDateParser, i11));
        return true;
    }

    public int c(FastDateParser fastDateParser, int i9) {
        return i9;
    }

    public final String toString() {
        return dc.a.h(new StringBuilder("NumberStrategy [field="), this.f12453a, "]");
    }
}
