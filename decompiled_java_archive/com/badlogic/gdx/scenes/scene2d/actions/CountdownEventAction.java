package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Event;

/* JADX INFO: loaded from: classes3.dex */
public class CountdownEventAction<T extends Event> extends EventAction<T> {
    int count;
    int current;

    public CountdownEventAction(Class<? extends T> cls, int i10) {
        super(cls);
        this.count = i10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.EventAction
    public boolean handle(T t10) {
        int i10 = this.current + 1;
        this.current = i10;
        return i10 >= this.count;
    }
}
