package com.backend.wavelenght.viewers;

public abstract class InterfaceItem implements IInterfaceItem {
    private float sizeX;
    private float sizeY;
    private float positionX;
    private float positionY;
    private IInterfaceItem anchor;
    private IInterfaceView interfaceView;
    private int zIndex;
    private boolean visible = true;

    public void setSizeX(float x) { sizeX = x; }
    public void setSizeY(float y) { sizeY = y; }
    public float getSizeX() { return sizeX; }
    public float getSizeY() { return sizeY; }
    public void setPositionX(float x) { positionX = x; }
    public void setPositionY(float y) { positionY = y; }
    public float getPositionX() { return positionX; }
    public float getPositionY() { return positionY; }
    public void setAnchor(IInterfaceItem item) { anchor = item; }
    public IInterfaceItem getAnchor() { return anchor; }
    public void associateInterfaceView(IInterfaceView view) { interfaceView = view; }
    public IInterfaceView getInterfaceView() { return interfaceView; }
    public void setZIndex(int z) { zIndex = z; }
    public int getZIndex() { return zIndex; }
    public void show() { visible = true; }
    public void hide() { visible = false; }
    public boolean isVisible() { return visible; }
}
