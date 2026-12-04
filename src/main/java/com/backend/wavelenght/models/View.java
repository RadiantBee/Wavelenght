package com.backend.wavelenght.models;

import java.util.Objects;
import java.util.UUID;

public class View extends StorageItem {
    private static final long serialVersionUID = 1L;
    private AxisRange rangeX;
    private AxisRange rangeY;

    public View(UUID owner, AxisRange rangeX, AxisRange rangeY) {
        this(UUID.randomUUID(), owner, rangeX, rangeY);
    }

    public View(UUID id, UUID owner, AxisRange rangeX, AxisRange rangeY) {
        super(id, owner);
        setRangeX(rangeX);
        setRangeY(rangeY);
    }

    public AxisRange getRangeX() { return rangeX; }
    public void setRangeX(AxisRange rangeX) { this.rangeX = Objects.requireNonNull(rangeX); }
    public AxisRange getRangeY() { return rangeY; }
    public void setRangeY(AxisRange rangeY) { this.rangeY = Objects.requireNonNull(rangeY); }

    protected void copyData(StorageItem source) {
        View view = (View) source;
        rangeX = view.rangeX;
        rangeY = view.rangeY;
    }
}
