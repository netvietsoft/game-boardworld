package com.badlogic.gdx;

import d3.i;

/* JADX INFO: loaded from: classes.dex */
public interface Input {

    public enum OnscreenKeyboardType {
        Default,
        NumberPad,
        PhonePad,
        Email,
        Password,
        URI
    }

    public enum Orientation {
        Landscape,
        Portrait
    }

    public enum Peripheral {
        HardwareKeyboard,
        OnscreenKeyboard,
        MultitouchScreen,
        Accelerometer,
        Compass,
        Vibrator,
        HapticFeedback,
        Gyroscope,
        RotationVector,
        Pressure
    }

    public enum VibrationType {
        LIGHT,
        MEDIUM,
        HEAVY
    }

    boolean b(int i10);

    long c();

    boolean d();

    int g();

    int i();

    void j(i iVar);

    boolean k(int i10);

    boolean m(int i10);

    void n(int i10, boolean z10);

    void o(int i10);

    boolean p(int i10);

    void q(boolean z10);
}
