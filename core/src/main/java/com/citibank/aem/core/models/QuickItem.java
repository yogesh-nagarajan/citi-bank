package com.citibank.aem.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class QuickItem {

    @ValueMapValue
    private String quickTitle;

    @ValueMapValue
    private String quickLink;

    @ValueMapValue
    private String quickTarget;

    @ValueMapValue(name = "fileReference")
    private String fileReference;

    public String getQuickTitle() {
        return quickTitle;
    }

    public String getQuickLink() {
        return quickLink;
    }

    public String getQuickTarget() {
        return quickTarget;
    }

    public String getFileReference() {
        return fileReference;
    }
}