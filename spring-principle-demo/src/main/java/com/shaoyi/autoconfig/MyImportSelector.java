package com.shaoyi.autoconfig;

import org.springframework.context.annotation.ImportSelector;

public class MyImportSelector implements ImportSelector {
    @Override
    public String[] selectImports(org.springframework.core.type.AnnotationMetadata annotationMetadata) {
        return new String[]{"com.shaoyi.autoconfig.BiteConfig", "com.shaoyi.autoconfig.BiteConfig2"};
    }
}
