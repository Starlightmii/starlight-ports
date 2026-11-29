package com.google.android.gms.internal.amapi;

import com.google.common.base.VerifyException;
import com.google.common.base.y;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.a3;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbcs {
    static final BitSet zza = BitSet.valueOf(new long[]{287948901175001088L});
    static final BitSet zzb = BitSet.valueOf(new long[]{0, 576460743847706622L});
    static final BitSet zzc = BitSet.valueOf(new long[]{288063250384289792L, 576460743847706622L});
    static final BitSet zzd = BitSet.valueOf(new long[]{288054454291267584L, 5188146764422578174L});
    static final BitSet zze;
    static final BitSet zzf;
    static final BitSet zzg;
    static final BitSet zzh;
    static final BitSet zzi;
    static final BitSet zzj;
    public static final /* synthetic */ int zzk = 0;
    private static final char[] zzl;
    private final String zzm;

    @Nullable
    private final String zzn;

    @Nullable
    private final String zzo;

    @Nullable
    private final String zzp;
    private final String zzq;

    @Nullable
    private final String zzr;

    @Nullable
    private final String zzs;

    static {
        BitSet.valueOf(new long[]{-8935000888854970368L, 671088641});
        BitSet.valueOf(new long[]{2882338748320710656L});
        BitSet.valueOf(new long[]{-6052662140534259712L, 671088641});
        zze = BitSet.valueOf(new long[]{3170393202611978240L, 5188146764422578174L});
        zzf = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578174L});
        zzg = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578175L});
        zzh = BitSet.valueOf(new long[]{3458764316252045312L, 5188146764422578175L});
        BitSet bitSetValueOf = BitSet.valueOf(new long[]{-5764607720602730496L, 5188146764422578175L});
        zzi = bitSetValueOf;
        zzj = bitSetValueOf;
        zzl = "0123456789ABCDEF".toCharArray();
    }

    public /* synthetic */ zzbcs(zzbcq zzbcqVar, zzbcr zzbcrVar) {
        String str = zzbcqVar.zza;
        y.l(str, "scheme");
        this.zzm = str;
        this.zzn = zzbcqVar.zze;
        this.zzo = zzbcqVar.zzf;
        this.zzp = zzbcqVar.zzg;
        String str2 = zzbcqVar.zzb;
        this.zzq = str2;
        this.zzr = zzbcqVar.zzc;
        this.zzs = zzbcqVar.zzd;
        if (!zzn()) {
            if (str2.startsWith("//")) {
                throw new IllegalArgumentException("No authority -- Path cannot start with '//'");
            }
        } else if (!str2.isEmpty() && !str2.startsWith("/")) {
            throw new IllegalArgumentException("Has authority -- Non-empty path must start with '/'");
        }
    }

    public static zzbcq zza() {
        return new zzbcq(null);
    }

    public static zzbcs zzb(String str) {
        zzbcq zzbcqVar = new zzbcq(null);
        int length = str.length();
        int i9 = 0;
        while (true) {
            if (i9 < length) {
                char cCharAt = str.charAt(i9);
                if (cCharAt == ':') {
                    break;
                }
                if (cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
                    i9++;
                }
            }
            i9 = -1;
            break;
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("Missing required scheme.");
        }
        zzbcqVar.zzh(str.substring(0, i9));
        int i10 = i9 + 1;
        int i11 = i9 + 2;
        if (i11 < length && str.charAt(i10) == '/' && str.charAt(i11) == '/') {
            int i12 = i9 + 3;
            i10 = i12;
            while (i10 < length) {
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                    break;
                }
                i10++;
            }
            zzbcqVar.zzc(str.substring(i12, i10));
        }
        int i13 = i10;
        while (i13 < length) {
            char cCharAt3 = str.charAt(i13);
            if (cCharAt3 == '?' || cCharAt3 == '#') {
                break;
            }
            i13++;
        }
        zzbcqVar.zzf(str.substring(i10, i13));
        if (i13 < length && str.charAt(i13) == '?') {
            int i14 = i13 + 1;
            int i15 = i14;
            while (i15 < length && str.charAt(i15) != '#') {
                i15++;
            }
            zzbcqVar.zzg(str.substring(i14, i15));
            i13 = i15;
        }
        if (i13 < length && str.charAt(i13) == '#') {
            zzbcqVar.zzd(str.substring(i13 + 1));
        }
        return zzbcqVar.zzk();
    }

    @Nullable
    private static String zzi(@Nullable String str) {
        if (str == null || str.indexOf(37) == -1) {
            return str;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        zzm(str, "input", null, byteBufferAllocate);
        byteBufferAllocate.flip();
        try {
            CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            return charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(byteBufferAllocate).toString();
        } catch (CharacterCodingException e3) {
            throw new VerifyException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String zzj(String str, BitSet bitSet) {
        if (str == null) {
            return null;
        }
        CharsetEncoder charsetEncoderNewEncoder = StandardCharsets.UTF_8.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        try {
            ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str));
            StringBuilder sb2 = new StringBuilder();
            while (byteBufferEncode.hasRemaining()) {
                byte b4 = byteBufferEncode.get();
                int i9 = b4 & 255;
                if (bitSet.get(i9)) {
                    sb2.append((char) i9);
                } else {
                    sb2.append('%');
                    char[] cArr = zzl;
                    sb2.append(cArr[(b4 & 240) >> 4]);
                    sb2.append(cArr[b4 & 15]);
                }
            }
            return sb2.toString();
        } catch (MalformedInputException e3) {
            throw new IllegalArgumentException("Malformed input", e3);
        } catch (CharacterCodingException e10) {
            throw new VerifyException(e10);
        }
    }

    private final void zzk(StringBuilder sb2) {
        String str = this.zzn;
        if (str != null) {
            sb2.append(str);
            sb2.append('@');
        }
        String str2 = this.zzo;
        if (str2 != null) {
            sb2.append(str2);
        }
        String str3 = this.zzp;
        if (str3 != null) {
            sb2.append(':');
            sb2.append(str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzl(String str, a3 a3Var) {
        String strSubstring;
        int length;
        int iStartsWith = str.startsWith("/");
        while (iStartsWith < str.length()) {
            int iIndexOf = str.indexOf(47, iStartsWith);
            if (iIndexOf >= 0) {
                strSubstring = str.substring(iStartsWith, iIndexOf);
                length = iIndexOf + 1;
            } else {
                strSubstring = str.substring(iStartsWith);
                length = str.length();
            }
            if (a3Var != null) {
                a3Var.d(zzi(strSubstring));
            } else {
                zzm(strSubstring, "path segment", zzg, null);
            }
            iStartsWith = length;
        }
        if (!str.endsWith("/") || a3Var == null) {
            return;
        }
        a3Var.d("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzm(CharSequence charSequence, String str, BitSet bitSet, ByteBuffer byteBuffer) {
        int i9 = 0;
        while (i9 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt == '%') {
                int i10 = i9 + 2;
                if (i10 >= charSequence.length()) {
                    throw new IllegalArgumentException("Invalid percent-encoding at index " + i9 + " of " + str + ": " + String.valueOf(charSequence));
                }
                int iDigit = Character.digit(charSequence.charAt(i9 + 1), 16);
                int iDigit2 = Character.digit(charSequence.charAt(i10), 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    throw new IllegalArgumentException("Invalid hex digit in " + str + " at index " + i9 + " of: " + String.valueOf(charSequence));
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) ((iDigit << 4) | iDigit2));
                }
                i9 = i10;
            } else {
                if (bitSet != null && !bitSet.get(cCharAt)) {
                    throw new IllegalArgumentException("Invalid character in " + str + " at index " + i9);
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) cCharAt);
                }
            }
            i9++;
        }
    }

    private final boolean zzn() {
        return this.zzo != null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbcs)) {
            return false;
        }
        zzbcs zzbcsVar = (zzbcs) obj;
        return Objects.equals(this.zzm, zzbcsVar.zzm) && Objects.equals(this.zzn, zzbcsVar.zzn) && Objects.equals(this.zzo, zzbcsVar.zzo) && Objects.equals(this.zzp, zzbcsVar.zzp) && Objects.equals(this.zzq, zzbcsVar.zzq) && Objects.equals(this.zzr, zzbcsVar.zzr) && Objects.equals(this.zzs, zzbcsVar.zzs);
    }

    public final int hashCode() {
        return Objects.hash(this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, this.zzr, this.zzs);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.zzm);
        sb2.append(':');
        if (zzn()) {
            sb2.append("//");
            zzk(sb2);
        }
        sb2.append(this.zzq);
        String str = this.zzr;
        if (str != null) {
            sb2.append('?');
            sb2.append(str);
        }
        String str2 = this.zzs;
        if (str2 != null) {
            sb2.append('#');
            sb2.append(str2);
        }
        return sb2.toString();
    }

    @Nullable
    public final String zzd() {
        String string;
        if (zzn()) {
            StringBuilder sb2 = new StringBuilder();
            zzk(sb2);
            string = sb2.toString();
        } else {
            string = null;
        }
        return zzi(string);
    }

    public final String zze() {
        return this.zzm;
    }

    public final List zzf() {
        String str = this.zzq;
        a3 a3VarBuilder = ImmutableList.builder();
        zzl(str, a3VarBuilder);
        return a3VarBuilder.b();
    }
}
