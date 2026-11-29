package com.cos.sweetextras;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public boolean a;
    public String b;
    public String c;
    public ArrayList d;
    public String e;
    public Date f;
    public boolean g;
    public boolean h;
    public boolean i;
    public ArrayList j;
    public ArrayList k;
    public String l;

    public final String a() {
        if (this.f == null) {
            return "Unknown";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        long time = (this.f.getTime() - System.currentTimeMillis()) / 86400000;
        if (time < 0) {
            return simpleDateFormat.format(this.f) + " (Expired " + (-time) + "d ago)";
        }
        return simpleDateFormat.format(this.f) + " (" + time + "d left)";
    }
}
