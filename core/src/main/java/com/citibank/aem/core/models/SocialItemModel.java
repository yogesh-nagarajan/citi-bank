package com.citibank.aem.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class SocialItemModel {

     @ValueMapValue
    private String icon;

    @ValueMapValue
    private String link;

    @ValueMapValue
    private String altText;

    public String getIcon() {
        return icon;
    }

    public String getLink() {
        return link;
    }

    public String getAltText() {
        return altText;
    }

}
