package com.citibank.aem.core.models;

import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = org.apache.sling.api.resource.Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class SecondaryLink {

    @ValueMapValue(name = "secondaryTitle")
    private String title;

    @ValueMapValue(name = "secondaryLink")
    private String link;

    @ValueMapValue(name = "secondaryTarget")
    private String target;

    public String getTitle() {
        return title;
    }

    public String getLink() {
        return link;
    }

    public String getTarget() {
        return target;
    }
}