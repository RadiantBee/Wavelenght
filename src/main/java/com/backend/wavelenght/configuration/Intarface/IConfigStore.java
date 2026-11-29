package com.backend.wavelenght.configuration.Intarface;

public interface IConfigStore  {
    void read(IConfigItem item);
    void write(IConfigItem item);
    void delete(IConfigItem item);
    void connect();
    void disconnect();
    void reload();
}
