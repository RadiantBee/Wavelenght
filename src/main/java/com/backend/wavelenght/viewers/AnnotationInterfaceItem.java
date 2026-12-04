package com.backend.wavelenght.viewers;

import com.backend.wavelenght.models.Annotation;
import java.util.Objects;

public class AnnotationInterfaceItem extends InterfaceItem {
    private Annotation annotation;

    public AnnotationInterfaceItem(Annotation annotation) { setAnnotation(annotation); }
    public Annotation getAnnotation() { return annotation; }
    public void setAnnotation(Annotation annotation) { this.annotation = Objects.requireNonNull(annotation); }
}
