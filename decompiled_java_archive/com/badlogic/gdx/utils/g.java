package com.badlogic.gdx.utils;

import androidx.media3.common.PlaybackException;
import com.applovin.shadow.okhttp3.internal.connection.RealConnection;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.nio.CharBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class g implements CharSequence, Appendable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f33632d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f33633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33635c;

    public g() {
        this(true, 16);
    }

    public static int x(int i10, int i11) {
        int i12 = i10 < 0 ? 2 : 1;
        while (true) {
            i10 /= i11;
            if (i10 == 0) {
                return i12;
            }
            i12++;
        }
    }

    public final void A(int i10) {
        int length = this.f33633a.length;
        int iMax = (length >> 1) + length + 2;
        if ((iMax ^ Integer.MIN_VALUE) < (i10 ^ Integer.MIN_VALUE)) {
            iMax = i10;
        }
        if ((Integer.MIN_VALUE ^ iMax) > -9) {
            if (i10 < 0) {
                throw new RuntimeException("Unable to allocate array size: " + (((long) i10) & 4294967295L));
            }
            iMax = Math.max(i10, 2147483639);
        }
        z(iMax);
    }

    public String B(int i10, int i11) {
        return new String(this.f33633a, i10, C(i10, i11) - i10);
    }

    public int C(int i10, int i11) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("start: " + i10);
        }
        if (i11 > this.f33634b) {
            throw new IndexOutOfBoundsException("end: " + i11 + ", size: " + this.f33634b);
        }
        if (i10 <= i11) {
            return i11;
        }
        throw new IndexOutOfBoundsException("start: " + i10 + ", end: " + i11);
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g append(char c10) {
        y(1);
        char[] cArr = this.f33633a;
        int i10 = this.f33634b;
        this.f33634b = i10 + 1;
        cArr[i10] = c10;
        return this;
    }

    public g b(int i10) {
        return c(i10, 0, '0');
    }

    public g c(int i10, int i11, char c10) {
        if (i10 == Integer.MIN_VALUE) {
            h("-2147483648");
            return this;
        }
        if (i10 < 0) {
            append('-');
            i10 = -i10;
        }
        if (i11 > 1) {
            for (int iX = i11 - x(i10, 10); iX > 0; iX--) {
                append(c10);
            }
        }
        if (i10 >= 10000) {
            if (i10 >= 1000000000) {
                append(f33632d[(int) ((((long) i10) % RealConnection.IDLE_CONNECTION_HEALTHY_NS) / C.NANOS_PER_SECOND)]);
            }
            if (i10 >= 100000000) {
                append(f33632d[(i10 % Http2Connection.DEGRADED_PONG_TIMEOUT_NS) / 100000000]);
            }
            if (i10 >= 10000000) {
                append(f33632d[(i10 % 100000000) / 10000000]);
            }
            if (i10 >= 1000000) {
                append(f33632d[(i10 % 10000000) / PlaybackException.CUSTOM_ERROR_CODE_BASE]);
            }
            if (i10 >= 100000) {
                append(f33632d[(i10 % PlaybackException.CUSTOM_ERROR_CODE_BASE) / DefaultOggSeeker.MATCH_BYTE_RANGE]);
            }
            append(f33632d[(i10 % DefaultOggSeeker.MATCH_BYTE_RANGE) / 10000]);
        }
        if (i10 >= 1000) {
            append(f33632d[(i10 % 10000) / 1000]);
        }
        if (i10 >= 100) {
            append(f33632d[(i10 % 1000) / 100]);
        }
        if (i10 >= 10) {
            append(f33632d[(i10 % 100) / 10]);
        }
        append(f33632d[i10 % 10]);
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f33633a[i10];
    }

    public g d(g gVar) {
        if (gVar == null) {
            q();
            return this;
        }
        e(gVar, 0, gVar.f33634b);
        return this;
    }

    public g e(g gVar, int i10, int i11) {
        if (gVar == null) {
            return q();
        }
        if (i10 < 0 || i11 < 0 || i10 > i11 || i11 > gVar.f33634b) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        if (i12 > 0) {
            y(i12);
            gVar.t(i10, i11, this.f33633a, this.f33634b);
            this.f33634b += i12;
        }
        return this;
    }

    public boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (!this.f33635c || obj == null || !(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!gVar.f33635c || (i10 = this.f33634b) != gVar.f33634b) {
            return false;
        }
        char[] cArr = this.f33633a;
        char[] cArr2 = gVar.f33633a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (cArr[i11] != cArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g append(CharSequence charSequence) {
        if (charSequence == null) {
            return q();
        }
        if (charSequence instanceof g) {
            return d((g) charSequence);
        }
        if (charSequence instanceof StringBuilder) {
            return l((StringBuilder) charSequence);
        }
        if (charSequence instanceof StringBuffer) {
            return j((StringBuffer) charSequence);
        }
        return charSequence instanceof CharBuffer ? n((CharBuffer) charSequence) : h(charSequence.toString());
    }

    @Override // java.lang.Appendable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public g append(CharSequence charSequence, int i10, int i11) {
        if (charSequence == null) {
            return q();
        }
        if (i10 < 0 || i11 < 0 || i10 > i11 || i11 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        return i(charSequence.toString(), i10, i11);
    }

    public g h(String str) {
        if (str == null) {
            q();
            return this;
        }
        int length = str.length();
        y(length);
        str.getChars(0, length, this.f33633a, this.f33634b);
        this.f33634b += length;
        return this;
    }

    public int hashCode() {
        if (!this.f33635c) {
            return super.hashCode();
        }
        char[] cArr = this.f33633a;
        int i10 = this.f33634b + 31;
        for (int i11 = 0; i11 < this.f33634b; i11++) {
            i10 = (i10 * 31) + cArr[i11];
        }
        return i10;
    }

    public g i(String str, int i10, int i11) {
        if (str == null) {
            return q();
        }
        if (i10 < 0 || i11 < 0 || i10 > i11 || i11 > str.length()) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        if (i12 > 0) {
            y(i12);
            str.getChars(i10, i11, this.f33633a, this.f33634b);
            this.f33634b += i12;
        }
        return this;
    }

    public boolean isEmpty() {
        return this.f33634b == 0;
    }

    public g j(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            q();
            return this;
        }
        k(stringBuffer, 0, stringBuffer.length());
        return this;
    }

    public g k(StringBuffer stringBuffer, int i10, int i11) {
        if (stringBuffer == null) {
            return q();
        }
        if (i10 < 0 || i11 < 0 || i10 > i11 || i11 > stringBuffer.length()) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        if (i12 > 0) {
            y(i12);
            stringBuffer.getChars(i10, i11, this.f33633a, this.f33634b);
            this.f33634b += i12;
        }
        return this;
    }

    public g l(StringBuilder sb) {
        if (sb == null) {
            q();
            return this;
        }
        m(sb, 0, sb.length());
        return this;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f33634b;
    }

    public g m(StringBuilder sb, int i10, int i11) {
        if (sb == null) {
            return q();
        }
        if (i10 < 0 || i11 < 0 || i10 > i11 || i11 > sb.length()) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        if (i12 > 0) {
            y(i12);
            sb.getChars(i10, i11, this.f33633a, this.f33634b);
            this.f33634b += i12;
        }
        return this;
    }

    public g n(CharBuffer charBuffer) {
        if (charBuffer == null) {
            q();
            return this;
        }
        o(charBuffer, 0, charBuffer.length());
        return this;
    }

    public g o(CharBuffer charBuffer, int i10, int i11) {
        if (charBuffer == null) {
            return q();
        }
        if (!charBuffer.hasArray()) {
            i(charBuffer.toString(), i10, i11);
            return this;
        }
        int iRemaining = charBuffer.remaining();
        if (i10 < 0 || i11 < 0 || i10 > i11 || i11 > iRemaining) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = i11 - i10;
        y(i12);
        System.arraycopy(charBuffer.array(), charBuffer.arrayOffset() + charBuffer.position() + i10, this.f33633a, this.f33634b, i12);
        this.f33634b += i12;
        return this;
    }

    public g p(char[] cArr, int i10, int i11) {
        if (cArr == null) {
            return q();
        }
        if (i10 < 0 || i10 > cArr.length) {
            throw new IndexOutOfBoundsException("Invalid start: " + i10);
        }
        if (i11 < 0 || i10 + i11 > cArr.length) {
            throw new IndexOutOfBoundsException("Invalid length: " + i11);
        }
        if (i11 > 0) {
            y(i11);
            System.arraycopy(cArr, i10, this.f33633a, this.f33634b, i11);
            this.f33634b += i11;
        }
        return this;
    }

    public g q() {
        y(4);
        int i10 = this.f33634b;
        char[] cArr = this.f33633a;
        cArr[i10] = 'n';
        cArr[i10 + 1] = 'u';
        cArr[i10 + 2] = 'l';
        cArr[i10 + 3] = 'l';
        this.f33634b = i10 + 4;
        return this;
    }

    public void r() {
        this.f33634b = 0;
    }

    public char[] s(int i10) {
        if (i10 >= 0) {
            int i11 = this.f33634b + i10;
            if (i11 - this.f33633a.length > 0) {
                A(i11);
            }
            return this.f33633a;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i10);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        C(i10, i11);
        return B(i10, i11);
    }

    public void t(int i10, int i11, char[] cArr, int i12) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("start: " + i10);
        }
        if (i11 >= 0 && i11 <= this.f33634b) {
            if (i10 > i11) {
                throw new IndexOutOfBoundsException("end < start");
            }
            System.arraycopy(this.f33633a, i10, cArr, i12, i11 - i10);
        } else {
            throw new IndexOutOfBoundsException("end: " + i11 + ", size: " + this.f33634b);
        }
    }

    @Override // java.lang.CharSequence
    public String toString() {
        int i10 = this.f33634b;
        return i10 == 0 ? "" : new String(this.f33633a, 0, i10);
    }

    public int u(char c10, int i10) {
        int iMax = Math.max(0, i10);
        int i11 = this.f33634b;
        if (iMax >= i11) {
            return -1;
        }
        char[] cArr = this.f33633a;
        while (iMax < i11) {
            if (cArr[iMax] == c10) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    public int v(String str) {
        return w(str, 0);
    }

    public int w(String str, int i10) {
        if (str == null) {
            throw new IllegalArgumentException("str cannot be null.");
        }
        int iMax = Math.max(0, i10);
        if (iMax >= this.f33634b) {
            return -1;
        }
        int length = str.length();
        if (length == 1) {
            return u(str.charAt(0), iMax);
        }
        if (length == 0) {
            return iMax;
        }
        int i11 = this.f33634b;
        if (length > i11) {
            return -1;
        }
        char[] cArr = this.f33633a;
        int i12 = (i11 - length) + 1;
        while (iMax < i12) {
            boolean z10 = true;
            for (int i13 = 0; i13 < length && z10; i13++) {
                z10 = str.charAt(i13) == cArr[iMax + i13];
            }
            if (z10) {
                return iMax;
            }
            iMax++;
        }
        return -1;
    }

    public final void y(int i10) {
        int i11 = this.f33634b + i10;
        if (i11 - this.f33633a.length > 0) {
            A(i11);
        }
    }

    public char[] z(int i10) {
        char[] cArrCopyOf = Arrays.copyOf(this.f33633a, i10);
        this.f33633a = cArrCopyOf;
        return cArrCopyOf;
    }

    public g(boolean z10, int i10) {
        this.f33635c = z10;
        this.f33633a = new char[i10];
    }
}
