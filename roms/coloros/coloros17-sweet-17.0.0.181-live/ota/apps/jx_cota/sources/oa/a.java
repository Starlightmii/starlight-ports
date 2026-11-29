package oa;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends na.a {
    @Override // na.a
    public final Random a() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        i.d(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
