package com.badlogic.gdx.utils;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;

/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f33704e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f33705f = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f33706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Locale f33707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z<String, String> f33708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q0 f33709d;

    public static boolean a(i3.a aVar) {
        try {
            aVar.l().close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static r b(i3.a aVar, Locale locale, String str) {
        return c(aVar, locale, str);
    }

    public static r c(i3.a aVar, Locale locale, String str) {
        r rVarJ;
        r rVar = null;
        if (aVar == null || locale == null || str == null) {
            throw null;
        }
        Locale localeF = locale;
        do {
            List<Locale> listE = e(localeF);
            rVarJ = j(aVar, str, listE, 0, rVar);
            if (rVarJ != null) {
                Locale localeG = rVarJ.g();
                if (!localeG.equals(Locale.ROOT) || localeG.equals(locale) || (listE.size() == 1 && localeG.equals(listE.get(0)))) {
                    break;
                }
                if (rVar == null) {
                    rVar = rVarJ;
                }
                localeF = f(localeF);
            } else {
                localeF = f(localeF);
            }
        } while (localeF != null);
        if (rVarJ != null) {
            return rVarJ;
        }
        if (rVar != null) {
            return rVar;
        }
        throw new MissingResourceException("Can't find bundle for base file handle " + aVar.k() + ", locale " + locale, aVar + "_" + locale, "");
    }

    public static List<Locale> e(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        String variant = locale.getVariant();
        ArrayList arrayList = new ArrayList(4);
        if (!variant.isEmpty()) {
            arrayList.add(locale);
        }
        if (!country.isEmpty()) {
            arrayList.add(arrayList.isEmpty() ? locale : new Locale(language, country));
        }
        if (!language.isEmpty()) {
            if (!arrayList.isEmpty()) {
                locale = new Locale(language);
            }
            arrayList.add(locale);
        }
        arrayList.add(Locale.ROOT);
        return arrayList;
    }

    public static Locale f(Locale locale) {
        Locale locale2 = Locale.getDefault();
        if (locale.equals(locale2)) {
            return null;
        }
        return locale2;
    }

    public static r i(i3.a aVar, String str, Locale locale) {
        r rVar;
        Reader readerP = null;
        try {
            try {
                i3.a aVarL = l(aVar, locale);
                if (a(aVarL)) {
                    rVar = new r();
                    readerP = aVarL.p(str);
                    rVar.h(readerP);
                } else {
                    rVar = null;
                }
                p0.a(readerP);
                if (rVar != null) {
                    rVar.k(locale);
                }
                return rVar;
            } catch (IOException e10) {
                throw new GdxRuntimeException(e10);
            }
        } catch (Throwable th) {
            p0.a(readerP);
            throw th;
        }
    }

    public static r j(i3.a aVar, String str, List<Locale> list, int i10, r rVar) {
        r rVarJ;
        Locale locale = list.get(i10);
        if (i10 != list.size() - 1) {
            rVarJ = j(aVar, str, list, i10 + 1, rVar);
        } else {
            if (rVar != null && locale.equals(Locale.ROOT)) {
                return rVar;
            }
            rVarJ = null;
        }
        r rVarI = i(aVar, str, locale);
        if (rVarI == null) {
            return rVarJ;
        }
        rVarI.f33706a = rVarJ;
        return rVarI;
    }

    public static i3.a l(i3.a aVar, Locale locale) {
        StringBuilder sb = new StringBuilder(aVar.h());
        if (!locale.equals(Locale.ROOT)) {
            String language = locale.getLanguage();
            String country = locale.getCountry();
            String variant = locale.getVariant();
            if (!language.isEmpty() || !country.isEmpty() || !variant.isEmpty()) {
                sb.append('_');
                if (!variant.isEmpty()) {
                    sb.append(language);
                    sb.append('_');
                    sb.append(country);
                    sb.append('_');
                    sb.append(variant);
                } else if (country.isEmpty()) {
                    sb.append(language);
                } else {
                    sb.append(language);
                    sb.append('_');
                    sb.append(country);
                }
            }
        }
        sb.append(".properties");
        return aVar.q(sb.toString());
    }

    public String d(String str) {
        String strF = this.f33708c.f(str);
        if (strF == null) {
            r rVar = this.f33706a;
            if (rVar != null) {
                strF = rVar.d(str);
            }
            if (strF == null) {
                if (f33705f) {
                    throw new MissingResourceException("Can't find bundle key " + str, getClass().getName(), str);
                }
                return "???" + str + "???";
            }
        }
        return strF;
    }

    public Locale g() {
        return this.f33707b;
    }

    public void h(Reader reader) throws IOException {
        z<String, String> zVar = new z<>();
        this.f33708c = zVar;
        h0.a(zVar, reader);
    }

    public final void k(Locale locale) {
        this.f33707b = locale;
        this.f33709d = new q0(locale, !f33704e);
    }
}
