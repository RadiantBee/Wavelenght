package com.backend.wavelenght.models;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class Signals extends StorageItem {
    private static final long serialVersionUID = 1L;
    private Point[] points;

    public Signals(UUID owner, Point[] points) {
        this(UUID.randomUUID(), owner, points);
    }

    public Signals(UUID id, UUID owner, Point[] points) {
        super(id, owner);
        setPoints(points);
    }

    public Point[] getPoints() { return points.clone(); }
    public void setPoints(Point[] points) {
        Point[] copy = Objects.requireNonNull(points).clone();
        for (Point point : copy) Objects.requireNonNull(point);
        this.points = copy;
    }
    public Point[] getPoints(AxisRange range) {
        Objects.requireNonNull(range);
        return Arrays.stream(points).filter(point -> range.contains(point.getX())).toArray(Point[]::new);
    }

    protected void copyData(StorageItem source) { setPoints(((Signals) source).points); }
}
