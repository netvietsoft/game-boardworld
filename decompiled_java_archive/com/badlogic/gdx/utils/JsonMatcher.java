package com.badlogic.gdx.utils;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.ironsource.U3;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes3.dex */
public class JsonMatcher extends JsonSkimmer {
    static final int array = 8;
    static final int capture = 4;
    private static final boolean debug = false;
    static final int keys = 16;
    static final int match = 1;
    private static final int none = 0;
    static final int process = 2;
    static final int single = 32;
    c[] all;
    int captured;
    char[] chars;
    int depth;
    int endCaptures;
    c[] original;
    final s path;
    c[] patterns;
    c processPattern;
    Processor processor;
    private boolean rejected;
    boolean stoppable;
    int total;

    public interface Processor {
        void process(JsonValue jsonValue);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f33549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f33550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f33551e;

        public a(String str, int i10, boolean z10, boolean z11) {
            this.f33547a = str;
            this.f33548b = i10;
            this.f33549c = z10;
            this.f33550d = z11;
            this.f33551e = z10 || z11;
        }

        public String toString() {
            return super.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a[] f33552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f33553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public b f33557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public b f33558g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f33559h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f33560i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f33561j = Integer.MAX_VALUE;

        public b(a[] aVarArr, boolean z10, b bVar) {
            this.f33552a = aVarArr;
            this.f33553b = z10;
            this.f33559h = bVar;
            for (a aVar : aVarArr) {
                if (aVar.f33550d) {
                    this.f33555d = true;
                }
                if ((aVar.f33548b & 2) != 0) {
                    this.f33554c = true;
                }
            }
        }

        public int a(JsonSkimmer.JsonToken jsonToken) {
            if (jsonToken != null) {
                for (a aVar : this.f33552a) {
                    if (aVar.f33551e || jsonToken.equalsString(aVar.f33547a)) {
                        return aVar.f33548b;
                    }
                }
            } else {
                for (a aVar2 : this.f33552a) {
                    if (aVar2.f33551e) {
                        return aVar2.f33548b;
                    }
                }
            }
            if (this.f33556e) {
                return this.f33558g.a(jsonToken);
            }
            return 0;
        }

        public String toString() {
            return super.toString();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f33562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Processor f33563b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f33567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f33568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33569h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public b f33571j;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public JsonValue f33564c = new JsonValue(JsonValue.ValueType.object);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<JsonValue> f33570i = new com.badlogic.gdx.utils.b<>();

        public c(b bVar, Processor processor, int i10, boolean z10) {
            this.f33562a = bVar;
            this.f33563b = processor;
            this.f33566e = i10;
            this.f33569h = z10;
            this.f33571j = bVar;
        }

        public void a() {
            this.f33565d = 0;
            JsonValue jsonValue = this.f33564c;
            jsonValue.name = null;
            jsonValue.child = null;
            jsonValue.last = null;
            jsonValue.setType(JsonValue.ValueType.object);
            this.f33564c.size = 0;
        }

        public void b() {
            b bVar = this.f33562a;
            do {
                bVar.f33561j = Integer.MAX_VALUE;
                bVar = bVar.f33558g;
            } while (bVar != null);
            a();
            this.f33567f = this.f33568g;
            this.f33570i.clear();
            this.f33571j = this.f33562a;
        }

        public String toString() {
            return super.toString();
        }
    }

    public JsonMatcher() {
        this.patterns = new c[0];
        this.stoppable = true;
        this.path = new s();
    }

    private void captureAllStart(c cVar, int i10, JsonSkimmer.JsonToken jsonToken, boolean z10) {
        JsonValue jsonValue;
        JsonValue.ValueType valueType = z10 ? JsonValue.ValueType.object : JsonValue.ValueType.array;
        if ((i10 & 40) == 32) {
            jsonValue = cVar.f33564c;
            jsonValue.setType(valueType);
            jsonValue.name = jsonToken == null ? null : jsonToken.toString();
        } else {
            JsonValue jsonValue2 = new JsonValue(valueType);
            captureValue(cVar, i10, jsonToken, jsonValue2);
            jsonValue = jsonValue2;
        }
        cVar.f33570i.a(jsonValue);
        cVar.f33567f = true;
    }

    private void captureAllValue(c cVar, JsonSkimmer.JsonToken jsonToken, JsonValue jsonValue) {
        if (cVar.f33570i.isEmpty()) {
            cVar.f33564c.set(jsonValue);
            captured(cVar);
            return;
        }
        JsonValue jsonValuePeek = cVar.f33570i.peek();
        if (jsonToken == null) {
            jsonValuePeek.addChild(jsonValue);
        } else {
            jsonValuePeek.setChild(jsonToken.toString(), jsonValue);
        }
    }

    private void captureRoot() {
        c[] cVarArr = this.patterns;
        this.original = cVarArr;
        if (cVarArr.length == 0) {
            c[] cVarArr2 = this.all;
            if (cVarArr2 != null) {
                this.patterns = cVarArr2;
            } else {
                addPattern("", null);
                this.all = this.patterns;
            }
        }
    }

    private void captureValue(c cVar, int i10, JsonSkimmer.JsonToken jsonToken, JsonValue jsonValue) {
        JsonValue jsonValue2 = cVar.f33564c;
        if ((i10 & 32) != 0) {
            jsonValue2.name = jsonToken == null ? null : jsonToken.toString();
            if ((i10 & 8) == 0) {
                jsonValue2.set(jsonValue);
                return;
            }
            if (cVar.f33565d == 0) {
                jsonValue2.setType(JsonValue.ValueType.array);
            }
            jsonValue2.addChild(jsonValue);
            return;
        }
        String string = jsonToken == null ? "" : jsonToken.toString();
        if ((i10 & 8) == 0) {
            jsonValue2.setChild(string, jsonValue);
            return;
        }
        JsonValue jsonValue3 = jsonValue2.get(string);
        if (jsonValue3 == null) {
            jsonValue3 = new JsonValue(JsonValue.ValueType.array);
            jsonValue2.addChild(string, jsonValue3);
        }
        jsonValue3.addChild(jsonValue);
        jsonValue.parent = jsonValue3;
    }

    private void captured(c cVar) {
        if (this.stoppable) {
            int i10 = this.captured + 1;
            this.captured = i10;
            if (i10 >= this.total) {
                end();
            }
        }
        int i11 = cVar.f33565d + 1;
        cVar.f33565d = i11;
        if (i11 >= cVar.f33566e) {
            b bVar = cVar.f33571j;
            bVar.f33560i = -1;
            bVar.f33561j = -1;
        }
    }

    private void debug(c cVar, String str) {
        for (int i10 = 0; i10 < this.depth; i10++) {
            System.out.print("  ");
        }
        int length = this.patterns.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.patterns[i11] == cVar) {
                System.out.print(U3.j.f49341d + i11 + "] ");
            }
        }
        System.out.println(str);
    }

