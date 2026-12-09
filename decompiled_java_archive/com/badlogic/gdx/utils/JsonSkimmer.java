package com.badlogic.gdx.utils;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class JsonSkimmer {
    static final int json_en_array = 20;
    static final int json_en_main = 1;
    static final int json_en_object = 4;
    static final int json_error = 0;
    static final int json_first_final = 31;
    static final int json_start = 1;
    protected final g buffer;
    final JsonToken nameString;
    int[] stack = new int[8];
    protected boolean stop;
    final JsonToken value;
    private static final byte[] _json_actions = init__json_actions_0();
    private static final short[] _json_key_offsets = init__json_key_offsets_0();
    private static final char[] _json_trans_keys = init__json_trans_keys_0();
    private static final byte[] _json_single_lengths = init__json_single_lengths_0();
    private static final byte[] _json_range_lengths = init__json_range_lengths_0();
    private static final short[] _json_index_offsets = init__json_index_offsets_0();
    private static final byte[] _json_indicies = init__json_indicies_0();
    private static final byte[] _json_trans_targs = init__json_trans_targs_0();
    private static final byte[] _json_trans_actions = init__json_trans_actions_0();
    private static final byte[] _json_eof_actions = init__json_eof_actions_0();

    public static class JsonToken {
        final g buffer;
        public char[] chars;
        public int length;
        public int start;
        public TokenType type = TokenType.other;
        public boolean unescape;

        public enum TokenType {
            nullValue,
            trueValue,
            falseValue,
            other
        }

        public JsonToken(g gVar) {
            this.buffer = gVar;
        }

        private boolean equals(String str) {
            int i10 = this.length;
            char[] cArr = this.chars;
            int i11 = this.start;
            for (int i12 = 0; i12 < i10; i12++) {
                if (cArr[i11] != str.charAt(i12)) {
                    return false;
                }
                i11++;
            }
            return true;
        }

        private String unescape() {
            char[] cArr = this.chars;
            g gVar = this.buffer;
            gVar.f33634b = 0;
            gVar.s(this.length + 16);
            int i10 = this.start;
            int i11 = this.length + i10;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char c10 = cArr[i10];
                if (c10 != '\\') {
                    this.buffer.append(c10);
                    i10 = i12;
                } else {
                    if (i12 == i11) {
                        throw new SerializationException("Illegal escape sequence: \\");
                    }
                    int i13 = i10 + 2;
                    char c11 = cArr[i12];
                    if (c11 != '\"' && c11 != '/' && c11 != '\\') {
                        if (c11 == 'b') {
                            c11 = '\b';
                        } else if (c11 == 'f') {
                            c11 = '\f';
                        } else if (c11 == 'n') {
                            c11 = '\n';
                        } else if (c11 == 'r') {
                            c11 = '\r';
                        } else if (c11 == 't') {
                            c11 = '\t';
                        } else {
                            if (c11 != 'u') {
                                throw new SerializationException("Illegal escaped character: \\" + c11);
                            }
                            if (i10 + 6 > i11) {
                                throw new SerializationException("Illegal escape sequence: \\u");
                            }
                            g gVar2 = this.buffer;
                            int i14 = gVar2.f33634b;
                            int i15 = i10 + 5;
                            int iDigit = (Character.digit(cArr[i13], 16) << 12) | (Character.digit(cArr[i10 + 3], 16) << 8) | (Character.digit(cArr[i10 + 4], 16) << 4);
                            i10 += 6;
                            int iDigit2 = iDigit | Character.digit(cArr[i15], 16);
                            g gVar3 = this.buffer;
                            gVar2.f33634b = i14 + Character.toChars(iDigit2, gVar3.f33633a, gVar3.f33634b);
                        }
                    }
                    this.buffer.append(c11);
                    i10 = i13;
                }
            }
            return this.buffer.toString();
        }

        public boolean equalsString(String str) {
            if (str == null) {
                return false;
            }
            if (this.unescape) {
                return toString().equals(str);
            }
            int i10 = this.length;
            if (str.length() != i10) {
                return false;
            }
            char[] cArr = this.chars;
            int i11 = this.start;
            for (int i12 = 0; i12 < i10; i12++) {
                if (cArr[i11] != str.charAt(i12)) {
                    return false;
                }
                i11++;
            }
            return true;
        }

        public String toString() {
            if (this.type == TokenType.nullValue) {
                return "null";
            }
            return this.unescape ? unescape() : new String(this.chars, this.start, this.length);
        }

        public JsonValue value() {
            int i10 = a.f33572a[this.type.ordinal()];
            if (i10 == 1) {
                return new JsonValue(JsonValue.ValueType.nullValue);
            }
            if (i10 != 2) {
                return i10 != 3 ? new JsonValue(toString()) : new JsonValue(false);
            }
            return new JsonValue(true);
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33572a;

        static {
            int[] iArr = new int[JsonToken.TokenType.values().length];
            f33572a = iArr;
            try {
                iArr[JsonToken.TokenType.nullValue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33572a[JsonToken.TokenType.trueValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33572a[JsonToken.TokenType.falseValue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public JsonSkimmer() {
        g gVar = new g();
        this.buffer = gVar;
        this.nameString = new JsonToken(gVar);
        this.value = new JsonToken(gVar);
    }

    private static byte[] init__json_actions_0() {
        return new byte[]{0, 1, 0, 1, 1, 1, 2, 1, 3, 1, 4, 1, 6, 1, 7, 1, 9, 1, 10, 2, 8, 5, 2, 8, 7, 2, 10, 1, 2, 10, 3};
    }

    private static byte[] init__json_eof_actions_0() {
        return new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 17, 0, 0, 0};
    }

    private static short[] init__json_index_offsets_0() {
        return new short[]{0, 0, 11, 14, 17, 26, 32, 38, 41, 52, 60, 68, 77, 86, 89, 92, 101, 104, 107, 110, 113, 124, 132, 140, 151, 162, 165, 168, 179, 182, 185, 188, 193, 198, 199};
    }

    private static byte[] init__json_indicies_0() {
        return new byte[]{1, 1, 2, 3, 4, 3, 5, 3, 6, 1, 0, 7, 7, 3, 8, 8, 3, 10, 10, 11, 12, 13, 3, 14, 10, 9, 15, 15, 16, 17, 15, 3, 18, 18, 19, 20, 18, 3, 21, 21, 3, 20, 20, 23, 3, 24, 3, 25, 3, 26, 20, 22, 27, 28, 28, 27, 29, 30, 31, 3, 32, 33, 33, 32, 12, 34, 14, 3, 33, 33, 11, 35, 36, 3, 14, 33, 9, 35, 35, 11, 3, 37, 3, 3, 35, 9, 38, 38, 3, 39, 39, 3, 12, 12, 11, 3, 40, 3, 14, 12, 9, 41, 41, 3, 42, 42, 3, 43, 43, 3, 44, 44, 3, 46, 46, 47, 48, 49, 3, 50, 51, 52, 46, 45, 53, 54, 54, 53, 55, 56, 57, 3, 58, 59, 59, 58, 48, 60, 51, 3, 59, 59, 47, 61, 62, 3, 50, 51, 52, 59, 45, 61, 61, 47, 3, Utf8.REPLACEMENT_BYTE, 3, 50, 3, 52, 61, 45, 64, 64, 3, 65, 65, 3, 48, 48, 47, 3, 66, 3, 50, 51, 52, 48, 45, 67, 67, 3, 68, 68, 3, 69, 69, 3, 70, 70, 71, 70, 3, 72, 72, 73, 72, 3, 3, 3, 0};
    }

    private static short[] init__json_key_offsets_0() {
        return new short[]{0, 0, 11, 13, 15, 24, 30, 36, 38, 49, 56, 63, 72, 81, 83, 85, 94, 96, 98, 100, 102, 113, 120, 127, 138, 149, 151, 153, 164, 166, 168, 170, 175, 180, 180};
    }

    private static byte[] init__json_range_lengths_0() {
        return new byte[]{0, 1, 0, 0, 1, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0};
    }

    private static byte[] init__json_single_lengths_0() {
        return new byte[]{0, 9, 2, 2, 7, 4, 4, 2, 9, 7, 7, 7, 7, 2, 2, 7, 2, 2, 2, 2, 9, 7, 7, 9, 9, 2, 2, 9, 2, 2, 2, 3, 3, 0, 0};
    }

    private static byte[] init__json_trans_actions_0() {
        return new byte[]{11, 0, 13, 0, 0, 5, 1, 9, 9, 19, 0, 22, 0, 0, 3, 15, 15, 15, 0, 0, 0, 9, 11, 13, 0, 5, 1, 17, 17, 17, 17, 25, 0, 0, 0, 0, 0, 0, 9, 9, 0, 9, 9, 9, 9, 11, 0, 13, 0, 0, 5, 7, 1, 17, 17, 17, 17, 28, 0, 0, 0, 0, 0, 0, 9, 9, 0, 9, 9, 9, 17, 17, 0, 0};
    }

    private static char[] init__json_trans_keys_0() {
        return new char[]{'\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', '}', '\t', '\n', '\r', ' ', ',', '/', '}', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', ']', '\t', '\n', '\r', ' ', ',', '/', ']', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '*', '/', '\r', ' ', '/', '\t', '\n', '\r', ' ', '/', '\t', '\n', 0};
    }

    private static byte[] init__json_trans_targs_0() {
        return new byte[]{31, 1, 31, 0, 3, 32, 32, 32, 1, 5, 4, 5, 15, 19, 33, 6, 7, 8, 6, 7, 8, 6, 9, 9, 18, 10, 10, 10, 11, 15, 17, 33, 10, 11, 17, 12, 14, 13, 12, 11, 16, 15, 10, 8, 4, 21, 20, 21, 27, 30, 22, 34, 22, 22, 23, 27, 29, 34, 22, 23, 29, 24, 26, 25, 24, 23, 28, 27, 22, 20, 32, 2, 32, 2};
    }

    public boolean isStopped() {
        return this.stop;
    }

    public void parse(String str) {
        char[] charArray = str.toCharArray();
        parse(charArray, 0, charArray.length);
    }

    public void pop() {
    }

    public void push(JsonToken jsonToken, boolean z10) {
    }

    public void stop() {
        this.stop = true;
    }

    public void value(JsonToken jsonToken, JsonToken jsonToken2) {
    }

    public void parse(Reader reader) {
        char[] cArr = new char[1024];
        int i10 = 0;
        while (true) {
            try {
                try {
                    int i11 = reader.read(cArr, i10, cArr.length - i10);
                    if (i11 == -1) {
                        p0.a(reader);
                        parse(cArr, 0, i10);
                        return;
                    } else if (i11 == 0) {
                        char[] cArr2 = new char[cArr.length * 2];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        cArr = cArr2;
                    } else {
                        i10 += i11;
                    }
                } catch (IOException e10) {
                    throw new SerializationException("Error reading input.", e10);
                }
            } catch (Throwable th) {
                p0.a(reader);
                throw th;
            }
        }
    }

    public void parse(InputStream inputStream) {
        try {
            parse(new InputStreamReader(inputStream, C.UTF8_NAME));
        } catch (Exception e10) {
            throw new SerializationException("Error reading stream.", e10);
        }
    }

    public void parse(i3.a aVar) {
        try {
            try {
                parse(aVar.p(C.UTF8_NAME));
            } catch (Exception e10) {
                throw new SerializationException("Error parsing file: " + aVar, e10);
            }
        } catch (Exception e11) {
            throw new SerializationException("Error reading file: " + aVar, e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0163  */
    /* JADX WARN: Code duplicated, block: B:115:0x016d A[Catch: RuntimeException -> 0x014f, LOOP:7: B:115:0x016d->B:121:0x0178, LOOP_START, PHI: r4
  0x016d: PHI (r4v95 int) = (r4v71 int), (r4v96 int) binds: [B:114:0x016b, B:121:0x0178] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {RuntimeException -> 0x014f, blocks: (B:80:0x0124, B:111:0x0165, B:99:0x014b, B:102:0x0153, B:105:0x0158, B:113:0x0169, B:115:0x016d, B:201:0x0259, B:207:0x0266, B:208:0x0269, B:212:0x0277), top: B:310:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0173  */
    /* JADX WARN: Code duplicated, block: B:125:0x018a A[Catch: RuntimeException -> 0x01d5, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x01d5, blocks: (B:123:0x0181, B:125:0x018a), top: B:302:0x0181 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0192  */
    /* JADX WARN: Code duplicated, block: B:131:0x019a A[Catch: RuntimeException -> 0x01b0, TryCatch #7 {RuntimeException -> 0x01b0, blocks: (B:129:0x0194, B:131:0x019a, B:133:0x01a2, B:135:0x01aa, B:141:0x01ba, B:143:0x01c2, B:145:0x01ca, B:147:0x01d0, B:152:0x01de, B:154:0x01e4, B:156:0x01ec, B:158:0x01f4, B:160:0x01fc, B:162:0x0204), top: B:308:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ba A[Catch: RuntimeException -> 0x01b0, TryCatch #7 {RuntimeException -> 0x01b0, blocks: (B:129:0x0194, B:131:0x019a, B:133:0x01a2, B:135:0x01aa, B:141:0x01ba, B:143:0x01c2, B:145:0x01ca, B:147:0x01d0, B:152:0x01de, B:154:0x01e4, B:156:0x01ec, B:158:0x01f4, B:160:0x01fc, B:162:0x0204), top: B:308:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x01de A[Catch: RuntimeException -> 0x01b0, TryCatch #7 {RuntimeException -> 0x01b0, blocks: (B:129:0x0194, B:131:0x019a, B:133:0x01a2, B:135:0x01aa, B:141:0x01ba, B:143:0x01c2, B:145:0x01ca, B:147:0x01d0, B:152:0x01de, B:154:0x01e4, B:156:0x01ec, B:158:0x01f4, B:160:0x01fc, B:162:0x0204), top: B:308:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x020c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0219  */
    /* JADX WARN: Code duplicated, block: B:172:0x021d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0250  */
    /* JADX WARN: Code duplicated, block: B:201:0x0259 A[Catch: RuntimeException -> 0x014f, LOOP:9: B:201:0x0259->B:207:0x0266, LOOP_START, PHI: r4
  0x0259: PHI (r4v55 int) = (r4v53 int), (r4v56 int) binds: [B:200:0x0257, B:207:0x0266] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #8 {RuntimeException -> 0x014f, blocks: (B:80:0x0124, B:111:0x0165, B:99:0x014b, B:102:0x0153, B:105:0x0158, B:113:0x0169, B:115:0x016d, B:201:0x0259, B:207:0x0266, B:208:0x0269, B:212:0x0277), top: B:310:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x025f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0264 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x0277 A[Catch: RuntimeException -> 0x014f, TRY_LEAVE, TryCatch #8 {RuntimeException -> 0x014f, blocks: (B:80:0x0124, B:111:0x0165, B:99:0x014b, B:102:0x0153, B:105:0x0158, B:113:0x0169, B:115:0x016d, B:201:0x0259, B:207:0x0266, B:208:0x0269, B:212:0x0277), top: B:310:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x027f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0282 A[Catch: RuntimeException -> 0x0112, TRY_ENTER, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x028e A[Catch: RuntimeException -> 0x0112, LOOP:11: B:221:0x028e->B:386:0x028e, LOOP_START, PHI: r4
  0x028e: PHI (r4v45 int) = (r4v44 int), (r4v46 int) binds: [B:214:0x027d, B:386:0x028e] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0293 A[Catch: RuntimeException -> 0x0112, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x02b2 A[Catch: RuntimeException -> 0x0112, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x02c6 A[Catch: RuntimeException -> 0x0112, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x02c9 A[Catch: RuntimeException -> 0x0112, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x02ea A[Catch: RuntimeException -> 0x0112, TRY_LEAVE, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x02fa A[Catch: RuntimeException -> 0x0306, TryCatch #3 {RuntimeException -> 0x0306, blocks: (B:266:0x032e, B:267:0x0338, B:269:0x033c, B:272:0x0347, B:275:0x034f, B:262:0x0323, B:248:0x02f1, B:251:0x02fa, B:253:0x02fd, B:256:0x030a), top: B:300:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x02fd A[Catch: RuntimeException -> 0x0306, TryCatch #3 {RuntimeException -> 0x0306, blocks: (B:266:0x032e, B:267:0x0338, B:269:0x033c, B:272:0x0347, B:275:0x034f, B:262:0x0323, B:248:0x02f1, B:251:0x02fa, B:253:0x02fd, B:256:0x030a), top: B:300:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0327  */
    /* JADX WARN: Code duplicated, block: B:266:0x032e A[Catch: RuntimeException -> 0x0306, TryCatch #3 {RuntimeException -> 0x0306, blocks: (B:266:0x032e, B:267:0x0338, B:269:0x033c, B:272:0x0347, B:275:0x034f, B:262:0x0323, B:248:0x02f1, B:251:0x02fa, B:253:0x02fd, B:256:0x030a), top: B:300:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x033c A[Catch: RuntimeException -> 0x0306, TryCatch #3 {RuntimeException -> 0x0306, blocks: (B:266:0x032e, B:267:0x0338, B:269:0x033c, B:272:0x0347, B:275:0x034f, B:262:0x0323, B:248:0x02f1, B:251:0x02fa, B:253:0x02fd, B:256:0x030a), top: B:300:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x0346  */
    /* JADX WARN: Code duplicated, block: B:272:0x0347 A[Catch: RuntimeException -> 0x0306, TryCatch #3 {RuntimeException -> 0x0306, blocks: (B:266:0x032e, B:267:0x0338, B:269:0x033c, B:272:0x0347, B:275:0x034f, B:262:0x0323, B:248:0x02f1, B:251:0x02fa, B:253:0x02fd, B:256:0x030a), top: B:300:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x034f A[Catch: RuntimeException -> 0x0306, TRY_LEAVE, TryCatch #3 {RuntimeException -> 0x0306, blocks: (B:266:0x032e, B:267:0x0338, B:269:0x033c, B:272:0x0347, B:275:0x034f, B:262:0x0323, B:248:0x02f1, B:251:0x02fa, B:253:0x02fd, B:256:0x030a), top: B:300:0x0323 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0361  */
    /* JADX WARN: Code duplicated, block: B:284:0x0365  */
    /* JADX WARN: Code duplicated, block: B:286:0x036b  */
    /* JADX WARN: Code duplicated, block: B:290:0x03b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:300:0x0323 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x031f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x036d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0169 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0178 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x024d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x0271 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x034e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x035a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1 A[Catch: RuntimeException -> 0x0316, TryCatch #2 {RuntimeException -> 0x0316, blocks: (B:33:0x007f, B:47:0x00b3, B:49:0x00c1, B:50:0x00c7, B:52:0x00cb), top: B:298:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb A[Catch: RuntimeException -> 0x0316, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x0316, blocks: (B:33:0x007f, B:47:0x00b3, B:49:0x00c1, B:50:0x00c7, B:52:0x00cb), top: B:298:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8 A[Catch: RuntimeException -> 0x0076, TRY_ENTER, TryCatch #1 {RuntimeException -> 0x0076, blocks: (B:39:0x0097, B:41:0x00a1, B:43:0x00a6, B:56:0x00d8, B:59:0x00e1, B:60:0x00ec, B:23:0x005e), top: B:296:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1 A[Catch: RuntimeException -> 0x0076, TryCatch #1 {RuntimeException -> 0x0076, blocks: (B:39:0x0097, B:41:0x00a1, B:43:0x00a6, B:56:0x00d8, B:59:0x00e1, B:60:0x00ec, B:23:0x005e), top: B:296:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ec A[Catch: RuntimeException -> 0x0076, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x0076, blocks: (B:39:0x0097, B:41:0x00a1, B:43:0x00a6, B:56:0x00d8, B:59:0x00e1, B:60:0x00ec, B:23:0x005e), top: B:296:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:69:0x0105 A[Catch: RuntimeException -> 0x0112, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x010f A[LOOP:4: B:65:0x00fa->B:73:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x011f A[Catch: RuntimeException -> 0x0112, TRY_LEAVE, TryCatch #5 {RuntimeException -> 0x0112, blocks: (B:64:0x00f8, B:65:0x00fa, B:70:0x010b, B:69:0x0105, B:77:0x0117, B:78:0x011f, B:165:0x020d, B:217:0x0282, B:219:0x0288, B:220:0x028b, B:221:0x028e, B:223:0x0293, B:225:0x0299, B:230:0x02a9, B:233:0x02b2, B:235:0x02bc, B:238:0x02c6, B:240:0x02c9, B:241:0x02d4, B:242:0x02e1, B:245:0x02ea), top: B:304:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x012a  */
    /* JADX WARN: Code duplicated, block: B:84:0x012e  */
    /* JADX WARN: Instruction removed from duplicated block: B:292:0x03b4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v101, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v102, types: [int] */
    /* JADX WARN: Type inference failed for: r4v103 */
    /* JADX WARN: Type inference failed for: r4v110 */
    public void parse(char[] cArr, int i10, int i11) {
        int i12;
        RuntimeException e10;
        RuntimeException runtimeException;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        short s10;
        short s11;
        byte b10;
        int i18;
        int i19;
        int i20;
        int i21;
        byte b11;
        byte b12;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z10;
        int i26;
        int i27;
        int i28;
        boolean z11;
        int i29;
        char c10;
        char c11;
        int i30;
        boolean z12;
        char c12;
        int i31;
        int i32;
        int i33;
        char c13;
        char c14;
        char c15;
        char c16;
        ?? r10;
        this.stop = false;
        int[] iArrCopyOf = this.stack;
        JsonToken jsonToken = this.nameString;
        JsonToken jsonToken2 = this.value;
        jsonToken.chars = cArr;
        jsonToken2.chars = cArr;
        int i34 = 1;
        int i35 = i10;
        int i36 = 0;
        int i37 = 0;
        JsonToken jsonToken3 = jsonToken2;
        int i38 = 1;
        while (true) {
            JsonToken jsonToken4 = null;
            while (true) {
                try {
                    try {
                        if (i36 != 0) {
                            if (i36 != i34) {
                                if (i36 == 2) {
                                    i12 = i34 == true ? 1 : 0;
                                } else if (i36 != 4) {
                                    i12 = i34 == true ? 1 : 0;
                                } else {
                                    i12 = i34 == true ? 1 : 0;
                                    if (i35 == i11) {
                                        byte b13 = _json_eof_actions[i38];
                                        i13 = b13 + 1;
                                        i14 = _json_actions[b13];
                                        while (true) {
                                            i15 = i14 - 1;
                                            if (i14 > 0) {
                                                int i39 = i13 + 1;
                                                if (_json_actions[i13] != 10) {
                                                    value(jsonToken4, jsonToken2);
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    jsonToken2.unescape = false;
                                                    jsonToken2.type = JsonToken.TokenType.other;
                                                    jsonToken4 = null;
                                                }
                                                i14 = i15;
                                                i13 = i39;
                                            }
                                        }
                                    }
                                }
                                runtimeException = null;
                                if (i35 >= i11) {
                                    if (runtimeException == null) {
                                        return;
                                    }
                                    throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                }
                                i16 = i12;
                                for (i17 = 0; i17 < i35; i17++) {
                                    if (cArr[i17] == '\n') {
                                        i16++;
                                    }
                                }
                                int iMax = Math.max(0, i35 - 32);
                                throw new SerializationException("Error parsing JSON on line " + i16 + " near: " + new String(cArr, iMax, i35 - iMax) + "*ERROR*" + new String(cArr, i35, Math.min(64, i11 - i35)), runtimeException);
                            }
                            if (i38 == 0) {
                                i34 = i12 == true ? 1 : 0;
                                i36 = 5;
                            } else {
                                try {
                                    i35++;
                                    if (i35 != i11) {
                                        if (i35 == i11) {
                                            byte b14 = _json_eof_actions[i38];
                                            i13 = b14 + 1;
                                            i14 = _json_actions[b14];
                                            while (true) {
                                                i15 = i14 - 1;
                                                if (i14 > 0) {
                                                    int i310 = i13 + 1;
                                                    if (_json_actions[i13] != 10) {
                                                        value(jsonToken4, jsonToken2);
                                                        if (this.stop) {
                                                            return;
                                                        }
                                                        jsonToken2.unescape = false;
                                                        jsonToken2.type = JsonToken.TokenType.other;
                                                        jsonToken4 = null;
                                                    }
                                                    i14 = i15;
                                                    i13 = i310;
                                                }
                                            }
                                        }
                                        runtimeException = null;
                                        if (i35 >= i11) {
                                            if (runtimeException == null) {
                                                return;
                                            }
                                            throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                        }
                                        i16 = i12;
                                        while (i17 < i35) {
                                            if (cArr[i17] == '\n') {
                                                i16++;
                                            }
                                        }
                                        int iMax2 = Math.max(0, i35 - 32);
                                        throw new SerializationException("Error parsing JSON on line " + i16 + " near: " + new String(cArr, iMax2, i35 - iMax2) + "*ERROR*" + new String(cArr, i35, Math.min(64, i11 - i35)), runtimeException);
                                    }
                                    i34 = i12 == true ? 1 : 0;
                                    i36 = i34 == true ? 1 : 0;
                                } catch (RuntimeException e11) {
                                    e10 = e11;
                                    runtimeException = e10;
                                }
                            }
                        } else if (i35 == i11) {
                            i36 = 4;
                        } else if (i38 == 0) {
                            i36 = 5;
                        }
                        if (b10 > 0) {
                            int i40 = s10 + b10;
                            i36 = 2;
                            int i41 = s10;
                            int i42 = i40 - 1;
                            while (true) {
                                if (i42 < i41) {
                                    i19 = i40;
                                    i18 = s11 + b10;
                                } else {
                                    int i43 = i41 + ((i42 - i41) >> 1);
                                    i20 = i34 == true ? 1 : 0;
                                    char c17 = cArr[i35];
                                    char c18 = _json_trans_keys[i43];
                                    if (c17 < c18) {
                                        i42 = i43 - 1;
                                    } else if (c17 > c18) {
                                        i41 = i43 + 1;
                                    } else {
                                        i21 = s11 + (i43 - s10);
                                    }
                                    i34 = i20 == true ? 1 : 0;
                                    i41 = i41;
                                }
                                byte b15 = _json_indicies[i21];
                                b11 = _json_trans_targs[b15];
                                b12 = _json_trans_actions[b15];
                                if (b12 != 0) {
                                    i22 = b12 + 1;
                                    i23 = _json_actions[b12];
                                    while (true) {
                                        i24 = i23 - 1;
                                        if (i23 > 0) {
                                            i25 = i22 + 1;
                                            switch (_json_actions[i22]) {
                                                case 0:
                                                    z10 = i20 == true ? 1 : 0;
                                                    push(jsonToken4, z10);
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    if (i37 == iArrCopyOf.length) {
                                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << (z10 ? 1 : 0));
                                                        this.stack = iArrCopyOf;
                                                    }
                                                    iArrCopyOf[i37] = b11;
                                                    i37++;
                                                    i34 = z10 ? 1 : 0;
                                                    i38 = 4;
                                                    break;
                                                case 1:
                                                    pop();
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    i37--;
                                                    i38 = iArrCopyOf[i37];
                                                    i36 = i36 == true ? 1 : 0;
                                                    i34 = 1;
                                                    break;
                                                case 2:
                                                    push(jsonToken4, false);
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    if (i37 == iArrCopyOf.length) {
                                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
                                                        this.stack = iArrCopyOf;
                                                    }
                                                    iArrCopyOf[i37] = b11;
                                                    i38 = 20;
                                                    i37++;
                                                    i34 = 1;
                                                    break;
                                                case 3:
                                                    pop();
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    i37--;
                                                    i38 = iArrCopyOf[i37];
                                                    i36 = i36 == true ? 1 : 0;
                                                    i34 = 1;
                                                    break;
                                                case 4:
                                                    i26 = i35 + 1;
                                                    if (cArr[i35] == '/') {
                                                        i27 = i26;
                                                        while (i27 != i11 && cArr[i27] != '\n') {
                                                            i27++;
                                                        }
                                                        i35 = i27 - 1;
                                                    } else {
                                                        while (true) {
                                                            int i44 = i26;
                                                            i26 = i44 + 1;
                                                            if (i26 < i11 || (cArr[i44] == '*' && cArr[i26] == '/')) {
                                                            }
                                                        }
                                                        i35 = i26;
                                                    }
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                case 5:
                                                    jsonToken3.start = i35;
                                                    i28 = i35;
                                                    z11 = false;
                                                    do {
                                                        try {
                                                            c10 = cArr[i28];
                                                            i29 = i28;
                                                            if (c10 == '\t') {
                                                                z11 = true;
                                                                i28 = i29 + 1;
                                                            } else {
                                                                if (c10 == '\n' && c10 != '\r') {
                                                                    if (c10 == ' ') {
                                                                        z11 = true;
                                                                    } else if (c10 == '/') {
                                                                        int i45 = i29 + 1;
                                                                        if (i45 != i11) {
                                                                            char c19 = cArr[i45];
                                                                            if (c19 == '/' || c19 == '*') {
                                                                            }
                                                                        }
                                                                    } else if (c10 != ':') {
                                                                        if (c10 == '\\') {
                                                                            try {
                                                                                jsonToken3.unescape = true;
                                                                            } catch (RuntimeException e12) {
                                                                                e = e12;
                                                                                runtimeException = e;
                                                                                i35 = i29;
                                                                                i12 = 1;
                                                                                if (i35 >= i11) {
                                                                                    if (runtimeException == null) {
                                                                                        return;
                                                                                    }
                                                                                    throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                                                }
                                                                                i16 = i12;
                                                                                while (i17 < i35) {
                                                                                    if (cArr[i17] == '\n') {
                                                                                        i16++;
                                                                                    }
                                                                                }
                                                                                int iMax3 = Math.max(0, i35 - 32);
                                                                                throw new SerializationException("Error parsing JSON on line " + i16 + " near: " + new String(cArr, iMax3, i35 - iMax3) + "*ERROR*" + new String(cArr, i35, Math.min(64, i11 - i35)), runtimeException);
                                                                            }
                                                                        }
                                                                        break;
                                                                    }
                                                                    i28 = i29 + 1;
                                                                }
                                                                i28 = i29;
                                                            }
                                                            i26 = i28 - 1;
                                                            if (z11) {
                                                                while (true) {
                                                                    c11 = cArr[i26];
                                                                    if (c11 == '\t' && c11 != ' ') {
                                                                    }
                                                                    i26--;
                                                                }
                                                            }
                                                            jsonToken3.length = (i26 - i35) + 1;
                                                            i35 = i26;
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                        } catch (RuntimeException e13) {
                                                            e = e13;
                                                            i29 = i28;
                                                        }
                                                        break;
                                                    } while (i28 != i11);
                                                    i26 = i28 - 1;
                                                    if (z11) {
                                                        while (true) {
                                                            c11 = cArr[i26];
                                                            if (c11 == '\t') {
                                                            }
                                                            i26--;
                                                        }
                                                    }
                                                    jsonToken3.length = (i26 - i35) + 1;
                                                    i35 = i26;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                case 6:
                                                    jsonToken3.start = i35;
                                                    i30 = i35;
                                                    z12 = false;
                                                    try {
                                                        do {
                                                            try {
                                                                c12 = cArr[i30];
                                                                if (c12 == '\t') {
                                                                    z12 = true;
                                                                    i30++;
                                                                } else if (c12 == '\n' && c12 != '\r') {
                                                                    if (c12 == ' ') {
                                                                        z12 = true;
                                                                    } else if (c12 != ',') {
                                                                        if (c12 == '/') {
                                                                            int i46 = i30 + 1;
                                                                            if (i46 == i11 || ((c15 = cArr[i46]) != '/' && c15 != '*')) {
                                                                            }
                                                                        } else if (c12 != '}') {
                                                                            if (c12 == '\\') {
                                                                                jsonToken3.unescape = true;
                                                                            } else if (c12 != ']') {
                                                                            }
                                                                        }
                                                                    }
                                                                    i30++;
                                                                }
                                                                i31 = i30 - 1;
                                                                if (z12) {
                                                                    while (true) {
                                                                        c14 = cArr[i31];
                                                                        if (c14 != '\t' || c14 == ' ') {
                                                                            i31--;
                                                                        }
                                                                    }
                                                                }
                                                                i32 = (i31 - i35) + 1;
                                                                jsonToken3.length = i32;
                                                                jsonToken3.type = JsonToken.TokenType.other;
                                                                if (i32 == 4) {
                                                                    c13 = cArr[i35];
                                                                    i33 = i31;
                                                                    if (c13 == 't') {
                                                                        try {
                                                                            if (cArr[i35 + 1] != 'r' && cArr[i35 + 2] == 'u' && cArr[i35 + 3] == 'e') {
                                                                                jsonToken3.type = JsonToken.TokenType.trueValue;
                                                                            } else if (c13 == 'n' && cArr[i35 + 1] == 'u' && cArr[i35 + 2] == 'l' && cArr[i35 + 3] == 'l') {
                                                                                jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                            }
                                                                        } catch (RuntimeException e14) {
                                                                            e = e14;
                                                                            runtimeException = e;
                                                                            i35 = i33;
                                                                            i12 = 1;
                                                                            if (i35 >= i11) {
                                                                                if (runtimeException == null) {
                                                                                    return;
                                                                                }
                                                                                throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                                            }
                                                                            i16 = i12;
                                                                            while (i17 < i35) {
                                                                                if (cArr[i17] == '\n') {
                                                                                    i16++;
                                                                                }
                                                                            }
                                                                            int iMax4 = Math.max(0, i35 - 32);
                                                                            throw new SerializationException("Error parsing JSON on line " + i16 + " near: " + new String(cArr, iMax4, i35 - iMax4) + "*ERROR*" + new String(cArr, i35, Math.min(64, i11 - i35)), runtimeException);
                                                                        }
                                                                    } else if (c13 == 'n') {
                                                                        jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                    }
                                                                } else {
                                                                    i33 = i31;
                                                                    if (i32 == 5 && cArr[i35] == 'f' && cArr[i35 + 1] == 'a' && cArr[i35 + 2] == 'l' && cArr[i35 + 3] == 's' && cArr[i35 + 4] == 'e') {
                                                                        jsonToken3.type = JsonToken.TokenType.falseValue;
                                                                    }
                                                                }
                                                                i35 = i33;
                                                                i23 = i24;
                                                                i22 = i25;
                                                                i20 = 1;
                                                            } catch (RuntimeException e15) {
                                                                runtimeException = e15;
                                                                i35 = i30;
                                                            }
                                                            break;
                                                        } while (i30 != i11);
                                                        jsonToken3.length = i32;
                                                        jsonToken3.type = JsonToken.TokenType.other;
                                                        if (i32 == 4) {
                                                            c13 = cArr[i35];
                                                            i33 = i31;
                                                            if (c13 == 't') {
                                                                if (cArr[i35 + 1] != 'r') {
                                                                    if (c13 == 'n') {
                                                                        jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                    }
                                                                } else if (c13 == 'n') {
                                                                    jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                }
                                                            } else if (c13 == 'n') {
                                                                jsonToken3.type = JsonToken.TokenType.nullValue;
                                                            }
                                                        } else {
                                                            i33 = i31;
                                                            if (i32 == 5) {
                                                                jsonToken3.type = JsonToken.TokenType.falseValue;
                                                            }
                                                        }
                                                        i35 = i33;
                                                        i23 = i24;
                                                        i22 = i25;
                                                        i20 = 1;
                                                    } catch (RuntimeException e16) {
                                                        e = e16;
                                                        i33 = i31;
                                                    }
                                                    i31 = i30 - 1;
                                                    if (z12) {
                                                        while (true) {
                                                            c14 = cArr[i31];
                                                            if (c14 != '\t') {
                                                            }
                                                            i31--;
                                                        }
                                                    }
                                                    i32 = (i31 - i35) + 1;
                                                    break;
                                                case 7:
                                                    i35++;
                                                    try {
                                                        jsonToken3.start = i35;
                                                        while (true) {
                                                            c16 = cArr[i35];
                                                            if (c16 == '\"') {
                                                                if (c16 != '\\') {
                                                                    r10 = i20;
                                                                } else {
                                                                    ?? r11 = i20;
                                                                    jsonToken3.unescape = r11;
                                                                    i35++;
                                                                    r10 = r11;
                                                                }
                                                                i35 += r10;
                                                                if (i35 == i11) {
                                                                    i20 = 1;
                                                                }
                                                            }
                                                        }
                                                        jsonToken3.length = i35 - jsonToken3.start;
                                                        i23 = i24;
                                                        i22 = i25;
                                                        i20 = 1;
                                                    } catch (RuntimeException e17) {
                                                        runtimeException = e17;
                                                        i12 = 1;
                                                        if (i35 >= i11) {
                                                            if (runtimeException == null) {
                                                                return;
                                                            }
                                                            throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                                        }
                                                        i16 = i12;
                                                        while (i17 < i35) {
                                                            if (cArr[i17] == '\n') {
                                                                i16++;
                                                            }
                                                        }
                                                        int iMax5 = Math.max(0, i35 - 32);
                                                        throw new SerializationException("Error parsing JSON on line " + i16 + " near: " + new String(cArr, iMax5, i35 - iMax5) + "*ERROR*" + new String(cArr, i35, Math.min(64, i11 - i35)), runtimeException);
                                                    }
                                                    break;
                                                case 8:
                                                    jsonToken4 = jsonToken;
                                                    jsonToken3 = jsonToken4;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                case 9:
                                                    jsonToken.unescape = false;
                                                    jsonToken3 = jsonToken2;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                case 10:
                                                    value(jsonToken4, jsonToken2);
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    jsonToken2.unescape = false;
                                                    jsonToken2.type = JsonToken.TokenType.other;
                                                    jsonToken3 = jsonToken2;
                                                    jsonToken4 = null;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                default:
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                            }
                                        }
                                    }
                                }
                                i12 = i20;
                                i38 = b11;
                                if (i38 == 0) {
                                    i34 = i12 == true ? 1 : 0;
                                    i36 = 5;
                                } else {
                                    i35++;
                                    if (i35 != i11) {
                                        if (i35 == i11) {
                                            byte b16 = _json_eof_actions[i38];
                                            i13 = b16 + 1;
                                            i14 = _json_actions[b16];
                                            while (true) {
                                                i15 = i14 - 1;
                                                if (i14 > 0) {
                                                    int i311 = i13 + 1;
                                                    if (_json_actions[i13] != 10) {
                                                        value(jsonToken4, jsonToken2);
                                                        if (this.stop) {
                                                            return;
                                                        }
                                                        jsonToken2.unescape = false;
                                                        jsonToken2.type = JsonToken.TokenType.other;
                                                        jsonToken4 = null;
                                                    }
                                                    i14 = i15;
                                                    i13 = i311;
                                                }
                                            }
                                        }
                                        runtimeException = null;
                                        if (i35 >= i11) {
                                            if (runtimeException == null) {
                                                return;
                                            }
                                            throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                                        }
                                        i16 = i12;
                                        while (i17 < i35) {
                                            if (cArr[i17] == '\n') {
                                                i16++;
                                            }
                                        }
                                        int iMax6 = Math.max(0, i35 - 32);
                                        throw new SerializationException("Error parsing JSON on line " + i16 + " near: " + new String(cArr, iMax6, i35 - iMax6) + "*ERROR*" + new String(cArr, i35, Math.min(64, i11 - i35)), runtimeException);
                                    }
                                    i34 = i12 == true ? 1 : 0;
                                    i36 = i34 == true ? 1 : 0;
                                }
                            }
                        } else {
                            i36 = 2;
                            i19 = s10;
                            i18 = s11;
                        }
                        int i47 = _json_range_lengths[i38];
                        i21 = i18;
                        if (i47 > 0) {
                            int i48 = ((i47 << 1) + i19) - 2;
                            int i49 = i19;
                            while (i48 >= i49) {
                                int i50 = (((i48 - i49) >> 1) & (-2)) + i49;
                                try {
                                    char c20 = cArr[i35];
                                    char[] cArr2 = _json_trans_keys;
                                    int i51 = i47;
                                    if (c20 < cArr2[i50]) {
                                        i48 = i50 - 2;
                                    } else if (c20 > cArr2[i50 + 1]) {
                                        i49 = i50 + 2;
                                    } else {
                                        i47 = (i50 - i19) >> 1;
                                        i21 = i18 + i47;
                                        byte b17 = _json_indicies[i21];
                                        b11 = _json_trans_targs[b17];
                                        b12 = _json_trans_actions[b17];
                                        if (b12 != 0) {
                                            i22 = b12 + 1;
                                            i23 = _json_actions[b12];
                                            while (true) {
                                                i24 = i23 - 1;
                                                if (i23 > 0) {
                                                    i25 = i22 + 1;
                                                    switch (_json_actions[i22]) {
                                                        case 0:
                                                            z10 = i20 == true ? 1 : 0;
                                                            push(jsonToken4, z10);
                                                            if (this.stop) {
                                                                return;
                                                            }
                                                            if (i37 == iArrCopyOf.length) {
                                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << (z10 ? 1 : 0));
                                                                this.stack = iArrCopyOf;
                                                            }
                                                            iArrCopyOf[i37] = b11;
                                                            i37++;
                                                            i34 = z10 ? 1 : 0;
                                                            i38 = 4;
                                                            break;
                                                        case 1:
                                                            pop();
                                                            if (this.stop) {
                                                                return;
                                                            }
                                                            i37--;
                                                            i38 = iArrCopyOf[i37];
                                                            i36 = i36 == true ? 1 : 0;
                                                            i34 = 1;
                                                            break;
                                                        case 2:
                                                            push(jsonToken4, false);
                                                            if (this.stop) {
                                                                return;
                                                            }
                                                            if (i37 == iArrCopyOf.length) {
                                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
                                                                this.stack = iArrCopyOf;
                                                            }
                                                            iArrCopyOf[i37] = b11;
                                                            i38 = 20;
                                                            i37++;
                                                            i34 = 1;
                                                            break;
                                                        case 3:
                                                            pop();
                                                            if (this.stop) {
                                                                return;
                                                            }
                                                            i37--;
                                                            i38 = iArrCopyOf[i37];
                                                            i36 = i36 == true ? 1 : 0;
                                                            i34 = 1;
                                                            break;
                                                        case 4:
                                                            i26 = i35 + 1;
                                                            if (cArr[i35] == '/') {
                                                                i27 = i26;
                                                                while (i27 != i11) {
                                                                    i27++;
                                                                }
                                                                i35 = i27 - 1;
                                                            } else {
                                                                while (true) {
                                                                    int i410 = i26;
                                                                    i26 = i410 + 1;
                                                                    if (i26 < i11) {
                                                                    }
                                                                    i35 = i26;
                                                                }
                                                            }
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                        case 5:
                                                            jsonToken3.start = i35;
                                                            i28 = i35;
                                                            z11 = false;
                                                            do {
                                                                c10 = cArr[i28];
                                                                i29 = i28;
                                                                if (c10 == '\t') {
                                                                    z11 = true;
                                                                    i28 = i29 + 1;
                                                                } else {
                                                                    if (c10 == '\n') {
                                                                    }
                                                                    i28 = i29;
                                                                }
                                                                i26 = i28 - 1;
                                                                if (z11) {
                                                                    while (true) {
                                                                        c11 = cArr[i26];
                                                                        if (c11 == '\t') {
                                                                        }
                                                                        i26--;
                                                                    }
                                                                }
                                                                jsonToken3.length = (i26 - i35) + 1;
                                                                i35 = i26;
                                                                i23 = i24;
                                                                i22 = i25;
                                                                i20 = 1;
                                                                break;
                                                            } while (i28 != i11);
                                                            i26 = i28 - 1;
                                                            if (z11) {
                                                                while (true) {
                                                                    c11 = cArr[i26];
                                                                    if (c11 == '\t') {
                                                                    }
                                                                    i26--;
                                                                }
                                                            }
                                                            jsonToken3.length = (i26 - i35) + 1;
                                                            i35 = i26;
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                        case 6:
                                                            jsonToken3.start = i35;
                                                            i30 = i35;
                                                            z12 = false;
                                                            do {
                                                                c12 = cArr[i30];
                                                                if (c12 == '\t') {
                                                                    z12 = true;
                                                                    i30++;
                                                                } else if (c12 == '\n') {
                                                                }
                                                                i31 = i30 - 1;
                                                                if (z12) {
                                                                    while (true) {
                                                                        c14 = cArr[i31];
                                                                        if (c14 != '\t') {
                                                                        }
                                                                        i31--;
                                                                    }
                                                                }
                                                                i32 = (i31 - i35) + 1;
                                                                jsonToken3.length = i32;
                                                                jsonToken3.type = JsonToken.TokenType.other;
                                                                if (i32 == 4) {
                                                                    c13 = cArr[i35];
                                                                    i33 = i31;
                                                                    if (c13 == 't') {
                                                                        if (cArr[i35 + 1] != 'r') {
                                                                            if (c13 == 'n') {
                                                                                jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                            }
                                                                        } else if (c13 == 'n') {
                                                                            jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                        }
                                                                    } else if (c13 == 'n') {
                                                                        jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                    }
                                                                } else {
                                                                    i33 = i31;
                                                                    if (i32 == 5) {
                                                                        jsonToken3.type = JsonToken.TokenType.falseValue;
                                                                    }
                                                                }
                                                                i35 = i33;
                                                                i23 = i24;
                                                                i22 = i25;
                                                                i20 = 1;
                                                                break;
                                                            } while (i30 != i11);
                                                            i31 = i30 - 1;
                                                            if (z12) {
                                                                while (true) {
                                                                    c14 = cArr[i31];
                                                                    if (c14 != '\t') {
                                                                    }
                                                                    i31--;
                                                                }
                                                            }
                                                            i32 = (i31 - i35) + 1;
                                                            jsonToken3.length = i32;
                                                            jsonToken3.type = JsonToken.TokenType.other;
                                                            if (i32 == 4) {
                                                                c13 = cArr[i35];
                                                                i33 = i31;
                                                                if (c13 == 't') {
                                                                    if (cArr[i35 + 1] != 'r') {
                                                                        if (c13 == 'n') {
                                                                            jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                        }
                                                                    } else if (c13 == 'n') {
                                                                        jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                    }
                                                                } else if (c13 == 'n') {
                                                                    jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                }
                                                            } else {
                                                                i33 = i31;
                                                                if (i32 == 5) {
                                                                    jsonToken3.type = JsonToken.TokenType.falseValue;
                                                                }
                                                            }
                                                            i35 = i33;
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                        case 7:
                                                            i35++;
                                                            jsonToken3.start = i35;
                                                            while (true) {
                                                                c16 = cArr[i35];
                                                                if (c16 == '\"') {
                                                                    if (c16 != '\\') {
                                                                        r10 = i20;
                                                                    } else {
                                                                        ?? r12 = i20;
                                                                        jsonToken3.unescape = r12;
                                                                        i35++;
                                                                        r10 = r12;
                                                                    }
                                                                    i35 += r10;
                                                                    if (i35 == i11) {
                                                                        i20 = 1;
                                                                    }
                                                                }
                                                            }
                                                            jsonToken3.length = i35 - jsonToken3.start;
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                        case 8:
                                                            jsonToken4 = jsonToken;
                                                            jsonToken3 = jsonToken4;
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                        case 9:
                                                            jsonToken.unescape = false;
                                                            jsonToken3 = jsonToken2;
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                        case 10:
                                                            value(jsonToken4, jsonToken2);
                                                            if (this.stop) {
                                                                return;
                                                            }
                                                            jsonToken2.unescape = false;
                                                            jsonToken2.type = JsonToken.TokenType.other;
                                                            jsonToken3 = jsonToken2;
                                                            jsonToken4 = null;
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                        default:
                                                            i23 = i24;
                                                            i22 = i25;
                                                            i20 = 1;
                                                            break;
                                                    }
                                                }
                                            }
                                        }
                                        i12 = i20;
                                        i38 = b11;
                                        if (i38 == 0) {
                                            i34 = i12 == true ? 1 : 0;
                                            i36 = 5;
                                        } else {
                                            i35++;
                                            if (i35 != i11) {
                                                i34 = i12 == true ? 1 : 0;
                                                i36 = i34 == true ? 1 : 0;
                                            } else {
                                                if (i35 == i11) {
                                                    byte b18 = _json_eof_actions[i38];
                                                    i13 = b18 + 1;
                                                    i14 = _json_actions[b18];
                                                    while (true) {
                                                        i15 = i14 - 1;
                                                        if (i14 > 0) {
                                                            int i312 = i13 + 1;
                                                            if (_json_actions[i13] != 10) {
                                                                value(jsonToken4, jsonToken2);
                                                                if (this.stop) {
                                                                    return;
                                                                }
                                                                jsonToken2.unescape = false;
                                                                jsonToken2.type = JsonToken.TokenType.other;
                                                                jsonToken4 = null;
                                                            }
                                                            i14 = i15;
                                                            i13 = i312;
                                                        }
                                                    }
                                                }
                                                runtimeException = null;
                                            }
                                        }
                                    }
                                    i47 = i51 == true ? 1 : 0;
                                    i49 = i49;
                                } catch (RuntimeException e18) {
                                    runtimeException = e18;
                                    i12 = i20 == true ? 1 : 0;
                                }
                            }
                            i21 = i18 + i47;
                            byte b19 = _json_indicies[i21];
                            b11 = _json_trans_targs[b19];
                            b12 = _json_trans_actions[b19];
                            if (b12 != 0) {
                                i22 = b12 + 1;
                                i23 = _json_actions[b12];
                                while (true) {
                                    i24 = i23 - 1;
                                    if (i23 > 0) {
                                        i25 = i22 + 1;
                                        switch (_json_actions[i22]) {
                                            case 0:
                                                z10 = i20 == true ? 1 : 0;
                                                push(jsonToken4, z10);
                                                if (this.stop) {
                                                    return;
                                                }
                                                if (i37 == iArrCopyOf.length) {
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << (z10 ? 1 : 0));
                                                    this.stack = iArrCopyOf;
                                                }
                                                iArrCopyOf[i37] = b11;
                                                i37++;
                                                i34 = z10 ? 1 : 0;
                                                i38 = 4;
                                                break;
                                            case 1:
                                                pop();
                                                if (this.stop) {
                                                    return;
                                                }
                                                i37--;
                                                i38 = iArrCopyOf[i37];
                                                i36 = i36 == true ? 1 : 0;
                                                i34 = 1;
                                                break;
                                            case 2:
                                                push(jsonToken4, false);
                                                if (this.stop) {
                                                    return;
                                                }
                                                if (i37 == iArrCopyOf.length) {
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
                                                    this.stack = iArrCopyOf;
                                                }
                                                iArrCopyOf[i37] = b11;
                                                i38 = 20;
                                                i37++;
                                                i34 = 1;
                                                break;
                                            case 3:
                                                pop();
                                                if (this.stop) {
                                                    return;
                                                }
                                                i37--;
                                                i38 = iArrCopyOf[i37];
                                                i36 = i36 == true ? 1 : 0;
                                                i34 = 1;
                                                break;
                                            case 4:
                                                i26 = i35 + 1;
                                                if (cArr[i35] == '/') {
                                                    i27 = i26;
                                                    while (i27 != i11) {
                                                        i27++;
                                                    }
                                                    i35 = i27 - 1;
                                                } else {
                                                    while (true) {
                                                        int i411 = i26;
                                                        i26 = i411 + 1;
                                                        if (i26 < i11) {
                                                        }
                                                        i35 = i26;
                                                    }
                                                }
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 5:
                                                jsonToken3.start = i35;
                                                i28 = i35;
                                                z11 = false;
                                                do {
                                                    c10 = cArr[i28];
                                                    i29 = i28;
                                                    if (c10 == '\t') {
                                                        z11 = true;
                                                        i28 = i29 + 1;
                                                    } else {
                                                        if (c10 == '\n') {
                                                        }
                                                        i28 = i29;
                                                    }
                                                    i26 = i28 - 1;
                                                    if (z11) {
                                                        while (true) {
                                                            c11 = cArr[i26];
                                                            if (c11 == '\t') {
                                                            }
                                                            i26--;
                                                        }
                                                    }
                                                    jsonToken3.length = (i26 - i35) + 1;
                                                    i35 = i26;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                } while (i28 != i11);
                                                i26 = i28 - 1;
                                                if (z11) {
                                                    while (true) {
                                                        c11 = cArr[i26];
                                                        if (c11 == '\t') {
                                                        }
                                                        i26--;
                                                    }
                                                }
                                                jsonToken3.length = (i26 - i35) + 1;
                                                i35 = i26;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 6:
                                                jsonToken3.start = i35;
                                                i30 = i35;
                                                z12 = false;
                                                do {
                                                    c12 = cArr[i30];
                                                    if (c12 == '\t') {
                                                        z12 = true;
                                                        i30++;
                                                    } else if (c12 == '\n') {
                                                    }
                                                    i31 = i30 - 1;
                                                    if (z12) {
                                                        while (true) {
                                                            c14 = cArr[i31];
                                                            if (c14 != '\t') {
                                                            }
                                                            i31--;
                                                        }
                                                    }
                                                    i32 = (i31 - i35) + 1;
                                                    jsonToken3.length = i32;
                                                    jsonToken3.type = JsonToken.TokenType.other;
                                                    if (i32 == 4) {
                                                        c13 = cArr[i35];
                                                        i33 = i31;
                                                        if (c13 == 't') {
                                                            if (cArr[i35 + 1] != 'r') {
                                                                if (c13 == 'n') {
                                                                    jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                }
                                                            } else if (c13 == 'n') {
                                                                jsonToken3.type = JsonToken.TokenType.nullValue;
                                                            }
                                                        } else if (c13 == 'n') {
                                                            jsonToken3.type = JsonToken.TokenType.nullValue;
                                                        }
                                                    } else {
                                                        i33 = i31;
                                                        if (i32 == 5) {
                                                            jsonToken3.type = JsonToken.TokenType.falseValue;
                                                        }
                                                    }
                                                    i35 = i33;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                } while (i30 != i11);
                                                i31 = i30 - 1;
                                                if (z12) {
                                                    while (true) {
                                                        c14 = cArr[i31];
                                                        if (c14 != '\t') {
                                                        }
                                                        i31--;
                                                    }
                                                }
                                                i32 = (i31 - i35) + 1;
                                                jsonToken3.length = i32;
                                                jsonToken3.type = JsonToken.TokenType.other;
                                                if (i32 == 4) {
                                                    c13 = cArr[i35];
                                                    i33 = i31;
                                                    if (c13 == 't') {
                                                        if (cArr[i35 + 1] != 'r') {
                                                            if (c13 == 'n') {
                                                                jsonToken3.type = JsonToken.TokenType.nullValue;
                                                            }
                                                        } else if (c13 == 'n') {
                                                            jsonToken3.type = JsonToken.TokenType.nullValue;
                                                        }
                                                    } else if (c13 == 'n') {
                                                        jsonToken3.type = JsonToken.TokenType.nullValue;
                                                    }
                                                } else {
                                                    i33 = i31;
                                                    if (i32 == 5) {
                                                        jsonToken3.type = JsonToken.TokenType.falseValue;
                                                    }
                                                }
                                                i35 = i33;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 7:
                                                i35++;
                                                jsonToken3.start = i35;
                                                while (true) {
                                                    c16 = cArr[i35];
                                                    if (c16 == '\"') {
                                                        if (c16 != '\\') {
                                                            r10 = i20;
                                                        } else {
                                                            ?? r13 = i20;
                                                            jsonToken3.unescape = r13;
                                                            i35++;
                                                            r10 = r13;
                                                        }
                                                        i35 += r10;
                                                        if (i35 == i11) {
                                                            i20 = 1;
                                                        }
                                                    }
                                                }
                                                jsonToken3.length = i35 - jsonToken3.start;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 8:
                                                jsonToken4 = jsonToken;
                                                jsonToken3 = jsonToken4;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 9:
                                                jsonToken.unescape = false;
                                                jsonToken3 = jsonToken2;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 10:
                                                value(jsonToken4, jsonToken2);
                                                if (this.stop) {
                                                    return;
                                                }
                                                jsonToken2.unescape = false;
                                                jsonToken2.type = JsonToken.TokenType.other;
                                                jsonToken3 = jsonToken2;
                                                jsonToken4 = null;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            default:
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                        }
                                    }
                                }
                            }
                            i12 = i20;
                            i38 = b11;
                            if (i38 == 0) {
                                i34 = i12 == true ? 1 : 0;
                                i36 = 5;
                            } else {
                                i35++;
                                if (i35 != i11) {
                                    i34 = i12 == true ? 1 : 0;
                                    i36 = i34 == true ? 1 : 0;
                                } else {
                                    if (i35 == i11) {
                                        byte b110 = _json_eof_actions[i38];
                                        i13 = b110 + 1;
                                        i14 = _json_actions[b110];
                                        while (true) {
                                            i15 = i14 - 1;
                                            if (i14 > 0) {
                                                int i313 = i13 + 1;
                                                if (_json_actions[i13] != 10) {
                                                    value(jsonToken4, jsonToken2);
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    jsonToken2.unescape = false;
                                                    jsonToken2.type = JsonToken.TokenType.other;
                                                    jsonToken4 = null;
                                                }
                                                i14 = i15;
                                                i13 = i313;
                                            }
                                        }
                                    }
                                    runtimeException = null;
                                }
                            }
                        } else {
                            byte b111 = _json_indicies[i21];
                            b11 = _json_trans_targs[b111];
                            b12 = _json_trans_actions[b111];
                            if (b12 != 0) {
                                i22 = b12 + 1;
                                i23 = _json_actions[b12];
                                while (true) {
                                    i24 = i23 - 1;
                                    if (i23 > 0) {
                                        i25 = i22 + 1;
                                        switch (_json_actions[i22]) {
                                            case 0:
                                                z10 = i20 == true ? 1 : 0;
                                                push(jsonToken4, z10);
                                                if (this.stop) {
                                                    return;
                                                }
                                                if (i37 == iArrCopyOf.length) {
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << (z10 ? 1 : 0));
                                                    this.stack = iArrCopyOf;
                                                }
                                                iArrCopyOf[i37] = b11;
                                                i37++;
                                                i34 = z10 ? 1 : 0;
                                                i38 = 4;
                                                break;
                                            case 1:
                                                pop();
                                                if (this.stop) {
                                                    return;
                                                }
                                                i37--;
                                                i38 = iArrCopyOf[i37];
                                                i36 = i36 == true ? 1 : 0;
                                                i34 = 1;
                                                break;
                                            case 2:
                                                push(jsonToken4, false);
                                                if (this.stop) {
                                                    return;
                                                }
                                                if (i37 == iArrCopyOf.length) {
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
                                                    this.stack = iArrCopyOf;
                                                }
                                                iArrCopyOf[i37] = b11;
                                                i38 = 20;
                                                i37++;
                                                i34 = 1;
                                                break;
                                            case 3:
                                                pop();
                                                if (this.stop) {
                                                    return;
                                                }
                                                i37--;
                                                i38 = iArrCopyOf[i37];
                                                i36 = i36 == true ? 1 : 0;
                                                i34 = 1;
                                                break;
                                            case 4:
                                                i26 = i35 + 1;
                                                if (cArr[i35] == '/') {
                                                    i27 = i26;
                                                    while (i27 != i11) {
                                                        i27++;
                                                    }
                                                    i35 = i27 - 1;
                                                } else {
                                                    while (true) {
                                                        int i412 = i26;
                                                        i26 = i412 + 1;
                                                        if (i26 < i11) {
                                                        }
                                                        i35 = i26;
                                                    }
                                                }
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 5:
                                                jsonToken3.start = i35;
                                                i28 = i35;
                                                z11 = false;
                                                do {
                                                    c10 = cArr[i28];
                                                    i29 = i28;
                                                    if (c10 == '\t') {
                                                        z11 = true;
                                                        i28 = i29 + 1;
                                                    } else {
                                                        if (c10 == '\n') {
                                                        }
                                                        i28 = i29;
                                                    }
                                                    i26 = i28 - 1;
                                                    if (z11) {
                                                        while (true) {
                                                            c11 = cArr[i26];
                                                            if (c11 == '\t') {
                                                            }
                                                            i26--;
                                                        }
                                                    }
                                                    jsonToken3.length = (i26 - i35) + 1;
                                                    i35 = i26;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                } while (i28 != i11);
                                                i26 = i28 - 1;
                                                if (z11) {
                                                    while (true) {
                                                        c11 = cArr[i26];
                                                        if (c11 == '\t') {
                                                        }
                                                        i26--;
                                                    }
                                                }
                                                jsonToken3.length = (i26 - i35) + 1;
                                                i35 = i26;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 6:
                                                jsonToken3.start = i35;
                                                i30 = i35;
                                                z12 = false;
                                                do {
                                                    c12 = cArr[i30];
                                                    if (c12 == '\t') {
                                                        z12 = true;
                                                        i30++;
                                                    } else if (c12 == '\n') {
                                                    }
                                                    i31 = i30 - 1;
                                                    if (z12) {
                                                        while (true) {
                                                            c14 = cArr[i31];
                                                            if (c14 != '\t') {
                                                            }
                                                            i31--;
                                                        }
                                                    }
                                                    i32 = (i31 - i35) + 1;
                                                    jsonToken3.length = i32;
                                                    jsonToken3.type = JsonToken.TokenType.other;
                                                    if (i32 == 4) {
                                                        c13 = cArr[i35];
                                                        i33 = i31;
                                                        if (c13 == 't') {
                                                            if (cArr[i35 + 1] != 'r') {
                                                                if (c13 == 'n') {
                                                                    jsonToken3.type = JsonToken.TokenType.nullValue;
                                                                }
                                                            } else if (c13 == 'n') {
                                                                jsonToken3.type = JsonToken.TokenType.nullValue;
                                                            }
                                                        } else if (c13 == 'n') {
                                                            jsonToken3.type = JsonToken.TokenType.nullValue;
                                                        }
                                                    } else {
                                                        i33 = i31;
                                                        if (i32 == 5) {
                                                            jsonToken3.type = JsonToken.TokenType.falseValue;
                                                        }
                                                    }
                                                    i35 = i33;
                                                    i23 = i24;
                                                    i22 = i25;
                                                    i20 = 1;
                                                    break;
                                                } while (i30 != i11);
                                                i31 = i30 - 1;
                                                if (z12) {
                                                    while (true) {
                                                        c14 = cArr[i31];
                                                        if (c14 != '\t') {
                                                        }
                                                        i31--;
                                                    }
                                                }
                                                i32 = (i31 - i35) + 1;
                                                jsonToken3.length = i32;
                                                jsonToken3.type = JsonToken.TokenType.other;
                                                if (i32 == 4) {
                                                    c13 = cArr[i35];
                                                    i33 = i31;
                                                    if (c13 == 't') {
                                                        if (cArr[i35 + 1] != 'r') {
                                                            if (c13 == 'n') {
                                                                jsonToken3.type = JsonToken.TokenType.nullValue;
                                                            }
                                                        } else if (c13 == 'n') {
                                                            jsonToken3.type = JsonToken.TokenType.nullValue;
                                                        }
                                                    } else if (c13 == 'n') {
                                                        jsonToken3.type = JsonToken.TokenType.nullValue;
                                                    }
                                                } else {
                                                    i33 = i31;
                                                    if (i32 == 5) {
                                                        jsonToken3.type = JsonToken.TokenType.falseValue;
                                                    }
                                                }
                                                i35 = i33;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 7:
                                                i35++;
                                                jsonToken3.start = i35;
                                                while (true) {
                                                    c16 = cArr[i35];
                                                    if (c16 == '\"') {
                                                        if (c16 != '\\') {
                                                            r10 = i20;
                                                        } else {
                                                            ?? r14 = i20;
                                                            jsonToken3.unescape = r14;
                                                            i35++;
                                                            r10 = r14;
                                                        }
                                                        i35 += r10;
                                                        if (i35 == i11) {
                                                            i20 = 1;
                                                        }
                                                    }
                                                }
                                                jsonToken3.length = i35 - jsonToken3.start;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 8:
                                                jsonToken4 = jsonToken;
                                                jsonToken3 = jsonToken4;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 9:
                                                jsonToken.unescape = false;
                                                jsonToken3 = jsonToken2;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            case 10:
                                                value(jsonToken4, jsonToken2);
                                                if (this.stop) {
                                                    return;
                                                }
                                                jsonToken2.unescape = false;
                                                jsonToken2.type = JsonToken.TokenType.other;
                                                jsonToken3 = jsonToken2;
                                                jsonToken4 = null;
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                            default:
                                                i23 = i24;
                                                i22 = i25;
                                                i20 = 1;
                                                break;
                                        }
                                    }
                                }
                            }
                            i12 = i20;
                            i38 = b11;
                            if (i38 == 0) {
                                i34 = i12 == true ? 1 : 0;
                                i36 = 5;
                            } else {
                                i35++;
                                if (i35 != i11) {
                                    i34 = i12 == true ? 1 : 0;
                                    i36 = i34 == true ? 1 : 0;
                                } else {
                                    if (i35 == i11) {
                                        byte b112 = _json_eof_actions[i38];
                                        i13 = b112 + 1;
                                        i14 = _json_actions[b112];
                                        while (true) {
                                            i15 = i14 - 1;
                                            if (i14 > 0) {
                                                int i314 = i13 + 1;
                                                if (_json_actions[i13] != 10) {
                                                    value(jsonToken4, jsonToken2);
                                                    if (this.stop) {
                                                        return;
                                                    }
                                                    jsonToken2.unescape = false;
                                                    jsonToken2.type = JsonToken.TokenType.other;
                                                    jsonToken4 = null;
                                                }
                                                i14 = i15;
                                                i13 = i314;
                                            }
                                        }
                                    }
                                    runtimeException = null;
                                }
                            }
                        }
                    } catch (RuntimeException e19) {
                        e10 = e19;
                        i12 = i20 == true ? 1 : 0;
                        runtimeException = e10;
                    }
                    s10 = _json_key_offsets[i38];
                    s11 = _json_index_offsets[i38];
                    b10 = _json_single_lengths[i38];
                    i20 = i34;
                } catch (RuntimeException e20) {
                    e10 = e20;
                    i12 = i34 == true ? 1 : 0;
                }
                if (i35 >= i11) {
                    if (runtimeException == null) {
                        return;
                    }
                    throw new SerializationException("Error parsing JSON: " + new String(cArr), runtimeException);
                }
                i16 = i12;
                while (i17 < i35) {
                    if (cArr[i17] == '\n') {
                        i16++;
                    }
                }
                int iMax7 = Math.max(0, i35 - 32);
                throw new SerializationException("Error parsing JSON on line " + i16 + " near: " + new String(cArr, iMax7, i35 - iMax7) + "*ERROR*" + new String(cArr, i35, Math.min(64, i11 - i35)), runtimeException);
            }
        }
    }
}
