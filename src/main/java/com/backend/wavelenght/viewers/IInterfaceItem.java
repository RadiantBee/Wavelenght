package com.backend.wavelenght.viewers;

public interface IInterfaceItem {
    void setSizeX(float x);
    void setSizeY(float y);
    float getSizeX();
    float getSizeY();
    void setPositionX(float x);
    void setPositionY(float y);
    float getPositionX();
    float getPositionY();
    void setAnchor(IInterfaceItem item);
    IInterfaceItem getAnchor();
    void associateInterfaceView(IInterfaceView view);
    void setZIndex(int z);
    int getZIndex();
    void show();
    void hide();
}
