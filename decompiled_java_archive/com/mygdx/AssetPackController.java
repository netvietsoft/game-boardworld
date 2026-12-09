package com.mygdx;

/* JADX INFO: loaded from: classes5.dex */
public interface AssetPackController {

    public enum State {
        READY,
        DOWNLOADING,
        PENDING,
        WAITING_FOR_WIFI,
        FAILED
    }

    void A();

    State getState();

    String u();

    int v();

    void w();

    void x();

    String y();

    int z();
}
