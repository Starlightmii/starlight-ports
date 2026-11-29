package com.oplus.systemui.plugins.r8;

import android.os.Looper;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0512re {
    public AtomicReference a;
    public final boolean b;
    public C0592ua c;
    public Lifecycle$State d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final kotlinx.coroutines.flow.p j;

    public C0512re(InterfaceC0457pe provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = new AtomicReference(null);
        this.b = true;
        this.c = new C0592ua();
        Lifecycle$State lifecycle$State = Lifecycle$State.c;
        this.d = lifecycle$State;
        this.i = new ArrayList();
        this.e = new WeakReference(provider);
        this.j = AbstractC0423o8.a(lifecycle$State);
    }

    public final void a(InterfaceC0429oe object) {
        InterfaceC0401ne c0674x8;
        Object obj;
        InterfaceC0457pe interfaceC0457pe;
        Lifecycle$Event lifecycle$Event;
        ArrayList arrayList = this.i;
        Intrinsics.checkNotNullParameter(object, "observer");
        c("addObserver");
        Lifecycle$State lifecycle$State = this.d;
        Lifecycle$State initialState = Lifecycle$State.b;
        if (lifecycle$State != initialState) {
            initialState = Lifecycle$State.c;
        }
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        C0485qe c0485qe = new C0485qe();
        Intrinsics.checkNotNull(object);
        HashMap map = AbstractC0540se.a;
        Intrinsics.checkNotNullParameter(object, "object");
        boolean z = object instanceof InterfaceC0401ne;
        boolean z2 = object instanceof C0703y9;
        if (z && z2) {
            c0674x8 = new C0674x8((C0703y9) object, (InterfaceC0401ne) object);
        } else if (z2) {
            c0674x8 = new C0674x8((C0703y9) object, null);
        } else if (z) {
            c0674x8 = (InterfaceC0401ne) object;
        } else {
            Class<?> cls = object.getClass();
            if (AbstractC0540se.c(cls) == 2) {
                Object obj2 = AbstractC0540se.b.get(cls);
                Intrinsics.checkNotNull(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC0540se.a((Constructor) list.get(0), object);
                    Intrinsics.checkNotNullParameter(null, "generatedAdapter");
                    c0674x8 = new C0075bm();
                } else {
                    int size = list.size();
                    Ab[] abArr = new Ab[size];
                    for (int i = 0; i < size; i++) {
                        AbstractC0540se.a((Constructor) list.get(i), object);
                        abArr[i] = null;
                    }
                    c0674x8 = new X6(abArr);
                }
            } else {
                c0674x8 = new C0674x8(object);
            }
        }
        c0485qe.b = c0674x8;
        c0485qe.a = initialState;
        C0592ua c0592ua = this.c;
        C0295jk c0295jkA = c0592ua.a(object);
        if (c0295jkA != null) {
            obj = c0295jkA.c;
        } else {
            HashMap map2 = c0592ua.f;
            C0295jk c0295jk = new C0295jk(object, c0485qe);
            c0592ua.e++;
            C0295jk c0295jk2 = c0592ua.c;
            if (c0295jk2 == null) {
                c0592ua.b = c0295jk;
                c0592ua.c = c0295jk;
            } else {
                c0295jk2.d = c0295jk;
                c0295jk.e = c0295jk2;
                c0592ua.c = c0295jk;
            }
            map2.put(object, c0295jk);
            obj = null;
        }
        if (((C0485qe) obj) == null && (interfaceC0457pe = (InterfaceC0457pe) this.e.get()) != null) {
            boolean z3 = this.f != 0 || this.g;
            Lifecycle$State lifecycle$StateB = b(object);
            this.f++;
            while (c0485qe.a.compareTo(lifecycle$StateB) < 0 && this.c.f.containsKey(object)) {
                arrayList.add(c0485qe.a);
                C0262ie c0262ie = Lifecycle$Event.Companion;
                Lifecycle$State state = c0485qe.a;
                c0262ie.getClass();
                Intrinsics.checkNotNullParameter(state, "state");
                int iOrdinal = state.ordinal();
                if (iOrdinal == 1) {
                    lifecycle$Event = Lifecycle$Event.ON_CREATE;
                } else if (iOrdinal != 2) {
                    lifecycle$Event = iOrdinal != 3 ? null : Lifecycle$Event.ON_RESUME;
                } else {
                    lifecycle$Event = Lifecycle$Event.ON_START;
                }
                if (lifecycle$Event == null) {
                    throw new IllegalStateException("no event up from " + c0485qe.a);
                }
                c0485qe.a(interfaceC0457pe, lifecycle$Event);
                arrayList.remove(arrayList.size() - 1);
                lifecycle$StateB = b(object);
            }
            if (!z3) {
                f();
            }
            this.f--;
        }
    }

    public final Lifecycle$State b(InterfaceC0429oe interfaceC0429oe) {
        HashMap map = this.c.f;
        C0295jk c0295jk = map.containsKey(interfaceC0429oe) ? ((C0295jk) map.get(interfaceC0429oe)).e : null;
        Lifecycle$State state1 = c0295jk != null ? ((C0485qe) c0295jk.c).a : null;
        ArrayList arrayList = this.i;
        Lifecycle$State lifecycle$State = arrayList.isEmpty() ? null : (Lifecycle$State) arrayList.get(arrayList.size() - 1);
        Lifecycle$State state2 = this.d;
        Intrinsics.checkNotNullParameter(state2, "state1");
        if (state1 == null || state1.compareTo(state2) >= 0) {
            state1 = state2;
        }
        Intrinsics.checkNotNullParameter(state1, "state1");
        return (lifecycle$State == null || lifecycle$State.compareTo(state1) >= 0) ? state1 : lifecycle$State;
    }

    public final void c(String str) {
        if (this.b) {
            C0417o2.L().d.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(com.heytap.log.a.C("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(Lifecycle$Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        c("handleLifecycleEvent");
        e(event.a());
    }

    public final void e(Lifecycle$State lifecycle$State) {
        Lifecycle$State lifecycle$State2 = this.d;
        if (lifecycle$State2 == lifecycle$State) {
            return;
        }
        Lifecycle$State lifecycle$State3 = Lifecycle$State.c;
        Lifecycle$State lifecycle$State4 = Lifecycle$State.b;
        if (lifecycle$State2 == lifecycle$State3 && lifecycle$State == lifecycle$State4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + lifecycle$State + ", but was " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = lifecycle$State;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        f();
        this.g = false;
        if (this.d == lifecycle$State4) {
            this.c = new C0592ua();
        }
    }

    public final void f() {
        Lifecycle$Event lifecycle$Event;
        Lifecycle$Event lifecycle$Event2;
        InterfaceC0457pe interfaceC0457pe = (InterfaceC0457pe) this.e.get();
        if (interfaceC0457pe == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C0592ua c0592ua = this.c;
            if (c0592ua.e != 0) {
                C0295jk c0295jk = c0592ua.b;
                Intrinsics.checkNotNull(c0295jk);
                Lifecycle$State lifecycle$State = ((C0485qe) c0295jk.c).a;
                C0295jk c0295jk2 = this.c.c;
                Intrinsics.checkNotNull(c0295jk2);
                Lifecycle$State lifecycle$State2 = ((C0485qe) c0295jk2.c).a;
                if (lifecycle$State == lifecycle$State2 && this.d == lifecycle$State2) {
                    break;
                }
                this.h = false;
                Lifecycle$State lifecycle$State3 = this.d;
                C0295jk c0295jk3 = this.c.b;
                Intrinsics.checkNotNull(c0295jk3);
                if (lifecycle$State3.compareTo(((C0485qe) c0295jk3.c).a) < 0) {
                    C0592ua c0592ua2 = this.c;
                    C0267ik c0267ik = new C0267ik(c0592ua2.c, c0592ua2.b, 1);
                    c0592ua2.d.put(c0267ik, Boolean.FALSE);
                    Intrinsics.checkNotNullExpressionValue(c0267ik, "observerMap.descendingIterator()");
                    while (c0267ik.hasNext() && !this.h) {
                        Map.Entry entry = (Map.Entry) c0267ik.next();
                        Intrinsics.checkNotNullExpressionValue(entry, "next()");
                        InterfaceC0429oe interfaceC0429oe = (InterfaceC0429oe) entry.getKey();
                        C0485qe c0485qe = (C0485qe) entry.getValue();
                        while (c0485qe.a.compareTo(this.d) > 0 && !this.h && this.c.f.containsKey(interfaceC0429oe)) {
                            C0262ie c0262ie = Lifecycle$Event.Companion;
                            Lifecycle$State state = c0485qe.a;
                            c0262ie.getClass();
                            Intrinsics.checkNotNullParameter(state, "state");
                            int iOrdinal = state.ordinal();
                            if (iOrdinal == 2) {
                                lifecycle$Event2 = Lifecycle$Event.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                lifecycle$Event2 = iOrdinal != 4 ? null : Lifecycle$Event.ON_PAUSE;
                            } else {
                                lifecycle$Event2 = Lifecycle$Event.ON_STOP;
                            }
                            if (lifecycle$Event2 == null) {
                                throw new IllegalStateException("no event down from " + c0485qe.a);
                            }
                            this.i.add(lifecycle$Event2.a());
                            c0485qe.a(interfaceC0457pe, lifecycle$Event2);
                            ArrayList arrayList = this.i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                C0295jk c0295jk4 = this.c.c;
                if (!this.h && c0295jk4 != null && this.d.compareTo(((C0485qe) c0295jk4.c).a) > 0) {
                    C0592ua c0592ua3 = this.c;
                    c0592ua3.getClass();
                    C0323kk c0323kk = new C0323kk(c0592ua3);
                    c0592ua3.d.put(c0323kk, Boolean.FALSE);
                    Intrinsics.checkNotNullExpressionValue(c0323kk, "observerMap.iteratorWithAdditions()");
                    while (c0323kk.hasNext() && !this.h) {
                        Map.Entry entry2 = (Map.Entry) c0323kk.next();
                        InterfaceC0429oe interfaceC0429oe2 = (InterfaceC0429oe) entry2.getKey();
                        C0485qe c0485qe2 = (C0485qe) entry2.getValue();
                        while (c0485qe2.a.compareTo(this.d) < 0 && !this.h && this.c.f.containsKey(interfaceC0429oe2)) {
                            this.i.add(c0485qe2.a);
                            C0262ie c0262ie2 = Lifecycle$Event.Companion;
                            Lifecycle$State state2 = c0485qe2.a;
                            c0262ie2.getClass();
                            Intrinsics.checkNotNullParameter(state2, "state");
                            int iOrdinal2 = state2.ordinal();
                            if (iOrdinal2 == 1) {
                                lifecycle$Event = Lifecycle$Event.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                lifecycle$Event = iOrdinal2 != 3 ? null : Lifecycle$Event.ON_RESUME;
                            } else {
                                lifecycle$Event = Lifecycle$Event.ON_START;
                            }
                            if (lifecycle$Event == null) {
                                throw new IllegalStateException("no event up from " + c0485qe2.a);
                            }
                            c0485qe2.a(interfaceC0457pe, lifecycle$Event);
                            ArrayList arrayList2 = this.i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.h = false;
        this.j.g(this.d);
    }
}
