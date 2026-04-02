package com.citibank.aem.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class MenuItem {

    @ValueMapValue
    private String menuTitle;

    @ValueMapValue
    private String menuLink;

    @ValueMapValue
    private String menuTarget;

    public String getMenuTitle() {
        return menuTitle;
    }

    public String getMenuLink() {
        return menuLink;
    }

    public String getMenuTarget() {
        return menuTarget;
    }
}