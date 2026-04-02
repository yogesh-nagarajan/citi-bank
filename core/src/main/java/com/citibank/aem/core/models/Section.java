package com.citibank.aem.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.List;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Section {

    @ValueMapValue
    private String mainMenu;

    @ChildResource(name = "menu")
    private List<MenuItem> menu;

    @ChildResource(name = "quick")
    private List<QuickItem> quick;

    public String getMainMenu() {
        return mainMenu;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public List<QuickItem> getQuick() {
        return quick;
    }
}