    private JsonValue valueStart() {
        captureRoot();
        int i10 = this.endCaptures;
        if (i10 == 0) {
            throw new IllegalStateException("Must have at least one pattern without @.");
        }
        if (i10 == 1) {
            for (c cVar : this.patterns) {
                if (!cVar.f33569h) {
                    return cVar.f33564c;
                }
            }
        }
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.array);
        for (c cVar2 : this.patterns) {
            if (!cVar2.f33569h) {
                jsonValue.addChild(cVar2.f33564c);
            }
        }
        return jsonValue;
    }

    public int addPattern(String str) {
        return addPattern(str, null);
    }

    public void clear() {
        c cVar = this.processPattern;
        if (cVar == null) {
            throw new IllegalStateException();
        }
        cVar.a();
    }

    public void clearAll() {
        if (this.processPattern == null) {
            throw new IllegalStateException();
        }
        for (c cVar : this.patterns) {
            cVar.a();
        }
    }

    public int depth() {
        return this.depth;
    }

    public void end() {
        super.stop();
    }

    public a newMatch(String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        int i10 = (z11 || z12) ? 3 : 1;
        if (z13) {
            i10 = z10 ? i10 | 12 : i10 | 4;
            if (z12) {
                i10 |= 32;
            }
        }
        if (z14) {
            i10 |= 16;
        }
        return new a(str, i10, z15, z16);
    }

    public b newNode(a[] aVarArr, boolean z10, b bVar, b bVar2) {
        b bVar3 = new b(aVarArr, z10, bVar);
        if (bVar2 == null) {
            if (bVar3.f33555d) {
                return bVar3;
            }
            bVar2 = new b(new a[]{new a(".", 0, false, false)}, false, null);
        }
        bVar2.f33558g = bVar3;
        bVar2.f33556e = bVar3.f33555d;
        bVar3.f33557f = bVar2;
        return bVar3;
    }

    public c newPattern(b bVar, Processor processor) {
        b bVar2 = bVar;
        boolean z10 = false;
        boolean z11 = false;
        int i10 = 0;
        boolean z12 = true;
        a aVar = null;
        do {
            for (a aVar2 : bVar2.f33552a) {
                int i11 = aVar2.f33548b;
                if ((i11 & 8) != 0 || ((aVar2.f33549c || aVar2.f33550d) && (i11 & 2) != 0)) {
                    z12 = false;
                }
                if ((i11 & 20) != 0) {
                    if (aVar != null) {
                        z10 = true;
                    } else {
                        aVar = aVar2;
                    }
                    if ((i11 & 4) != 0) {
                        i10++;
                    }
                }
                if ((i11 & 2) != 0) {
                    if (!z10 && aVar != null) {
                        aVar.f33548b |= 32;
                    }
                    z10 = false;
                    z11 = true;
                    aVar = null;
                }
            }
            bVar2 = bVar2.f33558g;
        } while (bVar2 != null);
        if (!z10 && aVar != null) {
            aVar.f33548b |= 32;
        }
        if (z12) {
            this.total += i10;
        } else {
            this.stoppable = false;
        }
        if (z11 || !z12) {
            i10 = Integer.MAX_VALUE;
        } else {
            this.endCaptures++;
        }
        return new c(bVar, processor, i10, z11);
    }

    public String parent() {
        s sVar = this.path;
        int i10 = sVar.f33719b;
        if (i10 == 0) {
            return "";
        }
        int iE = sVar.e(i10 - 2);
        int iE2 = this.path.e(i10 - 1);
        if (iE2 == 0) {
            return iE == 0 ? JsonUtils.EMPTY_JSON : HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        return new String(this.chars, iE, iE2);
    }

    @Override // com.badlogic.gdx.utils.JsonSkimmer
    public void parse(char[] cArr, int i10, int i11) {
        if (this.chars != null) {
            throw new IllegalStateException();
        }
        parseStart();
        captureRoot();
        this.chars = cArr;
        try {
            super.parse(cArr, i10, i11);
            for (c cVar : this.patterns) {
                process(cVar, false);
            }
            parseEnd();
        } finally {
            for (c cVar2 : this.patterns) {
                cVar2.b();
            }
            this.patterns = this.original;
            this.depth = 0;
            this.captured = 0;
            this.chars = null;
            this.path.c();
        }
    }

    public void parseEnd() {
    }

    public void parseStart() {
    }

    public JsonValue parseValue(char[] cArr, int i10, int i11) {
        JsonValue jsonValueValueStart = valueStart();
        parse(cArr, i10, i11);
        return jsonValueValueStart;
    }

    public String path() {
        this.buffer.f33634b = 0;
        int i10 = this.path.f33719b;
        for (int i11 = 0; i11 < i10; i11 += 2) {
            if (i11 > 0) {
                this.buffer.append('/');
            }
            int iE = this.path.e(i11);
            int iE2 = this.path.e(i11 + 1);
            if (iE2 == 0) {
                this.buffer.h(iE == 0 ? JsonUtils.EMPTY_JSON : HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            } else {
                this.buffer.p(this.chars, iE, iE2);
            }
        }
        return this.buffer.toString();
    }

    public int pattern() {
        int length = this.patterns.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.patterns[i10] == this.processPattern) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057 A[LOOP:1: B:11:0x0027->B:31:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0054 A[EDGE_INSN: B:37:0x0054->B:30:0x0054 BREAK  A[LOOP:1: B:11:0x0027->B:31:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0054 A[EDGE_INSN: B:38:0x0054->B:30:0x0054 BREAK  A[LOOP:1: B:11:0x0027->B:31:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0054 A[EDGE_INSN: B:39:0x0054->B:30:0x0054 BREAK  A[LOOP:1: B:11:0x0027->B:31:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0034 A[SYNTHETIC] */
    @Override // com.badlogic.gdx.utils.JsonSkimmer
    public void pop() {
        b bVar;
        int i10 = this.depth - 1;
        for (c cVar : this.patterns) {
            if (cVar.f33567f) {
                cVar.f33570i.pop();
                if (cVar.f33570i.p()) {
                    continue;
                } else {
                    cVar.f33567f = cVar.f33568g;
                    captured(cVar);
                    bVar = cVar.f33571j;
                    while (true) {
                        if (bVar.f33561j == i10) {
                            bVar.f33561j = Integer.MAX_VALUE;
                        }
                        if (bVar.f33560i != i10) {
                            if (bVar.f33553b) {
                                break;
                            }
                            process(cVar, true);
                            if (this.stop) {
                                break;
                            } else {
                                return;
                            }
                        }
                        if (bVar.f33553b || bVar.f33554c) {
                            process(cVar, true);
                            if (this.stop) {
                                return;
                            }
                        }
                        bVar = bVar.f33557f;
                        if (bVar == null) {
                            break;
                        } else {
                            cVar.f33571j = bVar;
                        }
                    }
                }
            } else {
                bVar = cVar.f33571j;
                while (true) {
                    if (bVar.f33561j == i10) {
                        bVar.f33561j = Integer.MAX_VALUE;
                    }
                    if (bVar.f33560i != i10) {
                        if (bVar.f33553b) {
                            break;
                            break;
                        }
                        process(cVar, true);
                        if (this.stop) {
                            break;
                            break;
                        }
                        return;
                    }
                    if (bVar.f33553b) {
                        process(cVar, true);
                        if (this.stop) {
                            return;
                        }
                    } else {
                        process(cVar, true);
                        if (this.stop) {
                            return;
                        }
                    }
                    bVar = bVar.f33557f;
                    if (bVar == null) {
                        break;
                        break;
                    }
                    cVar.f33571j = bVar;
                }
            }
        }
        this.depth = i10;
        this.path.f33719b -= 2;
    }

    public void process(JsonValue jsonValue) {
    }

    @Override // com.badlogic.gdx.utils.JsonSkimmer
    public void push(JsonSkimmer.JsonToken jsonToken, boolean z10) {
        if (jsonToken != null) {
            this.path.b(jsonToken.start, jsonToken.length);
        } else {
            this.path.b(!z10 ? 1 : 0, 0);
        }
        if (this.depth == 0) {
            for (c cVar : this.patterns) {
                if (cVar.f33568g) {
                    captureAllStart(cVar, 32, null, z10);
                }
            }
        } else {
            for (c cVar2 : this.patterns) {
                if (cVar2.f33567f) {
                    JsonValue jsonValue = new JsonValue(z10 ? JsonValue.ValueType.object : JsonValue.ValueType.array);
                    captureAllValue(cVar2, jsonToken, jsonValue);
                    cVar2.f33570i.a(jsonValue);
                } else {
                    b bVar = cVar2.f33571j;
                    if (this.depth > bVar.f33561j) {
                        continue;
                    } else {
                        b bVar2 = bVar.f33558g;
                        int iA = bVar2 == null ? 0 : bVar2.a(jsonToken);
                        if (iA != 0) {
                            while (true) {
                                if ((iA & 2) != 0) {
                                    process(cVar2, true);
                                    if (this.stop) {
                                        return;
                                    }
                                }
                                if ((iA & 4) != 0) {
                                    if ((iA & 16) != 0) {
                                        captureValue(cVar2, iA, null, jsonToken.value());
                                        captured(cVar2);
                                        break;
                                    } else {
                                        captureAllStart(cVar2, iA, jsonToken, z10);
                                        break;
                                    }
                                }
                                cVar2.f33571j = bVar2;
                                bVar2.f33560i = this.depth;
                                b bVar3 = bVar2.f33558g;
                                if (!bVar2.f33555d || bVar3 == null || (iA = bVar3.a(jsonToken)) == 0) {
                                    break;
                                } else {
                                    bVar2 = bVar3;
                                }
                            }
                        } else if (!bVar.f33555d) {
                            b bVar4 = bVar.f33559h;
                            if (bVar4 != null) {
                                cVar2.f33571j = bVar4;
                            } else {
                                bVar.f33561j = this.depth;
                            }
                        }
                    }
                }
            }
        }
        this.depth++;
    }

    public void reject() {
        c cVar = this.processPattern;
        if (cVar == null) {
            throw new IllegalStateException();
        }
        cVar.f33571j.f33561j = this.depth - 1;
        this.rejected = true;
    }

    public void rejectAll() {
        if (this.processPattern == null) {
            throw new IllegalStateException();
        }
        int i10 = this.depth - 1;
        for (c cVar : this.patterns) {
            cVar.f33571j.f33561j = i10;
        }
        this.rejected = true;
    }

    public void setProcessor(Processor processor) {
        this.processor = processor;
    }

    @Override // com.badlogic.gdx.utils.JsonSkimmer
    public void stop() {
        this.rejected = true;
        clearAll();
        super.stop();
    }

    @Override // com.badlogic.gdx.utils.JsonSkimmer
    public void value(JsonSkimmer.JsonToken jsonToken, JsonSkimmer.JsonToken jsonToken2) {
        int iA;
        for (c cVar : this.patterns) {
            if (cVar.f33567f) {
                captureAllValue(cVar, jsonToken, jsonToken2.value());
            } else {
                int i10 = this.depth;
                b bVar = cVar.f33571j;
                if (i10 > bVar.f33561j) {
                    continue;
                } else {
                    b bVar2 = bVar.f33558g;
                    int iA2 = bVar2 == null ? 0 : bVar2.a(jsonToken);
                    if (iA2 != 0) {
                        while (true) {
                            int i11 = iA2 & 2;
                            if (i11 != 0) {
                                process(cVar, true);
                                if (this.stop) {
                                    return;
                                }
                            }
                            if ((iA2 & 4) != 0) {
                                if ((iA2 & 16) == 0) {
                                    captureValue(cVar, iA2, jsonToken, jsonToken2.value());
                                    captured(cVar);
                                } else if (jsonToken != null) {
                                    captureValue(cVar, iA2, null, jsonToken.value());
                                    captured(cVar);
                                }
                                if (i11 == 0) {
                                    break;
                                }
                                process(cVar, true);
                                if (!this.stop) {
                                    break;
                                } else {
                                    return;
                                }
                            }
                            b bVar3 = bVar2.f33558g;
                            if (!bVar2.f33555d || bVar3 == null || (iA = bVar3.a(jsonToken)) == 0) {
                                break;
                            }
                            iA2 = iA;
                            bVar2 = bVar3;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    private void process(c cVar, boolean z10) {
        if (cVar.f33565d == 0) {
            return;
        }
        JsonValue jsonValue = cVar.f33564c;
        this.rejected = false;
        this.processPattern = cVar;
        try {
            Processor processor = cVar.f33563b;
            if (processor != null) {
                processor.process(jsonValue);
                if (this.rejected) {
                    return;
                }
            }
            Processor processor2 = this.processor;
            if (processor2 != null) {
                processor2.process(jsonValue);
                if (this.rejected) {
                    return;
                }
            }
            process(jsonValue);
        } finally {
            if (z10) {
                cVar.a();
            } else {
                cVar.f33564c = new JsonValue(JsonValue.ValueType.object);
            }
            this.processPattern = null;
        }
    }

    public int addPattern(String str, Processor processor) {
        c cVarL;
        if (this.chars != null) {
            throw new IllegalStateException();
        }
        c[] cVarArr = this.patterns;
        c[] cVarArr2 = new c[cVarArr.length + 1];
        System.arraycopy(cVarArr, 0, cVarArr2, 0, cVarArr.length);
        if (str.isEmpty()) {
            cVarL = new c(new b(new a[0], false, null), processor, Integer.MAX_VALUE, false);
            cVarL.f33568g = true;
            cVarL.f33567f = true;
            this.endCaptures++;
        } else {
            cVarL = e0.l(this, str, processor);
        }
        cVarArr2[this.patterns.length] = cVarL;
        this.patterns = cVarArr2;
        return cVarArr2.length - 1;
    }

    public JsonValue parseValue(String str) {
        JsonValue jsonValueValueStart = valueStart();
        parse(str);
        return jsonValueValueStart;
    }

    public void clear(int i10) {
        if (this.processPattern != null) {
            this.patterns[i10].a();
            return;
        }
        throw new IllegalStateException();
    }

    public JsonMatcher(String... strArr) {
        this.patterns = new c[0];
        this.stoppable = true;
        this.path = new s();
        for (String str : strArr) {
            addPattern(str);
        }
    }

    public JsonValue parseValue(Reader reader) {
        JsonValue jsonValueValueStart = valueStart();
        parse(reader);
        return jsonValueValueStart;
    }

    public void reject(int i10) {
        if (this.processPattern != null) {
            this.patterns[i10].f33571j.f33561j = this.depth - 1;
            this.rejected = true;
            return;
        }
        throw new IllegalStateException();
    }

    public String parent(int i10) {
        s sVar = this.path;
        int i11 = sVar.f33719b - (i10 << 1);
        if (i11 < 2) {
            return "";
        }
        int iE = sVar.e(i11 - 2);
        int iE2 = this.path.e(i11 - 1);
        if (iE2 == 0) {
            return iE == 0 ? JsonUtils.EMPTY_JSON : HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        return new String(this.chars, iE, iE2);
    }

    public JsonValue parseValue(InputStream inputStream) {
        JsonValue jsonValueValueStart = valueStart();
        parse(inputStream);
        return jsonValueValueStart;
    }

    public JsonValue parseValue(i3.a aVar) {
        JsonValue jsonValueValueStart = valueStart();
        parse(aVar);
        return jsonValueValueStart;
    }
}
