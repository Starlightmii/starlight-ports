package com.google.android.gms.auth.api.signin;

import a4.a;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractSafeParcelable implements b, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4999b;
    public final Account c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f5004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f5005j;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        Scope scope4 = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(scope4) && hashSet.contains(scope3)) {
            hashSet.remove(scope3);
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(scope4) && hashSet2.contains(scope3)) {
            hashSet2.remove(scope3);
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new a(10);
    }

    public GoogleSignInOptions(int i9, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, HashMap map, String str3) {
        this.f4998a = i9;
        this.f4999b = arrayList;
        this.c = account;
        this.d = z10;
        this.f5000e = z11;
        this.f5001f = z12;
        this.f5002g = str;
        this.f5003h = str2;
        this.f5004i = new ArrayList(map.values());
        this.f5005j = str3;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f A[Catch: ClassCastException -> 0x007b, TryCatch #0 {ClassCastException -> 0x007b, blocks: (B:5:0x0008, B:7:0x0018, B:10:0x0021, B:12:0x0030, B:15:0x003c, B:21:0x0049, B:23:0x004f, B:29:0x005d, B:31:0x0063, B:33:0x0069, B:35:0x006f, B:26:0x0056, B:19:0x0043), top: B:41:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[Catch: ClassCastException -> 0x007b, TryCatch #0 {ClassCastException -> 0x007b, blocks: (B:5:0x0008, B:7:0x0018, B:10:0x0021, B:12:0x0030, B:15:0x003c, B:21:0x0049, B:23:0x004f, B:29:0x005d, B:31:0x0063, B:33:0x0069, B:35:0x006f, B:26:0x0056, B:19:0x0043), top: B:41:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d A[Catch: ClassCastException -> 0x007b, TryCatch #0 {ClassCastException -> 0x007b, blocks: (B:5:0x0008, B:7:0x0018, B:10:0x0021, B:12:0x0030, B:15:0x003c, B:21:0x0049, B:23:0x004f, B:29:0x005d, B:31:0x0063, B:33:0x0069, B:35:0x006f, B:26:0x0056, B:19:0x0043), top: B:41:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[Catch: ClassCastException -> 0x007b, TryCatch #0 {ClassCastException -> 0x007b, blocks: (B:5:0x0008, B:7:0x0018, B:10:0x0021, B:12:0x0030, B:15:0x003c, B:21:0x0049, B:23:0x004f, B:29:0x005d, B:31:0x0063, B:33:0x0069, B:35:0x006f, B:26:0x0056, B:19:0x0043), top: B:41:0x0008 }] */
    public final boolean equals(Object obj) {
        String str = this.f5002g;
        ArrayList arrayList = this.f4999b;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList2 = googleSignInOptions.f4999b;
            String str2 = googleSignInOptions.f5002g;
            Account account = googleSignInOptions.c;
            if (this.f5004i.isEmpty() && googleSignInOptions.f5004i.isEmpty() && arrayList.size() == new ArrayList(arrayList2).size() && arrayList.containsAll(new ArrayList(arrayList2))) {
                Account account2 = this.c;
                if (account2 == null) {
                    if (account == null) {
                        if (TextUtils.isEmpty(str)) {
                            if (TextUtils.isEmpty(str2)) {
                                if (this.f5001f != googleSignInOptions.f5001f && this.d == googleSignInOptions.d && this.f5000e == googleSignInOptions.f5000e && TextUtils.equals(this.f5005j, googleSignInOptions.f5005j)) {
                                    return true;
                                }
                            }
                        } else if (!str.equals(str2)) {
                            if (this.f5001f != googleSignInOptions.f5001f) {
                            }
                        }
                    }
                } else if (account2.equals(account)) {
                    if (TextUtils.isEmpty(str)) {
                        if (TextUtils.isEmpty(str2)) {
                            if (this.f5001f != googleSignInOptions.f5001f) {
                            }
                        }
                    } else if (!str.equals(str2)) {
                        if (this.f5001f != googleSignInOptions.f5001f) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4999b;
        int size = arrayList2.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(((Scope) arrayList2.get(i9)).f5028b);
        }
        Collections.sort(arrayList);
        int iHashCode = arrayList.hashCode() + (1 * 31);
        Account account = this.c;
        int iHashCode2 = (iHashCode * 31) + (account == null ? 0 : account.hashCode());
        String str = this.f5002g;
        int iHashCode3 = (((((((iHashCode2 * 31) + (str == null ? 0 : str.hashCode())) * 31) + (this.f5001f ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f5000e ? 1 : 0);
        String str2 = this.f5005j;
        return (iHashCode3 * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4998a);
        s4.a.g0(parcel, 2, new ArrayList(this.f4999b), false);
        s4.a.c0(parcel, 3, this.c, i9, false);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5000e ? 1 : 0);
        s4.a.h0(parcel, 6, 4);
        parcel.writeInt(this.f5001f ? 1 : 0);
        s4.a.d0(parcel, 7, this.f5002g, false);
        s4.a.d0(parcel, 8, this.f5003h, false);
        s4.a.g0(parcel, 9, this.f5004i, false);
        s4.a.d0(parcel, 10, this.f5005j, false);
        s4.a.j0(parcel, iI0);
    }
}
